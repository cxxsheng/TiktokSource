package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648990PQw implements InterfaceC649050PRc {
    public final C0C8C LIZ;
    public String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public InterfaceC639450Ovs LJ;

    @Override // X.InterfaceC649050PRc
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJFF() {
        return -1;
    }

    @Override // X.InterfaceC649050PRc
    public final Boolean LJI() {
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.InterfaceC649050PRc
    public final InterfaceC639450Ovs LJII() {
        return this.LJ;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJIIJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC649050PRc
    public final String getEnterFrom() {
        return this.LIZIZ;
    }

    public C648990PQw() {
        this(null);
    }

    @Override // X.InterfaceC649050PRc
    public final String LIZ() {
        if (C270760AcZ.LJIIIIZZ()) {
            return "chorus_room_open";
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final String LIZIZ() {
        if (C270760AcZ.LJIIIIZZ()) {
            return this.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final int LIZJ() {
        Integer numLIZ = C0C07.LJIIIIZZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        if (iIntValue == 0) {
            return 2;
        }
        return iIntValue;
    }

    @Override // X.InterfaceC649050PRc
    public final boolean LJIIL() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 0) {
            return true;
        }
        return false;
    }

    public C648990PQw(C0C8C c0c8c) {
        this.LIZ = c0c8c;
        this.LIZJ = 1;
        this.LIZLLL = 2;
    }

    @Override // X.InterfaceC649050PRc
    public final <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null) {
            return (T) c0c8c.getScopeServiceOrNullInMultiLinkRoom(serviceCls);
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final void LIZLLL(boolean z) {
        int i;
        PluginProperty<Integer> pluginProperty = C0C07.LJIIIIZZ;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, i);
    }

    @Override // X.InterfaceC649050PRc
    public final InterfaceC639450Ovs LJIIIIZZ(boolean z) {
        if (z) {
            return this.LJ;
        }
        InterfaceC648860PQj.LLLIIIL.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            return interfaceC648860PQjLIZ.guestLiveStream();
        }
        return null;
    }
}
