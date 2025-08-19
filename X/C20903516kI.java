package X;

import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903516kI {
    public static void LIZ(HashMap logMap) {
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        InterfaceC20894716is interfaceC20894716isLJIIJ;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && (interfaceC20894716isLJIIJ = c20903316kGLJJJJIZL.LJIIJ()) != null) {
            logMap.put("channel_id", String.valueOf(interfaceC20894716isLJIIJ.q2()));
        }
        C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL2 != null && (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJJJJIZL2.LJIIIZ()) != null) {
            logMap.put("invitee_id", String.valueOf(iPKLinkBizDataServiceLJIIIZ.Vv().LIZIZ));
            logMap.put("invitee_list", UserListInviteType.LIZ(iPKLinkBizDataServiceLJIIIZ.Bf().LIZIZ, null));
        }
    }
}
