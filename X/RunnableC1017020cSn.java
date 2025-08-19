package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.io.FilesKt__FileReadWriteKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1017020cSn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1531750pr0 a;

    public RunnableC1017020cSn(C1531750pr0 c1531750pr0) {
        this.a = c1531750pr0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.c) {
            this.a.getClass();
            Map mapLJJLIIJ = C1531750pr0.LJJLIIJ();
            if (mapLJJLIIJ.isEmpty()) {
                C1160410gC4.LIZJ("LuckycatPreloadService", "config files si null");
                return;
            }
            ConcurrentHashMap<String, C960910b0I> concurrentHashMap = new ConcurrentHashMap<>();
            for (Map.Entry entry : ((LinkedHashMap) mapLJJLIIJ).entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    TextUtils.isEmpty((CharSequence) entry.getKey());
                    File file = new File((String) entry.getValue());
                    if (!file.exists()) {
                        file.getAbsolutePath();
                    } else if (!file.canRead()) {
                        file.getAbsolutePath();
                    } else if (file.length() <= 0) {
                        file.getAbsolutePath();
                    } else {
                        try {
                            C960910b0I c960910b0ILIZ = C998640bz9.LIZ(new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null)));
                            if (c960910b0ILIZ != null) {
                                concurrentHashMap.put(entry.getKey(), c960910b0ILIZ);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ly.se.pre1.LuckyCatPreloadService$loadConfigToMemory$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            this.a.b = concurrentHashMap;
            if (!mapLJJLIIJ.isEmpty()) {
                mapLJJLIIJ.size();
            }
        }
    }
}
