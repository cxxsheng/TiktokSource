package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PR6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PR6 implements InterfaceC649050PRc {
    public final String LIZ;
    public final C0PR4 LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public InterfaceC639450Ovs LJ;

    @Override // X.InterfaceC649050PRc
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJIIIZ() {
        return 5;
    }

    @Override // X.InterfaceC649050PRc
    public final boolean LJIIJJI() {
        return true;
    }

    @Override // X.InterfaceC649050PRc
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC649050PRc
    public final String getEnterFrom() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC649050PRc
    public final String LIZIZ() {
        return C269830Ab4.LJI(this.LIZ);
    }

    @Override // X.InterfaceC649050PRc
    public final int LIZJ() {
        return C0C09.LIZ();
    }

    @Override // X.InterfaceC649050PRc
    public final boolean LJIIL() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJFF() {
        boolean zLJIJJLI;
        boolean zBooleanValue;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value2;
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null) {
            zLJIJJLI = interfaceC650530PWuLIZLLL.LJIJJLI();
        } else {
            zLJIJJLI = false;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null && (value2 = mutableLiveData.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zLJIJJLI || zBooleanValue) {
            return 0;
        }
        return 1;
    }

    @Override // X.InterfaceC649050PRc
    public final Boolean LJI() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final InterfaceC639450Ovs LJII() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        if (KtvUtilsKt.LJJ()) {
            return ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getPushLiveStream();
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
            return liveStream.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final int LJIIJ() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value;
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) == null || (value = interfaceC1162704ZyJl1.getValue()) == null || !value.booleanValue() || (currentScene != 8 && currentScene != 12 && currentScene != 16)) {
            return 0;
        }
        return 3;
    }

    @Override // X.InterfaceC649050PRc
    public final <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        C0PR4 c0pr4 = this.LIZIZ;
        if (c0pr4 != null) {
            return (T) c0pr4.getScopeServiceOrNullInMultiLinkRoom(serviceCls);
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final InterfaceC639450Ovs LJIIIIZZ(boolean z) {
        InterfaceC271200AdH commonService;
        if (z) {
            return LJII();
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (commonService = iInteractService.getCommonService()) != null) {
            return commonService.getLiveStream();
        }
        return null;
    }

    @Override // X.InterfaceC649050PRc
    public final void LIZLLL(boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        if (C270760AcZ.LJIIIIZZ()) {
            PluginProperty<Integer> pluginProperty = C0C07.LJJIJLIJ;
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            return;
        }
        PluginProperty<Integer> pluginProperty2 = C0C07.LJJIL;
        Integer numValueOf2 = Integer.valueOf(i);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, numValueOf2);
    }

    public C0PR6(String str, C0PR4 c0pr4) {
        this.LIZ = str;
        this.LIZIZ = c0pr4;
    }
}
