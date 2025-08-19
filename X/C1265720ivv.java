package X;

import com.bytedance.crash.AppDataCenter;
import com.bytedance.crash.runtime.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;

/* renamed from: X.0ivv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265720ivv {
    public static final ConfigManager LIZ = new ConfigManager();
    public static volatile String LIZIZ;
    public static final Object LIZJ;
    public static C0IH4 LIZLLL;

    public static C1265610ivk LIZ() {
        if (C1265610ivk.LIZ == null) {
            C1265610ivk.LIZ = new C1265610ivk();
        }
        return C1265610ivk.LIZ;
    }

    static {
        new AppDataCenter();
        LIZIZ = null;
        LIZJ = new Object();
    }

    public static C0IH4 LIZJ() {
        if (LIZLLL == null) {
            synchronized (C1265720ivv.class) {
                LIZLLL = new C0IH4();
            }
        }
        return LIZLLL;
    }

    public static void LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LIZJ) {
                if (LIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Long.toHexString(new Random().nextLong()));
                    sb.append('-');
                    sb.append(C1264990iuk.LIZIZ());
                    sb.append("G");
                    LIZIZ = StringBuilderCache.release(sb);
                }
            }
        }
    }
}
