package Y;

import X.C04T1;
import X.C07BP;
import X.C07F3;
import X.C07M4;
import X.C1542605u9;
import X.C1673506aA;
import X.C1713006gX;
import X.C1780006rL;
import X.C935140aKj;
import X.InterfaceC1745806lp;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.widget.AnchorFansGroupManagerWidget;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.room.share.ui.ScreenShotAutoObserveLandscapeDialog;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.UserCompositeWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.LiveRecordBackgroundDialog;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.LiveAudioCommentDialog;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.share.ShareGuideWidget;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ADListenerS697S0100000_3 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    public static final void onDismiss$10(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((AbsInteractionFragment) aDListenerS697S0100000_3.l0).lambda$showHoldingLivingRoomPrompts$92(dialogInterface);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
            case 18:
                onDismiss$18(this, dialogInterface);
                break;
            case 19:
                onDismiss$19(this, dialogInterface);
                break;
            case 20:
                onDismiss$20(this, dialogInterface);
                break;
            case 21:
                onDismiss$21(this, dialogInterface);
                break;
        }
    }

    public ADListenerS697S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        C07F3.LIZLLL().LJFF();
        ((AnchorFansGroupManagerWidget) aDListenerS697S0100000_3.l0).c = null;
    }

    public static final void onDismiss$13(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Runnable) aDListenerS697S0100000_3.l0).run();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    public static final void onDismiss$14(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Runnable) aDListenerS697S0100000_3.l0).run();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    public static final void onDismiss$16(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((LiveAudioCommentDialog) aDListenerS697S0100000_3.l0).setDataCenter(null);
    }

    public static final void onDismiss$17(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        LiveRecordBackgroundDialog liveRecordBackgroundDialog = (LiveRecordBackgroundDialog) aDListenerS697S0100000_3.l0;
        if (liveRecordBackgroundDialog.mHasCalledDismiss) {
            return;
        }
        liveRecordBackgroundDialog.dismiss();
    }

    public static final void onDismiss$19(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Function1) aDListenerS697S0100000_3.l0).invoke(Boolean.FALSE);
    }

    public static final void onDismiss$20(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Function1) aDListenerS697S0100000_3.l0).invoke(Boolean.FALSE);
    }

    public static final void onDismiss$21(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((C07M4) aDListenerS697S0100000_3.l0).LIZIZ.LJJJJL();
    }

    public static final void onDismiss$3(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        C1780006rL c1780006rL = (C1780006rL) aDListenerS697S0100000_3.l0;
        if (c1780006rL.isViewValid) {
            c1780006rL.b.setRotation(0.0f);
        }
    }

    public static final void onDismiss$4(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        InterfaceC1745806lp interfaceC1745806lp = ((ScreenShotAutoObserveLandscapeDialog) aDListenerS697S0100000_3.l0).dismissCallback;
        if (interfaceC1745806lp != null) {
            interfaceC1745806lp.onDismiss();
        }
    }

    public static final void onDismiss$5(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Runnable) aDListenerS697S0100000_3.l0).run();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    public static final void onDismiss$6(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((Runnable) aDListenerS697S0100000_3.l0).run();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    public static final void onDismiss$8(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        C07F3.LIZLLL().LJFF();
        ((LiveProfileManageDialogV2) aDListenerS697S0100000_3.l0).mFansChatDialogFragment = null;
    }

    public ADListenerS697S0100000_3(AbsInteractionFragment absInteractionFragment, int i) {
        this.$t = i;
        if (7 - i != 0) {
            this.l0 = absInteractionFragment;
        } else {
            this.l0 = absInteractionFragment;
        }
    }

    public static final void onDismiss$1(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        AnchorFansGroupManagerWidget anchorFansGroupManagerWidget = (AnchorFansGroupManagerWidget) aDListenerS697S0100000_3.l0;
        if (anchorFansGroupManagerWidget.d != null) {
            C07F3.LIZLLL().LJFF();
            anchorFansGroupManagerWidget.d = null;
        }
    }

    public static final void onDismiss$11(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ((UserCompositeWidget) aDListenerS697S0100000_3.l0).Ig("query_user_holding_living");
        ((UserCompositeWidget) aDListenerS697S0100000_3.l0).getClass();
        RxBus.LIZJ().LIZ(new LiveEvent(8));
    }

    public static final void onDismiss$12(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        C07F3.LIZLLL().LJFF();
        DataCenter dataCenter = ((C1542605u9) aDListenerS697S0100000_3.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_start_count_authorization", Boolean.TRUE);
        }
    }

    public static final void onDismiss$15(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        DataCenter dataCenter = (DataCenter) aDListenerS697S0100000_3.l0;
        C07F3.LIZLLL().LJFF();
        dataCenter.lambda$put$1("cmd_start_count_authorization", Boolean.TRUE);
    }

    public static final void onDismiss$2(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) aDListenerS697S0100000_3.l0;
        C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION_SCENE, new C07BP(""));
        iMiddlewareBroadcastService.markPopupShown(19);
    }

    public static final void onDismiss$7(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        C07F3.LIZLLL().LJFF();
        DataCenter dataCenter = ((AbsInteractionFragment) aDListenerS697S0100000_3.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_start_count_authorization", Boolean.TRUE);
        }
    }

    public static final void onDismiss$9(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        LiveProfileManageDialogV2 liveProfileManageDialogV2 = (LiveProfileManageDialogV2) aDListenerS697S0100000_3.l0;
        if (liveProfileManageDialogV2.mFansChatDialogFragmentNew != null) {
            C07F3.LIZLLL().LJFF();
            liveProfileManageDialogV2.mFansChatDialogFragmentNew = null;
        }
    }

    public static final void onDismiss$18(ADListenerS697S0100000_3 aDListenerS697S0100000_3, DialogInterface dialogInterface) {
        ILiveRecordService iLiveRecordServiceLJ;
        IShareGuideService iShareGuideService;
        C07F3.LIZLLL().LJFF();
        C04T1 c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ();
        if (c04t1LIZIZ != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null) {
            iShareGuideService.markShow(false);
        }
        ShareGuideWidget shareGuideWidget = (ShareGuideWidget) aDListenerS697S0100000_3.l0;
        shareGuideWidget.dialog = null;
        if (shareGuideWidget.dialogType == 3 && !shareGuideWidget.isGoAutoRecordPreview && (iLiveRecordServiceLJ = C1713006gX.LIZLLL().LJ()) != null) {
            iLiveRecordServiceLJ.LJFF();
        }
    }
}
