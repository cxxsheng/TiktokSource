package X;

import android.app.Application;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12W1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12W1 {
    public static C12WP LIZIZ;
    public static C12WK LIZJ;
    public static C12WU LIZLLL;
    public static C12WT LJ;
    public static C12WQ LJFF;
    public static C19810212Wb LJI;
    public static C12WI LJII;
    public static List<String> LJIIIIZZ;
    public static InterfaceC19810112Wa LJIIIZ;
    public static C12WZ LJIIJ;
    public static Boolean LJIIJJI;
    public static Application LJIIL;
    public static volatile boolean LJIILJJIL;
    public static final C12W1 LIZ = new C12W1();
    public static String LJIILIIL = "";

    public static C12WT LIZ() {
        if (LJ == null) {
            LJ = new C12WT() { // from class: X.12WL
                @Override // X.C12WT
                public final JSONObject getSetting() {
                    return new JSONObject();
                }
            };
        }
        C12WT c12wt = LJ;
        Intrinsics.checkNotNull(c12wt);
        return c12wt;
    }

    public static C12WQ LIZIZ() {
        if (LJFF == null) {
            LJFF = new C12WQ() { // from class: X.12WR
                @Override // X.C12WQ
                public final void LIZ(Integer num, String str) {
                }

                @Override // X.C12WQ
                public final void LIZIZ() {
                }
            };
        }
        C12WQ c12wq = LJFF;
        Intrinsics.checkNotNull(c12wq);
        return c12wq;
    }
}
