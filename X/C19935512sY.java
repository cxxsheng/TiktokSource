package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19935512sY {
    public static boolean LIZ;
    public static ConcurrentHashMap<String, Integer> LIZIZ;

    public static void LIZIZ() {
        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
        LIZIZ = concurrentHashMap;
        concurrentHashMap.put("click", Integer.valueOf(LIZJ("click")));
        concurrentHashMap.put("show", Integer.valueOf(LIZJ("show")));
        concurrentHashMap.put("close", Integer.valueOf(LIZJ("close")));
        concurrentHashMap.put("continue_close", Integer.valueOf(LIZJ("continue_close")));
    }

    public static int LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_");
        sb.append(type);
        sb.append("_cnt");
        return C199926134f.LIZIZ(StringBuilderCache.release(sb), 0);
    }

    public static int LIZ(String type) {
        Integer num;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZ) {
            LIZIZ();
            LIZ = true;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
        if (concurrentHashMap != null && (num = concurrentHashMap.get(type)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public static void LIZLLL(String type) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZ) {
            LIZIZ();
            LIZ = true;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
        if (concurrentHashMap != null) {
            Integer num = concurrentHashMap.get(type);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 1;
            concurrentHashMap.put(type, Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("incentive_");
            sb.append(type);
            sb.append("_cnt");
            C199926134f.LJIIJJI(StringBuilderCache.release(sb), i);
            if (Intrinsics.areEqual(type, "close")) {
                int iLIZJ = LIZJ("continue_close") + 1;
                concurrentHashMap.put("continue_close", Integer.valueOf(iLIZJ));
                C199926134f.LJIIJJI("incentive_continue_close_cnt", iLIZJ);
            } else {
                if (!Intrinsics.areEqual(type, "click")) {
                    return;
                }
                concurrentHashMap.put("continue_close", 0);
                C199926134f.LJIIJJI("incentive_continue_close_cnt", 0);
            }
        }
    }
}
