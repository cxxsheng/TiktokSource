package X;

import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.HashMap;

/* renamed from: X.1B0P, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0P {
    public static final C1B0P LIZ = new C1B0P();
    public static final HashMap<C1033470ctK, C1281390jLC> LIZIZ = new HashMap<>();

    public static void LIZ(C1033470ctK c1033470ctK, C1281390jLC c1281390jLC) {
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        if (c1281390jLC != null) {
            c2219431Bn0.LJII = c1281390jLC.LIZ;
            c2219431Bn0.LJ = c1281390jLC;
        }
        if (c1033470ctK.LJ) {
            c2219431Bn0.LIZJ = false;
            c2219431Bn0.LIZLLL = true;
        } else {
            c2219431Bn0.LIZJ = true;
            c2219431Bn0.LIZLLL = false;
        }
        OldPluginService.createIPluginServicebyMonsterPlugin(false).install(new C2219421Bmz(c2219431Bn0));
    }
}
