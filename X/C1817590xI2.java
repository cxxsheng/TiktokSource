package X;

import com.bytedance.android.xr.fusion.business.InteractState;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.constants.XROpPullReason;
import com.bytedance.android.xr.interaction.model.Operation;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.EndItemSharing;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharing;
import com.bytedance.android.xr.xrsdk_api.model.PullCMDResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817590xI2 implements InterfaceC1822700xQH {
    @Override // X.InterfaceC1822700xQH
    public final boolean LIZ(XROpPullReason xROpPullReason) {
        return false;
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJ(C1823060xQr c1823060xQr) {
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJFF() {
    }

    static {
        new Object() { // from class: X.0xHh
        };
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZIZ(C1822970xQi operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZJ(Reply replyNotify) {
        Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
    }

    @Override // X.InterfaceC1822700xQH
    public final void LIZLLL(C1822940xQf operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }

    @Override // X.InterfaceC1822700xQH
    public final void LJI(Operation operationNotify) {
        RoomState roomState;
        Intrinsics.checkNotNullParameter(operationNotify, "operationNotify");
        String strValueOf = String.valueOf(operationNotify.getRoomId());
        int businessMethod = operationNotify.getBusinessMethod();
        if (businessMethod != 1) {
            if (businessMethod == 2) {
                EndItemSharing endItemSharing = (EndItemSharing) GsonProtectorUtils.fromJson(new Gson(), operationNotify.getData(), EndItemSharing.class);
                XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                Intrinsics.checkNotNull(endItemSharing);
                xrFeedShareSceneManager.getClass();
                Intrinsics.checkNotNullParameter(endItemSharing, "endItemSharing");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleEndSharingNotify payload = ");
                sb.append(endItemSharing.getFrom_user_id());
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
                if (endItemSharing.getToast().length() > 0) {
                    XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
                    if (xrRoomInfo != null) {
                        roomState = xrRoomInfo.LJJIL;
                    } else {
                        roomState = null;
                    }
                    if (roomState == RoomState.ONTHECALL) {
                        XrToast xrToast = XrToast.a;
                        String toast = endItemSharing.getToast();
                        ToastType toastType = ToastType.TYPE_NORMAL;
                        xrToast.getClass();
                        XrToast.LIZJ(null, toast, toastType, null);
                    }
                }
                xrFeedShareSceneManager.LJJJJLI(C1815550xEk.LIZ(new PullCMDResponse(0L, -1L, "", 0, 0, 0L, "", 0, 0)), "net");
                InterfaceC1815360xER interfaceC1815360xER = XrFeedShareSceneManager.z;
                if (interfaceC1815360xER != null) {
                    interfaceC1815360xER.LIZ(InteractState.OFF.getValue());
                    return;
                }
                return;
            }
            return;
        }
        ItemSharing itemSharing = (ItemSharing) GsonProtectorUtils.fromJson(new Gson(), operationNotify.getData(), ItemSharing.class);
        XrFeedShareSceneManager xrFeedShareSceneManager2 = XrFeedShareSceneManager.a;
        Intrinsics.checkNotNull(itemSharing);
        xrFeedShareSceneManager2.LJIILJJIL(itemSharing, strValueOf);
    }
}
