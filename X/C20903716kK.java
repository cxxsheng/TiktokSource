package X;

import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.16kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903716kK implements InterfaceC1460850o0e, InterfaceC1588160rJz {
    @Override // X.InterfaceC1460850o0e
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1588160rJz
    public final String LIZ() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            return c20903816kLLJIIIZ.LJ();
        }
        return "";
    }

    @Override // X.InterfaceC1588160rJz
    public final long LJJJJLL() {
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            return c20903316kGLJJJJIZL.LJIIJJI();
        }
        return 0L;
    }

    @Override // X.InterfaceC1588160rJz
    public final String LJJJJZ() {
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            return c20903316kGLJJJJIZL.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC1588160rJz
    public final String LJJJLIIL() {
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            return c20900016jjLJJJJZI.LJIIZILJ();
        }
        return "";
    }

    @Override // X.InterfaceC1588160rJz
    public final String LJJJLL() {
        String strLIZJ;
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL == null || (strLIZJ = c20903316kGLJJJJIZL.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }

    @Override // X.InterfaceC1588160rJz
    public final long getChannelId() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            return c20903816kLLJIIIZ.LIZJ();
        }
        return 0L;
    }

    @Override // X.InterfaceC1588160rJz
    public final long getDuration() {
        if (C20901916k2.LJJJJIZL() != null) {
            return r0.LIZ();
        }
        return 0L;
    }

    @Override // X.InterfaceC1588160rJz
    public final int getInviteType() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            return c20903816kLLJIIIZ.LJFF();
        }
        return 0;
    }

    @Override // X.InterfaceC1588160rJz
    public final int getMatchType() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            return c20903816kLLJIIIZ.LJIIIIZZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1588160rJz
    public final String getRequestId() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            return c20903816kLLJIIIZ.LJIIJJI();
        }
        return "";
    }

    @Override // X.InterfaceC1588160rJz
    public final String sd() {
        String strLIZLLL;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ == null || (strLIZLLL = c20903816kLLJIIIZ.LIZLLL()) == null) {
            return "";
        }
        return strLIZLLL;
    }

    @Override // X.InterfaceC1588160rJz
    public final String LJJJLZIJ() {
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            if (c20903816kLLJIIIZ.LJIIIIZZ() == 4) {
                return "random_link";
            }
            return "manual_link";
        }
        return "";
    }

    @Override // X.InterfaceC1588160rJz
    public final String getTheme() {
        C20903316kG c20903316kGLJIIJ;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ == null || (c20903316kGLJIIJ = c20903816kLLJIIIZ.LJIIJ()) == null) {
            return "";
        }
        return c20903316kGLJIIJ.LJIILL();
    }

    @Override // X.InterfaceC1588160rJz
    public final int td() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ == null || c20903816kLLJIIIZ.LJIIIZ() == null || (iPKLinkBizDataServiceLJIIIZ = c20903816kLLJIIIZ.LJIIIZ()) == null) {
            return 0;
        }
        return iPKLinkBizDataServiceLJIIIZ.g11() ? 1 : 0;
    }

    @Override // X.InterfaceC1588160rJz
    public final String LJJJJZI() {
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            int iZ2 = iPKLinkBizDataServiceLJJJI.Z2();
            if (iZ2 == 1) {
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null && c20903816kLLJIIIZ.LJIIIIZZ() == 1) {
                    return "random_link";
                }
                return "manual_link";
            }
            if (iZ2 == 2) {
                return "manual_pk";
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC1588160rJz
    public final boolean qd() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20901816k1 interfaceC20901816k12;
        InterfaceC20912116lg interfaceC20912116lgU1;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null && (interfaceC20901816k1 = c20903816kLLJIIIZ.LIZ) != null && interfaceC20901816k1.U1() != null && (interfaceC20901816k12 = c20903816kLLJIIIZ.LIZ) != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null) {
            return interfaceC20912116lgU1.oz0();
        }
        return false;
    }

    @Override // X.InterfaceC1588160rJz
    public final String rd() {
        C20881816gn c20881816gnBf;
        int i;
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = c20903316kGLJJJJIZL.LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ != null && (c20881816gnBf = iPKLinkBizDataServiceLJIIIZ.Bf()) != null && (i = c20881816gnBf.LIZ) != 0) {
                if (i == 1 || i == 3) {
                    return "random_pk";
                }
            } else {
                return "manual_pk";
            }
        }
        return "";
    }
}
