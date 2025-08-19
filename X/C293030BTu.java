package X;

import Y.ACListenerS16S0001000_6;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackDialog;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293030BTu {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        long paidCount;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF);
        } else {
            iLinkPlayerInfoBridgeS = null;
        }
        if (iLinkPlayerInfoBridgeS != null) {
            paidCount = iLinkPlayerInfoBridgeS.getPaidCount();
        } else {
            paidCount = 0;
        }
        if (C0C7H.LJIIJ().LJIIL() && paidCount > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String requestPage) {
        int i;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        ALogger.i("DynamicEmojiDialogLinkContext", "leaveChannelAndShowLinkResult");
        if (Intrinsics.areEqual(requestPage, "bottom")) {
            i = 202;
        } else if (Intrinsics.areEqual(requestPage, "seat")) {
            i = 201;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null && c0c3eLIZ.oh()) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                interfaceC309940ByfLIZ.S7(i, true, true, null);
                return;
            }
            return;
        }
        C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
        if (c0c3eLIZ2 == null || !c0c3eLIZ2.Qg()) {
            return;
        }
        if (C309430Bxq.LJIJI()) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService == null) {
                return;
            }
            iKtvService.disconnect(i, false, false, true, null);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ == null) {
            return;
        }
        iVoiceChatGuestServiceLIZ.disconnect(i, false, true, true, null);
    }

    public static void LIZJ(Context context, final DataCenter dataCenter, String requestPage) {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        boolean z2 = true;
        if (c0c3eLIZ != null && c0c3eLIZ.oh()) {
            z = true;
        } else {
            z = false;
        }
        int i3 = 201;
        if (z) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isCurrentLinkPaid()) {
                z2 = false;
            }
            if (C302690Bmy.LIZJ(C309430Bxq.LJIIL()) && !z2) {
                C0C7K c0c7k = TalkRoomFeedbackDialog.Companion;
                int iLJ = C309430Bxq.LJ();
                boolean zLJIIL = C309430Bxq.LJIIL();
                c0c7k.getClass();
                TalkRoomFeedbackDialog talkRoomFeedbackDialogLIZ = C0C7K.LIZ(iLJ, zLJIIL, requestPage, null, null, null, false, null, null, null);
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
                Intrinsics.checkNotNull(fragmentActivityLIZIZ);
                FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                talkRoomFeedbackDialogLIZ.show(supportFragmentManager, TalkRoomFeedbackDialog.TAG);
                return;
            }
            if (Intrinsics.areEqual(requestPage, "bottom")) {
                i3 = 202;
            } else if (!Intrinsics.areEqual(requestPage, "seat")) {
                i3 = CameraPositionSearchWaitTime.DEFAULT;
            }
            C07KC c07kc = new C07KC(context);
            c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a415);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c07kc.LIZIZ(strLJJIII, new ACListenerS16S0001000_6(i3, 1));
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            c07kc.LIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0BTv
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i4) {
                    dialogInterface.dismiss();
                }
            });
            c07kc.LIZJ();
            return;
        }
        C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
        if (c0c3eLIZ2 == null || !c0c3eLIZ2.Qg()) {
            return;
        }
        if (C309430Bxq.LJIJI()) {
            int iLJ2 = C309430Bxq.LJ();
            if (C302690Bmy.LIZJ(C309430Bxq.LJIIL())) {
                if (iLJ2 == 9) {
                    LiveDialogFragment ktvFeedbackDialog = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvFeedbackDialog(requestPage, new InterfaceC654080PeN() { // from class: X.0BTY
                        @Override // X.InterfaceC654080PeN
                        public final void onCancelClick() {
                        }

                        @Override // X.InterfaceC654080PeN
                        public final void LIZ(KtvFeedbackDialog dialog, boolean z3, int i4) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            DataCenter dataCenter2 = dataCenter;
                            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                            if (DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter2, false)) {
                                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                                if (iKtvService != null) {
                                    iKtvService.finishAudioTalk();
                                    return;
                                }
                                return;
                            }
                            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
                            if (iKtvService2 == null) {
                                return;
                            }
                            iKtvService2.disconnect(i4, false, !z3, false, null);
                        }
                    }, false);
                    if (ktvFeedbackDialog == null) {
                        return;
                    }
                    FragmentActivity fragmentActivityLIZIZ2 = C1295704vQ.LIZIZ(context);
                    Intrinsics.checkNotNull(fragmentActivityLIZIZ2);
                    FragmentManager supportFragmentManager2 = fragmentActivityLIZIZ2.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                    ktvFeedbackDialog.show(supportFragmentManager2, "KtvFeedbackDialog");
                    return;
                }
                C0C7K c0c7k2 = TalkRoomFeedbackDialog.Companion;
                boolean zLJIIL2 = C309430Bxq.LJIIL();
                c0c7k2.getClass();
                TalkRoomFeedbackDialog talkRoomFeedbackDialogLIZ2 = C0C7K.LIZ(iLJ2, zLJIIL2, requestPage, null, null, null, false, null, null, null);
                FragmentActivity fragmentActivityLIZIZ3 = C1295704vQ.LIZIZ(context);
                Intrinsics.checkNotNull(fragmentActivityLIZIZ3);
                FragmentManager supportFragmentManager3 = fragmentActivityLIZIZ3.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
                talkRoomFeedbackDialogLIZ2.show(supportFragmentManager3, TalkRoomFeedbackDialog.TAG);
                return;
            }
            if (Intrinsics.areEqual(requestPage, "bottom")) {
                i2 = 202;
            } else if (Intrinsics.areEqual(requestPage, "seat")) {
                i2 = 201;
            } else {
                i2 = CameraPositionSearchWaitTime.DEFAULT;
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService == null) {
                return;
            }
            iKtvService.disconnect(i2, true, true, false, null);
            return;
        }
        int iLJ3 = C309430Bxq.LJ();
        if (C302690Bmy.LIZJ(C309430Bxq.LJIIL())) {
            if (iLJ3 == 9) {
                LiveDialogFragment ktvFeedbackDialog2 = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvFeedbackDialog(requestPage, new InterfaceC654080PeN() { // from class: X.0BTa
                    @Override // X.InterfaceC654080PeN
                    public final void onCancelClick() {
                    }

                    @Override // X.InterfaceC654080PeN
                    public final void LIZ(KtvFeedbackDialog dialog, boolean z3, int i4) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false)) {
                            InterfaceC309820ByT.LJJJJL.getClass();
                            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                            if (interfaceC309820ByTLIZ != null) {
                                interfaceC309820ByTLIZ.finishAudioTalk("link_icon");
                                return;
                            }
                            return;
                        }
                        IVoiceChatGuestService.Companion.getClass();
                        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                        if (iVoiceChatGuestServiceLIZ == null) {
                            return;
                        }
                        iVoiceChatGuestServiceLIZ.disconnect(i4, false, !z3, true, null);
                    }
                }, false);
                if (ktvFeedbackDialog2 == null) {
                    return;
                }
                FragmentActivity fragmentActivityLIZIZ4 = C1295704vQ.LIZIZ(context);
                Intrinsics.checkNotNull(fragmentActivityLIZIZ4);
                FragmentManager supportFragmentManager4 = fragmentActivityLIZIZ4.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager4, "getSupportFragmentManager(...)");
                ktvFeedbackDialog2.show(supportFragmentManager4, "KtvFeedbackDialog");
                return;
            }
            C0C7K c0c7k3 = TalkRoomFeedbackDialog.Companion;
            boolean zLJIIL3 = C309430Bxq.LJIIL();
            c0c7k3.getClass();
            TalkRoomFeedbackDialog talkRoomFeedbackDialogLIZ3 = C0C7K.LIZ(iLJ3, zLJIIL3, requestPage, null, null, null, false, null, null, null);
            FragmentActivity fragmentActivityLIZIZ5 = C1295704vQ.LIZIZ(context);
            Intrinsics.checkNotNull(fragmentActivityLIZIZ5);
            FragmentManager supportFragmentManager5 = fragmentActivityLIZIZ5.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager5, "getSupportFragmentManager(...)");
            talkRoomFeedbackDialogLIZ3.show(supportFragmentManager5, TalkRoomFeedbackDialog.TAG);
            return;
        }
        if (Intrinsics.areEqual(requestPage, "bottom")) {
            i = 202;
        } else if (Intrinsics.areEqual(requestPage, "seat")) {
            i = 201;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ == null) {
            return;
        }
        iVoiceChatGuestServiceLIZ.disconnect(i, true, true, true, null);
    }
}
