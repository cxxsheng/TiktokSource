package Y;

import X.C0IMV;
import X.C1375050lmG;
import X.C1647850ssG;
import X.C1970407gx;
import X.C1GL6;
import X.C1HHB;
import X.C1HPH;
import X.C1HPI;
import X.C1HPK;
import X.C1HPL;
import X.C20033013Jt;
import X.C2201991Azy;
import X.C2219541BnB;
import X.C2350921Gtb;
import X.C535900KtF;
import X.InterfaceC2334821GKv;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListGroupPresenter;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidCountDownTimerAbility;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.ProductCardDescDialog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.openplatform.entity.CheckUserTicket;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AObjectS186S0100000_51 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
        }
    }

    public static final void onChanged$3(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        ((PaidCountDownTimerAbility) aObjectS186S0100000_51.l0).LIZIZ();
    }

    public static final void onChanged$5(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        ((PaidCountDownTimerAbility) aObjectS186S0100000_51.l0).release();
    }

    public AObjectS186S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C2219541BnB<?> c2219541BnB;
        LigoEvent ligoEvent = (LigoEvent) obj;
        if (ligoEvent != null && (c2219541BnB = ((LivePromotionListGroupPresenter) aObjectS186S0100000_51.l0).s) != null) {
            c2219541BnB.sendEvent(ligoEvent);
        }
    }

    public static final void onChanged$11(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2) {
            ((C1HPL) aObjectS186S0100000_51.l0).h = false;
        }
        C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
        if (!c1hpl.g) {
            c1hpl.V();
        }
    }

    public static final void onChanged$17(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        LiveLocalLifeMessage liveLocalLifeMessage = (LiveLocalLifeMessage) obj;
        LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterEV = ((GoodsShelvesListFragment) aObjectS186S0100000_51.l0).EV();
        Intrinsics.checkNotNull(liveLocalLifeMessage);
        liveLocalLifeGoodsAdapterEV.LLLLLLL(liveLocalLifeMessage);
    }

    public static final void onChanged$21(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        View view;
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        if (c1hph.LJII && (view = c1hph.LIZJ) != null) {
            view.setVisibility(0);
        }
    }

    public static final void onChanged$4(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PaidCountDownTimerAbility) aObjectS186S0100000_51.l0).LIZ();
        } else {
            ((PaidCountDownTimerAbility) aObjectS186S0100000_51.l0).LIZIZ();
        }
    }

    public static final void onChanged$6(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        com.bytedance.locallife.live.message.LiveLocalLifeMessage it = (com.bytedance.locallife.live.message.LiveLocalLifeMessage) obj;
        com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapterFV = ((com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment) aObjectS186S0100000_51.l0).FV();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        liveLocalLifeGoodsAdapterFV.LLLLLLL(it);
    }

    public static final void onChanged$7(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            BlockSwipeUpProcedure blockSwipeUpProcedure = (BlockSwipeUpProcedure) aObjectS186S0100000_51.l0;
            C2350921Gtb c2350921Gtb = blockSwipeUpProcedure.LJIIIZ;
            if (c2350921Gtb != null) {
                c2350921Gtb.LIZ();
            }
            blockSwipeUpProcedure.LJIIIZ = null;
            C1375050lmG c1375050lmG = blockSwipeUpProcedure.LJIIJ;
            if (c1375050lmG != null) {
                c1375050lmG.LJ();
            }
        }
    }

    public static final void onChanged$12(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        QLiveData<Boolean> qLiveData;
        String str = (String) obj;
        FeedItemFragmentVM feedItemFragmentVM = ((C1HPL) aObjectS186S0100000_51.l0).c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
            Intrinsics.checkNotNull(str);
            if (c1hpl.U(str)) {
                C1HPL c1hpl2 = (C1HPL) aObjectS186S0100000_51.l0;
                c1hpl2.i = true;
                c1hpl2.T();
            }
        }
    }

    public static final void onChanged$13(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = ((C1HPL) aObjectS186S0100000_51.l0).c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
            c1hpl.i = true;
            c1hpl.T();
        }
    }

    public static final void onChanged$14(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        QLiveData<Boolean> qLiveData;
        String str = (String) obj;
        FeedItemFragmentVM feedItemFragmentVM = ((C1HPL) aObjectS186S0100000_51.l0).c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
            Intrinsics.checkNotNull(str);
            if (c1hpl.U(str)) {
                C1HPL c1hpl2 = (C1HPL) aObjectS186S0100000_51.l0;
                c1hpl2.i = false;
                c1hpl2.V();
            }
        }
    }

    public static final void onChanged$15(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        QLiveData<Boolean> qLiveData;
        String str = (String) obj;
        FeedItemFragmentVM feedItemFragmentVM = ((C1HPL) aObjectS186S0100000_51.l0).c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
            Intrinsics.checkNotNull(str);
            if (c1hpl.U(str)) {
                C1HPL c1hpl2 = (C1HPL) aObjectS186S0100000_51.l0;
                if (!c1hpl2.g && !c1hpl2.h) {
                    c1hpl2.i = false;
                    c1hpl2.V();
                }
            }
        }
    }

    public static final void onChanged$16(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        QLiveData<Boolean> qLiveData;
        String str = (String) obj;
        FeedItemFragmentVM feedItemFragmentVM = ((C1HPL) aObjectS186S0100000_51.l0).c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
            Intrinsics.checkNotNull(str);
            if (c1hpl.U(str)) {
                C1HPL c1hpl2 = (C1HPL) aObjectS186S0100000_51.l0;
                if (!c1hpl2.g && !c1hpl2.h && c1hpl2.i) {
                    c1hpl2.i = false;
                    c1hpl2.V();
                }
            }
        }
    }

    public static final void onChanged$20(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C1HPK) it.next()).onPreparePlay(feedPlayBaseParam.getId());
            }
        }
    }

    public static final void onChanged$22(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        C20033013Jt c20033013Jt = (C20033013Jt) obj;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C1HPK) it.next()).Mx(c20033013Jt);
            }
        }
    }

    public static final void onChanged$23(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        C0IMV c0imv = (C0IMV) obj;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C1HPK) it.next()).d4(c0imv);
            }
        }
    }

    public static final void onChanged$24(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        FeedPlayCompletedParam feedPlayCompletedParam = (FeedPlayCompletedParam) obj;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C1HPK) it.next()).NF(feedPlayCompletedParam.LJII());
            }
        }
    }

    public static final void onChanged$25(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        C1970407gx c1970407gx = (C1970407gx) obj;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                ((C1HPK) it.next()).onMdlEvent(c1970407gx);
            }
        }
    }

    public static final void onChanged$26(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1HPH c1hph = (C1HPH) aObjectS186S0100000_51.l0;
        if (c1hph.LJII) {
            Iterator it = ((ArrayList) c1hph.LIZLLL).iterator();
            while (it.hasNext()) {
                C1HPK c1hpk = (C1HPK) it.next();
                obj.getClass();
                c1hpk.ar();
            }
        }
    }

    public static final void onChanged$8(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue()) {
            ((C1HPI) aObjectS186S0100000_51.l0).getView().setVisibility(8);
        }
        C1HPH c1hph = ((C1HPI) aObjectS186S0100000_51.l0).a;
        if (c1hph != null) {
            Intrinsics.checkNotNull(bool);
            c1hph.LJII = bool.booleanValue();
        }
    }

    public static final void onChanged$9(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && (num.intValue() == 1 || num.intValue() == 4 || num.intValue() == 5)) {
            ((C1HPL) aObjectS186S0100000_51.l0).g = true;
        } else {
            ((C1HPL) aObjectS186S0100000_51.l0).h = true;
        }
        ((C1HPL) aObjectS186S0100000_51.l0).T();
    }

    public static final void onChanged$0(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        C1647850ssG c1647850ssG;
        String str;
        KVData kVData = (KVData) obj;
        if (kVData != null && (c1647850ssG = (C1647850ssG) kVData.getData()) != null) {
            if (c1647850ssG.LIZ == 0 && c1647850ssG.LIZIZ) {
                return;
            }
            C1647850ssG c1647850ssG2 = ((C1HHB) aObjectS186S0100000_51.l0).LIZJ;
            if (c1647850ssG2 != null && c1647850ssG.LIZIZ == c1647850ssG2.LIZIZ) {
                return;
            }
            LivePanelEvent livePanelEvent = new LivePanelEvent();
            livePanelEvent.LIZ(LivePanelType.GIFT);
            if (c1647850ssG.LIZIZ) {
                str = "open";
            } else {
                str = "close";
            }
            livePanelEvent.LIZIZ = str;
            livePanelEvent.LIZJ = c1647850ssG.LIZ;
            livePanelEvent.LJFF = 0L;
            livePanelEvent.LJI = 0L;
            C1HHB c1hhb = (C1HHB) aObjectS186S0100000_51.l0;
            c1hhb.LIZJ = c1647850ssG;
            c1hhb.LIZ.LIZJ(livePanelEvent);
        }
    }

    public static final void onChanged$10(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1HPL) aObjectS186S0100000_51.l0).getClass();
            if (!C2201991Azy.LIZ().LIZ.getBoolean("sp_key_feed_product_card_dialog_showed", false)) {
                C1HPL c1hpl = (C1HPL) aObjectS186S0100000_51.l0;
                c1hpl.getClass();
                ProductCardDescDialog productCardDescDialog = new ProductCardDescDialog(c1hpl.b, new ALambdaS882S0100000_51(c1hpl, 233));
                c1hpl.a.pause();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(productCardDescDialog);
                return;
            }
            ((C1HPL) aObjectS186S0100000_51.l0).getClass();
            ((C1HPL) aObjectS186S0100000_51.l0).V();
            return;
        }
        C1HPL c1hpl2 = (C1HPL) aObjectS186S0100000_51.l0;
        c1hpl2.i = true;
        c1hpl2.T();
    }

    public static final void onChanged$18(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        SendAuth$Response sendAuth$Response;
        int errorCode;
        String description;
        CheckUserTicket.Info data;
        CheckUserTicket checkUserTicket = (CheckUserTicket) obj;
        AuthLevelViewModel authLevelViewModel = (AuthLevelViewModel) aObjectS186S0100000_51.l0;
        Intrinsics.checkNotNull(checkUserTicket);
        authLevelViewModel.getClass();
        C535900KtF.LJ("AUTH_AuthViewModel", "onVerifyTicketGet");
        boolean zAreEqual = Intrinsics.areEqual("success", checkUserTicket.getMessage());
        if (zAreEqual && (data = checkUserTicket.getData()) != null && data.getMatch()) {
            authLevelViewModel.ol1();
            return;
        }
        InterfaceC2334821GKv interfaceC2334821GKv = authLevelViewModel.f11479O;
        if (interfaceC2334821GKv == null) {
            return;
        }
        if (zAreEqual) {
            sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 20001;
            C535900KtF.LJ("AUTH_AuthViewModel", "VerifyTicket fail, ticket not match");
        } else {
            sendAuth$Response = new SendAuth$Response();
            CheckUserTicket.Info data2 = checkUserTicket.getData();
            if (data2 != null) {
                errorCode = data2.getErrorCode();
            } else {
                errorCode = -3;
            }
            sendAuth$Response.errorCode = errorCode;
            CheckUserTicket.Info data3 = checkUserTicket.getData();
            if (data3 != null) {
                description = data3.getDescription();
            } else {
                description = null;
            }
            sendAuth$Response.errorMsg = description;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VerifyTicket fail, errMsg=");
            sb.append(sendAuth$Response.errorMsg);
            C535900KtF.LJ("AUTH_AuthViewModel", StringBuilderCache.release(sb));
        }
        interfaceC2334821GKv.onAuthFailed(sendAuth$Response);
    }

    public static final void onChanged$19(AObjectS186S0100000_51 aObjectS186S0100000_51, Object obj) {
        SendAuth$Response sendAuth$Response;
        int errorCode;
        String description;
        CheckUserTicket.Info data;
        CheckUserTicket checkUserTicket = (CheckUserTicket) obj;
        AuthSilentViewModel authSilentViewModel = (AuthSilentViewModel) aObjectS186S0100000_51.l0;
        Intrinsics.checkNotNull(checkUserTicket);
        authSilentViewModel.getClass();
        C535900KtF.LJ("AuthSilentViewModel", "onVerifyTicketGet");
        boolean zAreEqual = Intrinsics.areEqual("success", checkUserTicket.getMessage());
        if (zAreEqual && (data = checkUserTicket.getData()) != null && data.getMatch()) {
            authSilentViewModel.ol1();
            return;
        }
        C1GL6 c1gl6 = authSilentViewModel.x;
        if (c1gl6 == null) {
            return;
        }
        if (zAreEqual) {
            sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = 20001;
            C535900KtF.LJ("AuthSilentViewModel", "VerifyTicket fail, ticket not match");
        } else {
            sendAuth$Response = new SendAuth$Response();
            CheckUserTicket.Info data2 = checkUserTicket.getData();
            if (data2 != null) {
                errorCode = data2.getErrorCode();
            } else {
                errorCode = -3;
            }
            sendAuth$Response.errorCode = errorCode;
            CheckUserTicket.Info data3 = checkUserTicket.getData();
            if (data3 != null) {
                description = data3.getDescription();
            } else {
                description = null;
            }
            sendAuth$Response.errorMsg = description;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VerifyTicket fail, errMsg=");
            sb.append(sendAuth$Response.errorMsg);
            C535900KtF.LJ("AuthSilentViewModel", StringBuilderCache.release(sb));
        }
        c1gl6.onAuthFailed(sendAuth$Response);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS186S0100000_51 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS186S0100000_51.onChanged$2(Y.AObjectS186S0100000_51, java.lang.Object):void");
    }
}
