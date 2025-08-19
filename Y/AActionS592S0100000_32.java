package Y;

import X.AbstractC1606480rnX;
import X.C1443580nYn;
import X.C1486800ogV;
import X.C1580590r7m;
import X.C1580810r88;
import X.C1581320r8x;
import X.C1609170rrs;
import X.C1617280s4x;
import X.C1621360sBX;
import X.C1622250sCy;
import X.C1622280sD1;
import X.C1622410sDE;
import X.C1626780sKH;
import X.C1627260sL3;
import X.C1627530sLU;
import X.C1636420sZp;
import X.C1640580sgX;
import X.C1641980sin;
import X.C1647600srr;
import X.C1650630swk;
import X.C21078917Ua;
import X.InterfaceC1608350rqY;
import X.InterfaceC1622440sDH;
import X.InterfaceC1629370sOS;
import X.InterfaceC824070WEg;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.profit.player.PlayerService;
import com.bytedance.android.live.profit.redpacket.RedPacketIMDataSource;
import com.bytedance.android.live.room.incentiveinfo.executor.CommonItemChangeExecutor;
import com.bytedance.android.live.room.navi.userinfo.viewmodel.UserInfoVM;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.DiggNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.DoubleLikeNextTabExecutor;
import com.bytedance.android.livesdk.arch.context.TbContext;
import com.bytedance.android.livesdk.chatroom.helper.LazyConstantMember;
import com.bytedance.android.livesdk.chatroom.helper.LazyConstantNullable;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.GiftDialogFragmentV3;
import com.bytedance.android.livesdk.gift.platform.core.manager.PropManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.like.utils.UserInfoDiggBridge;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV2;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.Mp4EnhancedEnterPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.OpenAssetVideoPlayer;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentWidget;
import com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage;
import com.bytedance.android.livesdk.revenue.room.RevRoomContextImpl;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantMember;
import com.bytedance.live.datacontext.EventMember;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AActionS592S0100000_32 implements Action {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void run$14(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((Function0) aActionS592S0100000_32.l0).invoke();
    }

    public static final void run$46(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((GiftGuideDialog) aActionS592S0100000_32.l0).lambda$sendGift$8();
    }

    public static final /* synthetic */ void run$48(AActionS592S0100000_32 aActionS592S0100000_32) {
        Intrinsics.checkExpressionValueIsNotNull(((Function0) aActionS592S0100000_32.l0).invoke(), "invoke(...)");
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                run$45(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                run$46(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                run$47(this);
                break;
            case 48:
                run$48(this);
                break;
        }
    }

    public static final void run$11(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((ValueAnimator) aActionS592S0100000_32.l0).cancel();
    }

    public static final void run$12(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((ValueAnimator) aActionS592S0100000_32.l0).cancel();
    }

    public static final void run$15(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((ObjectAnimator) aActionS592S0100000_32.l0).cancel();
    }

    public static final void run$16(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((Animator) aActionS592S0100000_32.l0).end();
    }

    public static final void run$17(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((Animator) aActionS592S0100000_32.l0).end();
    }

    public static final void run$20(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((ManyAnimator.Controller) aActionS592S0100000_32.l0).LIZ();
    }

    public static final void run$21(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((PropManager) aActionS592S0100000_32.l0).LIZJ = false;
    }

    public static final void run$27(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((ChannelEmptyWidget) aActionS592S0100000_32.l0).Jg();
    }

    public static final void run$33(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((DiggWidget) aActionS592S0100000_32.l0).v = true;
    }

    public static final void run$35(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1609170rrs) aActionS592S0100000_32.l0).f = true;
    }

    public static final void run$39(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((RevRoomContextImpl) aActionS592S0100000_32.l0).onCleared();
    }

    public static final void run$47(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((Disposable) aActionS592S0100000_32.l0).dispose();
    }

    public static final void run$5(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((DiggNextTabExecutor) aActionS592S0100000_32.l0).LJI();
    }

    public static final void run$6(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((DoubleLikeNextTabExecutor) aActionS592S0100000_32.l0).LJI();
    }

    public static final void run$9(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1626780sKH) aActionS592S0100000_32.l0).LIZLLL();
    }

    public static final void run$0(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((CardAction) aActionS592S0100000_32.l0).d.clear();
    }

    public static final void run$1(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((PlayerService) aActionS592S0100000_32.l0).i.onNext(C1443580nYn.LIZ);
    }

    public static final void run$19(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1621360sBX) aActionS592S0100000_32.l0).d.clear();
    }

    public static final void run$23(AActionS592S0100000_32 aActionS592S0100000_32) {
        ChatChannelLinkStateController chatChannelLinkStateController = (ChatChannelLinkStateController) aActionS592S0100000_32.l0;
        chatChannelLinkStateController.b.removeObserver(chatChannelLinkStateController);
    }

    public static final void run$24(AActionS592S0100000_32 aActionS592S0100000_32) {
        ChatChannelCreateAndInviteRequestV2 chatChannelCreateAndInviteRequestV2 = (ChatChannelCreateAndInviteRequestV2) aActionS592S0100000_32.l0;
        chatChannelCreateAndInviteRequestV2.g.Sr0(chatChannelCreateAndInviteRequestV2);
    }

    public static final void run$25(AActionS592S0100000_32 aActionS592S0100000_32) {
        ChatChannelCreateAndInviteRequestV3 chatChannelCreateAndInviteRequestV3 = (ChatChannelCreateAndInviteRequestV3) aActionS592S0100000_32.l0;
        chatChannelCreateAndInviteRequestV3.h.Sr0(chatChannelCreateAndInviteRequestV3);
    }

    public static final void run$26(AActionS592S0100000_32 aActionS592S0100000_32) {
        C1581320r8x c1581320r8x = ((C1580810r88) aActionS592S0100000_32.l0).b;
        if (c1581320r8x != null) {
            c1581320r8x.LIZJ();
        }
    }

    public static final void run$28(AActionS592S0100000_32 aActionS592S0100000_32) {
        C1581320r8x c1581320r8x = ((ChatChannelWidget) aActionS592S0100000_32.l0).c;
        if (c1581320r8x != null) {
            c1581320r8x.LIZJ();
        }
    }

    public static final void run$29(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((InteractivityContext) aActionS592S0100000_32.l0).u1.clear();
    }

    public static final void run$30(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((InteractivityContext) aActionS592S0100000_32.l0).u1.clear();
    }

    public static final void run$31(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((Mp4EnhancedEnterPlayer) aActionS592S0100000_32.l0).LIZJ.clear();
    }

    public static final void run$32(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((OpenAssetVideoPlayer) aActionS592S0100000_32.l0).LIZJ.clear();
    }

    public static final void run$38(AActionS592S0100000_32 aActionS592S0100000_32) {
        QuickCommentView quickCommentView = ((QuickCommentWidget) aActionS592S0100000_32.l0).a;
        if (quickCommentView != null) {
            quickCommentView.setListener(null);
        }
    }

    public static final void run$4(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((UserInfoVM) aActionS592S0100000_32.l0).b.clear();
    }

    public static final void run$40(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1617280s4x) aActionS592S0100000_32.l0).LIZLLL.clear();
    }

    public static final void run$44(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C21078917Ua) aActionS592S0100000_32.l0).LIZ("complete");
    }

    public static final void run$45(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1580590r7m) aActionS592S0100000_32.l0).e.clear();
    }

    public static final void run$7(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((com.bytedance.android.live.room.navi.userinfo_p.viewmodel.UserInfoVM) aActionS592S0100000_32.l0).b.clear();
    }

    public static final void run$18(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((C1627260sL3) aActionS592S0100000_32.l0).c.markState(Lifecycle.State.DESTROYED);
        C1627260sL3 c1627260sL3 = (C1627260sL3) aActionS592S0100000_32.l0;
        c1627260sL3.a = null;
        c1627260sL3.b = null;
    }

    public static final void run$3(AActionS592S0100000_32 aActionS592S0100000_32) {
        CommonItemChangeExecutor commonItemChangeExecutor = (CommonItemChangeExecutor) aActionS592S0100000_32.l0;
        Disposable disposable = commonItemChangeExecutor.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = commonItemChangeExecutor.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = commonItemChangeExecutor.LIZIZ;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public static final void run$34(AActionS592S0100000_32 aActionS592S0100000_32) {
        UserInfoDiggBridge userInfoDiggBridge = ((DiggWidget) aActionS592S0100000_32.l0).l;
        if (userInfoDiggBridge != null) {
            InterfaceC1608350rqY interfaceC1608350rqYLIZIZ = userInfoDiggBridge.LIZIZ();
            if (interfaceC1608350rqYLIZIZ != null) {
                interfaceC1608350rqYLIZIZ.Zz0(userInfoDiggBridge);
            }
            userInfoDiggBridge.LIZJ();
        }
    }

    public static final void run$41(AActionS592S0100000_32 aActionS592S0100000_32) {
        ConstantMember constantMember = (ConstantMember) aActionS592S0100000_32.l0;
        constantMember.LIZLLL = false;
        constantMember.LIZ.LIZIZ.invoke(constantMember);
        constantMember.LJ();
        constantMember.LIZJ.set(false);
        constantMember.LIZIZ = null;
    }

    public static final void run$42(AActionS592S0100000_32 aActionS592S0100000_32) {
        EventMember eventMember = (EventMember) aActionS592S0100000_32.l0;
        eventMember.LIZ.LIZIZ.invoke(eventMember);
        eventMember.LIZIZ.onComplete();
        eventMember.LIZJ.dispose();
        eventMember.LIZLLL.dispose();
    }

    public static final void run$43(AActionS592S0100000_32 aActionS592S0100000_32) {
        AbstractC1606480rnX abstractC1606480rnX = (AbstractC1606480rnX) aActionS592S0100000_32.l0;
        abstractC1606480rnX.LIZJ = false;
        abstractC1606480rnX.LIZ.LIZIZ.invoke(abstractC1606480rnX);
        abstractC1606480rnX.LIZ();
        abstractC1606480rnX.LIZIZ = abstractC1606480rnX.LIZ.LIZLLL;
    }

    public static final void run$10(AActionS592S0100000_32 aActionS592S0100000_32) {
        LazyConstantMember lazyConstantMember = (LazyConstantMember) aActionS592S0100000_32.l0;
        lazyConstantMember.LIZLLL = false;
        lazyConstantMember.LJI = 0;
        lazyConstantMember.LIZ.LIZIZ.invoke(lazyConstantMember);
        LazyConstantNullable lazyConstantNullable = (LazyConstantNullable) lazyConstantMember;
        InterfaceC1629370sOS interfaceC1629370sOS = lazyConstantNullable.LJII;
        if (interfaceC1629370sOS != null) {
            interfaceC1629370sOS.onComplete();
        }
        lazyConstantNullable.LJII = null;
        lazyConstantNullable.LJIIIIZZ = null;
        lazyConstantMember.LIZJ.set(false);
        lazyConstantMember.LIZIZ = null;
        lazyConstantMember.LJ = null;
    }

    public static final void run$13(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((LinkedList) ((AbsShortTermIndicatorWidget) aActionS592S0100000_32.l0).d).clear();
        AbsShortTermIndicatorWidget absShortTermIndicatorWidget = (AbsShortTermIndicatorWidget) aActionS592S0100000_32.l0;
        absShortTermIndicatorWidget.e = null;
        C1627530sLU c1627530sLULg = absShortTermIndicatorWidget.Lg();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1627530sLULg.LIZ);
        ViewGroup viewGroup = c1627530sLULg.LIZIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        c1627530sLULg.LIZJ();
        ((AbsShortTermIndicatorWidget) aActionS592S0100000_32.l0).f = CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void run$2(AActionS592S0100000_32 aActionS592S0100000_32) {
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).b.onComplete();
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).f.onComplete();
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).h.onComplete();
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).j.onComplete();
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).l.onComplete();
        ((RedPacketIMDataSource) aActionS592S0100000_32.l0).d.onComplete();
    }

    public static final void run$36(AActionS592S0100000_32 aActionS592S0100000_32) {
        Iterator<ArrayList<View>> it = ((DiggCountFlipperLayout) aActionS592S0100000_32.l0).B.iterator();
        while (it.hasNext()) {
            Iterator<View> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().clearAnimation();
            }
        }
    }

    public static final void run$37(AActionS592S0100000_32 aActionS592S0100000_32) {
        Iterator<View> it = ((DiggCountFlipperLayout) aActionS592S0100000_32.l0).y.iterator();
        while (it.hasNext()) {
            it.next().clearAnimation();
        }
        Iterator<View> it2 = ((DiggCountFlipperLayout) aActionS592S0100000_32.l0).z.iterator();
        while (it2.hasNext()) {
            it2.next().clearAnimation();
        }
    }

    public static final void run$8(AActionS592S0100000_32 aActionS592S0100000_32) {
        TbContext tbContext = (TbContext) aActionS592S0100000_32.l0;
        tbContext.g.clear();
        tbContext.f.clear();
        C1622410sDE c1622410sDE = tbContext.j;
        Iterator it = CollectionsKt___CollectionsKt.toList(c1622410sDE.LIZIZ).iterator();
        while (it.hasNext()) {
            c1622410sDE.LIZJ((InterfaceC1622440sDH) it.next());
        }
        ((ArrayList) c1622410sDE.LIZIZ).clear();
        tbContext.h.LIZJ.clear();
        C1622250sCy c1622250sCy = C1622250sCy.LIZIZ;
        DataCenter dataCenter = tbContext.c;
        c1622250sCy.getClass();
        C1622280sD1 c1622280sD1 = (C1622280sD1) ((LinkedHashMap) C1622250sCy.LJI).get(C1622250sCy.LJ(dataCenter));
        if (c1622280sD1 != null) {
            c1622250sCy.getClass();
            C1622250sCy.LIZLLL(c1622280sD1);
        }
    }

    public static final void run$22(AActionS592S0100000_32 aActionS592S0100000_32) {
        Object objLJFF;
        Integer numValueOf;
        String lynxSchema;
        IGiftConsumeRemindMessage.ILynxParam lynxParam;
        IGiftConsumeRemindMessage.ILynxParam lynxParam2;
        IGiftConsumeRemindMessage.ILynxParam lynxParam3;
        IGiftConsumeRemindMessage.ILynxParam lynxParam4;
        if (C1641980sin.LJI()) {
            C1641980sin.LJIILIIL(((C1640580sgX) aActionS592S0100000_32.l0).z);
            return;
        }
        C1640580sgX c1640580sgX = (C1640580sgX) aActionS592S0100000_32.l0;
        C1647600srr c1647600srr = c1640580sgX.d;
        ADListenerS716S0100000_32 aDListenerS716S0100000_32 = c1640580sgX.A;
        GiftDialogFragmentV3 giftDialogFragmentV3 = c1647600srr.n;
        if (giftDialogFragmentV3 != null && giftDialogFragmentV3.isShowing() && aDListenerS716S0100000_32 != null) {
            GiftDialogFragmentV3 giftDialogFragmentV32 = c1647600srr.n;
            if (giftDialogFragmentV32 == null) {
                return;
            }
            giftDialogFragmentV32.addDismissListener(aDListenerS716S0100000_32);
            return;
        }
        C1640580sgX c1640580sgX2 = (C1640580sgX) aActionS592S0100000_32.l0;
        if (c1640580sgX2.E != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IGiftConsumeRemindMessage iGiftConsumeRemindMessage = c1640580sgX2.E;
            if (iGiftConsumeRemindMessage != null) {
                numValueOf = Integer.valueOf(iGiftConsumeRemindMessage.getRemindType());
            } else {
                numValueOf = null;
            }
            linkedHashMap.put("remind_type", String.valueOf(numValueOf));
            IGiftConsumeRemindMessage iGiftConsumeRemindMessage2 = c1640580sgX2.E;
            if (iGiftConsumeRemindMessage2 != null && iGiftConsumeRemindMessage2.getLynxParam() != null) {
                IGiftConsumeRemindMessage iGiftConsumeRemindMessage3 = c1640580sgX2.E;
                if (iGiftConsumeRemindMessage3 != null) {
                    lynxParam = iGiftConsumeRemindMessage3.getLynxParam();
                } else {
                    lynxParam = null;
                }
                Intrinsics.checkNotNull(lynxParam);
                linkedHashMap.put("style", String.valueOf(lynxParam.getType()));
                IGiftConsumeRemindMessage iGiftConsumeRemindMessage4 = c1640580sgX2.E;
                if (iGiftConsumeRemindMessage4 != null) {
                    lynxParam2 = iGiftConsumeRemindMessage4.getLynxParam();
                } else {
                    lynxParam2 = null;
                }
                Intrinsics.checkNotNull(lynxParam2);
                linkedHashMap.put("main_text", lynxParam2.getMainText());
                IGiftConsumeRemindMessage iGiftConsumeRemindMessage5 = c1640580sgX2.E;
                if (iGiftConsumeRemindMessage5 != null) {
                    lynxParam3 = iGiftConsumeRemindMessage5.getLynxParam();
                } else {
                    lynxParam3 = null;
                }
                Intrinsics.checkNotNull(lynxParam3);
                linkedHashMap.put("expire_day_text", lynxParam3.getExpireDayText());
                IGiftConsumeRemindMessage iGiftConsumeRemindMessage6 = c1640580sgX2.E;
                if (iGiftConsumeRemindMessage6 != null) {
                    lynxParam4 = iGiftConsumeRemindMessage6.getLynxParam();
                } else {
                    lynxParam4 = null;
                }
                Intrinsics.checkNotNull(lynxParam4);
                linkedHashMap.put("sub_text", lynxParam4.getSubText());
            }
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            Context context = c1640580sgX2.a;
            IGiftConsumeRemindMessage iGiftConsumeRemindMessage7 = c1640580sgX2.E;
            if (iGiftConsumeRemindMessage7 != null) {
                lynxSchema = iGiftConsumeRemindMessage7.getLynxSchema();
            } else {
                lynxSchema = null;
            }
            interfaceC824070WEg.S(context, C1636420sZp.LIZ(lynxSchema, linkedHashMap));
            c1640580sgX2.E = null;
        }
        C1641980sin.LJIILIIL(null);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService != null) {
            sendGiftService.i = null;
        }
        C1647600srr c1647600srr2 = c1640580sgX2.d;
        ADListenerS716S0100000_32 aDListenerS716S0100000_322 = c1640580sgX2.A;
        if (aDListenerS716S0100000_322 != null) {
            GiftDialogFragmentV3 giftDialogFragmentV33 = c1647600srr2.n;
            if (giftDialogFragmentV33 != null) {
                giftDialogFragmentV33.removeDismissListener(aDListenerS716S0100000_322);
            }
            GiftDialogFragmentV3 giftDialogFragmentV34 = c1647600srr2.n;
            if (giftDialogFragmentV34 == null) {
                return;
            }
            giftDialogFragmentV34.removeDismissListener(aDListenerS716S0100000_322);
            return;
        }
        c1647600srr2.getClass();
    }

    public AActionS592S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AActionS592S0100000_32(Function0 function, int i) {
        this.$t = i;
        if (14 - i != 0) {
            this.l0 = function;
        } else {
            Intrinsics.checkNotNullParameter(function, "function");
            this.l0 = function;
        }
    }
}
