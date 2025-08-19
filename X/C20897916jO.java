package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20897916jO implements InterfaceC20897216jH {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20897816jN LIZIZ;

    public final long LIZ() {
        C20903816kL c20903816kLN;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            return c20903816kLN.LIZJ();
        }
        return 0L;
    }

    public final String LIZIZ() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
            iLIZJ = interfaceC20887716hkO.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C20863616dr.LIZ(iLIZJ, 64)) {
            return this.LIZIZ.Yi1().LIZLLL();
        }
        if (C20863616dr.LIZ(iLIZJ, 4)) {
            return this.LIZIZ.getPkService().getInviteModeStatus();
        }
        return "";
    }

    @Override // X.InterfaceC20897216jH
    public final String getConnectionType() {
        InterfaceC20897816jN interfaceC20897816jN = this.LIZIZ;
        int iLIZ = interfaceC20897816jN.mh0().LIZ();
        if (C20863616dr.LIZ(iLIZ, 4)) {
            if (!Intrinsics.areEqual(interfaceC20897816jN.getPkService().LJFF(), C20931016oj.LIZIZ)) {
                return "pk";
            }
            return "link";
        }
        if (C20863616dr.LIZ(iLIZ, 64)) {
            if (interfaceC20897816jN.Yi1().LJFF()) {
                return "npk";
            }
            return "link";
        }
        return "";
    }

    @Override // X.InterfaceC20897216jH
    public final String getLinkAnchorCount() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkO;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
            iLIZJ = interfaceC20887716hkO.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C20863616dr.LIZ(iLIZJ, 64)) {
            return String.valueOf(this.LIZIZ.Yi1().LIZIZ());
        }
        if (C20863616dr.LIZ(iLIZJ, 4)) {
            return "2";
        }
        return ProfileManager.VERSION;
    }

    public C20897916jO(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN internalLinkService) {
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = internalLinkService;
    }
}
