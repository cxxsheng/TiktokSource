package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751990vaE {
    public static final LinkedHashMap<String, C1752060vaL> LIZ = new LinkedHashMap<>(5);

    public static TTVideoPlayerManager LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.get(key);
    }

    public static C1752060vaL LIZ(Context context, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap<String, C1752060vaL> linkedHashMap = LIZ;
        C1752060vaL c1752060vaL = linkedHashMap.get(key);
        if (c1752060vaL == null) {
            if (linkedHashMap.size() < 5) {
                C1752060vaL c1752060vaL2 = new C1752060vaL(context);
                linkedHashMap.put(key, c1752060vaL2);
                return c1752060vaL2;
            }
            Iterator<Map.Entry<String, C1752060vaL>> it = linkedHashMap.entrySet().iterator();
            IMLog.i("TTVideoPlayerManagerPool", "size >= 5");
            if (!it.hasNext()) {
                return c1752060vaL;
            }
            C1752060vaL value = it.next().getValue();
            it.remove();
            IMLog.i("TTVideoPlayerManagerPool", "remove first");
            if (value == null || linkedHashMap.size() >= 5) {
                return value;
            }
            value.k = false;
            value.l = false;
            linkedHashMap.put(key, value);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put new cached current size ");
            sb.append(linkedHashMap.size());
            IMLog.i("TTVideoPlayerManagerPool", StringBuilderCache.release(sb));
            return value;
        }
        return c1752060vaL;
    }
}
