package X;

import com.bytedance.android.live.livepkaudience.dialog.PkWithAudienceFeedbackDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7M, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7M {
    @JvmStatic
    public static PkWithAudienceFeedbackDialog LIZ(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        PkWithAudienceFeedbackDialog pkWithAudienceFeedbackDialog = new PkWithAudienceFeedbackDialog();
        pkWithAudienceFeedbackDialog.room = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        pkWithAudienceFeedbackDialog.isAnchor = z;
        pkWithAudienceFeedbackDialog.scene = i;
        pkWithAudienceFeedbackDialog.requestPage = requestPage;
        pkWithAudienceFeedbackDialog.setCancelable(false);
        if (str != null) {
            pkWithAudienceFeedbackDialog.thirdPartyScene = str;
        }
        if (interfaceC1763706oi != null) {
            pkWithAudienceFeedbackDialog.dialogListener = interfaceC1763706oi;
        }
        pkWithAudienceFeedbackDialog.dataCenter = dataCenter;
        pkWithAudienceFeedbackDialog.isFeedBackMode = z2;
        return pkWithAudienceFeedbackDialog;
    }
}
