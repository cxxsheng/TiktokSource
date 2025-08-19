package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;

/* renamed from: X.16jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898916jY {
    public final InterfaceC20901816k1 LIZ;

    public final InterfaceC20908616l7 LIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.Q();
        }
        return null;
    }

    public final InterfaceC20912116lg LIZIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.U1();
        }
        return null;
    }

    public final long LIZJ() {
        InterfaceC20912116lg interfaceC20912116lgLIZIZ = LIZIZ();
        if (interfaceC20912116lgLIZIZ != null) {
            return interfaceC20912116lgLIZIZ.LJJJJLL();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PlayMode LIZLLL() {
        MutableLiveData teamMode;
        InterfaceC20912116lg interfaceC20912116lgLIZIZ = LIZIZ();
        if (interfaceC20912116lgLIZIZ != null && (teamMode = interfaceC20912116lgLIZIZ.getTeamMode()) != null) {
            return (PlayMode) teamMode.getValue();
        }
        return null;
    }

    public final AbstractC20930516oe LJ() {
        AbstractC20930516oe abstractC20930516oeOv0;
        if (LIZ() != null) {
            InterfaceC20912116lg interfaceC20912116lgLIZIZ = LIZIZ();
            if (interfaceC20912116lgLIZIZ == null || (abstractC20930516oeOv0 = interfaceC20912116lgLIZIZ.Ov0()) == null) {
                return C20930716og.LIZLLL;
            }
            return abstractC20930516oeOv0;
        }
        return C20930716og.LIZLLL;
    }

    public C20898916jY(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
