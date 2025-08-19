package Y;

import X.AbstractC1630430sQA;
import X.C0HDD;
import X.C15IR;
import X.C15IU;
import X.C1740710vI2;
import X.C20652315ks;
import X.C20658115lo;
import X.C20680815pT;
import X.C20784416Et;
import X.InterfaceC20657615lj;
import X.InterfaceC20721315w0;
import X.InterfaceC20721915w6;
import X.InterfaceC20722015w7;
import X.InterfaceC20784616Ev;
import X.InterfaceC20861416dV;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.livecommerce.dialog.ECExitRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodQrCodeView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodSharePosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterTemplateView;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ChatBaseOpenPushDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.DailyStickerDialogGuide;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ADListenerS722S0100000_42 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    public static final void onDismiss$17(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        ((BaseQRCodeShareDialog) aDListenerS722S0100000_42.l0).lambda$onCreate$0(dialogInterface);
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
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onDismiss$22(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onDismiss$23(this, dialogInterface);
                break;
        }
    }

    public ADListenerS722S0100000_42(int i) {
        this.$t = i;
        this.l0 = null;
    }

    public static final void onDismiss$16(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        ((BusinessQRShareDialog) aDListenerS722S0100000_42.l0).qrCodeLatch = null;
    }

    public static final void onDismiss$19(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        ((DailyStickerDialogGuide) aDListenerS722S0100000_42.l0).getClass();
    }

    public static final void onDismiss$23(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        GoodQrCodeView.LIZ((SharePackage) aDListenerS722S0100000_42.l0);
    }

    public static final void onDismiss$5(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        C20652315ks.LIZ((SharePackage) aDListenerS722S0100000_42.l0);
    }

    public static final void onDismiss$9(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        ((InterfaceC20861416dV) aDListenerS722S0100000_42.l0).onDismiss();
    }

    public static final void onDismiss$0(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20784616Ev interfaceC20784616Ev = ((C20784416Et) aDListenerS722S0100000_42.l0).LIZ;
        if (interfaceC20784616Ev != null) {
            interfaceC20784616Ev.onDismiss();
        }
    }

    public static final void onDismiss$10(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20721915w6 interfaceC20721915w6 = (InterfaceC20721915w6) aDListenerS722S0100000_42.l0;
        if (interfaceC20721915w6 != null) {
            interfaceC20721915w6.LIZIZ();
        }
    }

    public static final void onDismiss$11(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20721915w6 interfaceC20721915w6 = (InterfaceC20721915w6) aDListenerS722S0100000_42.l0;
        if (interfaceC20721915w6 != null) {
            interfaceC20721915w6.LIZIZ();
        }
    }

    public static final void onDismiss$12(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20721915w6 interfaceC20721915w6 = (InterfaceC20721915w6) aDListenerS722S0100000_42.l0;
        if (interfaceC20721915w6 != null) {
            interfaceC20721915w6.LIZIZ();
        }
    }

    public static final void onDismiss$13(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20721315w0 interfaceC20721315w0 = (InterfaceC20721315w0) aDListenerS722S0100000_42.l0;
        if (interfaceC20721315w0 != null) {
            interfaceC20721315w0.onDismiss();
        }
    }

    public static final void onDismiss$14(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        AuthLevelViewModel authLevelViewModel = ((AwemeAuthorizedActivity) aDListenerS722S0100000_42.l0).authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_question_info_push_click", null, false);
        }
    }

    public static final void onDismiss$15(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS722S0100000_42.l0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$3(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        Runnable runnable = (Runnable) aDListenerS722S0100000_42.l0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public ADListenerS722S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$18(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        EventBusWrapper.post(new C20658115lo(false));
        InterfaceC20657615lj interfaceC20657615lj = (InterfaceC20657615lj) aDListenerS722S0100000_42.l0;
        if (interfaceC20657615lj != null) {
            interfaceC20657615lj.onDismiss();
        }
    }

    public static final void onDismiss$2(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        C20680815pT c20680815pT = ((InviteEnterpriseUserTextTokenShareDialog) aDListenerS722S0100000_42.l0).getMPresenter().LIZ;
        AbstractC1630430sQA<Long> abstractC1630430sQA = c20680815pT.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            c20680815pT.LIZJ.dispose();
        }
        c20680815pT.LIZIZ.clear();
    }

    public static final void onDismiss$20(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        C15IR c15ir = (C15IR) aDListenerS722S0100000_42.l0;
        if (c15ir != null) {
            c15ir.onCancel();
        }
        C15IU.LIZ = false;
        HomepageCommonService.LJII().LJJJ(false);
    }

    public static final void onDismiss$21(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        C15IR c15ir = (C15IR) aDListenerS722S0100000_42.l0;
        if (c15ir != null) {
            c15ir.onCancel();
        }
        HomepageCommonService.LJII().LJJJ(false);
    }

    public static final void onDismiss$22(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        C15IR c15ir = (C15IR) aDListenerS722S0100000_42.l0;
        if (c15ir != null) {
            c15ir.onCancel();
        }
        C15IU.LIZ = false;
        HomepageCommonService.LJII().LJJJ(false);
    }

    public static final void onDismiss$4(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        GoodSharePosterTemplateView goodSharePosterTemplateView = (GoodSharePosterTemplateView) aDListenerS722S0100000_42.l0;
        goodSharePosterTemplateView.getClass();
        EventCenter.unregisterJsEventSubscriber("goodsSharePosterImageLoadFail", goodSharePosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("goodsSharePosterDownload", goodSharePosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("goodsSharePosterQRCodeLoadFinish", goodSharePosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("goodsSharePosterClose", goodSharePosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("goodsSharePosterImageLoadFinish", goodSharePosterTemplateView);
    }

    public static final void onDismiss$6(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        EcomActivityPosterTemplateView ecomActivityPosterTemplateView = (EcomActivityPosterTemplateView) aDListenerS722S0100000_42.l0;
        ecomActivityPosterTemplateView.getClass();
        EventCenter.unregisterJsEventSubscriber("ecomActivitySharePosterImageLoadFail", ecomActivityPosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("ecomActivitySharePosterDownload", ecomActivityPosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("ecomActivitySharePosterQRCodeLoadFinish", ecomActivityPosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("ecomActivitySharePosterClose", ecomActivityPosterTemplateView);
        EventCenter.unregisterJsEventSubscriber("ecomActivitySharePosterImageLoadFinish", ecomActivityPosterTemplateView);
    }

    public static final void onDismiss$7(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = ((ChatBaseOpenPushDialog) aDListenerS722S0100000_42.l0).enterFrom;
        pushGuideManager.getClass();
        PushGuideManager.LJI(str);
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && ((ChatBaseOpenPushDialog) aDListenerS722S0100000_42.l0).clickToOpenPush) {
            return;
        }
        ((ChatBaseOpenPushDialog) aDListenerS722S0100000_42.l0).logShowReasonToRemindShow("close");
    }

    public static final void onDismiss$1(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        InterfaceC20722015w7 interfaceC20722015w7;
        CouponGrowProvider couponGrowProvider = CouponGrowProvider.LJFF;
        String roomId = ((ECExitRoomCouponGrowDialog) aDListenerS722S0100000_42.l0).mRoomId;
        couponGrowProvider.getClass();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        couponGrowProvider.LIZIZ.remove(roomId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cdow-");
        sb.append(((ECExitRoomCouponGrowDialog) aDListenerS722S0100000_42.l0).mCountDown);
        CouponGrowProvider.Companion.LIZ(StringBuilderCache.release(sb));
        ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog = (ECExitRoomCouponGrowDialog) aDListenerS722S0100000_42.l0;
        if (eCExitRoomCouponGrowDialog.mCountDown <= 0 && !eCExitRoomCouponGrowDialog.isCouponApplyed && (interfaceC20722015w7 = eCExitRoomCouponGrowDialog.mClickListener) != null) {
            interfaceC20722015w7.onDismiss();
        }
    }

    public static final void onDismiss$8(ADListenerS722S0100000_42 aDListenerS722S0100000_42, DialogInterface dialogInterface) {
        StringBuilder sb = StringBuilderCache.get();
        ImContinuesChatOpenPushTipDialog.Companion.getClass();
        sb.append(ImContinuesChatOpenPushTipDialog.logTag);
        sb.append(' ');
        sb.append(ImContinuesChatOpenPushTipDialog.TAG);
        sb.append(" set unshow");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = ImContinuesChatOpenPushTipDialog.pushGuideTag;
        pushGuideManager.getClass();
        PushGuideManager.LJI(str);
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && ImContinuesChatOpenPushTipDialog.clickToOpenPush) {
            return;
        }
        ((ImContinuesChatOpenPushTipDialog) aDListenerS722S0100000_42.l0).logShowReasonToRemidShow("close");
    }
}
