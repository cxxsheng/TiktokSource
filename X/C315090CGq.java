package X;

import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315090CGq implements InterfaceC649050PRc {
    public static final /* synthetic */ int LJFF = 0;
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

    public C315090CGq() {
        this(null);
    }

    @Override // X.InterfaceC649050PRc
    public final int LIZJ() {
        return C315100CGr.LIZ();
    }

    @Override // X.InterfaceC649050PRc
    public final String LIZ() {
        if (C270760AcZ.LJIIIIZZ()) {
            return "ktv_room_open";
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
    public final boolean LJIIL() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 0) {
            return true;
        }
        return false;
    }

    public C315090CGq(C0C8C c0c8c) {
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
        PluginProperty<Integer> pluginProperty = C0C07.LJII;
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
        Lazy lazy = KtvSettingHelper.LIZ;
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            return c0cc1LIZ.guestLiveStream();
        }
        return null;
    }
}
