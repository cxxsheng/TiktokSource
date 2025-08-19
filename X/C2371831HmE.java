package X;

import android.ss.com.vboost.CapabilityScheduler;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371831HmE {
    public static boolean LIZ;
    public static volatile C2371881HmJ LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1HmJ] */
    static {
        new Object() { // from class: X.1HmD
        };
        LIZIZ = new C2371871HmI<Integer>() { // from class: X.1HmJ
            @Override // X.C2371871HmI
            public final Integer LIZIZ() {
                if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getLogLevel() != null) {
                    return CapabilityScheduler.getInitialConfigProvider().getLogLevel();
                }
                return 4;
            }
        };
    }

    public static void LIZ(String str) {
        if (LIZLLL(3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vboost:");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZIZ(String str) {
        if (LIZLLL(6)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vboost:");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZJ(String str) {
        if (LIZLLL(4)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vboost:");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static boolean LIZLLL(int i) {
        return LIZ || i >= LIZIZ.LIZ().intValue();
    }

    public static void LJ(String str) {
        if (LIZLLL(5)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vboost:");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }
}
