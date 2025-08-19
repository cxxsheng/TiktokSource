package X;

import O.O;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936590aN4 implements AttachUserData {
    public static final C936590aN4 LIZ = new C936590aN4();
    public static final ArrayBlockingQueue<String> LIZIZ = new ArrayBlockingQueue<>(100);

    public static void LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Log log = Log.INSTANCE;
            log.d("FrescoAttachUserData", O.C("addImageLoadUrl: ", url));
            ArrayBlockingQueue<String> arrayBlockingQueue = LIZIZ;
            if (arrayBlockingQueue.size() >= 100) {
                log.d("FrescoAttachUserData", "addImageLoadUrl: queue is full clear");
                arrayBlockingQueue.clear();
            }
            if (!arrayBlockingQueue.offer(url)) {
                log.d("FrescoAttachUserData", "addImageLoadUrl: offer failed");
                arrayBlockingQueue.poll();
                arrayBlockingQueue.offer(url);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.FrescoAttachUserData", "addImageLoadUrl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.crash.AttachUserData
    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String[] strArr = (String[]) LIZIZ.toArray(new String[0]);
            int i = 1;
            for (int length = strArr.length - 1; -1 < length; length--) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fresco_image_load_");
                sb.append(i);
                linkedHashMap.put(StringBuilderCache.release(sb), strArr[length]);
                i++;
                if (i > 10) {
                    break;
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String json = new Gson().toJson(linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            linkedHashMap2.put("fresco_image_load", json);
            return linkedHashMap2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.FrescoAttachUserData", "getUserData", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }
}
