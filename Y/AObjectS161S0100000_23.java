package Y;

import X.AbstractC1018640cVP;
import X.AbstractC21647719h2;
import X.AbstractC999230c06;
import X.C098S;
import X.C09BC;
import X.C0GAP;
import X.C1001030c30;
import X.C1002310c54;
import X.C1002590c5W;
import X.C1006140cBF;
import X.C1007230cD0;
import X.C1008610cFE;
import X.C1009170cG8;
import X.C1009220cGD;
import X.C1009230cGE;
import X.C1009400cGV;
import X.C1013300cMn;
import X.C1018650cVQ;
import X.C1023330ccy;
import X.C1024740cfF;
import X.C1024940cfZ;
import X.C1025020cfh;
import X.C1047103wQ;
import X.C1050920dLT;
import X.C1231970i3U;
import X.C202392141b;
import X.C20741315zE;
import X.C2397141Ilx;
import X.C547560LSt;
import X.C565630M0g;
import X.C782170UfU;
import X.C787530Uo8;
import X.C788920UqN;
import X.C963560b4Z;
import X.C964150b5W;
import X.C972830bJW;
import X.C979750bUg;
import X.C980420bVl;
import X.C980510bVu;
import X.C980590bW2;
import X.C980760bWJ;
import X.C981710bXq;
import X.C981720bXr;
import X.C981860bY5;
import X.C983400baZ;
import X.C984020bbZ;
import X.C988360biZ;
import X.C988470bik;
import X.C988560bit;
import X.C988600bix;
import X.C988640bj1;
import X.C988680bj5;
import X.C988690bj6;
import X.C988880bjP;
import X.C988930bjU;
import X.C988960bjX;
import X.C989780bkr;
import X.C989790bks;
import X.C989900bl3;
import X.C992020boT;
import X.C992170boi;
import X.C992410bp6;
import X.C993700brB;
import X.C993790brK;
import X.C994410bsK;
import X.C994450bsO;
import X.C995080btP;
import X.C995390btu;
import X.C996080bv1;
import X.C996410bvY;
import X.C996690bw0;
import X.C997300bwz;
import X.C997340bx3;
import X.C997690bxc;
import X.C997720bxf;
import X.C998620bz7;
import X.C998630bz8;
import X.C999260c09;
import X.C999310c0E;
import X.C999330c0G;
import X.InterfaceC1009270cGI;
import X.InterfaceC1657860t8P;
import X.InterfaceC978770bT6;
import X.InterfaceC989000bjb;
import X.InterfaceC994470bsQ;
import X.RunnableC988530biq;
import X.RunnableC989610bka;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.NearbyPinDelegateLifeCycle;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLivePreviewBasePresent;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.pdp.headimage.view.HeadImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.component.MPFCityChangeComponent;
import com.ss.android.ugc.aweme.basicmodule.shark.api.SharkViewModel;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2SearchPlayProgressSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.PlayProgressConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiggPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LivePreviewPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.ui.NearbyRespAllEventFrameLayout;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantFloatLayer;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.DiamondCardOperateInfo;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardUnexposedMobHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component.NearbyDiamondAnimationComponent;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.experiment.NearbyDiamondAnimationExperiment;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.experiment.NearbyDiamondPullDownDelayTime;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.familiar.friends_story.logic.StoryFlowDataCenterLogic;
import com.ss.android.ugc.aweme.familiar.friends_story.presenter.StoryFlowFetchPresenter;
import com.ss.android.ugc.aweme.familiar.notice.service.FamiliarDotServiceImpl;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.foldfeed.FamiliarFoldFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpRelation;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.follow.tab.FollowHomeTab;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.PoiCardFeedPhotosPresenter;
import com.ss.android.ugc.aweme.poi.dcard.horizon.feedPhotosModule.view.DescView;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class AObjectS161S0100000_23 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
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
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
        }
    }

    public static final void onChanged$38(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).getClass();
    }

    public static final void onChanged$66(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ((C1009220cGD) aObjectS161S0100000_23.l0).LLLZZ();
    }

    public AObjectS161S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1007230cD0 c1007230cD0 = (C1007230cD0) aObjectS161S0100000_23.l0;
        if (!c1007230cD0.A) {
            c1007230cD0.A = true;
            c1007230cD0.LJJLIIIJJIZ();
        }
    }

    public static final void onChanged$59(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1024740cfF p0 = (C1024740cfF) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarFoldFeedDataExtension) aObjectS161S0100000_23.l0).onFriendChange(p0);
    }

    public static final void onChanged$60(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarFoldFeedDataExtension) aObjectS161S0100000_23.l0).onBlockUser(p0);
    }

    public static final void onChanged$61(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1024740cfF p0 = (C1024740cfF) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarFoldFeedDataExtension) aObjectS161S0100000_23.l0).onFriendChange(p0);
    }

    public static final void onChanged$62(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarFoldFeedDataExtension) aObjectS161S0100000_23.l0).onBlockUser(p0);
    }

    public static final void onChanged$74(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ((C1009170cG8) aObjectS161S0100000_23.l0).LIZLLL.setText((String) obj);
    }

    public static final void onChanged$90(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ((C981720bXr) aObjectS161S0100000_23.l0).LJ = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$91(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ((C981710bXq) aObjectS161S0100000_23.l0).e = ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0bhf, X.0buN] */
    public static final void onChanged$19(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ?? r2;
        InterfaceC978770bT6 interfaceC978770bT6 = (InterfaceC978770bT6) obj;
        if (interfaceC978770bT6 != null) {
            NearbyC2DiamondPresenter nearbyC2DiamondPresenter = (NearbyC2DiamondPresenter) aObjectS161S0100000_23.l0;
            if (nearbyC2DiamondPresenter.b && (r2 = nearbyC2DiamondPresenter.o) != 0) {
                r2.sendEvent(interfaceC978770bT6.getName(), interfaceC978770bT6.getParams());
            }
        }
    }

    public static final void onChanged$20(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String aid;
        String str = (String) obj;
        Aweme currentAweme = ((NearbyC2DiggPresenter) aObjectS161S0100000_23.l0).getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            ((NearbyC2DiggPresenter) aObjectS161S0100000_23.l0).LJJI();
        }
    }

    public static final void onChanged$3(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final C988640bj1 c988640bj1 = (C988640bj1) obj;
        if (c988640bj1 != null) {
            NearbyC2DiamondComponent nearbyC2DiamondComponent = (NearbyC2DiamondComponent) aObjectS161S0100000_23.l0;
            nearbyC2DiamondComponent.getClass();
            final HashMap map = null;
            nearbyC2DiamondComponent.LJIIIZ(new InterfaceC978770bT6(c988640bj1, map) { // from class: X.0bj9
                public final Object LIZ;

                @Override // X.InterfaceC978770bT6
                public final String getName() {
                    return "nearbyLifeCycleEvent";
                }

                @Override // X.InterfaceC978770bT6
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("state", c988640bj1.LIZ);
                    jSONObject.put(Scene.SCENE_SERVICE, c988640bj1.LIZIZ);
                    jSONObject.put("timestamp", c988640bj1.LIZJ);
                    jSONObject.put("source_type", c988640bj1.LJ);
                    jSONObject.put("page_type", c988640bj1.LIZLLL);
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                    }
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    public static final void onChanged$35(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1013300cMn c1013300cMn = (C1013300cMn) aObjectS161S0100000_23.l0;
            if (c1013300cMn.LIZIZ.V) {
                c1013300cMn.LIZIZ(3);
            }
        }
    }

    public static final void onChanged$40(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final C988470bik c988470bik = (C988470bik) obj;
        final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(c988470bik);
        FrameLayout frameLayout = nearbySkylightDiamondPresenterV2.LJII;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            frameLayout = null;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0blO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", c988470bik.LIZ);
                Integer num = c988470bik.LIZIZ;
                if (num != null) {
                    jSONObject.put("state", num.intValue());
                }
                SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (size == sparseArray.size()) {
                        sparseArray.keyAt(i);
                        BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                        if (bulletContainerViewValueAt.getParent() != null) {
                            bulletContainerViewValueAt.onEvent(new IEvent(jSONObject) { // from class: X.0blQ
                                public final JSONObject LIZ;

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final String getName() {
                                    return "highLightDiamond";
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final Object getParams() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = jSONObject;
                                }
                            });
                        }
                    } else {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }, 300L);
    }

    public static final void onChanged$43(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final C988930bjU c988930bjU = (C988930bjU) obj;
        final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(c988930bjU);
        FrameLayout frameLayout = nearbySkylightDiamondPresenterV2.LJII;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            frameLayout = null;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0blN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", c988930bjU.LIZ);
                jSONObject.put("data", c988930bjU.LIZIZ);
                jSONObject.put("dialog_state", c988930bjU.LIZJ);
                SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (size == sparseArray.size()) {
                        sparseArray.keyAt(i);
                        BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                        if (bulletContainerViewValueAt.getParent() != null) {
                            bulletContainerViewValueAt.onEvent(new IEvent(jSONObject) { // from class: X.0blR
                                public final JSONObject LIZ;

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final String getName() {
                                    return "playDiamondAnimation";
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final Object getParams() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = jSONObject;
                                }
                            });
                        }
                    } else {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }, 300L);
    }

    public static final void onChanged$46(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final String str = (String) obj;
        FrameLayout frameLayout = ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJII;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            frameLayout = null;
        }
        final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
        TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0bp9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", str);
                SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (size == sparseArray.size()) {
                        sparseArray.keyAt(i);
                        BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                        if (bulletContainerViewValueAt.getParent() != null) {
                            bulletContainerViewValueAt.onEvent(new IEvent(jSONObject) { // from class: X.0bpm
                                public final JSONObject LIZ;

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final String getName() {
                                    return "nearbyQueryHalfScreenParam";
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final Object getParams() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = jSONObject;
                                }
                            });
                        }
                    } else {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0bhf, X.0buN] */
    public static final void onChanged$5(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        ?? r2;
        InterfaceC978770bT6 interfaceC978770bT6 = (InterfaceC978770bT6) obj;
        if (interfaceC978770bT6 != null) {
            GrouponDiamondCardPresenter grouponDiamondCardPresenter = (GrouponDiamondCardPresenter) aObjectS161S0100000_23.l0;
            if (grouponDiamondCardPresenter.b && (r2 = grouponDiamondCardPresenter.k) != 0) {
                r2.sendEvent(interfaceC978770bT6.getName(), interfaceC978770bT6.getParams());
            }
        }
    }

    public static final void onChanged$55(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJI()) {
            ((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LLLZZ(cleanModeCommand.LIZ);
        }
    }

    public static final void onChanged$57(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0;
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = nearbyFullScreenFragmentPanel.V3;
        if (nearbySkyLightTouchEventFrameLayout != null) {
            C1047103wQ c1047103wQ = nearbyFullScreenFragmentPanel.A4;
            if (c1047103wQ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bubbleView");
                c1047103wQ = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(nearbySkyLightTouchEventFrameLayout, c1047103wQ);
        }
    }

    public static final void onChanged$6(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (((C995390btu) obj).LIZJ) {
            ((NearbyC2Search) aObjectS161S0100000_23.l0).getClass();
            NearbyC2Search.B = "";
        }
    }

    public static final void onChanged$71(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i;
        Integer num = (Integer) obj;
        View view = ((FullScreenSkyLightManager) aObjectS161S0100000_23.l0).LJI;
        if (view != null) {
            if (num != null && num.intValue() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$77(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus != null && followStatus.isFollowSuccess() && followStatus.getFollowStatus() == 0) {
            ((FamiliarFeedStashBaseManager) aObjectS161S0100000_23.l0).LJIILIIL(followStatus.getUserId());
        }
    }

    public static final void onChanged$78(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C964150b5W c964150b5W = (C964150b5W) obj;
        String str = c964150b5W.LIZ;
        if (str != null && c964150b5W.LIZIZ == 2) {
            ((FamiliarFeedStashBaseManager) aObjectS161S0100000_23.l0).LJIILIIL(str);
        }
    }

    public static final void onChanged$79(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        if (c1050920dLT.LIZJ == 1) {
            ((FamiliarFeedStashBaseManager) aObjectS161S0100000_23.l0).LJIILIIL(c1050920dLT.LIZ);
        }
    }

    public static final void onChanged$80(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        User user = (User) obj;
        String uid = user.getUid();
        if (uid != null && user.userNotSee == 1) {
            ((FamiliarFeedStashBaseManager) aObjectS161S0100000_23.l0).LJIILIIL(uid);
        }
    }

    public static final void onChanged$83(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJII()) {
            if (cleanModeCommand.LIZ) {
                i = 4;
            } else {
                i = -1;
            }
            ((FeedFamiliarFragment) aObjectS161S0100000_23.l0).uM0(i, cleanModeCommand.LIZLLL);
        }
    }

    public static final void onChanged$87(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        DescView descView;
        TextView textView;
        if (((Boolean) obj).booleanValue() && (descView = ((PoiCardFeedPhotosPresenter) aObjectS161S0100000_23.l0).p) != null && (textView = descView.e) != null) {
            textView.setVisibility(8);
        }
    }

    public static final void onChanged$88(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String str;
        PoiCardFeedPhotosPresenter poiCardFeedPhotosPresenter = (PoiCardFeedPhotosPresenter) aObjectS161S0100000_23.l0;
        if (((Boolean) obj).booleanValue()) {
            str = "user";
        } else {
            str = "auto";
        }
        poiCardFeedPhotosPresenter.r = str;
    }

    public static final void onChanged$89(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PoiCardFeedPhotosPresenter) aObjectS161S0100000_23.l0).V(0, "default");
        } else {
            ((PoiCardFeedPhotosPresenter) aObjectS161S0100000_23.l0).s.clear();
        }
    }

    public static final void onChanged$92(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJII()) {
            if (cleanModeCommand.LIZ) {
                i = 8;
            } else {
                i = -1;
            }
            C1008610cFE c1008610cFE = (C1008610cFE) aObjectS161S0100000_23.l0;
            int i2 = cleanModeCommand.LIZLLL;
            VisibilityControlledFrameLayout visibilityControlledFrameLayout = c1008610cFE.s;
            if (visibilityControlledFrameLayout != null) {
                visibilityControlledFrameLayout.LIZLLL(i, i2, false, false);
            }
        }
    }

    public static final void onChanged$13(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String aid;
        GuessLikeBizData bizData;
        String str = (String) obj;
        GuessLikeCardData guessLikeCardData = ((C997720bxf) aObjectS161S0100000_23.l0).d;
        if (guessLikeCardData != null && (bizData = guessLikeCardData.getBizData()) != null) {
            aid = bizData.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            ((C997720bxf) aObjectS161S0100000_23.l0).X();
        }
    }

    public static final void onChanged$14(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String aid;
        GuessLikeBizData bizData;
        String str = (String) obj;
        GuessLikeCardData guessLikeCardData = ((C997720bxf) aObjectS161S0100000_23.l0).d;
        if (guessLikeCardData != null && (bizData = guessLikeCardData.getBizData()) != null) {
            aid = bizData.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            C997720bxf c997720bxf = (C997720bxf) aObjectS161S0100000_23.l0;
            if (c997720bxf.g) {
                c997720bxf.Y(false);
            } else {
                c997720bxf.Y(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0bhf, X.0buN] */
    public static final void onChanged$18(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Pair pair = (Pair) obj;
        if (pair != null) {
            NearbyC2DiamondPresenter nearbyC2DiamondPresenter = (NearbyC2DiamondPresenter) aObjectS161S0100000_23.l0;
            if (nearbyC2DiamondPresenter.b && (nearbyC2CardData = nearbyC2DiamondPresenter.f) != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && ((Number) pair.getFirst()).intValue() == nearbyC2DynamicCard.getCardType()) {
                InterfaceC978770bT6 interfaceC978770bT6 = (InterfaceC978770bT6) pair.getSecond();
                ?? r2 = nearbyC2DiamondPresenter.o;
                if (r2 != 0) {
                    r2.sendEvent(interfaceC978770bT6.getName(), interfaceC978770bT6.getParams());
                }
            }
        }
    }

    public static final void onChanged$2(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final JSONObject jSONObject;
        String str;
        final C984020bbZ c984020bbZ = (C984020bbZ) obj;
        final NearbyC2DiamondComponent nearbyC2DiamondComponent = (NearbyC2DiamondComponent) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(c984020bbZ);
        nearbyC2DiamondComponent.getClass();
        try {
            C994410bsK c994410bsK = c984020bbZ.LIZJ;
            if (c994410bsK == null || (str = c994410bsK.LJIIIZ) == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.com7.nea144", "ospop1v", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        View view = nearbyC2DiamondComponent.h;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0bjL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Pair<Integer, InterfaceC978770bT6>> mutableLiveData;
                    NearbyDiamondVM nearbyDiamondVM = nearbyC2DiamondComponent.j;
                    if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.H) != null) {
                        Integer numValueOf = Integer.valueOf(c984020bbZ.LIZ);
                        final JSONObject jSONObject2 = jSONObject;
                        mutableLiveData.setValue(TuplesKt.to(numValueOf, new InterfaceC978770bT6(jSONObject2) { // from class: X.0bkG
                            public final JSONObject LIZ;

                            @Override // X.InterfaceC978770bT6
                            public final String getName() {
                                return "onShowPopView";
                            }

                            @Override // X.InterfaceC978770bT6
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = jSONObject2;
                            }
                        }));
                    }
                }
            }, 300L);
        }
    }

    public static final void onChanged$21(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String aid;
        String str = (String) obj;
        Aweme currentAweme = ((NearbyC2DiggPresenter) aObjectS161S0100000_23.l0).getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            NearbyC2DiggPresenter nearbyC2DiggPresenter = (NearbyC2DiggPresenter) aObjectS161S0100000_23.l0;
            if (nearbyC2DiggPresenter.p) {
                nearbyC2DiggPresenter.LJJIFFI(false);
            } else {
                nearbyC2DiggPresenter.LJJIFFI(true);
            }
        }
    }

    public static final void onChanged$22(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout = ((NearbyC2LynxPresenter) aObjectS161S0100000_23.l0).q;
            if (nearbyRespAllEventFrameLayout != null && NearbyRespAllEventFrameLayout.LJIILJJIL()) {
                nearbyRespAllEventFrameLayout.LJIIJ();
            }
            NearbyC2BulletCard nearbyC2BulletCard = ((NearbyC2LynxPresenter) aObjectS161S0100000_23.l0).r;
            if (nearbyC2BulletCard != null) {
                C996690bw0 c996690bw0 = nearbyC2BulletCard.h;
                if (c996690bw0 != null) {
                    c996690bw0.release();
                }
                nearbyC2BulletCard.h = null;
            }
        }
    }

    public static final void onChanged$28(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
        if (!nearbyC2Diamond.LIZJ() && nearbyC2Diamond.A) {
            RunnableC988530biq runnableC988530biq = nearbyC2Diamond.C;
            if (runnableC988530biq != null) {
                runnableC988530biq.run();
            }
            nearbyC2Diamond.A = false;
        }
        ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJIJJLI();
        ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJIJ();
    }

    public static final void onChanged$31(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final JSONObject jSONObject;
        String str;
        final C984020bbZ c984020bbZ = (C984020bbZ) obj;
        final NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(c984020bbZ);
        nearbyC2Diamond.getClass();
        try {
            C994410bsK c994410bsK = c984020bbZ.LIZJ;
            if (c994410bsK == null || (str = c994410bsK.LJIIIZ) == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.c2.nea4", "ospop1v", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        TimonTransmit.android_view_View_postDelayed(nearbyC2Diamond.E, new Runnable() { // from class: X.0bjc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharkContainerView sharkContainerView = nearbyC2Diamond.T;
                if (sharkContainerView != null) {
                    int i = c984020bbZ.LIZ;
                    final JSONObject jSONObject2 = jSONObject;
                    sharkContainerView.LJFF(i, new InterfaceC978770bT6(jSONObject2) { // from class: X.0bkH
                        public final JSONObject LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "onShowPopView";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = jSONObject2;
                        }
                    });
                }
                nearbyC2Diamond.getClass();
            }
        }, 300L);
    }

    public static final void onChanged$33(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        NearbyC2Diamond nearbyC2Diamond;
        SharkContainerView sharkContainerView;
        List<AbsElement<?>> cardElement;
        final C988640bj1 c988640bj1 = (C988640bj1) obj;
        if (c988640bj1 != null && (sharkContainerView = (nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0).T) != null && (cardElement = sharkContainerView.getCardElement()) != null) {
            Iterator<T> it = cardElement.iterator();
            while (it.hasNext()) {
                AbsElement absElement = (AbsElement) it.next();
                SharkContainerView sharkContainerView2 = nearbyC2Diamond.T;
                if (sharkContainerView2 != null) {
                    int iLJI = absElement.LJI();
                    final HashMap map = null;
                    sharkContainerView2.LJFF(iLJI, new InterfaceC978770bT6(c988640bj1, map) { // from class: X.0bjA
                        public final Object LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "nearbyLifeCycleEvent";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("state", c988640bj1.LIZ);
                            jSONObject.put(Scene.SCENE_SERVICE, c988640bj1.LIZIZ);
                            jSONObject.put("timestamp", c988640bj1.LIZJ);
                            jSONObject.put("source_type", c988640bj1.LJ);
                            jSONObject.put("page_type", c988640bj1.LIZLLL);
                            if (map != null) {
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                            }
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }
    }

    public static final void onChanged$37(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C999310c0E c999310c0E;
        MutableLiveData<C1001030c30> mutableLiveData;
        C1001030c30 value;
        NearbySettingResponse nearbySettingResponse = (NearbySettingResponse) obj;
        ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).getClass();
        if (!C995080btP.LIZ(nearbySettingResponse) && (c999310c0E = ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).y) != null && (mutableLiveData = c999310c0E.A) != null && (value = mutableLiveData.getValue()) != null && value.LIZ()) {
            ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).LJLJL(false);
        }
        ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).F = C995080btP.LIZ(nearbySettingResponse);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0bhf, X.0buN] */
    public static final void onChanged$4(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C983400baZ c983400baZ;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Pair pair = (Pair) obj;
        if (pair != null) {
            GrouponDiamondCardPresenter grouponDiamondCardPresenter = (GrouponDiamondCardPresenter) aObjectS161S0100000_23.l0;
            if (grouponDiamondCardPresenter.b && (c983400baZ = grouponDiamondCardPresenter.f) != null && (nearbyC2DynamicCard = c983400baZ.LIZ) != null && ((Number) pair.getFirst()).intValue() == nearbyC2DynamicCard.getCardType()) {
                InterfaceC978770bT6 interfaceC978770bT6 = (InterfaceC978770bT6) pair.getSecond();
                ?? r2 = grouponDiamondCardPresenter.k;
                if (r2 != 0) {
                    r2.sendEvent(interfaceC978770bT6.getName(), interfaceC978770bT6.getParams());
                }
            }
        }
    }

    public static final void onChanged$41(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            FrameLayout frameLayout = ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJII;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                frameLayout = null;
            }
            final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0bpe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    nearbySkylightDiamondPresenterV2.LIZLLL();
                }
            }, 500L);
        }
    }

    public static final void onChanged$50(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) throws Resources.NotFoundException {
        String string;
        NearbySkyLightEnterManager nearbySkyLightEnterManager = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
        nearbySkyLightEnterManager.LJII.setText(nearbySkyLightEnterManager.LIZ());
        DuxTextView duxTextView = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJII;
        Resources resources = duxTextView.getResources();
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f111ee9, ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJII.getText());
        } else {
            string = null;
        }
        duxTextView.setContentDescription(string);
    }

    public static final void onChanged$53(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i = ((C999260c09) obj).LIZ;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).getClass();
                return;
            }
            ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).getClass();
            InterfaceC1657860t8P interfaceC1657860t8P = ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).G;
            if (interfaceC1657860t8P == null) {
                return;
            }
            interfaceC1657860t8P.Gt0(false);
            return;
        }
        InterfaceC1657860t8P interfaceC1657860t8P2 = ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).G;
        if (interfaceC1657860t8P2 == null) {
            return;
        }
        interfaceC1657860t8P2.Gt0(true);
    }

    public static final void onChanged$63(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS161S0100000_23.l0;
        C964150b5W c964150b5W = (C964150b5W) obj;
        if (TextUtils.equals(c1231970i3U.getEventType(), "homepage_hot") || TextUtils.equals(c1231970i3U.getEventType(), "homepage_follow")) {
            c1231970i3U.LLLLIILL(c964150b5W.LIZIZ, c964150b5W.LIZ);
        }
    }

    public static final void onChanged$65(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Context context = ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).getContext();
        if (context != null) {
            FullScreenFeedFragment fullScreenFeedFragment = (FullScreenFeedFragment) aObjectS161S0100000_23.l0;
            ViewGroup viewGroup = fullScreenFeedFragment.w;
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            fullScreenFeedFragment.VV().LJIJ().CO(context, fullScreenFeedFragment.H, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
    }

    public static final void onChanged$67(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        InterfaceC1009270cGI interfaceC1009270cGI;
        Integer num = (Integer) obj;
        InterfaceC1009270cGI interfaceC1009270cGI2 = ((C1009220cGD) aObjectS161S0100000_23.l0).T2;
        if (interfaceC1009270cGI2 != null && interfaceC1009270cGI2.g6() && (interfaceC1009270cGI = ((C1009220cGD) aObjectS161S0100000_23.l0).T2) != null) {
            Intrinsics.checkNotNull(num);
            num.intValue();
            interfaceC1009270cGI.LIZ();
        }
    }

    public static final void onChanged$68(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1009220cGD c1009220cGD;
        InterfaceC1009270cGI interfaceC1009270cGI;
        Boolean bool = (Boolean) obj;
        if ((((C1009220cGD) aObjectS161S0100000_23.l0).getFragment() instanceof InterfaceC994470bsQ) && (interfaceC1009270cGI = (c1009220cGD = (C1009220cGD) aObjectS161S0100000_23.l0).T2) != null) {
            Intrinsics.checkNotNull(c1009220cGD.getFragment(), "null cannot be cast to non-null type com.ss.android.ugc.aweme.xtab.IXTabChildFragment");
            Intrinsics.checkNotNull(bool);
            bool.booleanValue();
            interfaceC1009270cGI.m6();
        }
    }

    public static final void onChanged$72(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            View view = ((FullScreenSkyLightManager) aObjectS161S0100000_23.l0).LJFF;
            if (view != null) {
                view.setBackgroundResource(R.color.transparent);
                return;
            }
            return;
        }
        View view2 = ((FullScreenSkyLightManager) aObjectS161S0100000_23.l0).LJFF;
        if (view2 == null) {
            return;
        }
        Intrinsics.checkNotNull(num);
        view2.setBackgroundResource(num.intValue());
    }

    public static final void onChanged$76(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Context context = ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).getContext();
        if (context != null) {
            PlayletTabFullFeedFragmentV2 playletTabFullFeedFragmentV2 = (PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0;
            ViewGroup viewGroup = playletTabFullFeedFragmentV2.x;
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            playletTabFullFeedFragmentV2.VV().LJIJ().CO(context, playletTabFullFeedFragmentV2.f10004J, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
    }

    public static final void onChanged$8(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent;
        C997690bxc c997690bxc;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue() && (c997690bxc = (guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0).f) != null && (mutableLiveData = c997690bxc.b) != null) {
            Room roomU = guessLikeLivePreviewBasePresent.U();
            if (roomU != null) {
                string = Long.valueOf(roomU.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
    }

    public static final void onChanged$81(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        AnnieXLynxView annieXLynxView;
        if (obj != null && (annieXLynxView = ((FeedLongArticleLynxPresenter) aObjectS161S0100000_23.l0).c) != null) {
            annieXLynxView.updateData(TemplateData.fromMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_list", CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(GsonUtil.toJson(obj), Map.class))))));
        }
    }

    public static final void onChanged$84(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C1024740cfF c1024740cfF = (C1024740cfF) obj;
        if (!TextUtils.isEmpty(c1024740cfF.LIZ)) {
            ((FamiliarCompOpRelation) aObjectS161S0100000_23.l0).o.add(c1024740cfF.LIZ);
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLJJLIIJ = ((FamiliarCompOpRelation) aObjectS161S0100000_23.l0).LJJLIIJ();
        c565630M0g.getClass();
        if (C565630M0g.LIZ(fragmentActivityLJJLIIJ).isCurrentPager("page_feed")) {
            ((FamiliarCompOpRelation) aObjectS161S0100000_23.l0).LJLJL();
        }
    }

    public static final void onChanged$85(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (((Number) obj).intValue() == 0) {
            C2397141Ilx.LIZIZ.LJJIII().LJJIIJZLJL();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                String str = ((FollowHomeTab) aObjectS161S0100000_23.l0).a.LJ;
                Intrinsics.checkNotNull(str);
                topTabAbility.hideRedPointOrBadge(str, 0, false);
            }
        }
    }

    public static final void onChanged$86(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJI() && !cleanModeCommand.LJIIIIZZ.contains(Integer.valueOf(R.id.cln))) {
            if (cleanModeCommand.LIZ) {
                ((C1009400cGV) aObjectS161S0100000_23.l0).LJ(false, true);
                return;
            }
            C1009400cGV c1009400cGV = (C1009400cGV) aObjectS161S0100000_23.l0;
            if (!c1009400cGV.LIZJ) {
                return;
            }
            c1009400cGV.LJFF(false);
        }
    }

    public static final void onChanged$9(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent;
        C997690bxc c997690bxc;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue() && (c997690bxc = (guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0).f) != null && (mutableLiveData = c997690bxc.c) != null) {
            Room roomU = guessLikeLivePreviewBasePresent.U();
            if (roomU != null) {
                string = Long.valueOf(roomU.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
    }

    public static final void onChanged$93(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        if (obj == NearbyPinDelegateLifeCycle.PAUSEP && ((C981860bY5) aObjectS161S0100000_23.l0).g) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NearbyPinComponentFullPageClickStrategy-lifeCycle = ");
            sb.append(obj);
            Log.d("Craig", StringBuilderCache.release(sb));
            C981860bY5 c981860bY5 = (C981860bY5) aObjectS161S0100000_23.l0;
            c981860bY5.f.Yk1(c981860bY5);
            Log.d("Craig", "加入点击策略");
        }
    }

    public static final void onChanged$94(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        RecyclerView recyclerView;
        JSONObject json = (JSONObject) obj;
        HeadImageView headImageView = ((C1018650cVQ) aObjectS161S0100000_23.l0).x;
        if (headImageView != null) {
            Intrinsics.checkNotNullExpressionValue(json, "json");
            int itemCount = headImageView.b.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                View childAt = headImageView.a.getChildAt(0);
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if ((childAt instanceof RecyclerView) && (recyclerView = (RecyclerView) childAt) != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1018640cVP) {
                    ((AbstractC1018640cVP) viewHolderFindViewHolderForAdapterPosition).i2(json);
                }
            }
        }
    }

    public static final void onChanged$10(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
            C997690bxc c997690bxc = guessLikeLivePreviewBasePresent.f;
            if (c997690bxc != null && (mutableLiveData = c997690bxc.d) != null) {
                Room roomU = guessLikeLivePreviewBasePresent.U();
                if (roomU != null) {
                    string = Long.valueOf(roomU.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
            GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent2 = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
            if (!guessLikeLivePreviewBasePresent2.g) {
                guessLikeLivePreviewBasePresent2.W();
                guessLikeLivePreviewBasePresent2.a.d.LIZJ(guessLikeLivePreviewBasePresent2);
                guessLikeLivePreviewBasePresent2.g = true;
            }
        }
    }

    public static final void onChanged$11(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
            C997690bxc c997690bxc = guessLikeLivePreviewBasePresent.f;
            if (c997690bxc != null && (mutableLiveData = c997690bxc.e) != null) {
                Room roomU = guessLikeLivePreviewBasePresent.U();
                if (roomU != null) {
                    string = Long.valueOf(roomU.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
            GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent2 = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
            if (!guessLikeLivePreviewBasePresent2.g) {
                guessLikeLivePreviewBasePresent2.W();
                guessLikeLivePreviewBasePresent2.a.d.LIZJ(guessLikeLivePreviewBasePresent2);
                guessLikeLivePreviewBasePresent2.g = true;
            }
        }
    }

    public static final void onChanged$12(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Map<String, String> mapLJJIIZ;
        C992170boi c992170boi;
        C992170boi c992170boi2;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        String str = (String) obj;
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
        C997690bxc c997690bxc = guessLikeLivePreviewBasePresent.f;
        Map<String, String> mapLJJIJ = null;
        if (c997690bxc != null && (mutableLiveData = c997690bxc.f) != null) {
            Room roomU = guessLikeLivePreviewBasePresent.U();
            if (roomU != null) {
                string = Long.valueOf(roomU.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
        GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent2 = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(str);
        guessLikeLivePreviewBasePresent2.getClass();
        C996080bv1 c996080bv1 = new C996080bv1("life_feed_preview_failed_monitor");
        C996410bvY c996410bvY = guessLikeLivePreviewBasePresent2.b;
        if (c996410bvY != null && (c992170boi2 = c996410bvY.a) != null) {
            mapLJJIIZ = c992170boi2.LJJIIZ();
        } else {
            mapLJJIIZ = null;
        }
        c996080bv1.LJIIIIZZ = mapLJJIIZ;
        C996410bvY c996410bvY2 = guessLikeLivePreviewBasePresent2.b;
        if (c996410bvY2 != null && (c992170boi = c996410bvY2.a) != null) {
            mapLJJIJ = c992170boi.LJJIJ();
        }
        c996080bv1.LJII = mapLJJIJ;
        c996080bv1.LJFF("error_msg", str);
        c996080bv1.report();
    }

    public static final void onChanged$16(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String str;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe onCancelChangeCity: ");
        if (cityBean != null) {
            str = cityBean.nearbyTabName;
        } else {
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb));
        if (cityBean != null && !TextUtils.isEmpty(cityBean.nearbyTabName)) {
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            if (cityBeanLIZ == null || cityBeanLJIIIZ == null) {
                C1006140cBF.LJIJI(cityBean);
            }
            MPFCityChangeComponent mPFCityChangeComponent = (MPFCityChangeComponent) aObjectS161S0100000_23.l0;
            String str2 = cityBean.nearbyLabelName;
            if (str2 == null) {
                str2 = "";
            }
            mPFCityChangeComponent.LLI(str2, cityBean.nearbyTabName, true);
        }
    }

    public static final void onChanged$17(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        float f;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() != 5 && num.intValue() != 8) {
                if (num.intValue() == 6 || num.intValue() == 7) {
                    ((AbstractC999230c06) aObjectS161S0100000_23.l0).b = false;
                    return;
                }
                return;
            }
            AbstractC999230c06 abstractC999230c06 = (AbstractC999230c06) aObjectS161S0100000_23.l0;
            abstractC999230c06.b = true;
            abstractC999230c06.f.LIZIZ();
            AbstractC999230c06 abstractC999230c062 = (AbstractC999230c06) aObjectS161S0100000_23.l0;
            if (abstractC999230c062.LJ()) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            abstractC999230c062.LIZLLL(f);
        }
    }

    public static final void onChanged$25(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final Pair pair = (Pair) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new position ");
        sb.append(pair);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        AnimatorSet animatorSet = ((NearbyPendantFloatLayer) aObjectS161S0100000_23.l0).f8730m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        NearbyPendantFloatLayer nearbyPendantFloatLayer = (NearbyPendantFloatLayer) aObjectS161S0100000_23.l0;
        AnimatorSet animatorSet2 = new AnimatorSet();
        final NearbyPendantFloatLayer nearbyPendantFloatLayer2 = (NearbyPendantFloatLayer) aObjectS161S0100000_23.l0;
        animatorSet2.play(ObjectAnimator.ofFloat(nearbyPendantFloatLayer2.h, "alpha", 1.0f, 0.0f));
        animatorSet2.setDuration(150L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0c4x
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                AnimatorSet animatorSet3 = nearbyPendantFloatLayer2.n;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                }
                C1128120fLz c1128120fLz = nearbyPendantFloatLayer2.j;
                if (c1128120fLz != null) {
                    c1128120fLz.LIZ(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), true);
                }
                NearbyPendantFloatLayer nearbyPendantFloatLayer3 = nearbyPendantFloatLayer2;
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.play(ObjectAnimator.ofFloat(nearbyPendantFloatLayer2.h, "alpha", 0.0f, 1.0f));
                animatorSet4.setDuration(300L);
                animatorSet4.start();
                nearbyPendantFloatLayer3.n = animatorSet4;
            }
        });
        animatorSet2.start();
        nearbyPendantFloatLayer.f8730m = animatorSet2;
    }

    public static final void onChanged$30(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        MutableLiveData<C980590bW2> mutableLiveData;
        Triple triple = (Triple) obj;
        if (triple.getFirst() != null && triple.getSecond() != null) {
            NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
            Object second = triple.getSecond();
            Intrinsics.checkNotNull(second);
            C980590bW2 c980590bW2 = new C980590bW2(nearbyC2Diamond.LJIILIIL((JSONObject) second, false, 0, null), (NearbyBottomDialogStruct) triple.getFirst(), (String) triple.getThird(), 2);
            NearbyDiamondVM nearbyDiamondVM = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.f7930t) != null) {
                mutableLiveData.setValue(c980590bW2);
            }
        }
    }

    public static final void onChanged$32(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        C988680bj5 c988680bj5;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<C984020bbZ> mutableLiveData2;
        C984020bbZ c984020bbZ = (C984020bbZ) obj;
        NearbyDiamondVM nearbyDiamondVM2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N;
        if (nearbyDiamondVM2 != null && (mutableLiveData = nearbyDiamondVM2.n) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && !((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJIILL()) {
            C988690bj6 c988690bj6 = (C988690bj6) ((NearbyC2Diamond) aObjectS161S0100000_23.l0).j.getValue();
            NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
            SharkContainerView sharkContainerView = nearbyC2Diamond.T;
            if (c984020bbZ == null) {
                c988680bj5 = null;
            } else {
                c988680bj5 = new C988680bj5(nearbyC2Diamond, c984020bbZ);
            }
            if (c988690bj6.LIZ(sharkContainerView, c984020bbZ, c988680bj5) && (nearbyDiamondVM = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N) != null && (mutableLiveData2 = nearbyDiamondVM.f7929m) != null) {
                mutableLiveData2.setValue(null);
            }
        }
    }

    public static final void onChanged$36(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C999260c09 c999260c09 = (C999260c09) obj;
        Message messageObtain = Message.obtain();
        messageObtain.obj = c999260c09;
        int i = c999260c09.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        messageObtain.what = 1004;
                        ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).B.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                messageObtain.what = 1003;
                ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).B.sendMessage(messageObtain);
                return;
            }
            messageObtain.what = 1002;
            ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).B.sendMessage(messageObtain);
            return;
        }
        messageObtain.what = 1001;
        if (((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).K && ((Number) NearbyDiamondAnimationExperiment.LIZ.getValue()).intValue() == 1) {
            ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).B.sendMessageDelayed(messageObtain, ((Number) NearbyDiamondPullDownDelayTime.LIZ.getValue()).longValue());
        } else {
            ((NearbyDiamondAnimationComponent) aObjectS161S0100000_23.l0).B.sendMessage(messageObtain);
        }
    }

    public static final void onChanged$42(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final JSONObject jSONObject;
        String str;
        final C984020bbZ c984020bbZ = (C984020bbZ) obj;
        final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
        Intrinsics.checkNotNull(c984020bbZ);
        nearbySkylightDiamondPresenterV2.getClass();
        try {
            C994410bsK c994410bsK = c984020bbZ.LIZJ;
            if (c994410bsK == null || (str = c994410bsK.LJIIIZ) == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "ospop1v", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        FrameLayout frameLayout = nearbySkylightDiamondPresenterV2.LJII;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            frameLayout = null;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0bp5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
                C984020bbZ c984020bbZ2 = c984020bbZ;
                final JSONObject jSONObject2 = jSONObject;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (size == sparseArray.size()) {
                        int iKeyAt = sparseArray.keyAt(i);
                        BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                        if (bulletContainerViewValueAt.getParent() != null && iKeyAt == c984020bbZ2.LIZ) {
                            bulletContainerViewValueAt.onEvent(new IEvent(jSONObject2) { // from class: X.0bpo
                                public final JSONObject LIZ;

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final String getName() {
                                    return "onShowPopView";
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                public final Object getParams() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = jSONObject2;
                                }
                            });
                        }
                    } else {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }, 300L);
    }

    public static final void onChanged$44(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2;
        XReadableMap xReadableMap;
        C1001030c30 c1001030c30 = (C1001030c30) obj;
        ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LIZLLL();
        Intrinsics.checkNotNull(c1001030c30);
        FrameLayout frameLayout = null;
        if (c1001030c30.LIZIZ() && (xReadableMap = (nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJJIIZ) != null) {
            Intrinsics.checkNotNull(xReadableMap);
            nearbySkylightDiamondPresenterV2.LJIILLIIL(xReadableMap);
            ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJJIIZ = null;
        }
        if (c1001030c30.LIZIZ()) {
            FrameLayout frameLayout2 = ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJII;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            } else {
                frameLayout = frameLayout2;
            }
            final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV22 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0bpf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    nearbySkylightDiamondPresenterV22.LJIJ(true, true);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$45(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String current_location_city;
        NearbyDiamondGlobalReportParams nearbyDiamondGlobalReportParams;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
                C992410bp6 c992410bp6 = (C992410bp6) ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LIZ;
                if (c992410bp6 != null && (nearbyDiamondGlobalReportParams = c992410bp6.LJIIIIZZ) != null) {
                    current_location_city = nearbyDiamondGlobalReportParams.getCurrent_location_city();
                } else {
                    current_location_city = null;
                }
                C20741315zE.LIZLLL(nearbyPageType, "skylight_show", current_location_city);
                ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJIJI(true);
            } else if (num.intValue() == 3) {
                ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJIJI(false);
            } else if (num.intValue() == 2) {
                ((NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0).LJIILIIL();
            }
        }
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) aObjectS161S0100000_23.l0;
        nearbySkylightDiamondPresenterV2.getClass();
        if (!C20741315zE.LIZ(NearbyPageType.TAB_NEARBY)) {
            C999330c0G.LIZ.getClass();
            if (C999330c0G.LJIIIZ) {
                nearbySkylightDiamondPresenterV2.onLifeEntranceShowEvent();
            }
        }
        C999330c0G.LIZ.getClass();
        C999330c0G.LJIIIZ = false;
    }

    public static final void onChanged$47(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String str;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        Integer num = (Integer) obj;
        String code = null;
        if (num != null) {
            if (num.intValue() == 1) {
                boolean z = C993700brB.LIZJ;
                C999260c09 value = ((NearbyFullScreenSkyLightManager) aObjectS161S0100000_23.l0).LIZIZ.P0.getValue();
                if (value == null || (str = value.LIZJ) == null) {
                    str = "default";
                }
                Aweme currentAweme = ((NearbyFullScreenSkyLightManager) aObjectS161S0100000_23.l0).LIZIZ.getCurrentAweme();
                if (currentAweme != null && (poiStruct = currentAweme.getPoiStruct()) != null && (poiBackendType = poiStruct.poiBackendType) != null) {
                    code = poiBackendType.getCode();
                }
                C993700brB.LIZ = System.currentTimeMillis();
                C993700brB.LIZIZ = 0L;
                C993700brB.LIZJ = false;
                C993700brB.LIZLLL = str;
                C993700brB.LJII = code;
                return;
            }
            if (num.intValue() != 2 || C993700brB.LIZJ) {
                return;
            }
            C993700brB.LIZIZ("hide_skylight", null);
            C993700brB.LJI = false;
        }
    }

    public static final void onChanged$48(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        boolean z;
        Integer num = (Integer) obj;
        if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            ViewGroup viewGroup = ((NearbyFullScreenSkyLightManager) aObjectS161S0100000_23.l0).LJ;
            Context context = null;
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (mutableLiveData = ((C202392141b) ViewModelProviders.of(fragmentActivity).get(C202392141b.class)).g) != null) {
                if (num != null && num.intValue() == 2) {
                    z = false;
                } else {
                    z = true;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
        }
    }

    public static final void onChanged$51(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) throws Resources.NotFoundException {
        String string;
        C998630bz8 c998630bz8 = (C998630bz8) obj;
        String strLIZ = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZ();
        ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJIILIIL.setText(strLIZ);
        ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJII.setText(strLIZ);
        DuxTextView duxTextView = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJII;
        Resources resources = duxTextView.getResources();
        boolean z = false;
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f111ee9, ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJII.getText());
        } else {
            string = null;
        }
        duxTextView.setContentDescription(string);
        NearbySkyLightEnterManager nearbySkyLightEnterManager = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
        if (c998630bz8.LIZIZ && (!StringsKt__StringsKt.isBlank(c998630bz8.LIZ))) {
            z = true;
        }
        nearbySkyLightEnterManager.LJIILL = z;
        NearbySkyLightEnterManager nearbySkyLightEnterManager2 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
        ViewExtentionKt.LIZIZ(nearbySkyLightEnterManager2.LJIIL, nearbySkyLightEnterManager2.LJIILL);
        ViewExtentionKt.LIZIZ(((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJ, !r0.LJIILL);
    }

    public static final void onChanged$52(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i = ((C999260c09) obj).LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 10) {
                            if (i == 11) {
                                C1013300cMn c1013300cMn = (C1013300cMn) aObjectS161S0100000_23.l0;
                                if (c1013300cMn.LIZIZ.V) {
                                    c1013300cMn.LIZ();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C1013300cMn c1013300cMn2 = (C1013300cMn) aObjectS161S0100000_23.l0;
                        if (c1013300cMn2.LIZIZ.V) {
                            return;
                        }
                        c1013300cMn2.LIZIZ(4);
                        return;
                    }
                    C1013300cMn c1013300cMn3 = (C1013300cMn) aObjectS161S0100000_23.l0;
                    if (!c1013300cMn3.LIZIZ.V) {
                        return;
                    }
                    c1013300cMn3.LIZ();
                    return;
                }
                C1013300cMn c1013300cMn4 = (C1013300cMn) aObjectS161S0100000_23.l0;
                if (!c1013300cMn4.LIZIZ.V) {
                    return;
                }
                c1013300cMn4.LIZ();
                return;
            }
            C1013300cMn c1013300cMn5 = (C1013300cMn) aObjectS161S0100000_23.l0;
            if (c1013300cMn5.LIZIZ.V) {
                return;
            }
            c1013300cMn5.LIZIZ(2);
            return;
        }
        C1013300cMn c1013300cMn6 = (C1013300cMn) aObjectS161S0100000_23.l0;
        if (c1013300cMn6.LIZIZ.V) {
            return;
        }
        c1013300cMn6.LIZIZ(1);
    }

    public static final void onChanged$54(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C998620bz7 c998620bz7 = (C998620bz7) obj;
        String str = c998620bz7.LIZ;
        if (!Intrinsics.areEqual(str, ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).Q)) {
            ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).Q = str;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                DmtTextView dmtTextView = ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).P;
                if (dmtTextView != null) {
                    dmtTextView.setText("");
                }
            } else {
                DmtTextView dmtTextView2 = ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).P;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(R.string.__res_0x7f11226e);
                }
            }
            LoadMoreFrameLayout loadMoreFrameLayout = ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).l;
            DmtStatusView dmtStatusViewLJI = loadMoreFrameLayout.LJI(false);
            if (dmtStatusViewLJI != null && !dmtStatusViewLJI.isReset()) {
                loadMoreFrameLayout.LJIIIZ();
            }
            if (c998620bz7.LIZIZ) {
                if (!NetworkUtils.isNetworkAvailable(((NearByFullScreenFragment) aObjectS161S0100000_23.l0).getContext())) {
                    DmtToast.makeNeutralToast(((NearByFullScreenFragment) aObjectS161S0100000_23.l0).getContext(), R.string.network_unavailable).show();
                } else {
                    ((NearByFullScreenFragment) aObjectS161S0100000_23.l0).nf(false);
                }
            }
        }
    }

    public static final void onChanged$64(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i = ((C963560b4Z) obj).LIZ;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                ((C782170UfU) ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).f9998J.getValue()).a.setValue(Boolean.TRUE);
                ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).getClass();
                return;
            }
            ((C782170UfU) ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).f9998J.getValue()).a.setValue(Boolean.TRUE);
            ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).getClass();
            InterfaceC1657860t8P interfaceC1657860t8P = ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).y;
            if (interfaceC1657860t8P == null) {
                return;
            }
            interfaceC1657860t8P.Gt0(false);
            return;
        }
        ((C782170UfU) ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).f9998J.getValue()).a.setValue(Boolean.FALSE);
        InterfaceC1657860t8P interfaceC1657860t8P2 = ((FullScreenFeedFragment) aObjectS161S0100000_23.l0).y;
        if (interfaceC1657860t8P2 == null) {
            return;
        }
        interfaceC1657860t8P2.Gt0(true);
    }

    public static final void onChanged$69(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        FullScreenSkyLightManager fullScreenSkyLightManager;
        MutableLiveData<Integer> mutableLiveData;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJI() && !cleanModeCommand.LJIIIIZZ.contains(Integer.valueOf(R.id.cln))) {
            if (cleanModeCommand.LIZ) {
                C1009230cGE c1009230cGE = ((C1009220cGD) aObjectS161S0100000_23.l0).G2;
                if (c1009230cGE != null) {
                    c1009230cGE.q = true;
                    MutableLiveData<Integer> mutableLiveData2 = c1009230cGE.i;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(4);
                        return;
                    }
                    return;
                }
                return;
            }
            C1009220cGD c1009220cGD = (C1009220cGD) aObjectS161S0100000_23.l0;
            C1009230cGE c1009230cGE2 = c1009220cGD.G2;
            if (c1009230cGE2 == null) {
                return;
            }
            c1009230cGE2.q = false;
            if (c1009230cGE2.a || (fullScreenSkyLightManager = c1009220cGD.C2) == null || fullScreenSkyLightManager.LJIIIZ <= 0 || (mutableLiveData = c1009230cGE2.i) == null) {
                return;
            }
            mutableLiveData.setValue(2);
        }
    }

    public static final void onChanged$7(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C992170boi c992170boi;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        LiveViewModel liveViewModel;
        GuessLikeCardData guessLikeCardDataLJJJJ;
        GuessLikeBizData bizData;
        GuessLikeAdData adData;
        AwemeRawAd awemeRawAdLJJIIZI;
        if (((Boolean) obj).booleanValue()) {
            C996410bvY c996410bvY = ((GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0).b;
            String string = null;
            if (c996410bvY != null) {
                c992170boi = c996410bvY.a;
            } else {
                c992170boi = null;
            }
            if ((c992170boi instanceof LiveViewModel) && (guessLikeCardDataLJJJJ = (liveViewModel = (LiveViewModel) c992170boi).LJJJJ()) != null && (bizData = guessLikeCardDataLJJJJ.getBizData()) != null && (adData = bizData.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = liveViewModel.LJJIIZI()) != null) {
                AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "play", null).LJIIIZ();
            }
            GuessLikeLivePreviewBasePresent guessLikeLivePreviewBasePresent = (GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0;
            C997690bxc c997690bxc = guessLikeLivePreviewBasePresent.f;
            if (c997690bxc != null && (mutableLiveData = c997690bxc.a) != null) {
                Room roomU = guessLikeLivePreviewBasePresent.U();
                if (roomU != null) {
                    string = Long.valueOf(roomU.getRoomId()).toString();
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
            ((GuessLikeLivePreviewBasePresent) aObjectS161S0100000_23.l0).V();
        }
    }

    public static final void onChanged$70(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        C963560b4Z c963560b4Z = (C963560b4Z) obj;
        int i = c963560b4Z.LIZ;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return;
            }
            ViewGroup viewGroup = ((C1009220cGD) aObjectS161S0100000_23.l0).u2;
            if (viewGroup != null && viewGroup.getPaddingTop() > 0) {
                if (c963560b4Z.LIZ == 4) {
                    InterfaceC1009270cGI interfaceC1009270cGI = ((C1009220cGD) aObjectS161S0100000_23.l0).T2;
                    if (interfaceC1009270cGI != null) {
                        interfaceC1009270cGI.l6();
                    }
                    ViewGroup viewGroup2 = ((C1009220cGD) aObjectS161S0100000_23.l0).u2;
                    if (viewGroup2 != null) {
                        viewGroup2.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
                    }
                } else {
                    final C1009220cGD c1009220cGD = (C1009220cGD) aObjectS161S0100000_23.l0;
                    ViewGroup viewGroup3 = c1009220cGD.u2;
                    if (viewGroup3 != null) {
                        TimonTransmit.android_view_View_postDelayed(viewGroup3, new Runnable() { // from class: X.0cGC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1009270cGI interfaceC1009270cGI2 = c1009220cGD.T2;
                                if (interfaceC1009270cGI2 != null) {
                                    interfaceC1009270cGI2.l6();
                                }
                                ViewGroup viewGroup4 = c1009220cGD.u2;
                                if (viewGroup4 != null) {
                                    viewGroup4.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
                                }
                            }
                        }, 300L);
                    }
                }
            }
            C1009230cGE c1009230cGE = ((C1009220cGD) aObjectS161S0100000_23.l0).G2;
            if (c1009230cGE != null) {
                c1009230cGE.p.setValue(Boolean.FALSE);
            }
            C788920UqN c788920UqN = ((C1009220cGD) aObjectS161S0100000_23.l0).P2;
            if (c788920UqN == null) {
                return;
            }
            c788920UqN.LIZ();
            return;
        }
        C788920UqN c788920UqN2 = ((C1009220cGD) aObjectS161S0100000_23.l0).P2;
        if (c788920UqN2 == null) {
            return;
        }
        c788920UqN2.LIZIZ();
    }

    public static final void onChanged$73(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                C1009170cG8 c1009170cG8 = (C1009170cG8) aObjectS161S0100000_23.l0;
                C1009230cGE c1009230cGE = c1009170cG8.LIZ;
                if (!c1009230cGE.b && c1009230cGE.c) {
                    c1009170cG8.LIZIZ(true);
                    return;
                }
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 2) {
                C1009170cG8 c1009170cG82 = (C1009170cG8) aObjectS161S0100000_23.l0;
                C1009230cGE c1009230cGE2 = c1009170cG82.LIZ;
                if (c1009230cGE2.b || !c1009230cGE2.c) {
                    return;
                }
                c1009170cG82.LIZIZ(false);
                return;
            }
            if (num.intValue() == 3) {
                C1009170cG8 c1009170cG83 = (C1009170cG8) aObjectS161S0100000_23.l0;
                if (!c1009170cG83.LIZ.b) {
                    return;
                }
                c1009170cG83.LIZ(true);
                return;
            }
            if (num.intValue() != 4) {
                return;
            }
            C1009170cG8 c1009170cG84 = (C1009170cG8) aObjectS161S0100000_23.l0;
            if (!c1009170cG84.LIZ.b) {
                return;
            }
            c1009170cG84.LIZ(false);
        }
    }

    public static final void onChanged$75(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        int i = ((C963560b4Z) obj).LIZ;
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                ((C782170UfU) ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).L.getValue()).a.setValue(Boolean.TRUE);
                ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).getClass();
                return;
            }
            ((C782170UfU) ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).L.getValue()).a.setValue(Boolean.TRUE);
            ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).getClass();
            InterfaceC1657860t8P interfaceC1657860t8P = ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).z;
            if (interfaceC1657860t8P == null) {
                return;
            }
            interfaceC1657860t8P.Gt0(false);
            return;
        }
        ((C782170UfU) ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).L.getValue()).a.setValue(Boolean.FALSE);
        InterfaceC1657860t8P interfaceC1657860t8P2 = ((PlayletTabFullFeedFragmentV2) aObjectS161S0100000_23.l0).z;
        if (interfaceC1657860t8P2 == null) {
            return;
        }
        interfaceC1657860t8P2.Gt0(true);
    }

    public static final void onChanged$15(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Boolean boolValueOf;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) obj;
        CrashlyticsWrapper.log("NearbyCityRefreshManage", "mainPageFragment observed");
        if (cityBean != null && !TextUtils.isEmpty(cityBean.nearbyTabName) && !((MPFCityChangeComponent) aObjectS161S0100000_23.l0).Qd()) {
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observe current =  ");
            sb.append(cityBeanLIZ.currentPositionName);
            sb.append(", target = ");
            sb.append(cityBean.currentPositionName);
            sb.append('.');
            CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb));
            if (cityBeanLJIIIZ == null) {
                C1006140cBF.LJIJI(cityBean);
            }
            ((MPFCityChangeComponent) aObjectS161S0100000_23.l0).getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("auto_change_position", mapBuilder);
            C972830bJW<NearbyLocationReminder> c972830bJW = NearbyLocationReminder.LIZIZ;
            NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
            NearbyLocationReminder nearbyLocationReminderLIZ = C994450bsO.LIZ(nearbyPageType);
            if (nearbyLocationReminderLIZ != null) {
                boolValueOf = Boolean.valueOf(nearbyLocationReminderLIZ.LIZ());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZ(boolValueOf) || !C988360biZ.LIZJ(nearbyPageType)) {
                MPFCityChangeComponent mPFCityChangeComponent = (MPFCityChangeComponent) aObjectS161S0100000_23.l0;
                String str = cityBean.nearbyLabelName;
                if (str == null) {
                    str = "";
                }
                mPFCityChangeComponent.LLI(str, cityBean.nearbyTabName, true);
            }
        }
    }

    public static final void onChanged$23(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String cardId;
        NearbyC2BulletCard nearbyC2BulletCard;
        String cardId2;
        int positionInModule$default;
        boolean z;
        boolean z2;
        String str;
        String str2;
        Aweme aweme;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        String str3 = (String) obj;
        NearbyC2CardData nearbyC2CardData = ((NearbyC2LynxPresenter) aObjectS161S0100000_23.l0).f;
        String str4 = null;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
            cardId = nearbyC2DynamicCard2.getCardId();
        } else {
            cardId = null;
        }
        if (TextUtils.equals(cardId, str3) && (nearbyC2BulletCard = ((NearbyC2LynxPresenter) aObjectS161S0100000_23.l0).r) != null) {
            C992020boT c992020boT = new C992020boT("onCardShowOnceEvent");
            NearbyC2LynxPresenter nearbyC2LynxPresenter = (NearbyC2LynxPresenter) aObjectS161S0100000_23.l0;
            NearbyC2CardData nearbyC2CardData2 = nearbyC2LynxPresenter.f;
            if (nearbyC2CardData2 == null || (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) == null || (cardId2 = nearbyC2DynamicCard.getCardId()) == null) {
                cardId2 = "";
            }
            c992020boT.LIZJ = cardId2;
            NearbyC2CardData nearbyC2CardData3 = nearbyC2LynxPresenter.f;
            boolean z3 = true;
            if (nearbyC2CardData3 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            c992020boT.LJ = positionInModule$default;
            c992020boT.LJFF = nearbyC2LynxPresenter.z;
            NearbyC2CardData nearbyC2CardData4 = nearbyC2LynxPresenter.f;
            if (nearbyC2CardData4 != null && nearbyC2CardData4.isCache()) {
                z = true;
            } else {
                z = false;
            }
            c992020boT.LJIIL = z;
            NearbyC2CardData nearbyC2CardData5 = nearbyC2LynxPresenter.f;
            if (nearbyC2CardData5 != null && nearbyC2CardData5.isPreload()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c992020boT.LJIILIIL = z2;
            C980760bWJ c980760bWJ = nearbyC2LynxPresenter.j;
            if (c980760bWJ != null) {
                str = c980760bWJ.b;
            } else {
                str = null;
            }
            c992020boT.LJIIIIZZ = str;
            if (c980760bWJ != null) {
                str2 = c980760bWJ.c;
            } else {
                str2 = null;
            }
            c992020boT.LJII = str2;
            if (c980760bWJ != null) {
                str4 = c980760bWJ.a;
            }
            c992020boT.LJIIIZ = str4;
            NearbyC2CardData nearbyC2CardData6 = nearbyC2LynxPresenter.f;
            if (nearbyC2CardData6 == null || (aweme = nearbyC2CardData6.getAweme()) == null || !aweme.nearbyIsRight) {
                z3 = false;
            }
            c992020boT.LJI = z3;
            nearbyC2BulletCard.LJFF("onCardShowOnceEvent", c992020boT);
        }
    }

    public static final void onChanged$26(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        final View viewHh0;
        SharkContainerView sharkContainerView;
        int iLJIIJ;
        DiamondCardOperateInfo diamondCardOperateInfo = (DiamondCardOperateInfo) obj;
        if (diamondCardOperateInfo.getCardType() >= 0) {
            SharkContainerView sharkContainerView2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).T;
            Object obj2 = null;
            if (sharkContainerView2 != null) {
                viewHh0 = sharkContainerView2.Hh0(diamondCardOperateInfo.getCardType());
            } else {
                viewHh0 = null;
            }
            if (TextUtils.equals(diamondCardOperateInfo.getOperateType(), "hide") && viewHh0 != null && viewHh0.getVisibility() == 0) {
                int height = viewHh0.getHeight();
                if (diamondCardOperateInfo.getAnimation() && height > 0) {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(viewHh0, 99));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.07np
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view = viewHh0;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view = viewHh0;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                        }
                    });
                    valueAnimatorOfInt.start();
                    return;
                }
                if (viewHh0 == null) {
                    return;
                }
                viewHh0.setVisibility(8);
                return;
            }
            if (!TextUtils.equals(diamondCardOperateInfo.getOperateType(), "show") || viewHh0 == null || viewHh0.getVisibility() != 8 || (sharkContainerView = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).T) == null) {
                return;
            }
            int cardType = diamondCardOperateInfo.getCardType();
            Iterator<T> it = sharkContainerView.getCardElement().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AbsElement) next).LJI() == cardType) {
                    obj2 = next;
                    break;
                }
            }
            AbsElement absElement = (AbsElement) obj2;
            if (absElement == null || (iLJIIJ = absElement.LJIIJ()) <= 0) {
                return;
            }
            if (diamondCardOperateInfo.getAnimation()) {
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, iLJIIJ);
                valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(viewHh0, 100));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.07nq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewHh0.setVisibility(0);
                    }
                });
                valueAnimatorOfInt2.start();
                return;
            }
            if (viewHh0 == null) {
                return;
            }
            viewHh0.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$29(Y.AObjectS161S0100000_23 r3, java.lang.Object r4) {
        /*
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2 = 0
            if (r4 == 0) goto L64
            int r1 = r4.intValue()
            r0 = 5
            if (r1 != r0) goto L65
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r0 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r0
            X.0bKt r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            if (r0 != 0) goto L2e
            com.bytedance.keva.Keva r0 = X.C1003980c7l.LIZ
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r0 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r0
            X.0bKt r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            boolean r0 = X.C1003980c7l.LJIIL(r0)
            if (r0 == 0) goto L43
        L2e:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r0 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r0
            X.0bkZ r1 = r0.g
            if (r1 == 0) goto L43
            X.0bKt r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            int r0 = X.C0GAP.LIZ(r0)
            r1.LIZIZ(r0)
        L43:
            java.lang.Object r1 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r1 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r1
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond$DiamondEnterMethod r0 = com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond.DiamondEnterMethod.TAB_SWITCH
            r1.P = r0
            boolean r0 = r1.f8738t
            if (r0 == 0) goto L64
            r1.f8738t = r2
            X.0bKt r0 = r1.a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            X.0brK r0 = X.C989900bl3.LJIIL(r0)
            if (r0 == 0) goto L64
            X.0bzo r0 = r0.LJIJJ
            if (r0 == 0) goto L64
            r0.LIZJ()
        L64:
            return
        L65:
            int r1 = r4.intValue()
            r0 = 6
            if (r1 == r0) goto L73
            int r1 = r4.intValue()
            r0 = 7
            if (r1 != r0) goto L64
        L73:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r0 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r0
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r0 = r0.N
            if (r0 == 0) goto L64
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L64
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L64
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond r0 = (com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond) r0
            com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView r0 = r0.T
            if (r0 == 0) goto L64
            X.0bpR r0 = r0.getGlobalConfig()
            if (r0 == 0) goto L64
            X.0bql r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L64
            java.util.HashMap<java.lang.String, java.util.LinkedList<java.util.Map<java.lang.String, java.lang.String>>> r0 = r0.LIZJ
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS161S0100000_23.onChanged$29(Y.AObjectS161S0100000_23, java.lang.Object):void");
    }

    public static final void onChanged$34(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        MutableLiveData<C984020bbZ> mutableLiveData;
        C984020bbZ value;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<C984020bbZ> mutableLiveData2;
        if (((Boolean) obj).booleanValue()) {
            NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
            ViewExtensionsKt.LJIIIZ((View) nearbyC2Diamond.F.getValue());
            ((View) nearbyC2Diamond.F.getValue()).setVisibility(0);
            nearbyC2Diamond.E.addView((View) nearbyC2Diamond.F.getValue());
            return;
        }
        ((View) ((NearbyC2Diamond) aObjectS161S0100000_23.l0).F.getValue()).setVisibility(8);
        NearbyDiamondVM nearbyDiamondVM2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N;
        if (nearbyDiamondVM2 == null || (mutableLiveData = nearbyDiamondVM2.f7929m) == null || (value = mutableLiveData.getValue()) == null) {
            return;
        }
        NearbyC2Diamond nearbyC2Diamond2 = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
        if (nearbyC2Diamond2.LJIILL() || !((C988690bj6) nearbyC2Diamond2.j.getValue()).LIZ(nearbyC2Diamond2.T, value, new C988680bj5(nearbyC2Diamond2, value)) || (nearbyDiamondVM = nearbyC2Diamond2.N) == null || (mutableLiveData2 = nearbyDiamondVM.f7929m) == null) {
            return;
        }
        mutableLiveData2.setValue(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$39(Y.AObjectS161S0100000_23 r4, java.lang.Object r5) {
        /*
            java.lang.Integer r5 = (java.lang.Integer) r5
            r3 = 0
            r2 = 1
            if (r5 == 0) goto L27
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L28
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r1 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r1
            X.0c0E r0 = r1.LJIIL
            if (r0 == 0) goto L27
            boolean r0 = r0.U
            if (r0 != r2) goto L27
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r1.LJJIJLIJ
            org.greenrobot.eventbus.EventBus r1 = X.C1002590c5W.LIZ(r0)
            X.0bks r0 = new X.0bks
            r0.<init>(r2)
            r1.post(r0)
        L27:
            return
        L28:
            int r1 = r5.intValue()
            r0 = 5
            if (r1 != r0) goto L78
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.LJJIJLIJ
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            r3 = 0
            if (r0 != 0) goto L4a
            com.bytedance.keva.Keva r0 = X.C1003980c7l.LIZ
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.LJJIJLIJ
            boolean r0 = X.C1003980c7l.LJIIL(r0)
            if (r0 == 0) goto L5b
        L4a:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            X.0bkZ r0 = r0.LJI
            if (r0 != 0) goto L58
            java.lang.String r0 = "nearbyRefreshManager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L58:
            r0.LIZIZ(r2)
        L5b:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            r0.LJIIZILJ = r2
            X.0c0E r0 = r0.LJIIL
            if (r0 == 0) goto L27
            boolean r0 = r0.U
            if (r0 != r2) goto L27
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            java.lang.String r0 = "skylight_resume_show"
            X.C20741315zE.LIZLLL(r1, r0, r3)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            r0.LJIJI(r2)
            return
        L78:
            int r1 = r5.intValue()
            r0 = 6
            if (r1 == r0) goto L86
            int r1 = r5.intValue()
            r0 = 7
            if (r1 != r0) goto L27
        L86:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2 r0 = (com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2) r0
            r0.LJIIZILJ = r3
            r0.LJIILIIL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS161S0100000_23.onChanged$39(Y.AObjectS161S0100000_23, java.lang.Object):void");
    }

    public static final void onChanged$1(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Integer num;
        C988640bj1 value;
        Object objZk1;
        String str;
        MutableLiveData<C988640bj1> mutableLiveData;
        String str2;
        MutableLiveData<C988640bj1> mutableLiveData2;
        Pair pair = (Pair) obj;
        if (pair != null && (num = (Integer) pair.getFirst()) != null) {
            int iIntValue = num.intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            String str3 = "other";
            String str4 = null;
            value = null;
            C988640bj1 value2 = null;
            if (iIntValue2 != 1) {
                if (iIntValue2 == 2) {
                    NearbyDiamondVM nearbyDiamondVM = ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).j;
                    if (nearbyDiamondVM != null && (mutableLiveData2 = nearbyDiamondVM.B) != null) {
                        value2 = mutableLiveData2.getValue();
                    }
                    String strLIZIZ = C997300bwz.LIZIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i);
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String strLJIIJ = C979750bUg.LJIIJ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i);
                    if (value2 != null && (str2 = value2.LJ) != null) {
                        str3 = str2;
                    }
                    NearbyC2DiamondComponent.LJJ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0, new C988600bix("hide", strLIZIZ, strValueOf, strLJIIJ, str3, "none", "0", "0"));
                    C988560bit c988560bit = (C988560bit) ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).s.getValue();
                    if (c988560bit != null) {
                        c988560bit.fl1("diamond", "is_visible", "0", SessionParamsType.COMMON_PARAMS);
                    }
                    C1002590c5W.LIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i).post(new C989780bkr(C0GAP.LIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i)));
                    return;
                }
                return;
            }
            NearbyDiamondVM nearbyDiamondVM2 = ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).j;
            if (nearbyDiamondVM2 != null && (mutableLiveData = nearbyDiamondVM2.B) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            C988560bit c988560bit2 = (C988560bit) ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).s.getValue();
            if (c988560bit2 != null) {
                objZk1 = c988560bit2.Zk1("diamond", "diamond_lifecycle_event");
            } else {
                objZk1 = null;
            }
            C988600bix c988600bix = (C988600bix) objZk1;
            if (c988600bix != null) {
                str4 = c988600bix.LIZ;
            }
            boolean zAreEqual = Intrinsics.areEqual(str4, "show");
            String strLIZIZ2 = C997300bwz.LIZIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i);
            String strValueOf2 = String.valueOf(System.currentTimeMillis());
            String strLJIIJ2 = C979750bUg.LJIIJ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i);
            if (zAreEqual) {
                if (value != null && (str = value.LJ) != null) {
                    str3 = str;
                }
            } else {
                str3 = LiveAudienceAvatarConfig.DEFAULT;
            }
            NearbyC2DiamondComponent.LJJ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0, new C988600bix("show", strLIZIZ2, strValueOf2, strLJIIJ2, str3, "none", "0", "0"));
            C988560bit c988560bit3 = (C988560bit) ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).s.getValue();
            if (c988560bit3 != null) {
                c988560bit3.fl1("diamond", "is_visible", ProfileManager.VERSION, SessionParamsType.COMMON_PARAMS);
            }
            if (iIntValue == 12 || iIntValue == 26) {
                ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).LJIJ();
                ((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).LJIIZILJ();
            }
            C1002590c5W.LIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i).post(new C989790bks(C0GAP.LIZ(((NearbyC2DiamondComponent) aObjectS161S0100000_23.l0).i)));
        }
    }

    public static final void onChanged$24(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Aweme awemeLJJI;
        String str;
        Boolean boolValueOf;
        Long lValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        RoomViewStats viewStats;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        String ownerUserIdString;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJIIZI();
            ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).v = (LambdaSubscriber) Flowable.LJJIL(((PlayProgressConfig) NearbyC2SearchPlayProgressSetting.LIZIZ.getValue()).getProgress_live(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0, 224), 27));
            ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJIIJ("firstFrame");
            NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0;
            C787530Uo8 c787530Uo8 = nearbyC2LivePreviewPresenter.u;
            if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.a) != null) {
                Room roomLJJII = nearbyC2LivePreviewPresenter.LJJII();
                if (roomLJJII != null) {
                    string = Long.valueOf(roomLJJII.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
        }
        Aweme awemeLJJI2 = ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJI();
        NearbyPageType pageType = ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJIFFI();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (awemeLJJI2 != null) {
            if (awemeLJJI2.isAd()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("life_is_ad", str);
            Room roomLIZ = AwemeUtilsKt.LIZ(awemeLJJI2);
            if (roomLIZ != null && (ownerUserIdString = roomLIZ.getOwnerUserIdString()) != null) {
                linkedHashMap.put("anchor_id", ownerUserIdString);
            }
            Room roomLIZ2 = AwemeUtilsKt.LIZ(awemeLJJI2);
            if (roomLIZ2 != null) {
                linkedHashMap.put("room_id", String.valueOf(roomLIZ2.getRoomId()));
            }
            Room roomLIZ3 = AwemeUtilsKt.LIZ(awemeLJJI2);
            if (roomLIZ3 != null && (roomSpecificSceneTypeInfo = roomLIZ3.sceneTypeInfo) != null) {
                boolValueOf = Boolean.valueOf(C547560LSt.LIZLLL(Boolean.valueOf(roomSpecificSceneTypeInfo.isLife()), false));
            } else {
                boolValueOf = null;
            }
            linkedHashMap.put("room_is_life", C547560LSt.LIZ(boolValueOf));
            Room roomLIZ4 = AwemeUtilsKt.LIZ(awemeLJJI2);
            if (roomLIZ4 != null && (viewStats = roomLIZ4.getViewStats()) != null) {
                lValueOf = Long.valueOf(C547560LSt.LIZJ(0L, Long.valueOf(viewStats.getDisplayValue())));
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("live_hot_cnt", String.valueOf(lValueOf));
            HashMap<String, String> nearbyTrackParam = awemeLJJI2.getNearbyTrackParam();
            if (nearbyTrackParam != null) {
                str2 = nearbyTrackParam.get("user_live_relation");
            } else {
                str2 = null;
            }
            linkedHashMap.put("user_live_relation", str2);
            HashMap<String, String> nearbyTrackParam2 = awemeLJJI2.getNearbyTrackParam();
            if (nearbyTrackParam2 != null) {
                str3 = nearbyTrackParam2.get("distance_label");
            } else {
                str3 = null;
            }
            linkedHashMap.put("distance_label", str3);
            HashMap<String, String> nearbyTrackParam3 = awemeLJJI2.getNearbyTrackParam();
            if (nearbyTrackParam3 != null) {
                str4 = nearbyTrackParam3.get("live_has_title");
            } else {
                str4 = null;
            }
            linkedHashMap.put("live_has_title", str4);
            HashMap<String, String> nearbyTrackParam4 = awemeLJJI2.getNearbyTrackParam();
            if (nearbyTrackParam4 != null) {
                str5 = nearbyTrackParam4.get("live_has_product");
            } else {
                str5 = null;
            }
            linkedHashMap.put("live_has_product", str5);
        }
        C997340bx3.LIZIZ(((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJI(), ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).LJJIFFI(), ((NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0).f, linkedHashMap);
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter2 = (NearbyC2LivePreviewPresenter) aObjectS161S0100000_23.l0;
        Aweme awemeLJJI3 = nearbyC2LivePreviewPresenter2.LJJI();
        if (awemeLJJI3 != null && awemeLJJI3.isAd() && (awemeLJJI = nearbyC2LivePreviewPresenter2.LJJI()) != null && AwemeRawAdExtensions.LIZIZ(awemeLJJI) != null) {
            AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(nearbyC2LivePreviewPresenter2.LJJI()), "play", null).LJIIIZ();
        }
    }

    public static final void onChanged$49(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String value;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                String value2 = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZIZ.g1.getValue();
                if (value2 != null && value2.length() != 0) {
                    NearbySkyLightEnterManager nearbySkyLightEnterManager = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                    C999310c0E c999310c0E = nearbySkyLightEnterManager.LIZIZ;
                    if (c999310c0E.W && c999310c0E.Z && !c999310c0E.f2780Y) {
                        nearbySkyLightEnterManager.LIZLLL();
                        ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJFF(1, false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 9) {
                String value3 = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZIZ.g1.getValue();
                if (value3 == null || value3.length() == 0) {
                    return;
                }
                NearbySkyLightEnterManager nearbySkyLightEnterManager2 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                C999310c0E c999310c0E2 = nearbySkyLightEnterManager2.LIZIZ;
                if (!c999310c0E2.W || !c999310c0E2.Z || c999310c0E2.f2780Y) {
                    return;
                }
                nearbySkyLightEnterManager2.LIZLLL();
                ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJFF(2, false);
                return;
            }
            if (num.intValue() == 2) {
                String value4 = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZIZ.g1.getValue();
                if (value4 == null || value4.length() == 0) {
                    return;
                }
                NearbySkyLightEnterManager nearbySkyLightEnterManager3 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                C999310c0E c999310c0E3 = nearbySkyLightEnterManager3.LIZIZ;
                if (!c999310c0E3.W || !c999310c0E3.Z || c999310c0E3.f2780Y) {
                    return;
                }
                nearbySkyLightEnterManager3.LIZLLL();
                ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJFF(0, false);
                return;
            }
            if (num.intValue() == 3) {
                NearbySkyLightEnterManager nearbySkyLightEnterManager4 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                if (!nearbySkyLightEnterManager4.LIZIZ.f2780Y) {
                    return;
                }
                nearbySkyLightEnterManager4.LIZJ(true);
                return;
            }
            if (num.intValue() == 4) {
                NearbySkyLightEnterManager nearbySkyLightEnterManager5 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                if (!nearbySkyLightEnterManager5.LIZIZ.f2780Y) {
                    return;
                }
                nearbySkyLightEnterManager5.LIZJ(false);
                return;
            }
            if (num.intValue() == 6) {
                String value5 = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZIZ.g1.getValue();
                if (value5 == null || value5.length() == 0) {
                    return;
                }
                NearbySkyLightEnterManager nearbySkyLightEnterManager6 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
                C999310c0E c999310c0E4 = nearbySkyLightEnterManager6.LIZIZ;
                if (!c999310c0E4.W || !c999310c0E4.Z) {
                    return;
                }
                nearbySkyLightEnterManager6.LIZLLL();
                ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LJFF(0, true);
                return;
            }
            if (num.intValue() != 8 || (value = ((NearbySkyLightEnterManager) aObjectS161S0100000_23.l0).LIZIZ.g1.getValue()) == null || value.length() == 0) {
                return;
            }
            final NearbySkyLightEnterManager nearbySkyLightEnterManager7 = (NearbySkyLightEnterManager) aObjectS161S0100000_23.l0;
            if (nearbySkyLightEnterManager7.LIZLLL.getVisibility() == 8) {
                return;
            }
            nearbySkyLightEnterManager7.LJIJJ.cancel();
            nearbySkyLightEnterManager7.LJIJJ.removeAllListeners();
            nearbySkyLightEnterManager7.LJIL.cancel();
            nearbySkyLightEnterManager7.LJIL.setDuration(300L);
            nearbySkyLightEnterManager7.LJIL.setInterpolator(new DecelerateInterpolator());
            nearbySkyLightEnterManager7.LJIL.setAnimationListener(new Animation.AnimationListener() { // from class: X.0c0u
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    nearbySkyLightEnterManager7.LIZLLL.setPadding(0, 0, 0, 0);
                }
            });
            nearbySkyLightEnterManager7.LIZLLL.startAnimation(nearbySkyLightEnterManager7.LJIL);
        }
    }

    public static final void onChanged$56(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        Integer style;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ;
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel;
        C999310c0E c999310c0E;
        String str;
        String str2;
        NearbyHalfScreenStruct halfScreen;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 5 || num.intValue() == 3) {
                NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel2 = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0;
                if (nearbyFullScreenFragmentPanel2.V4) {
                    RunnableC989610bka runnableC989610bka = nearbyFullScreenFragmentPanel2.X4;
                    if (runnableC989610bka != null) {
                        runnableC989610bka.run();
                    }
                    ((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).V4 = false;
                }
                NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel3 = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0;
                C999310c0E c999310c0E2 = nearbyFullScreenFragmentPanel3.l4;
                if (c999310c0E2 != null && c999310c0E2.U && nearbyFullScreenFragmentPanel3.Z4 && !C989900bl3.LJIILJJIL(nearbyFullScreenFragmentPanel3.LLZ().getPageType())) {
                    NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel4 = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0;
                    nearbyFullScreenFragmentPanel4.getClass();
                    NearbyFullScreenFragmentPanel.k(nearbyFullScreenFragmentPanel4, false, true, false, 2, null, null, 52);
                }
                NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ2 = C989900bl3.LJIIIZ(((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LLZ().getPageType());
                if (nearbyBottomDialogStructLJIIIZ2 != null && (halfScreen = nearbyBottomDialogStructLJIIIZ2.getHalfScreen()) != null) {
                    style = halfScreen.getStyle();
                } else {
                    style = null;
                }
                if (C989900bl3.LJIILJJIL(((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LLZ().getPageType()) && (c999310c0E = (nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).l4) != null) {
                    C980510bVu c980510bVu = new C980510bVu();
                    C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyFullScreenFragmentPanel.LLZ().getPageType());
                    if (c993790brKLJIIL != null) {
                        str = c993790brKLJIIL.LJJIJIL;
                    } else {
                        str = null;
                    }
                    String str3 = "";
                    if (str == null) {
                        str = "";
                    }
                    c980510bVu.LIZ = str;
                    C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(nearbyFullScreenFragmentPanel.LLZ().getPageType());
                    if (c993790brKLJIIL2 != null && (str2 = c993790brKLJIIL2.LJJIJL) != null) {
                        str3 = str2;
                    }
                    c980510bVu.LIZIZ = str3;
                    c999310c0E.q = c980510bVu;
                }
                NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ3 = C989900bl3.LJIIIZ(((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LLZ().getPageType());
                if (nearbyBottomDialogStructLJIIIZ3 != null && nearbyBottomDialogStructLJIIIZ3.getHalfScreen() != null) {
                    ((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LJJLIL(false);
                }
                if (num.intValue() == 5 && (nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).LLZ().getPageType())) != null && nearbyBottomDialogStructLJIIIZ.getHalfScreen() != null && style != null && style.intValue() == 0) {
                    NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel5 = (NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0;
                    nearbyFullScreenFragmentPanel5.a(null, C989900bl3.LIZLLL(nearbyFullScreenFragmentPanel5.LLZ().getPageType()), null, null, 0);
                }
                if (((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).g()) {
                    ((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).handlePause(true);
                }
            }
            if (num.intValue() == 6 || num.intValue() == 2) {
                NearbyPoiCardUnexposedMobHelper.LIZJ(Integer.valueOf(((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).x4), Long.valueOf(System.currentTimeMillis()), 398);
                if (!((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).P4) {
                    ((NearbyFullScreenFragmentPanel) aObjectS161S0100000_23.l0).fj().LJI();
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$58(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) {
        String str;
        BaseFamiliarModel baseFamiliarModel;
        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ;
        BaseFamiliarModel baseFamiliarModel2;
        BaseFamiliarModel baseFamiliarModel3;
        C09BC c09bc = (C09BC) obj;
        Object obj2 = null;
        if (c09bc == null || (str = c09bc.LIZ) == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1361505198:
                if (str.equals("action_unread_count_source")) {
                    Object obj3 = c09bc.LIZIZ;
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        C1024940cfZ.LJIIJJI = str2;
                        break;
                    }
                }
                break;
            case -896051995:
                if (str.equals("action_dot_familiar_aweme_ids")) {
                    Object obj4 = c09bc.LIZIZ;
                    if (obj4 != null) {
                        obj2 = obj4;
                    }
                    Set<String> set = (Set) obj2;
                    if (set != null) {
                        C1024940cfZ.LIZ = set;
                        break;
                    }
                }
                break;
            case -262190502:
                if (str.equals("action_enter_from")) {
                    Object obj5 = c09bc.LIZIZ;
                    if (obj5 != null) {
                        obj2 = obj5;
                    }
                    String str3 = (String) obj2;
                    if (str3 != null) {
                        C1024940cfZ.LJIIL = str3;
                        break;
                    }
                }
                break;
            case -33317912:
                if (str.equals("action_unread_count")) {
                    Object obj6 = c09bc.LIZIZ;
                    if (obj6 != null) {
                        obj2 = obj6;
                    }
                    Integer num = (Integer) obj2;
                    if (num != null) {
                        StoryFlowDataCenterLogic storyFlowDataCenterLogic = (StoryFlowDataCenterLogic) aObjectS161S0100000_23.l0;
                        int iIntValue = num.intValue();
                        C1024940cfZ.LJ(iIntValue);
                        C1023330ccy.LJIJJLI = iIntValue;
                        C1023330ccy.LJIL = FamiliarDotServiceImpl.a.LJIILIIL();
                        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ2 = storyFlowDataCenterLogic.LJIIIZ();
                        if (storyFlowFetchPresenterLJIIIZ2 != null && (baseFamiliarModel3 = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ2.getModel()) != null) {
                            baseFamiliarModel3.LJLJJL(iIntValue);
                            break;
                        }
                    }
                }
                break;
            case 337337919:
                if (str.equals("action_familiar_feed_context")) {
                    Object obj7 = c09bc.LIZIZ;
                    if (obj7 != null) {
                        obj2 = obj7;
                    }
                    String str4 = (String) obj2;
                    if (str4 != null && (storyFlowFetchPresenterLJIIIZ = ((StoryFlowDataCenterLogic) aObjectS161S0100000_23.l0).LJIIIZ()) != null && (baseFamiliarModel2 = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ.getModel()) != null) {
                        baseFamiliarModel2.LJJZ(str4);
                        break;
                    }
                }
                break;
            case 1268175712:
                if (str.equals("action_fake_unread_count")) {
                    Object obj8 = c09bc.LIZIZ;
                    if (obj8 != null) {
                        obj2 = obj8;
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 != null) {
                        C1024940cfZ.LJII = num2.intValue();
                        break;
                    }
                }
                break;
            case 1626544017:
                if (str.equals("action_enter_method")) {
                    Object obj9 = c09bc.LIZIZ;
                    if (obj9 != null) {
                        obj2 = obj9;
                    }
                    String str5 = (String) obj2;
                    if (str5 != null) {
                        C1024940cfZ.LJIILIIL = str5;
                        break;
                    }
                }
                break;
            case 1978421254:
                if (str.equals("action_dot_reduced_familiar_aweme_ids")) {
                    Object obj10 = c09bc.LIZIZ;
                    if (obj10 != null) {
                        obj2 = obj10;
                    }
                    Set<String> set2 = (Set) obj2;
                    if (set2 != null) {
                        StoryFlowFetchPresenter storyFlowFetchPresenterLJIIIZ3 = ((StoryFlowDataCenterLogic) aObjectS161S0100000_23.l0).LJIIIZ();
                        if (storyFlowFetchPresenterLJIIIZ3 != null && (baseFamiliarModel = (BaseFamiliarModel) storyFlowFetchPresenterLJIIIZ3.getModel()) != null) {
                            baseFamiliarModel.LJLJJLL(set2);
                        }
                        C1024940cfZ.LIZLLL = set2;
                        break;
                    }
                }
                break;
            case 2070804569:
                if (str.equals("action_dot_type")) {
                    Object obj11 = c09bc.LIZIZ;
                    if (obj11 != null) {
                        obj2 = obj11;
                    }
                    C1024940cfZ.LJIIIIZZ = (FamiliarDotType) obj2;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void onChanged$82(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) throws JSONException {
        String str;
        Object obj2;
        C1025020cfh c1025020cfhSV;
        MutableLiveData mutableLiveData;
        int i;
        C09BC c09bc = (C09BC) obj;
        Object obj3 = null;
        if (c09bc == null || (str = c09bc.LIZ) == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1361505198:
                if (str.equals("action_unread_count_source")) {
                    Object obj4 = c09bc.LIZIZ;
                    if (obj4 != null) {
                        obj3 = obj4;
                    }
                    String str2 = (String) obj3;
                    if (str2 != null) {
                        C1024940cfZ.LJIIJJI = str2;
                        break;
                    }
                }
                break;
            case -896051995:
                if (str.equals("action_dot_familiar_aweme_ids")) {
                    Object obj5 = c09bc.LIZIZ;
                    if (obj5 != null) {
                        obj3 = obj5;
                    }
                    Set<String> set = (Set) obj3;
                    if (set != null) {
                        C1024940cfZ.LIZ = set;
                        break;
                    }
                }
                break;
            case -262190502:
                if (str.equals("action_enter_from")) {
                    Object obj6 = c09bc.LIZIZ;
                    if (obj6 != null) {
                        obj3 = obj6;
                    }
                    String str3 = (String) obj3;
                    if (str3 != null) {
                        C1024940cfZ.LJIIL = str3;
                        break;
                    }
                }
                break;
            case -33317912:
                if (str.equals("action_unread_count")) {
                    Object obj7 = c09bc.LIZIZ;
                    if (obj7 != null) {
                        obj3 = obj7;
                    }
                    Integer num = (Integer) obj3;
                    if (num != null) {
                        FeedFamiliarFragment feedFamiliarFragment = (FeedFamiliarFragment) aObjectS161S0100000_23.l0;
                        int iIntValue = num.intValue();
                        C1024940cfZ.LJ(iIntValue);
                        C1023330ccy.LJIJJLI = iIntValue;
                        C1023330ccy.LJIL = FamiliarDotServiceImpl.a.LJIILIIL();
                        ((BaseFamiliarModel) feedFamiliarFragment.r.getModel()).LJLJJL(iIntValue);
                        break;
                    }
                }
                break;
            case 22405807:
                if (str.equals("action_remove_recommend_user_card")) {
                    Object obj8 = c09bc.LIZIZ;
                    if (obj8 != null) {
                        obj3 = obj8;
                    }
                    String str4 = (String) obj3;
                    if (str4 != null) {
                        FeedFamiliarFragment feedFamiliarFragment2 = (FeedFamiliarFragment) aObjectS161S0100000_23.l0;
                        List<Aweme> items = feedFamiliarFragment2.TV().getAdapter().getItems();
                        if (items != null) {
                            Iterator<Aweme> it = items.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (!TextUtils.equals(it.next().getAid(), str4)) {
                                    i++;
                                }
                            }
                            i = -1;
                        } else {
                            i = -1;
                        }
                        feedFamiliarFragment2.TV().onItemDeleted(i);
                        break;
                    }
                }
                break;
            case 145915601:
                if (str.equals("action_showing_avatar_info") && (obj2 = c09bc.LIZIZ) != null && (c1025020cfhSV = ((FeedFamiliarFragment) aObjectS161S0100000_23.l0).SV()) != null && (mutableLiveData = c1025020cfhSV.f) != null) {
                    mutableLiveData.setValue(obj2);
                    break;
                }
                break;
            case 337337919:
                if (str.equals("action_familiar_feed_context")) {
                    Object obj9 = c09bc.LIZIZ;
                    if (obj9 != null) {
                        obj3 = obj9;
                    }
                    String str5 = (String) obj3;
                    if (str5 != null) {
                        ((BaseFamiliarModel) ((FeedFamiliarFragment) aObjectS161S0100000_23.l0).r.getModel()).LJJZ(str5);
                        break;
                    }
                }
                break;
            case 1268175712:
                if (str.equals("action_fake_unread_count")) {
                    Object obj10 = c09bc.LIZIZ;
                    if (obj10 != null) {
                        obj3 = obj10;
                    }
                    Integer num2 = (Integer) obj3;
                    if (num2 != null) {
                        C1024940cfZ.LJII = num2.intValue();
                        break;
                    }
                }
                break;
            case 1626544017:
                if (str.equals("action_enter_method")) {
                    Object obj11 = c09bc.LIZIZ;
                    if (obj11 != null) {
                        obj3 = obj11;
                    }
                    String str6 = (String) obj3;
                    if (str6 != null) {
                        C1024940cfZ.LJIILIIL = str6;
                        break;
                    }
                }
                break;
            case 1978421254:
                if (str.equals("action_dot_reduced_familiar_aweme_ids")) {
                    Object obj12 = c09bc.LIZIZ;
                    if (obj12 != null) {
                        obj3 = obj12;
                    }
                    Set<String> set2 = (Set) obj3;
                    if (set2 != null) {
                        ((BaseFamiliarModel) ((FeedFamiliarFragment) aObjectS161S0100000_23.l0).r.getModel()).LJLJJLL(set2);
                        C1024940cfZ.LIZLLL = set2;
                        break;
                    }
                }
                break;
            case 2070804569:
                if (str.equals("action_dot_type")) {
                    Object obj13 = c09bc.LIZIZ;
                    if (obj13 != null) {
                        obj3 = obj13;
                    }
                    C1024940cfZ.LJIIIIZZ = (FamiliarDotType) obj3;
                    break;
                }
                break;
        }
    }

    public static final void onChanged$27(AObjectS161S0100000_23 aObjectS161S0100000_23, Object obj) throws JSONException {
        C988640bj1 value;
        String str;
        List<AbsElement<?>> cardElement;
        String str2;
        MutableLiveData<C988640bj1> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        C988640bj1 value2;
        Object objZk1;
        String str3;
        String str4;
        MutableLiveData<Boolean> mutableLiveData3;
        String str5;
        MutableLiveData<C988640bj1> mutableLiveData4;
        Integer num = (Integer) obj;
        String str6 = "none";
        String str7 = "other";
        String str8 = ProfileManager.VERSION;
        String str9 = "0";
        if (num != null) {
            if (num.intValue() == 1) {
                SharkContainerView sharkContainerView = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).T;
                if (sharkContainerView != null) {
                    sharkContainerView.LJ();
                }
                NearbyDiamondVM nearbyDiamondVM = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N;
                if (nearbyDiamondVM != null && (mutableLiveData4 = nearbyDiamondVM.B) != null) {
                    value2 = mutableLiveData4.getValue();
                } else {
                    value2 = null;
                }
                C988560bit c988560bit = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).s;
                if (c988560bit != null) {
                    objZk1 = c988560bit.Zk1("diamond", "diamond_lifecycle_event");
                } else {
                    objZk1 = null;
                }
                C988600bix c988600bix = (C988600bix) objZk1;
                if (c988600bix != null) {
                    str3 = c988600bix.LIZ;
                } else {
                    str3 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(str3, "show");
                String strLIZIZ = C997300bwz.LIZIZ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType());
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String strLJIIJ = C979750bUg.LJIIJ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType());
                if (zAreEqual) {
                    if (value2 != null && (str5 = value2.LJ) != null) {
                        str7 = str5;
                    }
                } else {
                    str7 = LiveAudienceAvatarConfig.DEFAULT;
                }
                NearbyC2Diamond.DiamondRefreshType refreshType = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).f8734O;
                Intrinsics.checkNotNullParameter(refreshType, "refreshType");
                int i = C980420bVl.LIZ[refreshType.ordinal()];
                if (i == 1) {
                    str6 = "manual_refresh";
                } else if (i == 2) {
                    str6 = "auto_refresh";
                }
                C988960bjX c988960bjX = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).K;
                if (c988960bjX == null || !c988960bjX.g) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                if (c988960bjX != null && c988960bjX.h) {
                    str9 = ProfileManager.VERSION;
                }
                NearbyC2Diamond.LJJIII((NearbyC2Diamond) aObjectS161S0100000_23.l0, new C988600bix("show", strLIZIZ, strValueOf, strLJIIJ, str7, str6, str9, str4));
                C988560bit c988560bit2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).s;
                if (c988560bit2 != null) {
                    c988560bit2.fl1("diamond", "is_visible", ProfileManager.VERSION, SessionParamsType.COMMON_PARAMS);
                }
                int i2 = C988880bjP.LIZ[((NearbyC2Diamond) aObjectS161S0100000_23.l0).P.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C20741315zE.LIZLLL(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType(), "skylight_resume_show", null);
                        ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJJ(true);
                    }
                } else {
                    NearbyC2Diamond nearbyC2Diamond = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
                    NearbyC2Diamond.DiamondRefreshType diamondRefreshType = nearbyC2Diamond.f8734O;
                    if (diamondRefreshType == NearbyC2Diamond.DiamondRefreshType.MANUALLY) {
                        NearbyDiamondVM nearbyDiamondVM2 = nearbyC2Diamond.N;
                        if (nearbyDiamondVM2 != null && (mutableLiveData3 = nearbyDiamondVM2.d) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
                            C20741315zE.LIZLLL(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType(), "skylight_show", null);
                            ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJJ(true);
                        } else {
                            C20741315zE.LIZLLL(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType(), "skylight_show", null);
                            ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJJ(false);
                        }
                    } else if (diamondRefreshType == NearbyC2Diamond.DiamondRefreshType.AUTO) {
                        C20741315zE.LIZLLL(nearbyC2Diamond.a.getPageType(), "skylight_show", null);
                        ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJJ(false);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send show event by live data changed ");
                sb.append(((NearbyC2Diamond) aObjectS161S0100000_23.l0).P);
                StringBuilderCache.release(sb);
                ((NearbyC2Diamond) aObjectS161S0100000_23.l0).LJIIZILJ();
                NearbyC2Diamond nearbyC2Diamond2 = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
                nearbyC2Diamond2.P = NearbyC2Diamond.DiamondEnterMethod.UNKNOWN;
                C1002590c5W.LIZ(nearbyC2Diamond2.a.getPageType()).post(new C989790bks(C0GAP.LIZ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType())));
                return;
            }
            if (num.intValue() == 2) {
                SharkContainerView sharkContainerView2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).T;
                if (sharkContainerView2 != null) {
                    SharkViewModel sharkViewModel = sharkContainerView2.g;
                    if (sharkViewModel != null && (mutableLiveData2 = sharkViewModel.b) != null) {
                        mutableLiveData2.setValue(1);
                    }
                    for (AbsElement<?> absElement : sharkContainerView2.getCardElement()) {
                        InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) ((LinkedHashMap) sharkContainerView2.h).get(absElement.LJIILL());
                        if (interfaceC989000bjb != null) {
                            interfaceC989000bjb.LIZIZ(absElement);
                        }
                    }
                }
                NearbyDiamondVM nearbyDiamondVM3 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).N;
                if (nearbyDiamondVM3 != null && (mutableLiveData = nearbyDiamondVM3.B) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                String strLIZIZ2 = C997300bwz.LIZIZ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType());
                String strValueOf2 = String.valueOf(System.currentTimeMillis());
                String strLJIIJ2 = C979750bUg.LJIIJ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType());
                if (value != null && (str2 = value.LJ) != null) {
                    str7 = str2;
                }
                NearbyC2Diamond.DiamondRefreshType refreshType2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).f8734O;
                Intrinsics.checkNotNullParameter(refreshType2, "refreshType");
                int i3 = C980420bVl.LIZ[refreshType2.ordinal()];
                if (i3 == 1) {
                    str6 = "manual_refresh";
                } else if (i3 == 2) {
                    str6 = "auto_refresh";
                }
                C988960bjX c988960bjX2 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).K;
                if (c988960bjX2 == null || !c988960bjX2.g) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                if (c988960bjX2 == null || !c988960bjX2.h) {
                    str8 = "0";
                }
                NearbyC2Diamond.LJJIII((NearbyC2Diamond) aObjectS161S0100000_23.l0, new C988600bix("hide", strLIZIZ2, strValueOf2, strLJIIJ2, str7, str6, str8, str));
                C988560bit c988560bit3 = ((NearbyC2Diamond) aObjectS161S0100000_23.l0).s;
                if (c988560bit3 != null) {
                    c988560bit3.fl1("diamond", "is_visible", "0", SessionParamsType.COMMON_PARAMS);
                }
                C1002590c5W.LIZ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType()).post(new C989780bkr(C0GAP.LIZ(((NearbyC2Diamond) aObjectS161S0100000_23.l0).a.getPageType())));
                NearbyC2Diamond nearbyC2Diamond3 = (NearbyC2Diamond) aObjectS161S0100000_23.l0;
                SharkContainerView sharkContainerView3 = nearbyC2Diamond3.T;
                if (sharkContainerView3 != null && (cardElement = sharkContainerView3.getCardElement()) != null) {
                    Iterator<T> it = cardElement.iterator();
                    while (it.hasNext()) {
                        AbsElement absElement2 = (AbsElement) it.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("send show event to ");
                        sb2.append(absElement2.LJI());
                        StringBuilderCache.release(sb2);
                        final JSONObject jSONObjectLJIIIIZZ = nearbyC2Diamond3.LJIIIIZZ(absElement2.LJI());
                        jSONObjectLJIIIIZZ.put("show", false);
                        SharkContainerView sharkContainerView4 = nearbyC2Diamond3.T;
                        if (sharkContainerView4 != null) {
                            sharkContainerView4.LJFF(absElement2.LJI(), new InterfaceC978770bT6(jSONObjectLJIIIIZZ) { // from class: X.0bkD
                                public final Object LIZ;

                                @Override // X.InterfaceC978770bT6
                                public final String getName() {
                                    return "onSkylightShowChanged";
                                }

                                @Override // X.InterfaceC978770bT6
                                public final Object getParams() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = jSONObjectLJIIIIZZ;
                                }
                            });
                        }
                    }
                }
            }
        }
    }
}
