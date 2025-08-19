package X;

import android.content.Context;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import org.json.JSONException;

/* renamed from: X.1G1S, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1S {
    public static volatile C1G1R LIZ = null;
    public static volatile C2329781G1l LIZIZ = null;
    public static volatile Looper LIZJ = null;
    public static boolean LIZLLL = false;
    public static String LJ = "";

    public static boolean LIZ() {
        if (LIZ == null || LIZ.LIZ == null) {
            return false;
        }
        return true;
    }

    public static Context LIZIZ() {
        if (LIZ()) {
            return LIZ.LIZ;
        }
        return null;
    }

    public static InterfaceC2329681G1b LIZJ() {
        if (LIZ()) {
            return LIZ.LJI;
        }
        return null;
    }

    public static C1G28 LIZLLL() {
        if (LIZ()) {
            return LIZ.LJIIIIZZ;
        }
        return null;
    }

    public static InterfaceC444860HPt LJ() {
        if (LIZ()) {
            return LIZ.LJIILIIL;
        }
        return null;
    }

    public static C1G24 LJFF() {
        if (LIZ()) {
            return LIZ.LJIIL;
        }
        return null;
    }

    public static InterfaceC445720HTb LJII() {
        if (LIZ()) {
            return LIZ.LJIIIZ;
        }
        return null;
    }

    public static boolean LJIIIZ() {
        if (LIZ() && LIZ.LIZIZ) {
            return true;
        }
        return false;
    }

    public static C1G1V LJI() {
        if (LIZ()) {
            return LIZ.LJII;
        }
        return new C1G1V(new C1G1U());
    }

    public static void LJIIJ(C1G1U c1g1u) {
        if (LIZ()) {
            C1G1V c1g1v = LIZ.LJII;
            C1G1V c1g1v2 = new C1G1V(c1g1u);
            C1G1R c1g1r = LIZ;
            c1g1r.getClass();
            if (LJIIIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SDKConfig, update settings config:");
                sb.append(c1g1r.LJII);
                C444500HOj.LIZIZ(StringBuilderCache.release(sb));
            }
            c1g1r.LJII = c1g1v2;
            if (!c1g1v.LIZJ && c1g1v2.LIZJ) {
                LIZ();
                if (LIZIZ == null) {
                    synchronized (C1G1S.class) {
                        if (LIZIZ == null) {
                            LIZIZ = new C2329781G1l(LIZJ);
                        }
                    }
                }
                LIZIZ.LJIIL();
            }
        }
    }

    public static void LJIIIIZZ(C1G1R c1g1r, Looper looper) throws JSONException {
        LJ = String.valueOf(UUID.randomUUID());
        LIZ = c1g1r;
        LIZJ = looper;
        LIZ();
        if (LIZIZ == null) {
            synchronized (C1G1S.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2329781G1l(LIZJ);
                }
            }
        }
        C1G1Z.LIZIZ("SDK_launch", C1G1Z.LIZ());
    }
}
