package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898416jT implements InterfaceC20902616k9 {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20897816jN LIZIZ;

    public final String LIZJ() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) == null) {
            return null;
        }
        return interfaceC20912116lgU1.TD();
    }

    public final String LIZLLL() {
        C20898916jY c20898916jYP2;
        InterfaceC20908616l7 interfaceC20908616l7LIZ;
        String inviteModeStatus;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (c20898916jYP2 = interfaceC20901816k1.p2()) == null || (interfaceC20908616l7LIZ = c20898916jYP2.LIZ()) == null || (inviteModeStatus = interfaceC20908616l7LIZ.getInviteModeStatus()) == null) {
            return "";
        }
        return inviteModeStatus;
    }

    public final List<IAnchorLinkUserBridge> LJ() {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) != null) {
            return interfaceC20872216fFO0.getLinkUserCenter().getOnlineUserList();
        }
        return new ArrayList();
    }

    public final boolean LJFF() {
        C20898916jY c20898916jYP2;
        InterfaceC20898516jU interfaceC20898516jU;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20898916jYP2 = interfaceC20901816k1.p2()) != null) {
            InterfaceC20908616l7 interfaceC20908616l7LIZ = c20898916jYP2.LIZ();
            if ((interfaceC20908616l7LIZ instanceof InterfaceC20898516jU) && (interfaceC20898516jU = (InterfaceC20898516jU) interfaceC20908616l7LIZ) != null && interfaceC20898516jU.E4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI() {
        C20898916jY c20898916jYP2;
        InterfaceC20898516jU interfaceC20898516jU;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20898916jYP2 = interfaceC20901816k1.p2()) != null) {
            InterfaceC20908616l7 interfaceC20908616l7LIZ = c20898916jYP2.LIZ();
            if ((interfaceC20908616l7LIZ instanceof InterfaceC20898516jU) && (interfaceC20898516jU = (InterfaceC20898516jU) interfaceC20908616l7LIZ) != null && interfaceC20898516jU.xi()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC20902616k9
    public final int LIZIZ() {
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            interfaceC20872216fFO0 = interfaceC20901816k1.O0();
        } else {
            interfaceC20872216fFO0 = null;
        }
        if (interfaceC20872216fFO0 == null) {
            return 0;
        }
        InterfaceC20941316qO linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter();
        if (linkUserCenter.getOnlineUserList().isEmpty()) {
            return 0;
        }
        return linkUserCenter.getOnlineUserList().size();
    }

    @Override // X.InterfaceC20902616k9
    public final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        if (!LJII(7, str) && !LJII(14, str)) {
            return false;
        }
        return true;
    }

    public C20898416jT(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN internalLinkService) {
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = internalLinkService;
    }

    public final boolean LJII(int i, String str) {
        InterfaceC20941316qO linkUserCenter;
        String idString;
        InterfaceC20872216fF interfaceC20872216fFO0;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20872216fFO0 = interfaceC20901816k1.O0()) != null && i == 7) {
            linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        if (linkUserCenter == null || linkUserCenter.getOnlineUserList().isEmpty()) {
            return false;
        }
        for (IAnchorLinkUser iAnchorLinkUser : linkUserCenter.getOnlineUserList()) {
            if (iAnchorLinkUser.getUser() != null) {
                IBaseUser user = iAnchorLinkUser.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
