package Y;

import X.AbstractC1011380cJh;
import X.AbstractC1573420qwD;
import X.AnonymousClass1911;
import X.AnonymousClass1939;
import X.AnonymousClass1956;
import X.C08K7;
import X.C1048803wh;
import X.C1502230p5O;
import X.C1550810qLk;
import X.C1552850qP2;
import X.C1553870qQg;
import X.C1554190qRC;
import X.C1554270qRK;
import X.C1556320qUd;
import X.C1558740qYX;
import X.C1558760qYZ;
import X.C1566130qkS;
import X.C1566190qkY;
import X.C1566240qkd;
import X.C1566250qke;
import X.C1566260qkf;
import X.C1566930qlk;
import X.C1566940qll;
import X.C1567270qmI;
import X.C1567320qmN;
import X.C1567360qmR;
import X.C1567470qmc;
import X.C1567500qmf;
import X.C1567810qnA;
import X.C1568580qoP;
import X.C1569520qpv;
import X.C1570630qri;
import X.C1572500quj;
import X.C1572520qul;
import X.C1572540qun;
import X.C1572890qvM;
import X.C1572910qvO;
import X.C1572950qvS;
import X.C1573010qvY;
import X.C1573050qvc;
import X.C1573140qvl;
import X.C1573160qvn;
import X.C1573230qvu;
import X.C1573300qw1;
import X.C1573410qwC;
import X.C1573470qwI;
import X.C1573520qwN;
import X.C1573610qwW;
import X.C1573630qwY;
import X.C1672940tWj;
import X.C1673100tWz;
import X.C1673230tXC;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C191Z;
import X.C192F;
import X.C192H;
import X.C195B;
import X.C195J;
import X.C196Y;
import X.C19779812Kj;
import X.C19818112Zc;
import X.C1EFU;
import X.C20288214Jx;
import X.C20836016Yp;
import X.C21395318hQ;
import X.C21400218iD;
import X.C21401018iL;
import X.C21401518iQ;
import X.C21426618mT;
import X.C2401111IsM;
import X.C929260aBF;
import X.C934530aJk;
import X.C959500ay1;
import X.C966903jU;
import X.C967003jV;
import X.InterfaceC1567420qmX;
import X.InterfaceC1572150quA;
import X.InterfaceC1673490tXc;
import X.InterfaceC2282331EEy;
import X.RunnableC1572840qvH;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.presenter.AdHybridInteractionPresenter;
import com.bytedance.locallife.host.tempo.plugin.DitoTempoPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.presenter.BaseVHPresenter;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.ad.feed.lynx.AdMixCardFallbackOptAB;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.AnimationContainerLoadStatus;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.FullScreenCardPresenter;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.MixCardPresenter;
import com.ss.android.ugc.aweme.ad.mask.WebMaskPresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.halfpage.AdPhoneNumberHalfPageComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdPlayableTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiSlidesPlayProgressMethod;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdCNYPendantMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdFullScreenCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdMixCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.xbridgeadapter.xbridges.SlidesPlayProgressMethod;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdFullScreenCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.BaseLynxCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdPhotoControlComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.nearby.card.MobHelper;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AObjectS168S0100000_31 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
        }
    }

    public static final void onChanged$11(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((FeedLynxAdLightFeedbackComponent) aObjectS168S0100000_31.l0).LJJLIIJ();
    }

    public static final void onChanged$62(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdMixCardComponent) aObjectS168S0100000_31.l0).onHideNativeAreaEvent();
    }

    public static final void onChanged$66(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdMixCardComponent) aObjectS168S0100000_31.l0).onShowNativeAreaEvent();
    }

    public AObjectS168S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$10(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        View view;
        C1573470qwI c1573470qwI = (C1573470qwI) aObjectS168S0100000_31.l0;
        C1569520qpv c1569520qpv = c1573470qwI.LIZ;
        if (c1569520qpv != null && (view = c1569520qpv.LJII) != null) {
            c1573470qwI.LIZJ(view);
        }
    }

    public static final void onChanged$12(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = (FeedLynxAdLightFeedbackComponent) aObjectS168S0100000_31.l0;
        feedLynxAdLightFeedbackComponent.K = true;
        feedLynxAdLightFeedbackComponent.LJJLIL(false, null);
    }

    public static final void onChanged$13(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((FullScreenCardPresenter) aObjectS168S0100000_31.l0).LIZ("lynx_load_fail");
    }

    public static final void onChanged$2(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (!((C929260aBF) obj).LIZ) {
            ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).Y();
        }
    }

    public static final void onChanged$34(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((C929260aBF) obj).LIZ) {
            ((WebMaskPresenter) aObjectS168S0100000_31.l0).U("resume");
        }
    }

    public static final void onChanged$4(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1048803wh c1048803wh = ((AdxExplainBannerComponent) aObjectS168S0100000_31.l0).A;
        if (c1048803wh != null) {
            c1048803wh.setVisibility(8);
        }
    }

    public static final void onChanged$42(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((IJsAppDownloadManager) aObjectS168S0100000_31.l0).onDestroy();
        }
    }

    public static final void onChanged$48(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdFullScreenCardMigratorController) aObjectS168S0100000_31.l0).LJLILLLLZI();
        ((AdFullScreenCardMigratorController) aObjectS168S0100000_31.l0).W = false;
    }

    public static final void onChanged$49(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdFullScreenCardMigratorController) aObjectS168S0100000_31.l0).LJLIL();
        ((AdFullScreenCardMigratorController) aObjectS168S0100000_31.l0).W = true;
    }

    public static final void onChanged$50(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdMixCardMigratorController) aObjectS168S0100000_31.l0).LJLJI(true);
    }

    public static final void onChanged$51(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((AdMixCardMigratorController) aObjectS168S0100000_31.l0).LJLJI(!((C192F) obj).LIZ);
    }

    public static final void onChanged$52(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1573140qvl c1573140qvl = (C1573140qvl) obj;
        BaseMixCardMigratorController baseMixCardMigratorController = (BaseMixCardMigratorController) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(c1573140qvl);
        baseMixCardMigratorController.LJJLIIIJL(c1573140qvl);
    }

    public static final void onChanged$53(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((BaseMixCardMigratorController) aObjectS168S0100000_31.l0).LJLI("onPageChangeEvent", ((C1673100tWz) obj).LIZIZ());
    }

    public static final void onChanged$6(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BaseVHPresenter) aObjectS168S0100000_31.l0).getClass();
        }
    }

    public static final void onChanged$70(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((C1573230qvu) aObjectS168S0100000_31.l0).LJJLIL("data_load_fail");
    }

    public static final void onChanged$72(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        C1572910qvO c1572910qvO = ((AdPhotoControlComponent) aObjectS168S0100000_31.l0).M;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.y) != null) {
            qArchLiveData.setValue(obj);
        }
    }

    public static final void onChanged$73(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((C1673230tXC) obj).LIZIZ) {
            ((C1573610qwW) aObjectS168S0100000_31.l0).LIZJ();
        }
    }

    public static final void onChanged$74(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((C1573410qwC) aObjectS168S0100000_31.l0).LIZJ();
        }
    }

    public static final void onChanged$75(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((C1572950qvS) obj).LIZ == 1) {
            ((C1573300qw1) aObjectS168S0100000_31.l0).LIZJ();
        }
    }

    public static final void onChanged$77(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ((C195B) aObjectS168S0100000_31.l0).LJIILLIIL("otherclick", "button");
    }

    public static final void onChanged$16(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Pair pair = (Pair) obj;
        IRifleContainerViewHandler iRifleContainerViewHandler = ((MixCardPresenter) aObjectS168S0100000_31.l0).f;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onEvent((String) pair.getFirst(), pair.getSecond());
        }
    }

    public static final void onChanged$18(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C967003jV c967003jV = (C967003jV) obj;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        C966903jU c966903jU = mixCardPresenter.f8511t;
        if (c966903jU != null) {
            ViewGroup viewGroupU = mixCardPresenter.U();
            Intrinsics.checkNotNull(c967003jV);
            c966903jU.LIZ(viewGroupU, c967003jV, true);
        }
    }

    public static final void onChanged$19(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C967003jV c967003jV = (C967003jV) obj;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        C966903jU c966903jU = mixCardPresenter.f8511t;
        if (c966903jU != null) {
            ViewGroup viewGroupU = mixCardPresenter.U();
            Intrinsics.checkNotNull(c967003jV);
            c966903jU.LIZ(viewGroupU, c967003jV, false);
        }
    }

    public static final void onChanged$21(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MixCardPresenter) aObjectS168S0100000_31.l0).X(false);
        }
    }

    public static final void onChanged$22(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673100tWz c1673100tWz = (C1673100tWz) obj;
        IKitViewService iKitViewService = ((MixCardPresenter) aObjectS168S0100000_31.l0).j;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("onPageChangeEvent", c1673100tWz.LIZIZ());
        }
    }

    public static final void onChanged$26(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Boolean bool = (Boolean) obj;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(bool);
        mixCardPresenter.X(bool.booleanValue());
    }

    public static final void onChanged$29(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1573010qvY c1573010qvY = (C1573010qvY) aObjectS168S0100000_31.l0;
        C1572910qvO c1572910qvO = c1573010qvY.LIZIZ;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("hideContent", null));
        }
        c1573010qvY.LJ = false;
    }

    public static final void onChanged$3(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((DitoTempoPlugin) aObjectS168S0100000_31.l0).LJIJI()) {
            ((DitoTempoPlugin) aObjectS168S0100000_31.l0).LJ().LJJJJZI(1, DitoTempoPlugin.f).removeObserver(aObjectS168S0100000_31);
        }
    }

    public static final void onChanged$32(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1566130qkS c1566130qkS = (C1566130qkS) aObjectS168S0100000_31.l0;
        if (!((C929260aBF) obj).LIZ) {
            c1566130qkS.LIZIZ();
        } else {
            c1566130qkS.getClass();
        }
    }

    public static final void onChanged$33(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Boolean bool = (Boolean) obj;
        C1566130qkS c1566130qkS = (C1566130qkS) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            c1566130qkS.LIZIZ();
        } else {
            c1566130qkS.getClass();
        }
    }

    public static final void onChanged$54(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1572950qvS c1572950qvS = (C1572950qvS) obj;
        if (c1572950qvS.LIZ == 2) {
            BaseMixCardMigratorController baseMixCardMigratorController = (BaseMixCardMigratorController) aObjectS168S0100000_31.l0;
            Intrinsics.checkNotNull(c1572950qvS);
            baseMixCardMigratorController.LJLIIL(c1572950qvS);
        }
    }

    public static final void onChanged$57(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673830tYA<Integer> c1673830tYA;
        AdFeedUIControlVM adFeedUIControlVM = ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).c;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
            c1673830tYA.setValue(1);
        }
    }

    public static final void onChanged$59(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673830tYA<Integer> c1673830tYA;
        AdFeedUIControlVM adFeedUIControlVM = ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).c;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
            c1673830tYA.setValue(2);
        }
    }

    public static final void onChanged$61(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        final AdMixCardComponent adMixCardComponent = (AdMixCardComponent) aObjectS168S0100000_31.l0;
        final C1572910qvO c1572910qvO = adMixCardComponent.A;
        if (c1572910qvO != null) {
            adMixCardComponent.a.LJIIIIZZ(2, null).post(new Runnable() { // from class: X.0qvz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdMixCardComponent adMixCardComponent2 = adMixCardComponent;
                    adMixCardComponent2.LJJZZI(c1572910qvO, (View) adMixCardComponent2.E.getValue());
                }
            });
        }
    }

    public static final void onChanged$64(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<C967003jV> qArchLiveData;
        C1572910qvO c1572910qvO = ((AdMixCardComponent) aObjectS168S0100000_31.l0).A;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.g) != null) {
            qArchLiveData.setValue(new C967003jV());
        }
    }

    public static final void onChanged$7(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BaseVHPresenter baseVHPresenter = (BaseVHPresenter) aObjectS168S0100000_31.l0;
            if (baseVHPresenter.c) {
                baseVHPresenter.U();
                return;
            }
        }
        ((BaseVHPresenter) aObjectS168S0100000_31.l0).W();
    }

    public static final void onChanged$76(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AnonymousClass1956 anonymousClass1956 = (AnonymousClass1956) aObjectS168S0100000_31.l0;
        C1556320qUd c1556320qUd = (C1556320qUd) obj;
        if (c1556320qUd != null) {
            anonymousClass1956.getClass();
            if (!c1556320qUd.LIZIZ) {
                return;
            }
        }
        anonymousClass1956.LIZ(Boolean.TRUE);
    }

    public static final void onChanged$79(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((com.ss.android.ugc.aweme.dito.plugin.DitoTempoPlugin) aObjectS168S0100000_31.l0).LJIILL()) {
            ((com.ss.android.ugc.aweme.dito.plugin.DitoTempoPlugin) aObjectS168S0100000_31.l0).LIZ().LJJJJZ(1, com.ss.android.ugc.aweme.dito.plugin.DitoTempoPlugin.f).removeObserver(aObjectS168S0100000_31);
        }
    }

    public static final void onChanged$8(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((C929260aBF) obj).LIZ) {
            ((BaseVHPresenter) aObjectS168S0100000_31.l0).getClass();
        } else {
            ((BaseVHPresenter) aObjectS168S0100000_31.l0).getClass();
        }
    }

    public static final void onChanged$83(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        String str = (String) obj;
        C1502230p5O c1502230p5O = new C1502230p5O();
        if (str == null) {
            str = "";
        }
        c1502230p5O.LIZ(str, (C20836016Yp) aObjectS168S0100000_31.l0);
    }

    public static final void onChanged$84(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1567810qnA c1567810qnA;
        IJsAppDownloadManager iJsAppDownloadManager;
        if (((Boolean) obj).booleanValue() && (c1567810qnA = ((C1568580qoP) aObjectS168S0100000_31.l0).LIZ) != null && (iJsAppDownloadManager = c1567810qnA.LJII) != null) {
            iJsAppDownloadManager.onDestroy();
        }
    }

    public static final void onChanged$85(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1573160qvn c1573160qvn = (C1573160qvn) aObjectS168S0100000_31.l0;
        C1572910qvO c1572910qvO = c1573160qvn.LIZLLL;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("hideContent", null));
        }
        c1573160qvn.LJIIIIZZ = false;
    }

    public static final void onChanged$86(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1573160qvn c1573160qvn = (C1573160qvn) aObjectS168S0100000_31.l0;
        C1572910qvO c1572910qvO = c1573160qvn.LIZLLL;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            qArchLiveData.setValue(new Pair<>("showContent", null));
        }
        c1573160qvn.LJIIIIZZ = true;
        c1573160qvn.LIZ();
    }

    public static final void onChanged$1(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInteractionObserver: ");
        sb.append(bool);
        sb.append(", ");
        sb.append(((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).b0("showInteractionObserver");
        } else {
            ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).Y();
        }
    }

    public static final void onChanged$14(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        if (((Boolean) obj).booleanValue()) {
            C1572910qvO c1572910qvO = ((FullScreenCardPresenter) aObjectS168S0100000_31.l0).LIZLLL;
            if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.c) != null) {
                qArchLiveData2.setValue(null);
                return;
            }
            return;
        }
        C1572910qvO c1572910qvO2 = ((FullScreenCardPresenter) aObjectS168S0100000_31.l0).LIZLLL;
        if (c1572910qvO2 != null && (qArchLiveData = c1572910qvO2.b) != null) {
            qArchLiveData.setValue(null);
        }
        ((FullScreenCardPresenter) aObjectS168S0100000_31.l0).LJFF = false;
    }

    public static final void onChanged$20(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        if (((C21401518iQ) obj).LIZ && ((c1673740tY1 = ((MixCardPresenter) aObjectS168S0100000_31.l0).c) == null || (c1673830tYA = c1673740tY1.l) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE))) {
            ((MixCardPresenter) aObjectS168S0100000_31.l0).getView().setVisibility(4);
        } else {
            ((MixCardPresenter) aObjectS168S0100000_31.l0).getView().setVisibility(0);
        }
    }

    public static final void onChanged$23(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            IKitViewService iKitViewService = ((MixCardPresenter) aObjectS168S0100000_31.l0).j;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("onPlayResumeEvent", null);
                return;
            }
            return;
        }
        IKitViewService iKitViewService2 = ((MixCardPresenter) aObjectS168S0100000_31.l0).j;
        if (iKitViewService2 == null) {
            return;
        }
        iKitViewService2.sendEvent("onPlayPauseEvent", null);
    }

    public static final void onChanged$25(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            IKitViewService iKitViewService = ((MixCardPresenter) aObjectS168S0100000_31.l0).j;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("interactiveLpReback", null);
                return;
            }
            return;
        }
        IKitViewService iKitViewService2 = ((MixCardPresenter) aObjectS168S0100000_31.l0).j;
        if (iKitViewService2 == null) {
            return;
        }
        iKitViewService2.sendEvent("onPauseEvent", null);
    }

    public static final void onChanged$27(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1572910qvO c1572910qvO;
        Integer num = (Integer) obj;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        mixCardPresenter.getClass();
        if (iIntValue != 1) {
            if (iIntValue == 3 && (c1572910qvO = mixCardPresenter.a) != null && c1572910qvO.w) {
                mixCardPresenter.k = System.currentTimeMillis();
                return;
            }
            return;
        }
        mixCardPresenter.k = System.currentTimeMillis();
    }

    public static final void onChanged$30(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        C1573010qvY c1573010qvY = (C1573010qvY) aObjectS168S0100000_31.l0;
        C1572910qvO c1572910qvO2 = c1573010qvY.LIZIZ;
        if (c1572910qvO2 != null && (qArchLiveData2 = c1572910qvO2.h) != null) {
            qArchLiveData2.setValue(new Pair<>("showContent", null));
        }
        c1573010qvY.LJ = true;
        if (c1573010qvY.LIZ.getVisibility() == 0 && (c1572910qvO = c1573010qvY.LIZIZ) != null && (qArchLiveData = c1572910qvO.u) != null) {
            qArchLiveData.setValue(null);
        }
    }

    public static final void onChanged$44(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ILokiBus iLokiBusLIZ;
        Integer num = (Integer) obj;
        C191Z c191zLIZIZ = ((InterfaceC1673490tXc) aObjectS168S0100000_31.l0).LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            JSONObject jSONObject = new JSONObject();
            Intrinsics.checkNotNull(num);
            iLokiBusLIZ.LJ("slidesVideoEndedEvent", jSONObject.put("index", num.intValue()));
        }
    }

    public static final void onChanged$45(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        ILokiBus iLokiBusLIZ;
        C1673100tWz model = (C1673100tWz) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        C191Z c191zLIZIZ = ((InterfaceC1673490tXc) aObjectS168S0100000_31.l0).LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LJ("onPageChangeEvent", model.LIZIZ());
        }
    }

    public static final void onChanged$46(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        if (((Boolean) obj).booleanValue()) {
            C1572520qul c1572520qul = ((AdCNYPendantMigratorController) aObjectS168S0100000_31.l0).U;
            if (c1572520qul != null && (qArchLiveData2 = c1572520qul.a) != null) {
                qArchLiveData2.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        C1572520qul c1572520qul2 = ((AdCNYPendantMigratorController) aObjectS168S0100000_31.l0).U;
        if (c1572520qul2 == null || (qArchLiveData = c1572520qul2.a) == null) {
            return;
        }
        qArchLiveData.setValue(Boolean.FALSE);
    }

    public static final void onChanged$47(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AdCNYPendantMigratorController adCNYPendantMigratorController = (AdCNYPendantMigratorController) aObjectS168S0100000_31.l0;
        adCNYPendantMigratorController.W = true;
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && CommonAdDataBaseUtils.LJJJ(adCNYPendantMigratorController.a.getAweme()) && !adCNYPendantMigratorController.f9161X) {
            adCNYPendantMigratorController.LJLILLLLZI();
        }
    }

    public static final void onChanged$5(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BaseVHPresenter baseVHPresenter = (BaseVHPresenter) aObjectS168S0100000_31.l0;
            if (!baseVHPresenter.c) {
                baseVHPresenter.T();
                baseVHPresenter.c = true;
                return;
            }
            return;
        }
        BaseVHPresenter baseVHPresenter2 = (BaseVHPresenter) aObjectS168S0100000_31.l0;
        if (!baseVHPresenter2.c) {
            return;
        }
        baseVHPresenter2.V();
        baseVHPresenter2.c = false;
    }

    public static final void onChanged$55(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        JSONObject jSONObject;
        C1573140qvl c1573140qvl = (C1573140qvl) obj;
        String componentId = ((BaseMixCardMigratorController) aObjectS168S0100000_31.l0).LJJLJ();
        c1573140qvl.getClass();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (Intrinsics.areEqual(c1573140qvl.LIZIZ, componentId)) {
            Object obj2 = c1573140qvl.LIZ;
            if ((obj2 instanceof JSONObject) && (jSONObject = (JSONObject) obj2) != null) {
                ((BaseMixCardMigratorController) aObjectS168S0100000_31.l0).LJJLIIIJLLLLLLLZ(jSONObject);
            }
        }
    }

    public static final void onChanged$58(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).LJJLIIIJL();
            ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).E = true;
        } else {
            ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).LJJLIIIJLJLI();
            ((AdFullScreenCardComponent) aObjectS168S0100000_31.l0).E = false;
        }
    }

    public static final void onChanged$60(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Boolean bool = (Boolean) obj;
        AdMixCardComponent adMixCardComponent = (AdMixCardComponent) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        adMixCardComponent.getClass();
        if (!zBooleanValue) {
            adMixCardComponent.LJJLIL(new int[]{0, -adMixCardComponent.T});
        }
    }

    public static final void onChanged$63(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        VideoItemParams value;
        QLiveData<VideoItemParams> qLiveData;
        AdMixCardComponent adMixCardComponent = (AdMixCardComponent) aObjectS168S0100000_31.l0;
        C1572910qvO c1572910qvO = adMixCardComponent.A;
        if (c1572910qvO != null) {
            adMixCardComponent.LJJZZI(c1572910qvO, (View) adMixCardComponent.F.getValue());
        }
        Aweme awemeLJJLIIIJLJLI = adMixCardComponent.LJJLIIIJLJLI();
        String eventType = adMixCardComponent.a.getEventType();
        FeedItemFragmentVM feedItemFragmentVM = adMixCardComponent.K;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        C1678560tfn.LIZ("mp_show", awemeLJJLIIIJLJLI, eventType, value);
    }

    public static final void onChanged$65(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<C967003jV> qArchLiveData;
        QArchLiveData<C967003jV> qArchLiveData2;
        if (((C192F) obj).LIZ) {
            C1572910qvO c1572910qvO = ((AdMixCardComponent) aObjectS168S0100000_31.l0).A;
            if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.f) != null) {
                qArchLiveData2.setValue(new C967003jV());
                return;
            }
            return;
        }
        C1572910qvO c1572910qvO2 = ((AdMixCardComponent) aObjectS168S0100000_31.l0).A;
        if (c1572910qvO2 == null || (qArchLiveData = c1572910qvO2.g) == null) {
            return;
        }
        qArchLiveData.setValue(new C967003jV());
    }

    public static final void onChanged$67(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Boolean bool = (Boolean) obj;
        BaseLynxCardComponent baseLynxCardComponent = (BaseLynxCardComponent) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        C1572910qvO c1572910qvO = baseLynxCardComponent.A;
        if (c1572910qvO != null) {
            if (zBooleanValue) {
                c1572910qvO.b.setValue(4);
            } else {
                c1572910qvO.c.setValue(3);
            }
        }
    }

    public static final void onChanged$69(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1573230qvu c1573230qvu = (C1573230qvu) aObjectS168S0100000_31.l0;
        c1573230qvu.E = true;
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && CommonAdDataBaseUtils.LJJJ(c1573230qvu.a.getAweme()) && !c1573230qvu.F) {
            c1573230qvu.LJJLIIIJL();
        }
    }

    public static final void onChanged$88(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            AbstractC1573420qwD abstractC1573420qwD = (AbstractC1573420qwD) aObjectS168S0100000_31.l0;
            Function0 function0 = abstractC1573420qwD.LIZIZ;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modelFactory");
                function0 = null;
            }
            abstractC1573420qwD.LJ = (T) function0.invoke();
            abstractC1573420qwD.LIZJ();
            return;
        }
        ((AbstractC1573420qwD) aObjectS168S0100000_31.l0).LIZLLL();
    }

    public static final void onChanged$17(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AwemeRawAd awemeRawAd;
        Object obj2;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        C1572890qvM c1572890qvM = mixCardPresenter.s;
        if (c1572890qvM != null) {
            Pair[] pairArr = new Pair[1];
            if (obj == null) {
                obj2 = "null";
            } else {
                obj2 = obj;
            }
            pairArr[0] = TuplesKt.to("type", obj2);
            c1572890qvM.LIZ("show_component", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        if (obj != null && !Intrinsics.areEqual(obj, (Object) 1)) {
            if (Intrinsics.areEqual(obj, (Object) 3)) {
                if (!mixCardPresenter.h) {
                    C21426618mT.LIZ("面板样式", "初始化面板逻辑（加载并展示）");
                    mixCardPresenter.W();
                    mixCardPresenter.h = true;
                }
            } else {
                return;
            }
        } else {
            C21426618mT.LIZ("面板样式", "初始化面板逻辑（加载并展示）");
            if (!mixCardPresenter.h) {
                mixCardPresenter.W();
                mixCardPresenter.h = true;
            }
        }
        mixCardPresenter.getView().setVisibility(0);
        C21426618mT.LIZ("面板样式", "展示面板");
        Lazy lazy = ComponentTraceHelper.LIZ;
        C1566260qkf c1566260qkf = mixCardPresenter.e;
        if (c1566260qkf != null) {
            awemeRawAd = c1566260qkf.s;
        } else {
            awemeRawAd = null;
        }
        ComponentTraceHelper.LJI(awemeRawAd, AdFeedComponentEnum.MixCard, 4);
    }

    public static final void onChanged$24(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        C1572890qvM c1572890qvM = mixCardPresenter.s;
        if (c1572890qvM != null) {
            c1572890qvM.LIZ("reach_button_show_time", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", Integer.valueOf(mixCardPresenter.i))));
        }
        AwemeRawAd awemeRawAd = null;
        if (mixCardPresenter.i != 1) {
            C21426618mT.LIZ("面板样式", "兜底检查：面板展示成功");
            Lazy lazy = ComponentTraceHelper.LIZ;
            C1566260qkf c1566260qkf = mixCardPresenter.e;
            if (c1566260qkf != null) {
                awemeRawAd = c1566260qkf.s;
            }
            ComponentTraceHelper.LJI(awemeRawAd, AdFeedComponentEnum.MixCard, 5);
            return;
        }
        mixCardPresenter.i = 2;
        if (mixCardPresenter.j == null) {
            mixCardPresenter.T(0);
            return;
        }
        mixCardPresenter.T(1);
        C21426618mT.LIZ("面板样式", "兜底检查：面板展示失败，执行fallback逻辑");
        Lazy lazy2 = ComponentTraceHelper.LIZ;
        C1566260qkf c1566260qkf2 = mixCardPresenter.e;
        if (c1566260qkf2 != null) {
            awemeRawAd = c1566260qkf2.s;
        }
        ComponentTraceHelper.LJI(awemeRawAd, AdFeedComponentEnum.MixCard, 6);
    }

    public static final void onChanged$36(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData qArchLiveData;
        QArchLiveData qArchLiveData2;
        Boolean bool = (Boolean) obj;
        C934530aJk c934530aJk = ((WebMaskPresenter) aObjectS168S0100000_31.l0).i;
        if (c934530aJk != null) {
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            if (c934530aJk.LIZLLL != zBooleanValue) {
                c934530aJk.LIZLLL = zBooleanValue;
                c934530aJk.LIZJ("adtrace_bind", null);
                c934530aJk.LIZJ("adtrace_select", null);
            }
        }
        if (bool.booleanValue()) {
            ((WebMaskPresenter) aObjectS168S0100000_31.l0).V();
            WebMaskPresenter webMaskPresenter = (WebMaskPresenter) aObjectS168S0100000_31.l0;
            webMaskPresenter.l = 0;
            webMaskPresenter.k = -1;
            webMaskPresenter.f8512m = false;
            C21401018iL c21401018iL = (C21401018iL) webMaskPresenter.d.getValue();
            if (c21401018iL != null && (qArchLiveData2 = c21401018iL.c) != null) {
                WebMaskPresenter webMaskPresenter2 = (WebMaskPresenter) aObjectS168S0100000_31.l0;
                qArchLiveData2.observe(webMaskPresenter2.a, webMaskPresenter2.p);
                return;
            }
            return;
        }
        C21401018iL c21401018iL2 = (C21401018iL) ((WebMaskPresenter) aObjectS168S0100000_31.l0).d.getValue();
        if (c21401018iL2 != null && (qArchLiveData = c21401018iL2.c) != null) {
            qArchLiveData.removeObserver(((WebMaskPresenter) aObjectS168S0100000_31.l0).p);
        }
        ((WebMaskPresenter) aObjectS168S0100000_31.l0).U("select");
    }

    public static final void onChanged$39(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        JSONObject params = (JSONObject) obj;
        AdPlayableTurnaroundComponent adPlayableTurnaroundComponent = (AdPlayableTurnaroundComponent) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(params);
        adPlayableTurnaroundComponent.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        C1673740tY1 c1673740tY1 = adPlayableTurnaroundComponent.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) {
            adPlayableTurnaroundComponent.H = params;
            C21395318hQ c21395318hQ = adPlayableTurnaroundComponent.A;
            if (c21395318hQ != null && (qArchLiveData2 = c21395318hQ.c) != null) {
                qArchLiveData2.setValue(null);
            }
            C21395318hQ c21395318hQ2 = adPlayableTurnaroundComponent.A;
            if (c21395318hQ2 != null && (qArchLiveData = c21395318hQ2.a) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
        }
    }

    public static final void onChanged$40(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) throws JSONException {
        FollowStatus followStatus = (FollowStatus) obj;
        AsyncLokiComponent asyncLokiComponent = (AsyncLokiComponent) aObjectS168S0100000_31.l0;
        if (followStatus.getSecUserId() != null) {
            Lazy lazy = FollowModelHelper.LIZ;
            String secUserId = followStatus.getSecUserId();
            Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
            FollowModelHelper.LIZIZ(followStatus.getFollowStatus(), secUserId);
            int followStatus2 = followStatus.getFollowStatus();
            asyncLokiComponent.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("follow_status", followStatus2);
                asyncLokiComponent.LJLIIIL("videoFollowStatusUpdate", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.asy10", "senfolstacha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void onChanged$41(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) throws JSONException {
        ILokiBus iLokiBusLIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        LokiComponent lokiComponent = (LokiComponent) aObjectS168S0100000_31.l0;
        if (followStatus.getSecUserId() != null) {
            Lazy lazy = FollowModelHelper.LIZ;
            String secUserId = followStatus.getSecUserId();
            Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
            FollowModelHelper.LIZIZ(followStatus.getFollowStatus(), secUserId);
            int followStatus2 = followStatus.getFollowStatus();
            lokiComponent.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("follow_status", followStatus2);
                C191Z c191z = lokiComponent.B;
                if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                    iLokiBusLIZ.LJ("videoFollowStatusUpdate", jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.lok1", "senfolstacha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void onChanged$43(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Pair pair = (Pair) obj;
        C1558740qYX c1558740qYX = (C1558740qYX) ((LinkedHashMap) ((LokiSlidesPlayProgressMethod) aObjectS168S0100000_31.l0).LIZLLL).get(pair.getFirst());
        if (c1558740qYX != null) {
            long jLongValue = ((Number) pair.getSecond()).longValue();
            if (jLongValue < c1558740qYX.LIZLLL) {
                long[] jArr = c1558740qYX.LIZIZ;
                int length = jArr.length;
                for (int i = 0; i < length; i++) {
                    long j = jArr[i];
                    if (j < 0) {
                        jArr[i] = -j;
                    }
                }
            }
            c1558740qYX.LIZLLL = jLongValue;
            int length2 = c1558740qYX.LIZIZ.length;
            for (int i2 = 0; i2 < length2; i2++) {
                long[] jArr2 = c1558740qYX.LIZIZ;
                long j2 = jArr2[i2];
                if (1 <= j2 && j2 <= jLongValue) {
                    jArr2[i2] = -j2;
                    c1558740qYX.LIZJ.invoke(Integer.valueOf(c1558740qYX.LIZ), Long.valueOf(j2));
                }
            }
        }
    }

    public static final void onChanged$56(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Pair pair = (Pair) obj;
        C1558760qYZ c1558760qYZ = (C1558760qYZ) ((LinkedHashMap) ((SlidesPlayProgressMethod) aObjectS168S0100000_31.l0).d).get(pair.getFirst());
        if (c1558760qYZ != null) {
            long jLongValue = ((Number) pair.getSecond()).longValue();
            if (jLongValue < c1558760qYZ.LIZLLL) {
                long[] jArr = c1558760qYZ.LIZIZ;
                int length = jArr.length;
                for (int i = 0; i < length; i++) {
                    long j = jArr[i];
                    if (j < 0) {
                        jArr[i] = -j;
                    }
                }
            }
            c1558760qYZ.LIZLLL = jLongValue;
            int length2 = c1558760qYZ.LIZIZ.length;
            for (int i2 = 0; i2 < length2; i2++) {
                long[] jArr2 = c1558760qYZ.LIZIZ;
                long j2 = jArr2[i2];
                if (1 <= j2 && j2 <= jLongValue) {
                    jArr2[i2] = -j2;
                    c1558760qYZ.LIZJ.invoke(Integer.valueOf(c1558760qYZ.LIZ), Long.valueOf(j2));
                }
            }
        }
    }

    public static final void onChanged$68(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        Boolean bool = (Boolean) obj;
        C1572910qvO c1572910qvO = ((C1573230qvu) aObjectS168S0100000_31.l0).B;
        if (c1572910qvO != null) {
            if (bool.booleanValue()) {
                c1572910qvO.b.setValue(4);
                C1572520qul c1572520qul = ((C1573230qvu) aObjectS168S0100000_31.l0).C;
                if (c1572520qul != null && (qArchLiveData2 = c1572520qul.a) != null) {
                    qArchLiveData2.setValue(Boolean.FALSE);
                    return;
                }
                return;
            }
            c1572910qvO.c.setValue(3);
            C1572520qul c1572520qul2 = ((C1573230qvu) aObjectS168S0100000_31.l0).C;
            if (c1572520qul2 == null || (qArchLiveData = c1572520qul2.a) == null) {
                return;
            }
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$87(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        JSONObject jSONObject;
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        QArchLiveData<Integer> qArchLiveData4;
        Object obj2 = ((C1573140qvl) obj).LIZ;
        if ((obj2 instanceof JSONObject) && (jSONObject = (JSONObject) obj2) != null) {
            int iOptInt = jSONObject.optInt("status");
            jSONObject.optInt("type");
            jSONObject.optString("form_type");
            C1573160qvn c1573160qvn = (C1573160qvn) aObjectS168S0100000_31.l0;
            C1572910qvO c1572910qvO = c1573160qvn.LIZLLL;
            if (c1572910qvO != null && (qArchLiveData4 = c1572910qvO.l) != null) {
                qArchLiveData4.setValue(Integer.valueOf(iOptInt));
            }
            if (iOptInt == 1) {
                c1573160qvn.LIZIZ.invoke(Boolean.TRUE);
                C1572910qvO c1572910qvO2 = c1573160qvn.LIZLLL;
                if (c1572910qvO2 != null && (qArchLiveData3 = c1572910qvO2.k) != null) {
                    qArchLiveData3.setValue(0);
                }
                if (c1573160qvn.LJIIIIZZ) {
                    C1572910qvO c1572910qvO3 = c1573160qvn.LIZLLL;
                    if (c1572910qvO3 != null && (qArchLiveData2 = c1572910qvO3.h) != null) {
                        qArchLiveData2.setValue(new Pair<>("showContent", null));
                    }
                    c1573160qvn.LJIIIIZZ = true;
                    c1573160qvn.LIZ();
                    c1573160qvn.LIZ();
                    return;
                }
                return;
            }
            C1572910qvO c1572910qvO4 = c1573160qvn.LIZLLL;
            if (c1572910qvO4 == null || (qArchLiveData = c1572910qvO4.q) == null) {
                return;
            }
            qArchLiveData.setValue("template render fail");
        }
    }

    public static final void onChanged$9(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) throws JSONException {
        ILokiBus iLokiBusLIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        C1573520qwN c1573520qwN = (C1573520qwN) aObjectS168S0100000_31.l0;
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = followStatus.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(followStatus.getFollowStatus(), secUserId);
        int followStatus2 = followStatus.getFollowStatus();
        c1573520qwN.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("follow_status", followStatus2);
            C191Z c191z = c1573520qwN.LIZJ;
            if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                iLokiBusLIZ.LJ("videoFollowStatusUpdate", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.pr.del.qpo1", "senfolstacha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onChanged$0(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AdLynxContainerModel adLynxContainerModel;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 7) {
            C1566240qkd c1566240qkd = (C1566240qkd) ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).b;
            if (c1566240qkd != null && (adLynxContainerModel = c1566240qkd.e) != null && adLynxContainerModel.getLynxType() == 16) {
                return;
            }
            AdHybridInteractionPresenter adHybridInteractionPresenter = (AdHybridInteractionPresenter) aObjectS168S0100000_31.l0;
            QmiHandler.removeCallbacks2(adHybridInteractionPresenter.j, adHybridInteractionPresenter.x);
            ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).x.run();
            return;
        }
        if (num == null) {
            return;
        }
        if (num.intValue() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderReady: ");
            sb.append(((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).hashCode());
            AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb));
            ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).a0();
            return;
        }
        if (num.intValue() != 4) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPlayComplete: ");
        sb2.append(((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).hashCode());
        AdALogHelper.LIZIZ("AdHybridInteraction", StringBuilderCache.release(sb2));
        if (((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).Z()) {
            return;
        }
        ((AdHybridInteractionPresenter) aObjectS168S0100000_31.l0).Y();
    }

    public static final void onChanged$31(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AdLynxContainerModel adLynxContainerModel;
        String templateUrl;
        String str;
        C1566190qkY c1566190qkY;
        C1566250qke c1566250qke;
        String str2;
        C1566190qkY c1566190qkY2;
        C1566250qke c1566250qke2;
        final C1566130qkS c1566130qkS = (C1566130qkS) aObjectS168S0100000_31.l0;
        C1566260qkf c1566260qkf = c1566130qkS.LIZIZ;
        if (c1566260qkf != null && (adLynxContainerModel = c1566260qkf.i) != null && (templateUrl = adLynxContainerModel.getTemplateUrl()) != null) {
            FeedAdLynxOptScene feedAdLynxOptScene = FeedAdLynxOptScene.AD_RIFLE_MIX_CARD;
            C1552850qP2 c1552850qP2 = new C1552850qP2(templateUrl, null, feedAdLynxOptScene);
            c1552850qP2.LIZLLL();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            final FrameLayout frameLayout = new FrameLayout(c1566130qkS.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackground(new ColorDrawable(0));
            frameLayout.setVisibility(8);
            frameLayout.setId(R.id.l4a);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.InteractivePresenter.loadInteractiveAnimation()");
            c1566130qkS.LJIIIZ = frameLayout;
            Map<String, ? extends Object> mapLIZJ = C1570630qri.LIZJ(c1566130qkS.LIZIZ, null, null);
            mapLIZJ.put("isAnimationContainer", 1);
            C1566260qkf c1566260qkf2 = c1566130qkS.LIZIZ;
            String str3 = "";
            if (c1566260qkf2 == null || (c1566190qkY2 = c1566260qkf2.g) == null || (c1566250qke2 = c1566190qkY2.LIZ) == null || (str = c1566250qke2.LIZJ) == null) {
                str = "";
            }
            mapLIZJ.put("creative_id", str);
            C1566260qkf c1566260qkf3 = c1566130qkS.LIZIZ;
            if (c1566260qkf3 != null && (c1566190qkY = c1566260qkf3.g) != null && (c1566250qke = c1566190qkY.LIZ) != null && (str2 = c1566250qke.LIZLLL) != null) {
                str3 = str2;
            }
            mapLIZJ.put("log_extra", str3);
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(templateUrl, new ContainerViewStrategy() { // from class: X.0qkG
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return true;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return frameLayout;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    return new ViewGroup.LayoutParams(-1, -1);
                }
            });
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qkH
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    c1566130qkS.LJIIJJI = AnimationContainerLoadStatus.LOADING;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    c1566130qkS.LJIIJJI = AnimationContainerLoadStatus.FAILED;
                }
            });
            rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qkI
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadSuccess(IKitViewService iKitViewService) {
                    c1566130qkS.LJIIJJI = AnimationContainerLoadStatus.SUCCESS;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                public final void onLoadFailed(IKitViewService iKitViewService, String str4) {
                    c1566130qkS.LJIIJJI = AnimationContainerLoadStatus.FAILED;
                }
            });
            rifleLoaderBuilderWith.lynxGlobalPropsMap(mapLIZJ);
            rifleLoaderBuilderWith.params(bundleLIZIZ);
            rifleLoaderBuilderWith.LJJIZ = C1550810qLk.LIZ(templateUrl, feedAdLynxOptScene);
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
            c1566130qkS.LJIIJ = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$37(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C21401018iL c21401018iL;
        MutableLiveData<Long> mutableLiveData;
        Long value;
        QArchLiveData qArchLiveData;
        Long l;
        int preloadBeforeVideoEnd;
        CardStruct cardStruct;
        WebMaskPresenter webMaskPresenter = (WebMaskPresenter) aObjectS168S0100000_31.l0;
        if (webMaskPresenter.l == 0 && (c21401018iL = (C21401018iL) webMaskPresenter.d.getValue()) != null && (mutableLiveData = c21401018iL.b) != null && (value = mutableLiveData.getValue()) != null) {
            long jLongValue = value.longValue();
            C21401018iL c21401018iL2 = (C21401018iL) webMaskPresenter.d.getValue();
            if (c21401018iL2 != null && (qArchLiveData = c21401018iL2.c) != null && (l = (Long) qArchLiveData.getValue()) != null) {
                long jLongValue2 = l.longValue();
                C1566930qlk c1566930qlk = webMaskPresenter.b;
                if (c1566930qlk == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("model");
                    c1566930qlk = null;
                }
                if ((c1566930qlk instanceof C1566930qlk) && c1566930qlk.c && (cardStruct = c1566930qlk.i.get("5")) != null) {
                    preloadBeforeVideoEnd = cardStruct.getPreloadBeforeVideoEnd();
                } else {
                    preloadBeforeVideoEnd = -1;
                }
                long j = jLongValue - jLongValue2;
                QmiHandler.removeCallbacks2((Handler) webMaskPresenter.c.getValue(), webMaskPresenter.r);
                long j2 = preloadBeforeVideoEnd;
                if (j <= j2) {
                    ((Handler) webMaskPresenter.c.getValue()).post(webMaskPresenter.r);
                } else {
                    ((Handler) webMaskPresenter.c.getValue()).postDelayed(webMaskPresenter.r, j - j2);
                }
            }
        }
    }

    public static final void onChanged$78(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1573630qwY c1573630qwY = (C1573630qwY) obj;
        C195B c195b = (C195B) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(c1573630qwY);
        c195b.getClass();
        c1573630qwY.getClass();
        int i = c1573630qwY.LIZ;
        String str = "compliance";
        if (i != 1) {
            if (i == 2) {
                c195b.LJIILLIIL("otherclick", "compliance");
                C195J c195j = c195b.e;
                if (c195j != null && (c1673830tYA2 = c195j.o) != null) {
                    c1673830tYA2.setValue(Boolean.FALSE);
                    return;
                }
                return;
            }
            return;
        }
        int i2 = c1573630qwY.LIZIZ;
        if (i2 == 2) {
            int i3 = c1573630qwY.LIZJ;
            if (i3 != 1) {
                if (i3 != 2) {
                    return;
                } else {
                    str = "button";
                }
            }
            AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
            if (anonymousClass1939LIZ != null) {
                Context mContext = c195b.a;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                anonymousClass1939LIZ.LJIIZILJ(mContext, c195b.b, str);
            }
        } else if (i2 == 79) {
            int i4 = c1573630qwY.LIZJ;
            if (i4 != 1) {
                if (i4 != 2) {
                    return;
                } else {
                    str = "button";
                }
            }
            AnonymousClass1939 anonymousClass1939LIZ2 = AdCardDependManager.LIZIZ.LIZ();
            if (anonymousClass1939LIZ2 != null) {
                Context mContext2 = c195b.a;
                Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
                anonymousClass1939LIZ2.LJIJJ(mContext2, c195b.b, str);
            }
        }
        int i5 = c1573630qwY.LIZIZ;
        AnonymousClass1939 anonymousClass1939LIZ3 = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ3 != null) {
            Context mContext3 = c195b.a;
            Intrinsics.checkNotNullExpressionValue(mContext3, "mContext");
            anonymousClass1939LIZ3.LJIIL(mContext3, c195b.b, i5);
        }
        C195J c195j2 = c195b.e;
        if (c195j2 == null || (c1673830tYA = c195j2.o) == null) {
            return;
        }
        c1673830tYA.setValue(Boolean.FALSE);
    }

    public static final void onChanged$80(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Aweme aweme;
        String aid;
        Object objCreateFailure;
        Aweme aweme2;
        String aid2;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            PoiDetailCardModulePresenter poiDetailCardModulePresenter = (PoiDetailCardModulePresenter) aObjectS168S0100000_31.l0;
            if (!poiDetailCardModulePresenter.u) {
                poiDetailCardModulePresenter.u = true;
                poiDetailCardModulePresenter.v = System.currentTimeMillis();
                poiDetailCardModulePresenter.w = false;
                AbstractC1011380cJh abstractC1011380cJh = poiDetailCardModulePresenter.d;
                if (abstractC1011380cJh != null && (aweme2 = abstractC1011380cJh.b) != null && (aid2 = aweme2.getAid()) != null) {
                    C2401111IsM.LIZIZ.LLIFFJFJJ(aid2);
                    return;
                }
                return;
            }
            return;
        }
        PoiDetailCardModulePresenter poiDetailCardModulePresenter2 = (PoiDetailCardModulePresenter) aObjectS168S0100000_31.l0;
        if (!poiDetailCardModulePresenter2.u) {
            return;
        }
        poiDetailCardModulePresenter2.u = false;
        BubblePopupWindow bubblePopupWindow = poiDetailCardModulePresenter2.W;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.poi52", "opagpau", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - poiDetailCardModulePresenter2.v;
        AbstractC1011380cJh abstractC1011380cJh2 = poiDetailCardModulePresenter2.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null && (aid = aweme.getAid()) != null) {
            C2401111IsM.LIZIZ.LLJJJIL(jCurrentTimeMillis, aid, poiDetailCardModulePresenter2.w);
        }
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIL(poiDetailCardModulePresenter2.p, jCurrentTimeMillis, poiDetailCardModulePresenter2.w);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPagePause done. stayTime:");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }

    public static final void onChanged$81(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Aweme aweme;
        String aid;
        Object objCreateFailure;
        Aweme aweme2;
        String aid2;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter = (PoiDetailCardPictureExpModulePresenter) aObjectS168S0100000_31.l0;
            poiDetailCardPictureExpModulePresenter.getClass();
            ThreadUtils.runOnUiThread(new RunnableC1572840qvH(poiDetailCardPictureExpModulePresenter, true));
            if (!poiDetailCardPictureExpModulePresenter.f11717t) {
                poiDetailCardPictureExpModulePresenter.f11717t = true;
                poiDetailCardPictureExpModulePresenter.u = System.currentTimeMillis();
                poiDetailCardPictureExpModulePresenter.v = false;
                AbstractC1011380cJh abstractC1011380cJh = poiDetailCardPictureExpModulePresenter.d;
                if (abstractC1011380cJh != null && (aweme2 = abstractC1011380cJh.b) != null && (aid2 = aweme2.getAid()) != null) {
                    C2401111IsM.LIZIZ.LLIFFJFJJ(aid2);
                    return;
                }
                return;
            }
            return;
        }
        PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter2 = (PoiDetailCardPictureExpModulePresenter) aObjectS168S0100000_31.l0;
        poiDetailCardPictureExpModulePresenter2.getClass();
        ThreadUtils.runOnUiThread(new RunnableC1572840qvH(poiDetailCardPictureExpModulePresenter2, false));
        if (!poiDetailCardPictureExpModulePresenter2.f11717t) {
            return;
        }
        poiDetailCardPictureExpModulePresenter2.f11717t = false;
        BubblePopupWindow bubblePopupWindow = poiDetailCardPictureExpModulePresenter2.T;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.poi30", "opagpau", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - poiDetailCardPictureExpModulePresenter2.u;
        AbstractC1011380cJh abstractC1011380cJh2 = poiDetailCardPictureExpModulePresenter2.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null && (aid = aweme.getAid()) != null) {
            C2401111IsM.LIZIZ.LLJJJIL(jCurrentTimeMillis, aid, poiDetailCardPictureExpModulePresenter2.v);
        }
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIL(poiDetailCardPictureExpModulePresenter2.n, jCurrentTimeMillis, poiDetailCardPictureExpModulePresenter2.v);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPagePause done. stayTime:");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }

    public static final void onChanged$82(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Aweme aweme;
        String aid;
        Object objCreateFailure;
        Aweme aweme2;
        String aid2;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter = (PoiDetailCardVideoModulePresenter) aObjectS168S0100000_31.l0;
            if (!poiDetailCardVideoModulePresenter.o) {
                poiDetailCardVideoModulePresenter.o = true;
                poiDetailCardVideoModulePresenter.p = System.currentTimeMillis();
                poiDetailCardVideoModulePresenter.q = false;
                AbstractC1011380cJh abstractC1011380cJh = poiDetailCardVideoModulePresenter.d;
                if (abstractC1011380cJh != null && (aweme2 = abstractC1011380cJh.b) != null && (aid2 = aweme2.getAid()) != null) {
                    C2401111IsM.LIZIZ.LLIFFJFJJ(aid2);
                    return;
                }
                return;
            }
            return;
        }
        PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter2 = (PoiDetailCardVideoModulePresenter) aObjectS168S0100000_31.l0;
        if (!poiDetailCardVideoModulePresenter2.o) {
            return;
        }
        poiDetailCardVideoModulePresenter2.o = false;
        BubblePopupWindow bubblePopupWindow = poiDetailCardVideoModulePresenter2.G;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.nea.car.poi144", "opagpau", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - poiDetailCardVideoModulePresenter2.p;
        AbstractC1011380cJh abstractC1011380cJh2 = poiDetailCardVideoModulePresenter2.d;
        if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null && (aid = aweme.getAid()) != null) {
            C2401111IsM.LIZIZ.LLJJJIL(jCurrentTimeMillis, aid, poiDetailCardVideoModulePresenter2.q);
        }
        Lazy lazy = MobHelper.LIZ;
        MobHelper.LJIIL(poiDetailCardVideoModulePresenter2.f11721Y, jCurrentTimeMillis, poiDetailCardVideoModulePresenter2.q);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPagePause done. stayTime:");
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }

    public static final void onChanged$15(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        QArchLiveData<Object> qArchLiveData;
        Object obj2;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
        C1572890qvM c1572890qvM = mixCardPresenter.s;
        if (c1572890qvM != null) {
            Pair[] pairArr = new Pair[1];
            if (obj == null) {
                obj2 = "null";
            } else {
                obj2 = obj;
            }
            pairArr[0] = TuplesKt.to("type", obj2);
            c1572890qvM.LIZ("hide_component", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        AwemeRawAd awemeRawAd3 = null;
        if (obj != null && !Intrinsics.areEqual(obj, (Object) 2)) {
            if (!Intrinsics.areEqual(obj, (Object) 4)) {
                return;
            }
        } else {
            C21426618mT.LIZ("面板样式", "销毁面板");
            Lazy lazy = ComponentTraceHelper.LIZ;
            C1566260qkf c1566260qkf = mixCardPresenter.e;
            if (c1566260qkf != null) {
                awemeRawAd = c1566260qkf.s;
            } else {
                awemeRawAd = null;
            }
            ComponentTraceHelper.LJI(awemeRawAd, AdFeedComponentEnum.MixCard, 8);
            ViewGroup viewGroupU = mixCardPresenter.U();
            if (viewGroupU != null && viewGroupU.getVisibility() == 0) {
                mixCardPresenter.a0("othershow_over", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show_time", String.valueOf(mixCardPresenter.V()))));
                C1566130qkS c1566130qkS = mixCardPresenter.v;
                if (c1566130qkS != null) {
                    c1566130qkS.LIZJ("draw_ad", "close", "card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_auto", 0)));
                }
            }
            ViewGroup viewGroupU2 = mixCardPresenter.U();
            if (viewGroupU2 != null) {
                viewGroupU2.setVisibility(8);
            }
            mixCardPresenter.Y();
            C966903jU c966903jU = mixCardPresenter.f8511t;
            if (c966903jU != null) {
                ViewGroup viewGroupU3 = mixCardPresenter.U();
                Iterator it = ((ArrayList) c966903jU.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).cancel();
                }
                ((ArrayList) c966903jU.LIZIZ).clear();
                if (viewGroupU3 != null) {
                    viewGroupU3.setAlpha(1.0f);
                    viewGroupU3.setTranslationX(0.0f);
                }
            }
            mixCardPresenter.f8511t = null;
            mixCardPresenter.h = false;
            mixCardPresenter.i = 1;
            mixCardPresenter.k = -1L;
            C1572910qvO c1572910qvO = mixCardPresenter.a;
            if (c1572910qvO != null && (qArchLiveData = c1572910qvO.p) != null) {
                qArchLiveData.setValue(null);
            }
            C1572890qvM c1572890qvM2 = mixCardPresenter.s;
            if (c1572890qvM2 != null) {
                c1572890qvM2.LIZ("component_release", null);
            }
            Lazy lazy2 = ComponentTraceHelper.LIZ;
            C1566260qkf c1566260qkf2 = mixCardPresenter.e;
            if (c1566260qkf2 != null) {
                awemeRawAd2 = c1566260qkf2.s;
            } else {
                awemeRawAd2 = null;
            }
            ComponentTraceHelper.LJI(awemeRawAd2, AdFeedComponentEnum.MixCard, 9);
        }
        mixCardPresenter.getView().setVisibility(8);
        C21426618mT.LIZ("面板样式", "隐藏面板的端容器");
        Lazy lazy3 = ComponentTraceHelper.LIZ;
        C1566260qkf c1566260qkf3 = mixCardPresenter.e;
        if (c1566260qkf3 != null) {
            awemeRawAd3 = c1566260qkf3.s;
        }
        ComponentTraceHelper.LJI(awemeRawAd3, AdFeedComponentEnum.MixCard, 7);
    }

    public static final void onChanged$28(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        boolean zIsFastSlideBind;
        Long creativeId;
        AdLynxContainerModel adLynxContainerModel;
        AwemeRawAd awemeRawAd;
        Function0<Integer> function0;
        QArchLiveData<Object> qArchLiveData;
        AdLynxContainerModel adLynxContainerModel2;
        AwemeRawAd awemeRawAd2;
        AdFeedUIControlVM adFeedUIControlVM;
        C1673830tYA<C21401518iQ> c1673830tYA;
        C21401518iQ value;
        C1673740tY1 c1673740tY1;
        AdLynxContainerModel adLynxContainerModel3;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C20288214Jx> c1673830tYA3;
        C1572950qvS c1572950qvS = (C1572950qvS) obj;
        if (c1572950qvS.LIZ == 2) {
            MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS168S0100000_31.l0;
            Intrinsics.checkNotNull(c1572950qvS);
            mixCardPresenter.getClass();
            Function1<Integer, Unit> function1 = c1572950qvS.LIZJ;
            boolean z = c1572950qvS.LIZIZ;
            C1573050qvc c1573050qvc = mixCardPresenter.P;
            if (c1573050qvc != null && (c1673830tYA3 = c1573050qvc.a) != null) {
                c1673830tYA3.setValue(new C20288214Jx("MixCard", ""));
            }
            int iPx2dip = 0;
            int showButtonSeconds = -1;
            if (!((C959500ay1) AdMixCardFallbackOptAB.LIZIZ.getValue()).LIZ() && (adFeedUIControlVM = mixCardPresenter.d) != null && (c1673830tYA = adFeedUIControlVM.f) != null && (value = c1673830tYA.getValue()) != null && value.LIZ && ((c1673740tY1 = mixCardPresenter.c) == null || (c1673830tYA2 = c1673740tY1.l) == null || !Intrinsics.areEqual(c1673830tYA2.getValue(), Boolean.TRUE))) {
                C1566260qkf c1566260qkf = mixCardPresenter.e;
                if (c1566260qkf != null && (adLynxContainerModel3 = c1566260qkf.i) != null) {
                    showButtonSeconds = adLynxContainerModel3.getShowButtonSeconds();
                }
                mixCardPresenter.Z(2, showButtonSeconds);
            } else {
                C1572890qvM c1572890qvM = mixCardPresenter.s;
                String templateUrl = null;
                if (c1572890qvM != null) {
                    c1572890qvM.LIZ("adtrace_try_show", null);
                    Lazy lazy = ComponentTraceHelper.LIZ;
                    ComponentTraceHelper.LJIIIIZZ(c1572890qvM.LIZ.s, AdFeedComponentEnum.MixCard, ComponentTraceHelper.CommonProcess.TRY_SHOW, null);
                }
                mixCardPresenter.l = 4;
                mixCardPresenter.f8510m = System.currentTimeMillis() - mixCardPresenter.p;
                if (mixCardPresenter.i != 1) {
                    mixCardPresenter.a0("othershow_timeout", null);
                    Lazy lazy2 = ComponentTraceHelper.LIZ;
                    C1566260qkf c1566260qkf2 = mixCardPresenter.e;
                    if (c1566260qkf2 != null) {
                        awemeRawAd2 = c1566260qkf2.s;
                    } else {
                        awemeRawAd2 = null;
                    }
                    ComponentTraceHelper.LJIIIIZZ(awemeRawAd2, AdFeedComponentEnum.MixCard, ComponentTraceHelper.CommonProcess.SHOW_FAILED, null);
                    iPx2dip = -1;
                } else {
                    mixCardPresenter.i = 3;
                    C1572890qvM c1572890qvM2 = mixCardPresenter.s;
                    if (c1572890qvM2 != null) {
                        c1572890qvM2.LIZJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
                    }
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("show_time", String.valueOf(mixCardPresenter.V()));
                    C1566260qkf c1566260qkf3 = mixCardPresenter.e;
                    if (c1566260qkf3 != null && (adLynxContainerModel2 = c1566260qkf3.i) != null) {
                        zIsFastSlideBind = adLynxContainerModel2.isFastSlideBind();
                    } else {
                        zIsFastSlideBind = false;
                    }
                    pairArr[1] = TuplesKt.to("is_quick_slide", Boolean.valueOf(zIsFastSlideBind));
                    pairArr[2] = TuplesKt.to("is_from_component", 1);
                    pairArr[3] = TuplesKt.to("is_annie", Boolean.TRUE);
                    Map<String, Object> map = MapsKt__MapsKt.mutableMapOf(pairArr);
                    if (mixCardPresenter.w != null) {
                        Intrinsics.checkNotNullParameter(map, "map");
                        map.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "card")));
                    }
                    if (z) {
                        mixCardPresenter.a0("othershow", map);
                    }
                    ViewGroup viewGroupU = mixCardPresenter.U();
                    if (viewGroupU != null) {
                        viewGroupU.setVisibility(0);
                    }
                    C1572910qvO c1572910qvO = mixCardPresenter.a;
                    if (c1572910qvO != null && (qArchLiveData = c1572910qvO.n) != null) {
                        qArchLiveData.setValue(null);
                    }
                    C1566260qkf c1566260qkf4 = mixCardPresenter.e;
                    if (c1566260qkf4 != null && (function0 = c1566260qkf4.v) != null) {
                        iPx2dip = function0.invoke().intValue();
                    }
                    mixCardPresenter.l = 5;
                    mixCardPresenter.f8510m = System.currentTimeMillis() - mixCardPresenter.p;
                    C1566260qkf c1566260qkf5 = mixCardPresenter.e;
                    if (c1566260qkf5 != null && (awemeRawAd = c1566260qkf5.s) != null) {
                        creativeId = awemeRawAd.getCreativeId();
                    } else {
                        creativeId = null;
                    }
                    C1566260qkf c1566260qkf6 = mixCardPresenter.e;
                    if (c1566260qkf6 != null && (adLynxContainerModel = c1566260qkf6.i) != null) {
                        templateUrl = adLynxContainerModel.getTemplateUrl();
                    }
                    C192H.LIZJ(creativeId, "support_area", templateUrl);
                    iPx2dip = UIUtils.px2dip(mixCardPresenter.getQContext().context(), iPx2dip);
                }
            }
            function1.invoke(Integer.valueOf(iPx2dip));
        }
    }

    public static final void onChanged$35(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        MutableLiveData<C1572500quj> mutableLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA;
        MutableLiveData<C1572500quj> mutableLiveData2;
        C1572500quj value;
        if (((C1572500quj) obj).LIZ == 1) {
            final WebMaskPresenter webMaskPresenter = (WebMaskPresenter) aObjectS168S0100000_31.l0;
            C934530aJk c934530aJk = webMaskPresenter.i;
            C1566930qlk c1566930qlk = null;
            if (c934530aJk != null && !c934530aJk.LJFF) {
                c934530aJk.LJFF = true;
                c934530aJk.LIZJ("adtrace_try_show", null);
            }
            AnonymousClass1911 anonymousClass1911 = (AnonymousClass1911) webMaskPresenter.g.getValue();
            if (anonymousClass1911 != null && (mutableLiveData2 = anonymousClass1911.b) != null && (value = mutableLiveData2.getValue()) != null && value.LIZ == 2) {
                C934530aJk c934530aJk2 = webMaskPresenter.i;
                if (c934530aJk2 != null) {
                    c934530aJk2.LIZIZ("already is showing", false);
                    return;
                }
                return;
            }
            if (webMaskPresenter.j == null) {
                C1566930qlk c1566930qlk2 = webMaskPresenter.b;
                if (c1566930qlk2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("model");
                } else {
                    c1566930qlk = c1566930qlk2;
                }
                C1566940qll.LIZ(c1566930qlk, "app_tech_problem");
                C934530aJk c934530aJk3 = webMaskPresenter.i;
                if (c934530aJk3 == null) {
                    return;
                }
                c934530aJk3.LIZIZ("rifle handler is null", false);
                return;
            }
            if (webMaskPresenter.l != 2) {
                C1566930qlk c1566930qlk3 = webMaskPresenter.b;
                if (c1566930qlk3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("model");
                } else {
                    c1566930qlk = c1566930qlk3;
                }
                C1566940qll.LIZ(c1566930qlk, "data_load_fail");
                C934530aJk c934530aJk4 = webMaskPresenter.i;
                if (c934530aJk4 == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load not success, loadStatus = ");
                sb.append(webMaskPresenter.l);
                c934530aJk4.LIZIZ(StringBuilderCache.release(sb), false);
                return;
            }
            if (webMaskPresenter.k != 1) {
                C1566930qlk c1566930qlk4 = webMaskPresenter.b;
                if (c1566930qlk4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("model");
                } else {
                    c1566930qlk = c1566930qlk4;
                }
                C1566940qll.LIZ(c1566930qlk, "load_timeout");
                C934530aJk c934530aJk5 = webMaskPresenter.i;
                if (c934530aJk5 == null) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("card status is not success, cardStatus = ");
                sb2.append(webMaskPresenter.k);
                c934530aJk5.LIZIZ(StringBuilderCache.release(sb2), false);
                return;
            }
            C1673740tY1 c1673740tY1 = (C1673740tY1) webMaskPresenter.e.getValue();
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.q) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE)) {
                C934530aJk c934530aJk6 = webMaskPresenter.i;
                if (c934530aJk6 == null) {
                    return;
                }
                c934530aJk6.LIZIZ("panel is visible", false);
                return;
            }
            C1572540qun c1572540qun = (C1572540qun) webMaskPresenter.f.getValue();
            if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                C934530aJk c934530aJk7 = webMaskPresenter.i;
                if (c934530aJk7 == null) {
                    return;
                }
                c934530aJk7.LIZIZ("light land page is showing", false);
                return;
            }
            C934530aJk c934530aJk8 = webMaskPresenter.i;
            if (c934530aJk8 != null) {
                c934530aJk8.LIZIZ(null, true);
            }
            ((ViewGroup) webMaskPresenter.getQuery().view()).addView(webMaskPresenter.T());
            C08K7 c08k7T = webMaskPresenter.T();
            c08k7T.setVisibility(0);
            c08k7T.setAlpha(0.0f);
            c08k7T.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FC000000"));
            c08k7T.animate().alpha(1.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0qln
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1566930qlk model = webMaskPresenter.b;
                    if (model == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("model");
                        model = null;
                    }
                    Intrinsics.checkNotNullParameter(model, "model");
                    C1566940qll.LIZIZ("othershow", model.q, null);
                    IRifleContainerViewHandler iRifleContainerViewHandler = webMaskPresenter.j;
                    if (iRifleContainerViewHandler != null) {
                        iRifleContainerViewHandler.onEvent("webViewDidShow", null);
                    }
                }
            }).start();
            AnonymousClass1911 anonymousClass19112 = (AnonymousClass1911) webMaskPresenter.g.getValue();
            if (anonymousClass19112 == null || (mutableLiveData = anonymousClass19112.b) == null) {
                return;
            }
            mutableLiveData.setValue(new C1572500quj(2, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, X.0qmR, java.lang.Object] */
    public static final void onChanged$38(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        Context context;
        Aweme aweme;
        AdLynxContainerModel adLynxContainerModelLIZ;
        String templateUrl;
        Bundle bundle;
        View viewLJFF;
        InterfaceC1567420qmX interfaceC1567420qmX;
        C1553870qQg c1553870qQgLIZIZ;
        final AdPhoneNumberHalfPageComponent adPhoneNumberHalfPageComponent = (AdPhoneNumberHalfPageComponent) aObjectS168S0100000_31.l0;
        ((C1567470qmc) adPhoneNumberHalfPageComponent.D.getValue()).LIZ("adtrace_try_show", null);
        InterfaceC1567420qmX interfaceC1567420qmX2 = adPhoneNumberHalfPageComponent.B;
        if (interfaceC1567420qmX2 == null) {
            adPhoneNumberHalfPageComponent.F.add("check initialization params");
            View rootView = adPhoneNumberHalfPageComponent.a.getRootView();
            if (rootView != null && (context = rootView.getContext()) != null && (aweme = adPhoneNumberHalfPageComponent.a.getAweme()) != null && (adLynxContainerModelLIZ = C1567500qmf.LIZ(AwemeRawAdExtensions.LIZIZ(aweme))) != null && (templateUrl = adLynxContainerModelLIZ.getTemplateUrl()) != null) {
                int iLJJLIIIJJIZ = (int) (adPhoneNumberHalfPageComponent.LJJLIIIJJIZ(context) * (1 - adLynxContainerModelLIZ.getPageHeight()));
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ == null || (c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(aweme)) == null || (bundle = c1553870qQgLIZIZ.LIZIZ()) == null) {
                    bundle = new Bundle();
                }
                adPhoneNumberHalfPageComponent.F.add("try init page");
                C1567320qmN c1567320qmN = new C1567320qmN();
                C1567270qmI c1567270qmI = c1567320qmN.LIZ;
                c1567270qmI.LIZ = 2;
                c1567270qmI.LIZLLL = iLJJLIIIJJIZ;
                c1567270qmI.LJ = 1;
                c1567270qmI.LIZIZ = false;
                c1567320qmN.LIZIZ.LIZIZ = templateUrl;
                adPhoneNumberHalfPageComponent.E = c1567320qmN.LIZ();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? c1567360qmR = new C1567360qmR(context, adPhoneNumberHalfPageComponent.E);
                c1567360qmR.LIZJ.getBehaviorListenerList().add(new InterfaceC2282331EEy() { // from class: X.0qmh
                    @Override // X.InterfaceC2282331EEy
                    public final void LIZ(int i) {
                        Context context2;
                        if (i == 4) {
                            View view = (View) adPhoneNumberHalfPageComponent.C.getValue();
                            if (view != null) {
                                context2 = view.getContext();
                            } else {
                                context2 = null;
                            }
                            C1321660kO9.LIZ(context2, (View) adPhoneNumberHalfPageComponent.C.getValue());
                        }
                    }
                });
                ALambdaS109S0400000_31 aLambdaS109S0400000_31 = new ALambdaS109S0400000_31(adPhoneNumberHalfPageComponent, (AdPhoneNumberHalfPageComponent) aweme, (Aweme) bundle, (Bundle) objectRef, (Ref.ObjectRef<C1567360qmR>) 14);
                RifleLoaderBuilder rifleLoaderBuilder = c1567360qmR.LIZJ.getRifleLoaderBuilder();
                if (rifleLoaderBuilder != null) {
                    aLambdaS109S0400000_31.invoke(rifleLoaderBuilder);
                }
                c1567360qmR.LIZJ.setInflateViewPreloadService(new C1EFU() { // from class: X.0qmH
                    @Override // X.C1EFU
                    public final View LIZ(Context context2) {
                        Object objCreateFailure;
                        Activity activity;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        try {
                            if (context2 instanceof Activity) {
                                activity = (Activity) context2;
                            } else {
                                activity = null;
                            }
                            if (activity == null || (objCreateFailure = AdViewPreloadServiceImpl.LJ().LIZLLL(activity, R.layout.__res_0x7f0d44f0, "FeedAd_WebBottomSheetPageView", null, false, 0)) == null) {
                                objCreateFailure = View.inflate(context2, R.layout.__res_0x7f0d44f0, null);
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.hal16.AdPhoneNumberHalfPageComponent$tryInit$2", "inf", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            objCreateFailure = View.inflate(context2, R.layout.__res_0x7f0d44f0, null);
                        }
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrElse(...)");
                        return (View) objCreateFailure;
                    }
                });
                objectRef.element = c1567360qmR;
                Intrinsics.checkNotNull(c1567360qmR);
                C1554190qRC c1554190qRC = new C1554190qRC(context);
                c1554190qRC.LJIIJ = c1567360qmR;
                IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                if (iAdContainerServiceLIZIZ != null && (viewLJFF = iAdContainerServiceLIZIZ.LJFF(c1554190qRC)) != 0) {
                    adPhoneNumberHalfPageComponent.F.add("add view to viewTree");
                    ViewGroup viewGroup = (ViewGroup) adPhoneNumberHalfPageComponent.C.getValue();
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                        viewGroup.addView(viewLJFF);
                        if (viewLJFF instanceof InterfaceC1567420qmX) {
                            interfaceC1567420qmX = (InterfaceC1567420qmX) viewLJFF;
                        } else {
                            interfaceC1567420qmX = null;
                        }
                        adPhoneNumberHalfPageComponent.B = interfaceC1567420qmX;
                    }
                }
            }
            adPhoneNumberHalfPageComponent.a.LJIIIIZZ(2, null).post(new Runnable() { // from class: X.0qmi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1567420qmX interfaceC1567420qmX3 = adPhoneNumberHalfPageComponent.B;
                    if (interfaceC1567420qmX3 != null) {
                        interfaceC1567420qmX3.LIZ();
                    }
                }
            });
            return;
        }
        interfaceC1567420qmX2.show();
    }

    public static final void onChanged$71(AObjectS168S0100000_31 aObjectS168S0100000_31, Object obj) {
        String type;
        String str;
        String openUrl;
        String microAppUrl;
        String strLIZIZ;
        String webUrl;
        String webTitle;
        long jLongValue;
        String logExtra;
        Long groupId;
        Long creativeId;
        String openUrl2;
        Integer num = (Integer) obj;
        AdPhotoControlComponent adPhotoControlComponent = (AdPhotoControlComponent) aObjectS168S0100000_31.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Context context = adPhotoControlComponent.a.getContext();
        if (context != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(adPhotoControlComponent.LJJLIIIJL());
            if (awemeRawAdLIZIZ != null) {
                type = awemeRawAdLIZIZ.getType();
            } else {
                type = null;
            }
            if (TextUtils.equals(type, "app")) {
                switch (iIntValue) {
                    case 67:
                        str = "card_photo";
                        break;
                    case 68:
                        str = "card_name";
                        break;
                    case 69:
                        str = "card_button";
                        break;
                    default:
                        str = "";
                        break;
                }
                if (adPhotoControlComponent.LJJLIIIJL() != null) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(adPhotoControlComponent.LJJLIIIJL());
                    C1554270qRK c1554270qRK = new C1554270qRK();
                    c1554270qRK.LJ(adPhotoControlComponent.LJJLIIIJL());
                    if (awemeRawAdLIZIZ2 != null) {
                        openUrl = awemeRawAdLIZIZ2.getOpenUrl();
                    } else {
                        openUrl = null;
                    }
                    c1554270qRK.LJIJ(openUrl);
                    if (awemeRawAdLIZIZ2 != null) {
                        microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
                    } else {
                        microAppUrl = null;
                    }
                    c1554270qRK.LJIILLIIL(microAppUrl);
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ != null) {
                        if (awemeRawAdLIZIZ2 != null) {
                            openUrl2 = awemeRawAdLIZIZ2.getOpenUrl();
                        } else {
                            openUrl2 = null;
                        }
                        strLIZIZ = interfaceC1572150quALIZ.LIZIZ(openUrl2);
                    } else {
                        strLIZIZ = null;
                    }
                    c1554270qRK.LJIIZILJ(strLIZIZ);
                    if (awemeRawAdLIZIZ2 != null) {
                        webUrl = awemeRawAdLIZIZ2.getWebUrl();
                    } else {
                        webUrl = null;
                    }
                    c1554270qRK.LJJIFFI(webUrl);
                    if (awemeRawAdLIZIZ2 != null) {
                        webTitle = awemeRawAdLIZIZ2.getWebTitle();
                    } else {
                        webTitle = null;
                    }
                    c1554270qRK.LJJI(webTitle);
                    long jLongValue2 = 0;
                    if (awemeRawAdLIZIZ2 != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    c1554270qRK.LJI(jLongValue);
                    if (awemeRawAdLIZIZ2 != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    c1554270qRK.LJIILL(logExtra);
                    if (awemeRawAdLIZIZ2 != null && (groupId = awemeRawAdLIZIZ2.getGroupId()) != null) {
                        jLongValue2 = groupId.longValue();
                    }
                    c1554270qRK.LJIILIIL(jLongValue2);
                    c1554270qRK.LJIL("draw_ad");
                    c1554270qRK.LJIJJLI(str);
                    c1554270qRK.LIZJ(9);
                    ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIJJI(c1554270qRK.LIZ, context).execute();
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ2, "click", null);
                    c19818112ZcLJ.LIZLLL(Long.valueOf(C1672940tWj.LIZ()), "duration");
                    c19818112ZcLJ.LIZJ(Integer.valueOf(C1672940tWj.LIZ), "image_list");
                    c19818112ZcLJ.LIZLLL(str, "refer");
                    c19818112ZcLJ.LJIIIZ();
                    return;
                }
                return;
            }
            C196Y.LIZIZ.LIZLLL(context, adPhotoControlComponent.LJJLIIIJL(), adPhotoControlComponent.a.LIZLLL(), iIntValue, adPhotoControlComponent.a.LJ());
        }
    }
}
