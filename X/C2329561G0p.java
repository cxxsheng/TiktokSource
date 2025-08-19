package X;

import android.content.Context;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329561G0p implements InterfaceC2329571G0q {
    public static final C2329561G0p LIZ = new C2329561G0p();
    public static final InterfaceC2329571G0q LIZIZ;

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZIZ() {
        return LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZJ() {
        return LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJI() {
        LIZIZ.LJI();
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LJII() {
        return LIZIZ.LJII();
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean hasPluginInstalled() {
        return LIZIZ.hasPluginInstalled();
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean hasPluginLoaded() {
        return LIZIZ.hasPluginLoaded();
    }

    @Override // X.InterfaceC2329571G0q
    public final void registerResourceFinder() {
        LIZIZ.registerResourceFinder();
    }

    public static boolean LJIIIIZZ() {
        C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
        return false;
    }

    static {
        C854080XVr.LIZ().getIntegration_control().LIZ.getClass();
        LJIIIIZZ();
        LIZIZ = new InterfaceC2329571G0q() { // from class: X.1Dmv
            @Override // X.InterfaceC2329571G0q
            public final boolean LIZ(Context context) {
                return true;
            }

            @Override // X.InterfaceC2329571G0q
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2329571G0q
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC2329571G0q
            public final void LIZLLL(C1281390jLC snapShot) {
                Intrinsics.checkNotNullParameter(snapShot, "snapShot");
            }

            @Override // X.InterfaceC2329571G0q
            public final void LJI() {
            }

            @Override // X.InterfaceC2329571G0q
            public final boolean LJII() {
                return true;
            }

            @Override // X.InterfaceC2329571G0q
            public final boolean hasPluginInstalled() {
                return true;
            }

            @Override // X.InterfaceC2329571G0q
            public final boolean hasPluginLoaded() {
                return true;
            }

            @Override // X.InterfaceC2329571G0q
            public final void registerResourceFinder() {
                IVEPluginService iVEPluginServiceVePluginService;
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
                    iVEPluginServiceVePluginService.registerResourceFinder();
                }
            }

            @Override // X.InterfaceC2329571G0q
            public final void LJ(InterfaceC2270331Dmu listener, C1281390jLC c1281390jLC) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onSuccess();
            }

            @Override // X.InterfaceC2329571G0q
            public final void LJFF(InterfaceC2270251Dmm interfaceC2270251Dmm, InterfaceC2270331Dmu listener, int i, String[] depends) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(depends, "depends");
                listener.onSuccess();
            }
        };
    }

    @Override // X.InterfaceC2329571G0q
    public final boolean LIZ(Context context) {
        return LIZIZ.LIZ(context);
    }

    @Override // X.InterfaceC2329571G0q
    public final void LIZLLL(C1281390jLC snapShot) {
        Intrinsics.checkNotNullParameter(snapShot, "snapShot");
        LIZIZ.LIZLLL(snapShot);
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJ(InterfaceC2270331Dmu listener, C1281390jLC c1281390jLC) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.LJ(listener, c1281390jLC);
    }

    @Override // X.InterfaceC2329571G0q
    public final void LJFF(InterfaceC2270251Dmm interfaceC2270251Dmm, InterfaceC2270331Dmu listener, int i, String[] depends) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(depends, "depends");
        LIZIZ.LJFF(interfaceC2270251Dmm, listener, i, new String[0]);
    }
}
