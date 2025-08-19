package Y;

import X.AbstractC1656950t6w;
import X.AbstractC1662360tFf;
import X.AbstractC1665450tKe;
import X.AbstractC1684650tpc;
import X.C09BC;
import X.C09DR;
import X.C09DT;
import X.C0G0D;
import X.C0YC6;
import X.C0ZRB;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C10XR;
import X.C1277010jE8;
import X.C1301740js1;
import X.C1348690l5k;
import X.C14HE;
import X.C1653960t27;
import X.C1654970t3k;
import X.C1655040t3r;
import X.C1655110t3y;
import X.C1655290t4G;
import X.C1655360t4N;
import X.C1655810t56;
import X.C1656030t5S;
import X.C1656590t6M;
import X.C1656670t6U;
import X.C1656920t6t;
import X.C1657420t7h;
import X.C1657730t8C;
import X.C1657820t8L;
import X.C1657890t8S;
import X.C1658410t9I;
import X.C1659250tAe;
import X.C1660260tCH;
import X.C1660850tDE;
import X.C1661300tDx;
import X.C1662030tF8;
import X.C1662350tFe;
import X.C1662590tG2;
import X.C1662600tG3;
import X.C1662670tGA;
import X.C1663570tHc;
import X.C1664430tJ0;
import X.C1665260tKL;
import X.C1666140tLl;
import X.C1666750tMk;
import X.C1669400tR1;
import X.C1669830tRi;
import X.C1670170tSG;
import X.C1670270tSQ;
import X.C1670630tT0;
import X.C1672100tVN;
import X.C1672530tW4;
import X.C1673130tX2;
import X.C1673160tX5;
import X.C1673210tXA;
import X.C1673830tYA;
import X.C1676090tbo;
import X.C1676140tbt;
import X.C1676200tbz;
import X.C1676260tc5;
import X.C1676270tc6;
import X.C1676390tcI;
import X.C1679780thl;
import X.C1683810toG;
import X.C1690370tyq;
import X.C1690660tzJ;
import X.C1692470u2E;
import X.C1692690u2a;
import X.C1692800u2l;
import X.C1695660u7N;
import X.C1700320uEt;
import X.C195J;
import X.C20168413p1;
import X.C20279914Gs;
import X.C215181192y;
import X.C21629519e6;
import X.C2305108tq;
import X.C532180KnF;
import X.C818850VxY;
import X.C901903Xq;
import X.C920003bv;
import X.C929260aBF;
import X.C952780anB;
import X.InterfaceC1312030k8c;
import X.InterfaceC1657930t8W;
import X.InterfaceC1659530tB6;
import X.InterfaceC1660960tDP;
import X.InterfaceC1662150tFK;
import X.InterfaceC1662160tFL;
import X.InterfaceC1670280tSR;
import X.InterfaceC1672090tVM;
import X.InterfaceC1676010tbg;
import X.InterfaceC1681720tkt;
import X.InterfaceC1684010toa;
import X.InterfaceC1684230tow;
import X.InterfaceC1684460tpJ;
import X.InterfaceC1695680u7P;
import X.InterfaceC1969607gp;
import X.RunnableC1670410tSe;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.presenter.DirectPlayCGCardPresenter;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.holder.video.VideoCoverPresenter;
import com.bytedance.android.horizon.livephoto.LivePhotoPlayer;
import com.bytedance.android.horizon.player.HorizonPlayerController;
import com.bytedance.android.horizon.presenter.VideoPlayerPresenter;
import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.FeedPhotosIndexViewPresenter;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosCustomIndicatorPresenter;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.PhotosProgressPresenter;
import com.bytedance.ies.ugc.aweme.horizon.presenter.HorizonPhotosMobPresenter;
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardLifecycleState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedCardState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedVideoPlayState;
import com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotosScaleTransPresenter;
import com.bytedance.ies.ugc.aweme.photos.log.PhotosALog;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent;
import com.ss.android.ugc.aweme.aggregation.story.presenter.newstyle.FeedSocialStyleTimeAndTagSwiperPresenter;
import com.ss.android.ugc.aweme.aggregation.ui.BaseFeedStoryListPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.bigcard.viewholder.FeedCardPagerHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter;
import com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesMobPresenter;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomPoiSupplementProvider;
import com.ss.android.ugc.aweme.feed.consistency_check.FeedConsistencyCheckPresenter;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.long_press.ab.LongPressPanelLaunchOpt;
import com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntrancePositionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeVideoCalcPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.UniCleanModeComponent;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.danmaku.presenter.FeedPadDanmakuPresenter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.DisableFeedCoverAnimationOfFirstVideo;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedCoverPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFDislikeComponent;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.im.incentive.IMIncentiveShareIconPresenter;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FamiliarFeedIMGreetViewHolder;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardPagerViewHolder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCustomAboveTitleModule;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedInnerLandscapeAnimEvent;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplayinner.FeedDirectPlayInnerBottomNavigationComponent;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.experiment.IAAWithStandByPaidWayExperiment;
import com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentBlockPresenterV2;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentBlockPresenterV2;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoChapterBarPresenter;
import com.ss.android.ugc.aweme.pinch.quick.presenter.StoryProgressCleanModePresenter;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesCollectGuidePresenter;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.poi.feed.PoiCardPresenter;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.QuestionnaireStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class AObserverS263S0100000_33 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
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
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
            case 105:
                onChanged$105(this, obj);
                break;
            case 106:
                onChanged$106(this, obj);
                break;
            case 107:
                onChanged$107(this, obj);
                break;
            case 108:
                onChanged$108(this, obj);
                break;
            case 109:
                onChanged$109(this, obj);
                break;
            case 110:
                onChanged$110(this, obj);
                break;
            case 111:
                onChanged$111(this, obj);
                break;
            case 112:
                onChanged$112(this, obj);
                break;
            case 113:
                onChanged$113(this, obj);
                break;
            case 114:
                onChanged$114(this, obj);
                break;
            case 115:
                onChanged$115(this, obj);
                break;
            case 116:
                onChanged$116(this, obj);
                break;
            case 117:
                onChanged$117(this, obj);
                break;
            case 118:
                onChanged$118(this, obj);
                break;
            case 119:
                onChanged$119(this, obj);
                break;
            case 120:
                onChanged$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onChanged$121(this, obj);
                break;
            case 122:
                onChanged$122(this, obj);
                break;
            case 123:
                onChanged$123(this, obj);
                break;
            case 124:
                onChanged$124(this, obj);
                break;
            case 125:
                onChanged$125(this, obj);
                break;
            case 126:
                onChanged$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onChanged$127(this, obj);
                break;
            case 128:
                onChanged$128(this, obj);
                break;
            case 129:
                onChanged$129(this, obj);
                break;
            case 130:
                onChanged$130(this, obj);
                break;
            case 131:
                onChanged$131(this, obj);
                break;
            case 132:
                onChanged$132(this, obj);
                break;
            case 133:
                onChanged$133(this, obj);
                break;
            case 134:
                onChanged$134(this, obj);
                break;
            case 135:
                onChanged$135(this, obj);
                break;
            case 136:
                onChanged$136(this, obj);
                break;
            case 137:
                onChanged$137(this, obj);
                break;
            case 138:
                onChanged$138(this, obj);
                break;
            case 139:
                onChanged$139(this, obj);
                break;
            case 140:
                onChanged$140(this, obj);
                break;
            case 141:
                onChanged$141(this, obj);
                break;
            case 142:
                onChanged$142(this, obj);
                break;
            case 143:
                onChanged$143(this, obj);
                break;
            case 144:
                onChanged$144(this, obj);
                break;
            case 145:
                onChanged$145(this, obj);
                break;
            case 146:
                onChanged$146(this, obj);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onChanged$147(this, obj);
                break;
            case 148:
                onChanged$148(this, obj);
                break;
            case 149:
                onChanged$149(this, obj);
                break;
            case 150:
                onChanged$150(this, obj);
                break;
            case 151:
                onChanged$151(this, obj);
                break;
            case 152:
                onChanged$152(this, obj);
                break;
            case 153:
                onChanged$153(this, obj);
                break;
            case 154:
                onChanged$154(this, obj);
                break;
            case 155:
                onChanged$155(this, obj);
                break;
            case 156:
                onChanged$156(this, obj);
                break;
            case 157:
                onChanged$157(this, obj);
                break;
            case 158:
                onChanged$158(this, obj);
                break;
            case 159:
                onChanged$159(this, obj);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onChanged$160(this, obj);
                break;
            case 161:
                onChanged$161(this, obj);
                break;
            case 162:
                onChanged$162(this, obj);
                break;
            case 163:
                onChanged$163(this, obj);
                break;
            case 164:
                onChanged$164(this, obj);
                break;
            case 165:
                onChanged$165(this, obj);
                break;
            case 166:
                onChanged$166(this, obj);
                break;
            case 167:
                onChanged$167(this, obj);
                break;
            case 168:
                onChanged$168(this, obj);
                break;
            case 169:
                onChanged$169(this, obj);
                break;
            case 170:
                onChanged$170(this, obj);
                break;
            case 171:
                onChanged$171(this, obj);
                break;
            case 172:
                onChanged$172(this, obj);
                break;
            case 173:
                onChanged$173(this, obj);
                break;
        }
    }

    public static final void onChanged$60(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((C1673210tXA) aObserverS263S0100000_33.l0).LJJLIIIJLLLLLLLZ();
    }

    public static final void onChanged$96(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoViewHolder) aObserverS263S0100000_33.l0).LJLIIIL(obj);
    }

    public AObserverS263S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C952780anB it = (C952780anB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbstractC1684650tpc) aObserverS263S0100000_33.l0).Y(it);
    }

    public static final void onChanged$102(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((com.ss.android.ugc.aweme.compat.nullable.Observer) aObserverS263S0100000_33.l0).onChanged(Unit.INSTANCE);
    }

    public static final void onChanged$133(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0).LLLIILIL();
    }

    public static final void onChanged$137(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        ((FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0).V();
    }

    public static final void onChanged$166(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0).LJIIIZ(((Number) obj).floatValue(), true, true);
    }

    public static final void onChanged$167(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((CommonHorizonPresenter) aObserverS263S0100000_33.l0).x0();
        }
    }

    public static final void onChanged$170(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        AbstractC1656950t6w abstractC1656950t6w = (AbstractC1656950t6w) aObserverS263S0100000_33.l0;
        abstractC1656950t6w.getClass();
        abstractC1656950t6w.y0(((C929260aBF) obj).LIZ);
    }

    public static final void onChanged$3(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Function0<Unit> function0 = ((HorizonView) aObserverS263S0100000_33.l0).y;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onChanged$33(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FeedPhotosIndexViewPresenter) aObserverS263S0100000_33.l0).X();
        }
    }

    public static final void onChanged$34(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhotosCustomIndicatorPresenter) aObserverS263S0100000_33.l0).f7698t = false;
    }

    public static final void onChanged$35(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhotosCustomIndicatorPresenter) aObserverS263S0100000_33.l0).f7698t = true;
    }

    public static final void onChanged$36(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((PhotosProgressPresenter) aObserverS263S0100000_33.l0).a0(((Number) obj).intValue());
    }

    public static final void onChanged$37(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhotosProgressPresenter) aObserverS263S0100000_33.l0).f7700t = false;
    }

    public static final void onChanged$38(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PhotosProgressPresenter) aObserverS263S0100000_33.l0).f7700t = true;
    }

    public static final void onChanged$4(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Function0<Unit> function0 = ((HorizonView) aObserverS263S0100000_33.l0).z;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onChanged$58(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Set set = (Set) obj;
        if (set != null) {
            ((HorizonPhotosMobPresenter) aObserverS263S0100000_33.l0).v.addAll(set);
        }
    }

    public static final void onChanged$62(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Number) obj).intValue();
        ((C1654970t3k) aObserverS263S0100000_33.l0).f3550m = true;
    }

    public static final void onChanged$63(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Number) obj).intValue();
        ((C1654970t3k) aObserverS263S0100000_33.l0).f3550m = false;
    }

    public static final void onChanged$66(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C1655360t4N) aObserverS263S0100000_33.l0).LJIIJ = true;
    }

    public static final void onChanged$68(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((BaseFeedStoryListPlayerView) aObserverS263S0100000_33.l0).v = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$69(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((BaseFeedStoryListPlayerView) aObserverS263S0100000_33.l0).w = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$74(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).e = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$76(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((FeedAggregatedPlayerView) aObserverS263S0100000_33.l0).LJJI = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$79(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((FeedAggregatedPlayerView) aObserverS263S0100000_33.l0).LJIL = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$8(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA.Yk1(((C1662600tG3) aObserverS263S0100000_33.l0).n, true);
    }

    public static final void onChanged$82(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseStoryProgressPresenter) aObserverS263S0100000_33.l0).y = false;
    }

    public static final void onChanged$83(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseStoryProgressPresenter) aObserverS263S0100000_33.l0).y = true;
    }

    public static final void onChanged$86(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((StoryProgressPresenter) aObserverS263S0100000_33.l0).r0(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$88(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Set set = (Set) obj;
        if (set != null) {
            ((SlidesMobPresenter) aObserverS263S0100000_33.l0).z.addAll(set);
        }
    }

    public static final void onChanged$89(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoViewHolder) aObserverS263S0100000_33.l0).u = (Disposable) obj;
    }

    public static final void onChanged$9(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA.Yk1(((C1662600tG3) aObserverS263S0100000_33.l0).n, false);
    }

    public static final void onChanged$90(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoViewHolder) aObserverS263S0100000_33.l0).H = (Runnable) obj;
    }

    public static final void onChanged$91(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoViewHolder) aObserverS263S0100000_33.l0).G = (C10XR) obj;
    }

    public static final void onChanged$95(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoViewHolder) aObserverS263S0100000_33.l0).openCleanMode(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$99(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        videoViewHolder.getClass();
        videoViewHolder.K = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$1(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        HunterContainerView hunterContainerViewU = ((AbstractC1684650tpc) aObserverS263S0100000_33.l0).U();
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 4;
        }
        hunterContainerViewU.setVisibility(i);
    }

    public static final void onChanged$10(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA.al1(((C1662600tG3) aObserverS263S0100000_33.l0).n, (MediaError) ((Pair) obj).getSecond());
    }

    public static final void onChanged$104(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        InterfaceC1312030k8c listener;
        Intrinsics.checkNotNullParameter(it, "it");
        LongPressLayout longPressLayout = ((FeedLongPressLayoutPresenter) aObserverS263S0100000_33.l0).e;
        if (longPressLayout != null && (listener = longPressLayout.getListener()) != null) {
            listener.LIZ(0.0f, 0.0f);
        }
    }

    public static final void onChanged$11(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA c1662670tGA = ((C1662600tG3) aObserverS263S0100000_33.l0).n;
        Unit value = Unit.INSTANCE;
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.f.LJI(value);
    }

    public static final void onChanged$112(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (((Number) obj).intValue() == 1) {
            ((UniCleanModeComponent) aObserverS263S0100000_33.l0).LJJZ("slide");
        }
    }

    public static final void onChanged$116(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedCoverPresenter feedCoverPresenter = (FeedCoverPresenter) aObserverS263S0100000_33.l0;
        feedCoverPresenter.z = false;
        feedCoverPresenter.s.c = false;
    }

    public static final void onChanged$12(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA c1662670tGA = ((C1662600tG3) aObserverS263S0100000_33.l0).n;
        Unit value = Unit.INSTANCE;
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.g.LJI(value);
    }

    public static final void onChanged$121(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        AbstractC1665450tKe abstractC1665450tKe;
        String sourceId = (String) obj;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        FeedInteractStickerManager feedInteractStickerManager = ((FeedStickerPresenter) aObserverS263S0100000_33.l0).q;
        if (feedInteractStickerManager != null && (abstractC1665450tKe = feedInteractStickerManager.LJIILIIL) != null) {
            abstractC1665450tKe.LJJIIJZLJL(sourceId);
        }
    }

    public static final void onChanged$126(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C532180KnF c532180KnF;
        if (((Boolean) obj).booleanValue() && (c532180KnF = ((C1669830tRi) aObserverS263S0100000_33.l0).h) != null) {
            c532180KnF.a = true;
        }
    }

    public static final void onChanged$129(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        InterfaceC1676010tbg interfaceC1676010tbg;
        Configuration it = (Configuration) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewParent viewParent = ((FamiliarFeedIMGreetViewHolder) aObserverS263S0100000_33.l0).o;
        if ((viewParent instanceof InterfaceC1676010tbg) && (interfaceC1676010tbg = (InterfaceC1676010tbg) viewParent) != null) {
            interfaceC1676010tbg.LIZ(it);
        }
    }

    public static final void onChanged$13(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA c1662670tGA = ((C1662600tG3) aObserverS263S0100000_33.l0).n;
        Unit value = Unit.INSTANCE;
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.i.LJI(value);
    }

    public static final void onChanged$130(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Configuration it = (Configuration) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedIMGreetCardPagerViewHolder) aObserverS263S0100000_33.l0).l.LIZ(it);
    }

    public static final void onChanged$136(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter = (FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0;
        VideoItemParams videoItemParams = feedMLVideoMidAdsBottomGroupPresenter.b;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "onHandlePauseP");
            feedMLVideoMidAdsBottomGroupPresenter.U();
        }
    }

    public static final void onChanged$138(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> hideCover;
        if (((Boolean) obj).booleanValue() && (feedItemFragmentVM = ((FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0).c) != null && (hideCover = feedItemFragmentVM.getHideCover()) != null) {
            hideCover.setValue("insertionAdRenderFirstFrame");
        }
    }

    public static final void onChanged$139(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((FeedDirectPlayCustomAboveTitleModule) aObserverS263S0100000_33.l0).d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$146(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        PlayletInnerInsertAdComponent playletInnerInsertAdComponent = (PlayletInnerInsertAdComponent) aObserverS263S0100000_33.l0;
        if (iIntValue == 1008611) {
            z = true;
        } else {
            z = false;
        }
        playletInnerInsertAdComponent.n = z;
    }

    public static final void onChanged$152(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair progress = (Pair) obj;
        Intrinsics.checkNotNullParameter(progress, "progress");
        ChapterOuterSeekBar chapterOuterSeekBar = ((PinchVideoChapterBarPresenter) aObserverS263S0100000_33.l0).l;
        if (chapterOuterSeekBar != null) {
            chapterOuterSeekBar.setProgress(((Number) progress.getFirst()).floatValue());
        }
    }

    public static final void onChanged$154(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1658410t9I c1658410t9I = ((C1656030t5S) aObserverS263S0100000_33.l0).f3558m;
        if (c1658410t9I != null) {
            c1658410t9I.fA();
        }
        ((C1656030t5S) aObserverS263S0100000_33.l0).getView().setVisibility(8);
    }

    public static final void onChanged$155(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1658410t9I c1658410t9I = ((C1656030t5S) aObserverS263S0100000_33.l0).f3558m;
        if (c1658410t9I != null) {
            c1658410t9I.fA();
        }
        ((C1656030t5S) aObserverS263S0100000_33.l0).getView().setVisibility(8);
    }

    public static final void onChanged$156(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1658410t9I c1658410t9I = ((C1656030t5S) aObserverS263S0100000_33.l0).f3558m;
        if (c1658410t9I != null) {
            c1658410t9I.fA();
        }
        ((C1656030t5S) aObserverS263S0100000_33.l0).getView().setVisibility(8);
    }

    public static final void onChanged$157(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33((SeriesCollectGuidePresenter) aObserverS263S0100000_33.l0, 904));
    }

    public static final void onChanged$16(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            AbstractC1662360tFf abstractC1662360tFf = (AbstractC1662360tFf) aObserverS263S0100000_33.l0;
            if (abstractC1662360tFf.s) {
                abstractC1662360tFf.start();
                return;
            }
        }
        ((AbstractC1662360tFf) aObserverS263S0100000_33.l0).stop();
    }

    public static final void onChanged$169(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        C1673830tYA<Boolean> c1673830tYA;
        Intrinsics.checkNotNullParameter(it, "it");
        C195J c195j = ((C215181192y) aObserverS263S0100000_33.l0).LJJI;
        if (c195j != null && (c1673830tYA = c195j.v) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
    }

    public static final void onChanged$172(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        RunnableC1670410tSe runnableC1670410tSe;
        C1666750tMk c1666750tMk = (C1666750tMk) aObserverS263S0100000_33.l0;
        c1666750tMk.getClass();
        if (!((Boolean) obj).booleanValue() && (runnableC1670410tSe = c1666750tMk.n) != null) {
            runnableC1670410tSe.run();
            c1666750tMk.n = null;
        }
    }

    public static final void onChanged$173(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Configuration it = (Configuration) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedCardPagerHolder) aObserverS263S0100000_33.l0).l.LIZ(it);
    }

    public static final void onChanged$18(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((C1662590tG2) aObserverS263S0100000_33.l0).C.b.LJFF(aObserverS263S0100000_33);
        ((C1662590tG2) aObserverS263S0100000_33.l0).LJIILL(true);
    }

    public static final void onChanged$19(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C1660850tDE) aObserverS263S0100000_33.l0).pause();
        } else {
            ((C1660850tDE) aObserverS263S0100000_33.l0).resume();
        }
    }

    public static final void onChanged$2(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Map mapData = (Map) obj;
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        DirectPlayCGCardPresenter directPlayCGCardPresenter = (DirectPlayCGCardPresenter) aObserverS263S0100000_33.l0;
        directPlayCGCardPresenter.W((Pair) mapData.get(directPlayCGCardPresenter.T()));
    }

    public static final void onChanged$41(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardState(FeedCardState.Type.Refresh, -1));
        }
    }

    public static final void onChanged$42(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Number) obj).intValue();
        CommonHorizonView commonHorizonView = ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).n;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView = null;
        }
        commonHorizonView.tryDismissInteractStickerPop();
    }

    public static final void onChanged$43(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CommonHorizonView commonHorizonView = ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).n;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView = null;
        }
        commonHorizonView.setSelectBySeekBar(zBooleanValue);
    }

    public static final void onChanged$46(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedVideoPlayState(FeedVideoPlayState.Type.RenderFirstFrame, it));
    }

    public static final void onChanged$47(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardState(FeedCardState.Type.Pause, ((Number) obj).intValue()));
    }

    public static final void onChanged$48(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        C1656920t6t c1656920t6t = (C1656920t6t) aObserverS263S0100000_33.l0;
        VideoItemParams videoItemParams = c1656920t6t.videoItemParams;
        if (videoItemParams != null) {
            boolValueOf = Boolean.valueOf(videoItemParams.LJJJJIZL());
        } else {
            boolValueOf = null;
        }
        c1656920t6t.Y(C0G0D.LIZLLL(boolValueOf));
    }

    public static final void onChanged$5(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((VideoCoverPresenter) aObserverS263S0100000_33.l0).LJIIIIZZ(" VideoCoverPresenter renderFirstFrame()");
        SmartImageView smartImageView = ((VideoCoverPresenter) aObserverS263S0100000_33.l0).k;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
    }

    public static final void onChanged$50(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedVideoPlayState(FeedVideoPlayState.Type.Pause, it));
    }

    public static final void onChanged$51(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedVideoPlayState(FeedVideoPlayState.Type.Resume, it));
    }

    public static final void onChanged$59(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedItemFragmentVM feedItemFragmentVM;
        if (!((Boolean) obj).booleanValue() && (feedItemFragmentVM = ((PhotosScaleTransPresenter) aObserverS263S0100000_33.l0).e) != null) {
            FeedItemFragmentVM.Zk1(feedItemFragmentVM, null);
        }
    }

    public static final void onChanged$6(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        InterfaceC1662160tFL videoModel;
        HorizonStruct horizonStruct = ((VideoCoverPresenter) aObserverS263S0100000_33.l0).i;
        if (horizonStruct != null && (videoModel = horizonStruct.getVideoModel()) != null) {
            ((VideoCoverPresenter) aObserverS263S0100000_33.l0).LJII(videoModel);
        }
    }

    public static final void onChanged$67(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Boolean) obj).booleanValue();
        ((FeedSocialStyleTimeAndTagSwiperPresenter) aObserverS263S0100000_33.l0).V();
        ((FeedSocialStyleTimeAndTagSwiperPresenter) aObserverS263S0100000_33.l0).W();
    }

    public static final void onChanged$7(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1662670tGA c1662670tGA = ((C1662600tG3) aObserverS263S0100000_33.l0).n;
        Unit value = Unit.INSTANCE;
        c1662670tGA.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662670tGA.j.LJI(value);
    }

    public static final void onChanged$70(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder iFeedViewHolderLIZJ = ((BaseFeedStoryListPlayerView) aObserverS263S0100000_33.l0).LIZJ();
        if (iFeedViewHolderLIZJ != null) {
            iFeedViewHolderLIZJ.handlePageResume();
        }
    }

    public static final void onChanged$77(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder iFeedViewHolderLIZJ = ((FeedAggregatedPlayerView) aObserverS263S0100000_33.l0).getCurrentViewHolder();
        if (iFeedViewHolderLIZJ != null) {
            iFeedViewHolderLIZJ.handlePageResume();
        }
    }

    public static final void onChanged$87(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1669400tR1 c1669400tR1 = ((FeedLongPressFastSpeedPresenter) aObserverS263S0100000_33.l0).n;
        if (c1669400tR1 != null) {
            c1669400tR1.setVisibility(8);
        }
    }

    public static final void onChanged$94(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        videoViewHolder.getClass();
        videoViewHolder.H2.LJZI(((Long) obj).longValue());
    }

    public static final void onChanged$97(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        videoViewHolder.S.handlePlay(videoViewHolder.mAweme, ((Boolean) obj).booleanValue(), false);
    }

    public static final void onChanged$98(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean z;
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = videoViewHolder.x;
        if (!C1670170tSG.LIZLLL(videoViewHolder.H2) && !videoViewHolder.LJJLIIIJJI()) {
            z = false;
        } else {
            z = true;
        }
        videoViewHolder.isCleanMode(penetrateTouchRelativeLayout, z);
    }

    public static final void onChanged$103(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        if (((Boolean) obj).booleanValue() && C1692800u2l.LIZJ(((C1683810toG) aObserverS263S0100000_33.l0).g.getAweme()) && (feedItemFragmentVM = ((C1683810toG) aObserverS263S0100000_33.l0).u) != null && (qLiveData = feedItemFragmentVM.g5) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$106(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1690370tyq c1690370tyq = (C1690370tyq) aObserverS263S0100000_33.l0;
        c1690370tyq.getClass();
        if ("on_ear_phone_unplug".equals(obj)) {
            InterfaceC1969607gp interfaceC1969607gp = c1690370tyq.LJJIFFI;
            if (interfaceC1969607gp != null && ((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
                c1690370tyq.LIZ.pausePlayOnEarphoneUnplug();
                C0YC6.LIZIZ(c1690370tyq.LIZ.getCurrentAweme(), "play", c1690370tyq.LJFF());
            } else {
                C0YC6.LIZIZ(c1690370tyq.LIZ.getCurrentAweme(), "pause", c1690370tyq.LJFF());
            }
        }
    }

    public static final void onChanged$111(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        if (((Boolean) obj).booleanValue()) {
            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
            VideoItemParams videoItemParams = ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).videoItemParams;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            c1670630tT0.getClass();
            if (C1670630tT0.LIZJ(aweme) && ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).b.getVisibility() == 0) {
                ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).U(true);
                FeedLandscapeVideoCalcPresenter.d0((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0, "addVideoViewTreeObserver = snapShotQuitLiveData");
            }
        }
    }

    public static final void onChanged$117(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
        if (feedRecommendFeedbackCardPresenter.A && (feedItemFragmentVM = feedRecommendFeedbackCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0).LJJJJLL(true);
        }
    }

    public static final void onChanged$118(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
        if (feedRecommendFeedbackCardPresenter.A && (feedItemFragmentVM = feedRecommendFeedbackCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter2 = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
            feedRecommendFeedbackCardPresenter2.C = false;
            feedRecommendFeedbackCardPresenter2.LJJJJLL(false);
        }
    }

    public static final void onChanged$119(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
        if (feedRecommendFeedbackCardPresenter.A && (feedItemFragmentVM = feedRecommendFeedbackCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0).LJJJJLL(true);
        }
    }

    public static final void onChanged$120(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
        if (feedRecommendFeedbackCardPresenter.A && (feedItemFragmentVM = feedRecommendFeedbackCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter2 = (FeedRecommendFeedbackCardPresenter) aObserverS263S0100000_33.l0;
            feedRecommendFeedbackCardPresenter2.C = false;
            feedRecommendFeedbackCardPresenter2.LJJJJLL(false);
        }
    }

    public static final void onChanged$122(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
        if (questionnaireCardPresenter.A && (feedItemFragmentVM = questionnaireCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((QuestionnaireCardPresenter) aObserverS263S0100000_33.l0).LJJJJZ(true);
        }
    }

    public static final void onChanged$123(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
        if (questionnaireCardPresenter.A && (feedItemFragmentVM = questionnaireCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            QuestionnaireCardPresenter questionnaireCardPresenter2 = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
            questionnaireCardPresenter2.C = false;
            questionnaireCardPresenter2.LJJJJZ(false);
        }
    }

    public static final void onChanged$124(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
        if (questionnaireCardPresenter.A && (feedItemFragmentVM = questionnaireCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((QuestionnaireCardPresenter) aObserverS263S0100000_33.l0).LJJJJZ(true);
        }
    }

    public static final void onChanged$125(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
        if (questionnaireCardPresenter.A && (feedItemFragmentVM = questionnaireCardPresenter.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            QuestionnaireCardPresenter questionnaireCardPresenter2 = (QuestionnaireCardPresenter) aObserverS263S0100000_33.l0;
            questionnaireCardPresenter2.C = false;
            questionnaireCardPresenter2.LJJJJZ(false);
        }
    }

    public static final void onChanged$127(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Object obj2 = ((C09BC) obj).LIZIZ;
        if (obj2 == null) {
            obj2 = null;
        }
        Boolean bool = (Boolean) obj2;
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataCenter: ENTER_DISLIKE_MODE = ");
        sb.append(bool);
        feedCommonLogger.i("DislikeAwemeEvent", StringBuilderCache.release(sb));
        if (!bool.booleanValue() && !((Boolean) LongPressPanelLaunchOpt.LIZ.getValue()).booleanValue()) {
            ((MPFDislikeComponent) aObserverS263S0100000_33.l0).T11();
        }
    }

    public static final void onChanged$131(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ALog.i("LandscapeMLVideoMidAdsPresenter", "onActivityResumed");
            LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter = (LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0;
            C09DT c09dt = landscapeMLVideoMidAdsPresenter.C;
            if (c09dt != null) {
                c09dt.k = false;
            }
            landscapeMLVideoMidAdsPresenter.LLLIL();
            InterfaceC1684460tpJ interfaceC1684460tpJ = ((LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0).y;
            if (interfaceC1684460tpJ != null) {
                interfaceC1684460tpJ.LIZLLL();
            }
        }
    }

    public static final void onChanged$132(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C09DR player;
        InterfaceC1684010toa cover;
        if (((Boolean) obj).booleanValue()) {
            InterfaceC1684230tow interfaceC1684230tow = ((LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0).h;
            if (interfaceC1684230tow != null && (cover = interfaceC1684230tow.getCover()) != null) {
                cover.hideCover();
            }
            InterfaceC1684230tow interfaceC1684230tow2 = ((LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0).h;
            if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                player.LLIIL(DPlayerState.STATE_PLAYING);
            }
            ((LandscapeMLVideoMidAdsPresenter) aObserverS263S0100000_33.l0).LLJZIJLIL().P2.setValue(Boolean.TRUE);
        }
    }

    public static final void onChanged$135(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter = (FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0;
        VideoItemParams videoItemParams = feedMLVideoMidAdsBottomGroupPresenter.b;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "onHandleResumeP");
            feedMLVideoMidAdsBottomGroupPresenter.W();
            InterfaceC1684460tpJ interfaceC1684460tpJ = feedMLVideoMidAdsBottomGroupPresenter.j;
            if (interfaceC1684460tpJ != null) {
                interfaceC1684460tpJ.LIZLLL();
            }
        }
    }

    public static final void onChanged$142(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedInnerLandscapeAnimEvent it = (FeedInnerLandscapeAnimEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ValueAnimator valueAnimator = new ValueAnimator();
        int i = C1676260tc5.LIZ[it.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((C1676140tbt) aObserverS263S0100000_33.l0).l.onAnimationEnd(valueAnimator);
                    return;
                }
                return;
            }
            ((C1676140tbt) aObserverS263S0100000_33.l0).k.onAnimationEnd(valueAnimator);
            return;
        }
        ((C1676140tbt) aObserverS263S0100000_33.l0).k.onAnimationStart(valueAnimator);
    }

    public static final void onChanged$143(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedInnerLandscapeAnimEvent it = (FeedInnerLandscapeAnimEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C1676270tc6.LIZ[it.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((FeedDirectPlayInnerBottomNavigationComponent) aObserverS263S0100000_33.l0).LJJI(true);
            }
        } else {
            ((FeedDirectPlayInnerBottomNavigationComponent) aObserverS263S0100000_33.l0).LJJI(false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observerLandscapeClickEnterEvent qwert ");
        sb.append(it);
        BdpLogger.e("yangchao.orci", StringBuilderCache.release(sb));
    }

    public static final void onChanged$149(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Number) obj).intValue();
        int i = C2305108tq.LIZ;
        if (C2305108tq.LIZ(((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).h)) {
            IInterceptVideoPlay iInterceptVideoPlay = C1692690u2a.LIZ;
            String str = ((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).i;
            Intrinsics.checkNotNullExpressionValue(str, "access$getMEventType$p$s1887751935(...)");
            C1692690u2a.LIZ(((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).getQContext().activity(), str, ((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).h.getAid());
        }
    }

    public static final void onChanged$15(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        InterfaceC1662150tFK interfaceC1662150tFK;
        HorizonPlayerController horizonPlayerController = (HorizonPlayerController) aObserverS263S0100000_33.l0;
        C1661300tDx c1661300tDx = horizonPlayerController.f5541t;
        if (c1661300tDx != null && (interfaceC1662150tFK = c1661300tDx.b) != null) {
            interfaceC1662150tFK.setMute(horizonPlayerController.getParams$horizon_release().LIZIZ().LJJIII);
            interfaceC1662150tFK.LJJIIJZLJL(((HorizonPlayerController) aObserverS263S0100000_33.l0).x);
            ((HorizonPlayerController) aObserverS263S0100000_33.l0).w.p = new ALambdaS864S0100000_33(interfaceC1662150tFK, 27);
        }
    }

    public static final void onChanged$150(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        ((Number) obj).intValue();
        int i = C2305108tq.LIZ;
        if (C2305108tq.LIZ(((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).h)) {
            IInterceptVideoPlay iInterceptVideoPlay = C1692690u2a.LIZ;
            String str = ((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).i;
            Intrinsics.checkNotNullExpressionValue(str, "access$getMEventType$p$s1887751935(...)");
            C1692690u2a.LIZ(((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).getQContext().activity(), str, ((FeedPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).h.getAid());
        }
    }

    public static final void onChanged$151(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Configuration config = (Configuration) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!((PinchVideoBelowBarPresenter) aObserverS263S0100000_33.l0).LJIJJLI()) {
            C1670630tT0.LIZ.getClass();
            if (!C1670630tT0.LIZ(config)) {
                PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = (PinchVideoBelowBarPresenter) aObserverS263S0100000_33.l0;
                if (pinchVideoBelowBarPresenter.u) {
                    pinchVideoBelowBarPresenter.LJJIFFI();
                    return;
                }
                return;
            }
        }
        PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter2 = (PinchVideoBelowBarPresenter) aObserverS263S0100000_33.l0;
        if (pinchVideoBelowBarPresenter2.u) {
            return;
        }
        pinchVideoBelowBarPresenter2.LJIJJ();
    }

    public static final void onChanged$159(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        Context context;
        ((Boolean) obj).booleanValue();
        VideoItemParams videoItemParams = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && aweme.isSeriesAweme()) {
            PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
            QContext qContext = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).getQContext();
            Aweme aweme2 = null;
            if (qContext != null) {
                context = qContext.context();
            } else {
                context = null;
            }
            VideoItemParams videoItemParams2 = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            }
            playletProgressHistoryManager.LJ(context, aweme2, "videoOnPause");
        }
    }

    public static final void onChanged$163(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Object parent;
        ((Number) obj).intValue();
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0;
        CustomizedUISeekBar customizedUISeekBar = feedPauseModeThumbPresenter.LJFF;
        if (customizedUISeekBar != null) {
            parent = customizedUISeekBar.getParent();
        } else {
            parent = null;
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        feedPauseModeThumbPresenter.LJIIJJI = ((View) parent).getWidth() - (FeedPauseModeThumbPresenter.LJJIFFI * 2);
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = (FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0;
        feedPauseModeThumbPresenter2.LJIIL = (feedPauseModeThumbPresenter2.LJIIJJI / 2) - (FeedPauseModeThumbPresenter.LJJII / 2);
        feedPauseModeThumbPresenter2.LJIIZILJ.notifyDataSetChanged();
    }

    public static final void onChanged$164(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = ((FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0).LIZ;
            if (view != null && view.getVisibility() == 8) {
                return;
            }
            ((FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0).LIZIZ("page_select");
        }
    }

    public static final void onChanged$168(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        QuestionnaireStruct questionnaireStruct;
        if (((Boolean) obj).booleanValue()) {
            Set<String> set = C1666140tLl.LIZ;
            Aweme aweme = ((CommonHorizonPresenter) aObserverS263S0100000_33.l0).j;
            if (aweme != null) {
                questionnaireStruct = aweme.questionnaire;
            } else {
                questionnaireStruct = null;
            }
            if (C1666140tLl.LIZLLL(questionnaireStruct)) {
                C1656590t6M.LIZ = ((CommonHorizonPresenter) aObserverS263S0100000_33.l0).a0();
            }
        }
    }

    public static final void onChanged$17(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C1662350tFe c1662350tFe = (C1662350tFe) aObserverS263S0100000_33.l0;
            if (c1662350tFe.h >= c1662350tFe.duration()) {
                ((C1662350tFe) aObserverS263S0100000_33.l0).LJI();
            }
        }
        ((C1662350tFe) aObserverS263S0100000_33.l0).onPageScrollStateChanged(0);
    }

    public static final void onChanged$171(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        AbstractC1656950t6w abstractC1656950t6w = (AbstractC1656950t6w) aObserverS263S0100000_33.l0;
        Fragment fragment = abstractC1656950t6w.d;
        if (fragment != null && fragment.getActivity() != null && abstractC1656950t6w.j) {
            abstractC1656950t6w.j = false;
            abstractC1656950t6w.d.getViewLifecycleOwner().getLifecycle().removeObserver(abstractC1656950t6w);
        }
    }

    public static final void onChanged$26(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Float it = (Float) obj;
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        float fFloatValue = it.floatValue();
        defaultPlayController.getClass();
        C1660260tCH.LIZ(defaultPlayController, "seekPlay").LIZLLL();
        InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = defaultPlayController.LJIILIIL();
        if (interfaceC1660960tDPLJIILIIL != null) {
            interfaceC1660960tDPLJIILIIL.LJJIFFI(fFloatValue);
        }
    }

    public static final void onChanged$27(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.getClass();
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(defaultPlayController, "onBufferingEnd");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "video_id", it);
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(defaultPlayController.i, it) && defaultPlayController.LJI() && defaultPlayController.LJ().isPaused()) {
            defaultPlayController.LJ().resume();
        }
    }

    public static final void onChanged$28(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.getClass();
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(defaultPlayController, "onVideoPause");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "video_id", it);
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(defaultPlayController.i, it) && defaultPlayController.LJI() && defaultPlayController.LJ().isStarted()) {
            defaultPlayController.LJ().pause();
        }
    }

    public static final void onChanged$29(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.getClass();
        C1664430tJ0.LIZ(C1660260tCH.LIZ(defaultPlayController, "onVideoResume"), "video_id", it);
        if (Intrinsics.areEqual(defaultPlayController.i, it) && defaultPlayController.LJI() && defaultPlayController.LJ().isPaused()) {
            defaultPlayController.LJ().resume();
        }
    }

    public static final void onChanged$30(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.getClass();
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(defaultPlayController, "onVideoStop");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "video_id", it);
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(defaultPlayController.i, it) && defaultPlayController.LJI()) {
            defaultPlayController.LJ().stop(false);
        }
    }

    public static final void onChanged$31(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1673830tYA<Integer> c1673830tYA;
        if (!((Boolean) obj).booleanValue()) {
            SplashAdLogger.COMMON.d(((C1665260tKL) aObserverS263S0100000_33.l0).c, "onUnselect");
            C1665260tKL c1665260tKL = (C1665260tKL) aObserverS263S0100000_33.l0;
            c1665260tKL.e = -1;
            c1665260tKL.g = -1;
            c1665260tKL.f = -1;
            AdFeedPlayerVM adFeedPlayerVM = c1665260tKL.h;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.f8461t) != null) {
                c1673830tYA.setValue(-1);
            }
        }
    }

    public static final void onChanged$32(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).videoItemParams.LJJJLIIL() && ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).X() == 1) {
            ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).Z(0L);
        }
    }

    public static final void onChanged$44(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        QuestionnaireStruct questionnaireStruct;
        if (((Boolean) obj).booleanValue()) {
            Set<String> set = C1666140tLl.LIZ;
            Aweme aweme = ((C1656670t6U) aObserverS263S0100000_33.l0).j;
            if (aweme != null) {
                questionnaireStruct = aweme.questionnaire;
            } else {
                questionnaireStruct = null;
            }
            if (C1666140tLl.LIZLLL(questionnaireStruct)) {
                C1656590t6M.LIZ = ((C1656670t6U) aObserverS263S0100000_33.l0).V();
            }
        }
    }

    public static final void onChanged$45(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedCardState.Type type;
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1655810t56 c1655810t56 = ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.A) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        if (zBooleanValue) {
            type = FeedCardState.Type.Select;
        } else {
            type = FeedCardState.Type.UnSelect;
        }
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardState(type, -1));
    }

    public static final void onChanged$49(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Fragment fragment;
        int iIntValue = ((Number) obj).intValue();
        CommonPhotosInitPresenter commonPhotosInitPresenter = (CommonPhotosInitPresenter) aObserverS263S0100000_33.l0;
        if (commonPhotosInitPresenter.w == null && (fragment = commonPhotosInitPresenter.videoItemParams.fragment) != null && fragment.getActivity() != null) {
            commonPhotosInitPresenter.w = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, commonPhotosInitPresenter.h);
        }
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardState(FeedCardState.Type.Resume, iIntValue));
    }

    public static final void onChanged$52(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1690660tzJ it = (C1690660tzJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardLifecycleState(FeedCardLifecycleState.Type.Resume, new C1657420t7h(it.LIZ, it.LIZIZ)));
    }

    public static final void onChanged$53(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1690660tzJ it = (C1690660tzJ) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).o.LIZ(new FeedCardLifecycleState(FeedCardLifecycleState.Type.Pause, new C1657420t7h(it.LIZ, it.LIZIZ)));
    }

    public static final void onChanged$54(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CommonHorizonView commonHorizonView = ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).n;
        CommonHorizonView commonHorizonView2 = null;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView = null;
        }
        commonHorizonView.onDragByUser();
        CommonHorizonView commonHorizonView3 = ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).n;
        if (commonHorizonView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
        } else {
            commonHorizonView2 = commonHorizonView3;
        }
        commonHorizonView2.handleProgressSwitch(zBooleanValue);
    }

    public static final void onChanged$55(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CommonPhotosInitPresenter) aObserverS263S0100000_33.l0).s.LIZ = true;
        } else {
            final CommonPhotosInitPresenter commonPhotosInitPresenter = (CommonPhotosInitPresenter) aObserverS263S0100000_33.l0;
            commonPhotosInitPresenter.I.postDelayed(new Runnable() { // from class: X.0t7E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commonPhotosInitPresenter.s.LIZ = false;
                }
            }, 500L);
        }
    }

    public static final void onChanged$56(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedPlayProgressParam param = (FeedPlayProgressParam) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        CommonPhotosInitPresenter commonPhotosInitPresenter = (CommonPhotosInitPresenter) aObserverS263S0100000_33.l0;
        commonPhotosInitPresenter.R.setValue(new MusicProgressParams(param.getId(), param.LJ(), param.LIZLLL()));
    }

    public static final void onChanged$61(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1348690l5k it = (C1348690l5k) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseStoryItemComponent baseStoryItemComponent = (BaseStoryItemComponent) aObserverS263S0100000_33.l0;
        if (baseStoryItemComponent.k && C21629519e6.LJIL(baseStoryItemComponent.g)) {
            BaseStoryItemComponent baseStoryItemComponent2 = (BaseStoryItemComponent) aObserverS263S0100000_33.l0;
            BaseStoryItemComponent baseStoryItemComponent3 = (BaseStoryItemComponent) aObserverS263S0100000_33.l0;
            int iVq = baseStoryItemComponent3.d.Vq(baseStoryItemComponent3.getWrappedOriginalAweme());
            String str = it.LIZLLL;
            baseStoryItemComponent2.LJI(new C1075890dzk("on_progress_update", new C1076240e0J(iVq, it.LIZ, it.LIZIZ, str)));
        }
    }

    public static final void onChanged$73(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = (FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0;
        ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).LJJII(feedStoryHorizontalListPlayerView.j.X50(((Number) it.getSecond()).intValue(), feedStoryHorizontalListPlayerView.l).LIZ, false, false);
    }

    public static final void onChanged$75(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedAggregatedPlayerView feedAggregatedPlayerView = (FeedAggregatedPlayerView) aObserverS263S0100000_33.l0;
        feedAggregatedPlayerView.LJJ = true;
        if (!feedAggregatedPlayerView.LJJII.LIZ(zBooleanValue)) {
            int i = feedAggregatedPlayerView.LJIIIIZZ.R;
            if (zBooleanValue) {
                int i2 = feedAggregatedPlayerView.LJIIJ + 1;
                if (i2 < i) {
                    feedAggregatedPlayerView.LJFF(i2, true, false);
                    return;
                }
                return;
            }
            int i3 = feedAggregatedPlayerView.LJIIJ;
            if (i3 < 1) {
                return;
            }
            feedAggregatedPlayerView.LJFF(i3 - 1, true, false);
        }
    }

    public static final void onChanged$78(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedAggregatedPlayerView feedAggregatedPlayerView = (FeedAggregatedPlayerView) aObserverS263S0100000_33.l0;
        ((FeedAggregatedPlayerView) aObserverS263S0100000_33.l0).LJFF(feedAggregatedPlayerView.LJIILL.X50(((Number) it.getSecond()).intValue(), feedAggregatedPlayerView.LJIIL).LIZ, false, false);
    }

    public static final void onChanged$80(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String aid;
        Aweme aweme;
        ((Number) obj).intValue();
        CloseFriendsFeedAdaptionPresenter closeFriendsFeedAdaptionPresenter = (CloseFriendsFeedAdaptionPresenter) aObserverS263S0100000_33.l0;
        int i = C14HE.LJIIL;
        closeFriendsFeedAdaptionPresenter.W(Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ));
        CloseFriendsFeedAdaptionPresenter closeFriendsFeedAdaptionPresenter2 = (CloseFriendsFeedAdaptionPresenter) aObserverS263S0100000_33.l0;
        Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> function4 = closeFriendsFeedAdaptionPresenter2.f8930m;
        Boolean bool = closeFriendsFeedAdaptionPresenter2.n;
        VideoItemParams videoItemParams = closeFriendsFeedAdaptionPresenter2.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        final CloseFriendsFeedAdaptionPresenter closeFriendsFeedAdaptionPresenter3 = (CloseFriendsFeedAdaptionPresenter) aObserverS263S0100000_33.l0;
        function4.invoke(bool, aid, closeFriendsFeedAdaptionPresenter3.videoItemParams, new Function4<String, Boolean, Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter$observeVM$1$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool2, Boolean bool3, Integer num) {
                int iIntValue = num.intValue();
                closeFriendsFeedAdaptionPresenter3.V(str, iIntValue);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void onChanged$84(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        float f;
        int iIntValue = ((Number) obj).intValue();
        BaseStoryProgressPresenter baseStoryProgressPresenter = (BaseStoryProgressPresenter) aObserverS263S0100000_33.l0;
        StoryListProgressBar storyListProgressBar = baseStoryProgressPresenter.f9278m;
        if (storyListProgressBar != null) {
            IPinchViewModel iPinchViewModel = baseStoryProgressPresenter.A;
            if (iPinchViewModel != null && iPinchViewModel.isSelectedByGallery()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            storyListProgressBar.LJ(iIntValue, f, 300L, true);
        }
    }

    public static final void onChanged$85(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        InterfaceC1657930t8W interfaceC1657930t8W;
        Intrinsics.checkNotNullParameter(it, "it");
        C1659250tAe c1659250tAe = ((BaseStoryProgressPresenter) aObserverS263S0100000_33.l0).n;
        if (c1659250tAe != null && (interfaceC1657930t8W = c1659250tAe.F) != null && !c1659250tAe.G && interfaceC1657930t8W.LJJIII(c1659250tAe.k) != 1) {
            c1659250tAe.LJ(66.0f, c1659250tAe.k);
        }
    }

    public static final void onChanged$92(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        if (TextUtils.equals((String) obj, videoViewHolder.mAweme.getAid())) {
            C1670170tSG.LJIILL(false, videoViewHolder.B, videoViewHolder.I, videoViewHolder.M, videoViewHolder.H2, videoViewHolder.H0);
        }
    }

    public static final void onChanged$93(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObserverS263S0100000_33.l0;
        if (TextUtils.equals((String) obj, videoViewHolder.mAweme.getAid())) {
            ViewGroup viewGroup = videoViewHolder.B;
            Context context = videoViewHolder.I;
            Fragment fragment = videoViewHolder.M;
            VideoItemParams videoItemParams = videoViewHolder.H2;
            FeedItemFragmentVM feedItemFragmentVM = videoViewHolder.H0;
            Aweme aweme = videoViewHolder.mAweme;
            if (C1670170tSG.LJIJI(fragment, aweme)) {
                C1670170tSG.LJIILJJIL(fragment, aweme, Boolean.TRUE);
                C1670170tSG.LJIILL(true, viewGroup, context, fragment, videoItemParams, feedItemFragmentVM);
            }
        }
    }

    public static final void onChanged$100(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        String aid;
        C09BC c09bc = (C09BC) obj;
        Object obj2 = c09bc.LIZIZ;
        String aid2 = null;
        if (obj2 == null) {
            obj2 = null;
        }
        C1672530tW4 c1672530tW4 = (C1672530tW4) obj2;
        if (c1672530tW4 != null) {
            aweme = c1672530tW4.LIZIZ;
        } else {
            aweme = null;
        }
        if (Intrinsics.areEqual(c09bc.LIZ, "private_mode_change")) {
            Aweme aweme2 = ((FeedBottomPoiSupplementProvider) aObserverS263S0100000_33.l0).g;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2) && !PrivacyPermissionServiceImpl.LJJLIIIJJIZ().LJJJIL(aweme)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedBottomPoiSupplementProvider) aObserverS263S0100000_33.l0).LJJII(), R.id.etl);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$105(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
            FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = (FeedLongPressLayoutPresenter) aObserverS263S0100000_33.l0;
            feedLongPressLayoutPresenter.j = "LegacyTriggerXY";
            LongPressLayout longPressLayout = feedLongPressLayoutPresenter.e;
            if (longPressLayout != null) {
                int iFloatValue = (int) ((Number) it.getFirst()).floatValue();
                int iFloatValue2 = (int) ((Number) it.getSecond()).floatValue();
                longPressLayout.a = iFloatValue;
                longPressLayout.b = iFloatValue2;
                Worker.postMain(longPressLayout.y, 0);
            }
        }
    }

    public static final void onChanged$107(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        ((Number) obj).intValue();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme) && ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).b.getVisibility() == 0 && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).i0();
            ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).T(true);
            ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).V(true);
            FeedLandscapeEntranceBottomStylePresenterV2.d0((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0, "addVideoViewTreeObserver = doAdaptation");
        }
    }

    public static final void onChanged$108(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme)) {
            if (zBooleanValue) {
                View view = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).k;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                View view2 = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).k;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            FeedItemFragmentVM feedItemFragmentVMZ = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS263S0100000_33.l0).Z();
            if (feedItemFragmentVMZ != null && (qLiveData = feedItemFragmentVMZ.r6) != null) {
                qLiveData.postValue(Boolean.valueOf(!zBooleanValue));
            }
        }
    }

    public static final void onChanged$109(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeEntrancePositionPresenter) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme)) {
            if (zBooleanValue) {
                View view = ((FeedLandscapeEntrancePositionPresenter) aObserverS263S0100000_33.l0).b;
                if (view != null) {
                    view.setVisibility(0);
                }
                FeedLandscapeEntrancePositionPresenter feedLandscapeEntrancePositionPresenter = (FeedLandscapeEntrancePositionPresenter) aObserverS263S0100000_33.l0;
                int i = feedLandscapeEntrancePositionPresenter.d;
                if (i != 0) {
                    feedLandscapeEntrancePositionPresenter.V(i);
                    return;
                }
                return;
            }
            View view2 = ((FeedLandscapeEntrancePositionPresenter) aObserverS263S0100000_33.l0).b;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    public static final void onChanged$110(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        FeedItemFragmentVM feedItemFragmentVMY;
        QLiveData<Boolean> qLiveData;
        ((Number) obj).intValue();
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme) && (feedItemFragmentVMY = ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).Y()) != null && (qLiveData = feedItemFragmentVMY.r6) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).reset();
            ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).T(true);
            ((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0).U(true);
            FeedLandscapeVideoCalcPresenter.d0((FeedLandscapeVideoCalcPresenter) aObserverS263S0100000_33.l0, "addVideoViewTreeObserver = doAdaptation");
        }
    }

    public static final void onChanged$113(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String aid;
        if (((Boolean) obj).booleanValue()) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            FeedPadDanmakuPresenter feedPadDanmakuPresenter = (FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0;
            String str = feedPadDanmakuPresenter.u;
            Aweme aweme = feedPadDanmakuPresenter.LJJIZ().getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (iDanmakuServiceLIZ.T(str, aid) && ((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).LJJJJLI() && !((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).LJJJLIIL()) {
                ((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).LJJJZ();
                ConstraintLayout constraintLayout = ((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).f9990t;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                    return;
                }
                return;
            }
            ((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).LJJJJLL(false);
            ((FeedPadDanmakuPresenter) aObserverS263S0100000_33.l0).LJJJJZ();
        }
    }

    public static final void onChanged$114(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        LottieAnimationView lottieAnimationView;
        if (((Boolean) obj).booleanValue()) {
            FeedCoverPresenter feedCoverPresenter = (FeedCoverPresenter) aObserverS263S0100000_33.l0;
            feedCoverPresenter.getClass();
            if (PlayerSettingCenter.getFeedCoverDelayShowForPreRender().longValue() <= 0 && !PlayerSettingCenter.isEnableDismissCoverWhenPreRender().booleanValue()) {
                if ((feedCoverPresenter.f && ((Boolean) DisableFeedCoverAnimationOfFirstVideo.LIZ.getValue()).booleanValue()) || feedCoverPresenter.b0() || feedCoverPresenter.p || (feedItemFragmentVM = feedCoverPresenter.h) == null || (qLiveData = feedItemFragmentVM.b) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) || (lottieAnimationView = feedCoverPresenter.j) == null) {
                    return;
                }
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.playAnimation();
                return;
            }
            return;
        }
        ((FeedCoverPresenter) aObserverS263S0100000_33.l0).a0();
    }

    public static final void onChanged$115(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Aweme aweme;
        Video video;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (((Boolean) obj).booleanValue()) {
            FeedCoverPresenter feedCoverPresenter = (FeedCoverPresenter) aObserverS263S0100000_33.l0;
            if (feedCoverPresenter.e && (aweme = feedCoverPresenter.g) != null && (video = aweme.getVideo()) != null) {
                CoverImageView coverImageView = ((FeedCoverPresenter) aObserverS263S0100000_33.l0).i;
                if (coverImageView != null && (layoutParams2 = coverImageView.getLayoutParams()) != null) {
                    layoutParams2.width = -1;
                }
                CoverImageView coverImageView2 = ((FeedCoverPresenter) aObserverS263S0100000_33.l0).i;
                if (coverImageView2 != null && (layoutParams = coverImageView2.getLayoutParams()) != null) {
                    layoutParams.height = (int) (((C20279914Gs.LIZLLL * 1.0d) / video.getWidth()) * video.getHeight());
                }
                CoverImageView coverImageView3 = ((FeedCoverPresenter) aObserverS263S0100000_33.l0).i;
                if (coverImageView3 != null) {
                    coverImageView3.requestLayout();
                }
                final FeedCoverPresenter feedCoverPresenter2 = (FeedCoverPresenter) aObserverS263S0100000_33.l0;
                CoverImageView coverImageView4 = feedCoverPresenter2.i;
                if (coverImageView4 != null) {
                    TimonTransmit.android_view_View_post(coverImageView4, new Runnable() { // from class: X.0t3F
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            feedCoverPresenter2.Z();
                        }
                    });
                }
            }
        }
    }

    public static final void onChanged$128(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1076240e0J c1076240e0J;
        Aweme aweme;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Object obj2 = it.LIZIZ;
            String aid = null;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter = (IMIncentiveShareIconPresenter) aObserverS263S0100000_33.l0;
                String str = c1076240e0J.LIZJ;
                VideoItemParams videoItemParams = iMIncentiveShareIconPresenter.g;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid) && Intrinsics.areEqual(c1076240e0J.LIZJ, iMIncentiveShareIconPresenter.w)) {
                    iMIncentiveShareIconPresenter.LJJJJJL(iMIncentiveShareIconPresenter.g.getAweme(), c1076240e0J.LIZIZ);
                }
            }
        }
    }

    public static final void onChanged$134(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        if (((Boolean) obj).booleanValue()) {
            FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter = (FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0;
            VideoItemParams videoItemParams = feedMLVideoMidAdsBottomGroupPresenter.b;
            if (videoItemParams != null && videoItemParams.getAweme() != null) {
                ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "onPageUnSelected");
                feedMLVideoMidAdsBottomGroupPresenter.W();
                InterfaceC1684460tpJ interfaceC1684460tpJ = feedMLVideoMidAdsBottomGroupPresenter.j;
                if (interfaceC1684460tpJ != null) {
                    interfaceC1684460tpJ.onPageSelected();
                }
                InterfaceC1659530tB6 interfaceC1659530tB6 = feedMLVideoMidAdsBottomGroupPresenter.videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext2.observerForever(feedMLVideoMidAdsBottomGroupPresenter);
                    return;
                }
                return;
            }
            return;
        }
        FeedMLVideoMidAdsBottomGroupPresenter feedMLVideoMidAdsBottomGroupPresenter2 = (FeedMLVideoMidAdsBottomGroupPresenter) aObserverS263S0100000_33.l0;
        VideoItemParams videoItemParams2 = feedMLVideoMidAdsBottomGroupPresenter2.b;
        if (videoItemParams2 == null || videoItemParams2.getAweme() == null) {
            return;
        }
        ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "onPageUnSelected");
        InterfaceC1684460tpJ interfaceC1684460tpJ2 = feedMLVideoMidAdsBottomGroupPresenter2.j;
        if (interfaceC1684460tpJ2 != null) {
            interfaceC1684460tpJ2.LIZ();
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = feedMLVideoMidAdsBottomGroupPresenter2.videoItemParams.mFeedContext;
        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(feedMLVideoMidAdsBottomGroupPresenter2);
        }
        feedMLVideoMidAdsBottomGroupPresenter2.U();
    }

    public static final void onChanged$145(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getSecond()).intValue() == 0) {
            FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter = (FeedAds2BtnPaymentBottomActionPresenter) aObserverS263S0100000_33.l0;
            feedAds2BtnPaymentBottomActionPresenter.getClass();
            ALog.i("FeedAdsPaymentBottomActionPresenter", "resumeAnimation");
            ValueAnimator valueAnimator = feedAds2BtnPaymentBottomActionPresenter.D;
            if (valueAnimator != null) {
                valueAnimator.resume();
            }
            AnimatorSet animatorSet = feedAds2BtnPaymentBottomActionPresenter.E;
            if (animatorSet != null) {
                animatorSet.resume();
                return;
            }
            return;
        }
        FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter2 = (FeedAds2BtnPaymentBottomActionPresenter) aObserverS263S0100000_33.l0;
        feedAds2BtnPaymentBottomActionPresenter2.getClass();
        ALog.i("FeedAdsPaymentBottomActionPresenter", "pauseAnimation");
        ValueAnimator valueAnimator2 = feedAds2BtnPaymentBottomActionPresenter2.D;
        if (valueAnimator2 != null) {
            valueAnimator2.pause();
        }
        AnimatorSet animatorSet2 = feedAds2BtnPaymentBottomActionPresenter2.E;
        if (animatorSet2 == null) {
            return;
        }
        animatorSet2.pause();
    }

    public static final void onChanged$147(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FeedItemFragmentVM feedItemFragmentVMLJJJJI;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedAdsPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).LJJJJLI()) {
            View view = ((FeedAdsPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).E;
            if (view == null || !ViewExtensionsKt.isVisibile(view)) {
                FeedAdsPaymentBlockPresenterV2 feedAdsPaymentBlockPresenterV2 = (FeedAdsPaymentBlockPresenterV2) aObserverS263S0100000_33.l0;
                if (feedAdsPaymentBlockPresenterV2.G && ((feedItemFragmentVMLJJJJI = feedAdsPaymentBlockPresenterV2.LJJJJI()) == null || (qLiveData = feedItemFragmentVMLJJJJI.U5) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE))) {
                    return;
                }
            }
            Disposable disposable = ((FeedAdsPaymentBlockPresenterV2) aObserverS263S0100000_33.l0).L;
            if (disposable != null) {
                disposable.dispose();
            }
            FeedAdsPaymentBlockPresenterV2 feedAdsPaymentBlockPresenterV22 = (FeedAdsPaymentBlockPresenterV2) aObserverS263S0100000_33.l0;
            feedAdsPaymentBlockPresenterV22.L = null;
            feedAdsPaymentBlockPresenterV22.L = Observable.timer(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(462), 65));
        }
    }

    public static final void onChanged$148(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String aid;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        Object second = pair.getSecond();
        if (second == null) {
            second = "";
        }
        if (IAAWithStandByPaidWayExperiment.LIZ() && C1692470u2E.LIZJ(((FeedPaymentCard2BtnPresenter) aObserverS263S0100000_33.l0).h) && zBooleanValue) {
            Aweme aweme = ((FeedPaymentCard2BtnPresenter) aObserverS263S0100000_33.l0).h;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(second, aid)) {
                FeedPaymentCard2BtnPresenter feedPaymentCard2BtnPresenter = (FeedPaymentCard2BtnPresenter) aObserverS263S0100000_33.l0;
                feedPaymentCard2BtnPresenter.f11539X = true;
                feedPaymentCard2BtnPresenter.LJJLIIIJJIZ();
            }
        }
    }

    public static final void onChanged$153(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        FragmentActivity activity;
        Fragment fragment;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        VideoItemParams videoItemParams = ((StoryProgressCleanModePresenter) aObserverS263S0100000_33.l0).videoItemParams;
        String eventType = null;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        VideoItemParams videoItemParams2 = ((StoryProgressCleanModePresenter) aObserverS263S0100000_33.l0).videoItemParams;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        if (feedPinchService.isUnderPinchDependentActivity(activity, eventType) && FamiliarFeedService.INSTANCE.isMixWrappedAweme(((StoryProgressCleanModePresenter) aObserverS263S0100000_33.l0).k)) {
            if (zBooleanValue) {
                LineProgressBar lineProgressBar = (LineProgressBar) ((StoryProgressCleanModePresenter) aObserverS263S0100000_33.l0).C.getValue();
                if (lineProgressBar != null) {
                    lineProgressBar.startAnimation();
                    return;
                }
                return;
            }
            LineProgressBar lineProgressBar2 = (LineProgressBar) ((StoryProgressCleanModePresenter) aObserverS263S0100000_33.l0).C.getValue();
            if (lineProgressBar2 == null) {
                return;
            }
            lineProgressBar2.stopAnimation();
        }
    }

    public static final void onChanged$20(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Boolean boolValueOf;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ((VideoPlayerPresenter) aObserverS263S0100000_33.l0, "playCompleteFirstTimeObserver");
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            boolValueOf = Boolean.valueOf(interfaceC1662150tFKLJJIJL.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l));
        } else {
            boolValueOf = null;
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "is_render_first_frame", boolValueOf);
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL2 != null && interfaceC1662150tFKLJJIJL2.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l)) {
            c1664430tJ0LIZ.LIZIZ("videoItemVM onCompletePlayFirstTime");
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
            C1662030tF8 c1662030tF8 = videoPlayerPresenter.k;
            String value = videoPlayerPresenter.l;
            c1662030tF8.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1662030tF8.f.LJII(value);
        }
        c1664430tJ0LIZ.LIZLLL();
    }

    public static final void onChanged$21(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Boolean boolValueOf;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ((VideoPlayerPresenter) aObserverS263S0100000_33.l0, "playCompleteObserver");
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            boolValueOf = Boolean.valueOf(interfaceC1662150tFKLJJIJL.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l));
        } else {
            boolValueOf = null;
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "is_render_first_frame", boolValueOf);
        c1664430tJ0LIZ.LIZIZ("videoItemVM onCompletePlay");
        VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
        C1662030tF8 c1662030tF8 = videoPlayerPresenter.k;
        String value = videoPlayerPresenter.l;
        c1662030tF8.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c1662030tF8.e.LJII(value);
    }

    public static final void onChanged$22(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ((VideoPlayerPresenter) aObserverS263S0100000_33.l0, "playErrorObserver");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "error_msg", obj);
        c1664430tJ0LIZ.LIZLLL();
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null && interfaceC1662150tFKLJJIJL.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l)) {
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
            C1662030tF8 c1662030tF8 = videoPlayerPresenter.k;
            Pair<String, MediaError> value = TuplesKt.to(videoPlayerPresenter.l, obj);
            c1662030tF8.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1662030tF8.g.LJI(value);
        }
    }

    public static final void onChanged$24(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) throws Throwable {
        Boolean boolValueOf;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ((VideoPlayerPresenter) aObserverS263S0100000_33.l0, "renderFirstFrameObserver");
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            boolValueOf = Boolean.valueOf(interfaceC1662150tFKLJJIJL.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l));
        } else {
            boolValueOf = null;
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "is_render_first_frame", boolValueOf);
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "latest_video_id", ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l);
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJL();
        if (interfaceC1662150tFKLJJIJL2 != null && interfaceC1662150tFKLJJIJL2.LJIIJJI(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).l)) {
            c1664430tJ0LIZ.LIZIZ("videoItemVM renderFirstFrame");
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
            C1662030tF8.Zk1(videoPlayerPresenter.k, new Pair(videoPlayerPresenter.l, obj));
        }
        VideoPlayerPresenter videoPlayerPresenter2 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
        if (videoPlayerPresenter2.f5542m == 0) {
            videoPlayerPresenter2.o.onChanged(3);
        }
        c1664430tJ0LIZ.LIZLLL();
    }

    public static final void onChanged$25(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS263S0100000_33.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.getClass();
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(defaultPlayController, "onRenderFirstFrame");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "first", it.getFirst());
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "second", it.getSecond());
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(defaultPlayController.i, it.getFirst()) && ((Boolean) it.getSecond()).booleanValue() && defaultPlayController.LJI() && defaultPlayController.LJ().isPaused() && defaultPlayController.LJIIIIZZ()) {
            defaultPlayController.LJ().resume();
        }
    }

    public static final void onChanged$39(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Boolean boolValueOf;
        String aid;
        InterfaceC1681720tkt interfaceC1681720tkt;
        C1657890t8S c1657890t8S;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PhotosProgressPresenter photosProgressPresenter = (PhotosProgressPresenter) aObserverS263S0100000_33.l0;
        if (!zBooleanValue) {
            photosProgressPresenter.b0();
        }
        View view = photosProgressPresenter.b;
        if (view != null) {
            boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(view));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            if (!zBooleanValue) {
                FeedListProgressBar feedListProgressBarZ = photosProgressPresenter.Z();
                if (feedListProgressBarZ != null) {
                    feedListProgressBarZ.setTag(null);
                }
                FeedListProgressBar feedListProgressBarZ2 = photosProgressPresenter.Z();
                if (feedListProgressBarZ2 != null) {
                    feedListProgressBarZ2.h0(0);
                }
                C1657890t8S c1657890t8S2 = photosProgressPresenter.r;
                if (c1657890t8S2 != null) {
                    interfaceC1681720tkt = c1657890t8S2.a;
                } else {
                    interfaceC1681720tkt = null;
                }
                if (Intrinsics.areEqual(interfaceC1681720tkt, photosProgressPresenter.B) && (c1657890t8S = photosProgressPresenter.r) != null) {
                    c1657890t8S.Yk1(null);
                    return;
                }
                return;
            }
            FeedListProgressBar feedListProgressBarZ3 = photosProgressPresenter.Z();
            if (feedListProgressBarZ3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("story_progress_bar:");
                Aweme aweme = photosProgressPresenter.j;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                sb.append(aid);
                feedListProgressBarZ3.setTag(StringBuilderCache.release(sb));
            }
            C1657890t8S c1657890t8S3 = photosProgressPresenter.r;
            if (c1657890t8S3 == null) {
                return;
            }
            c1657890t8S3.Yk1(photosProgressPresenter.B);
        }
    }

    public static final void onChanged$57(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1657820t8L c1657820t8LBh0;
        ICommonHorizonView iCommonHorizonView;
        String aid;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = ((C1653960t27) aObserverS263S0100000_33.l0).g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
            Lazy lazy = PhotosALog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SPPresenter feedViewPagerScrolledStart pauseLoop ");
            Aweme aweme = ((C1653960t27) aObserverS263S0100000_33.l0).j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            PhotosALog.LIZIZ("slides_clip", StringBuilderCache.release(sb));
            if (iCommonHorizonView.isLooping() || iCommonHorizonView.isSingleLooping()) {
                iCommonHorizonView.pauseLoop();
                ((C1653960t27) aObserverS263S0100000_33.l0).f3547m = true;
            }
        }
    }

    public static final void onChanged$65(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1655110t3y c1655110t3y;
        C1655810t56 c1655810t56;
        QLiveData<Integer> qLiveData;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "on_page_selected")) {
            C1655290t4G c1655290t4G = (C1655290t4G) aObserverS263S0100000_33.l0;
            Aweme awemeLJIIIIZZ = c1655290t4G.LJIIIIZZ();
            if (C21629519e6.LJIJI(awemeLJIIIIZZ) && C21629519e6.LJIL(c1655290t4G.LJII().sw(awemeLJIIIIZZ))) {
                Object obj2 = it.LIZIZ;
                if ((obj2 instanceof C1655110t3y) && (c1655110t3y = (C1655110t3y) obj2) != null && (c1655810t56 = ((C1655290t4G) aObserverS263S0100000_33.l0).LJII) != null && (qLiveData = c1655810t56.x) != null) {
                    qLiveData.postValue(Integer.valueOf(c1655110t3y.LIZIZ));
                }
            }
        }
    }

    public static final void onChanged$71(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FragmentActivity activity;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(it, "it");
        if (FamiliarFeedService.INSTANCE.isMixWrappedAweme(((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).l)) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            VideoViewHolderProducerParams videoViewHolderProducerParams = ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).b;
            String str = null;
            if (videoViewHolderProducerParams != null && (fragment = videoViewHolderProducerParams.LJ) != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            VideoViewHolderProducerParams videoViewHolderProducerParams2 = ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).b;
            if (videoViewHolderProducerParams2 != null) {
                str = videoViewHolderProducerParams2.LJIIIIZZ;
            }
            if (feedPinchService.isUnderPinchDependentActivity(activity, str)) {
                final FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = (FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0;
                TimonTransmit.android_view_View_postDelayed(feedStoryHorizontalListPlayerView.A, new Runnable() { // from class: X.0t4I
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StoryGroupStruct storyGroup;
                        Aweme aweme = feedStoryHorizontalListPlayerView.l;
                        if (aweme != null) {
                            storyGroup = aweme.getStoryGroup();
                        } else {
                            storyGroup = null;
                        }
                        Intrinsics.checkNotNull(storyGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
                        if (((MixGroupStruct) storyGroup).getFixedTotalCount()) {
                            FamiliarFeedService.INSTANCE.handleMixData(feedStoryHorizontalListPlayerView.l, false);
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = feedStoryHorizontalListPlayerView;
                            feedStoryHorizontalListPlayerView2.j.px(feedStoryHorizontalListPlayerView2.l, true, null);
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView3 = feedStoryHorizontalListPlayerView;
                            feedStoryHorizontalListPlayerView3.n = feedStoryHorizontalListPlayerView3.j.Vq(feedStoryHorizontalListPlayerView3.l);
                            feedStoryHorizontalListPlayerView.LJIILIIL();
                        }
                    }
                }, 300L);
            }
        }
        ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).LJJIJIIJI().setVisibility(8);
    }

    public static final void onChanged$72(AObserverS263S0100000_33 aObserverS263S0100000_33, Object it) {
        FragmentActivity activity;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(it, "it");
        if (FamiliarFeedService.INSTANCE.isMixWrappedAweme(((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).l)) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            VideoViewHolderProducerParams videoViewHolderProducerParams = ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).b;
            String str = null;
            if (videoViewHolderProducerParams != null && (fragment = videoViewHolderProducerParams.LJ) != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            VideoViewHolderProducerParams videoViewHolderProducerParams2 = ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).b;
            if (videoViewHolderProducerParams2 != null) {
                str = videoViewHolderProducerParams2.LJIIIIZZ;
            }
            if (feedPinchService.isUnderPinchDependentActivity(activity, str)) {
                final FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView = (FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0;
                TimonTransmit.android_view_View_postDelayed(feedStoryHorizontalListPlayerView.A, new Runnable() { // from class: X.0t4J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StoryGroupStruct storyGroup;
                        Aweme aweme = feedStoryHorizontalListPlayerView.l;
                        if (aweme != null) {
                            storyGroup = aweme.getStoryGroup();
                        } else {
                            storyGroup = null;
                        }
                        Intrinsics.checkNotNull(storyGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
                        if (((MixGroupStruct) storyGroup).getFixedTotalCount()) {
                            FamiliarFeedService.INSTANCE.handleMixData(feedStoryHorizontalListPlayerView.l, false);
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView2 = feedStoryHorizontalListPlayerView;
                            feedStoryHorizontalListPlayerView2.j.px(feedStoryHorizontalListPlayerView2.l, true, null);
                            FeedStoryHorizontalListPlayerView feedStoryHorizontalListPlayerView3 = feedStoryHorizontalListPlayerView;
                            feedStoryHorizontalListPlayerView3.n = feedStoryHorizontalListPlayerView3.j.Vq(feedStoryHorizontalListPlayerView3.l);
                            feedStoryHorizontalListPlayerView.LJIILIIL();
                        }
                    }
                }, 300L);
            }
        }
        ((FeedStoryHorizontalListPlayerView) aObserverS263S0100000_33.l0).LJJIJIIJI().setVisibility(8);
    }

    public static final void onChanged$81(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.getFirst()).booleanValue() && ((Number) it.getSecond()).longValue() > 0) {
            C1673160tX5 c1673160tX5 = (C1673160tX5) aObserverS263S0100000_33.l0;
            long jLongValue = ((Number) it.getSecond()).longValue();
            if (c1673160tX5.B == null) {
                c1673160tX5.B = new C1673130tX2();
            }
            C1673130tX2 c1673130tX2 = c1673160tX5.B;
            if (c1673130tX2 != null) {
                c1673130tX2.LIZIZ(c1673160tX5.a, jLongValue, new ALambdaS913S0100000_29(c1673160tX5, 283));
                return;
            }
            return;
        }
        C1673130tX2 c1673130tX22 = ((C1673160tX5) aObserverS263S0100000_33.l0).B;
        if (c1673130tX22 == null) {
            return;
        }
        c1673130tX22.LIZJ();
    }

    public static final void onChanged$101(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String aid;
        int i;
        int i2;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        InterfaceC1672090tVM interfaceC1672090tVM = (InterfaceC1672090tVM) pair.getSecond();
        if (zBooleanValue) {
            Aweme aweme = null;
            if (((FeedConsistencyCheckPresenter) aObserverS263S0100000_33.l0).f9828t.add(interfaceC1672090tVM)) {
                FeedConsistencyCheckPresenter feedConsistencyCheckPresenter = (FeedConsistencyCheckPresenter) aObserverS263S0100000_33.l0;
                C1672100tVN c1672100tVN = feedConsistencyCheckPresenter.u;
                Aweme awemeLJJIJLIJ = feedConsistencyCheckPresenter.LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                c1672100tVN.getClass();
                if (!Intrinsics.areEqual(aid, c1672100tVN.LIZ)) {
                    i = 0;
                } else {
                    i = c1672100tVN.LIZIZ.get();
                }
                if (feedConsistencyCheckPresenter.q) {
                    if (feedConsistencyCheckPresenter.f != null) {
                        i2 = 3;
                    } else {
                        i2 = 2;
                    }
                    if (i >= i2) {
                        IFeedViewHolder currentViewHolderP = ((FeedConsistencyCheckPresenter) aObserverS263S0100000_33.l0).LJJIZ().mFeedContext.getCurrentViewHolderP();
                        if (currentViewHolderP != null) {
                            aweme = currentViewHolderP.getAweme();
                        }
                        ((FeedConsistencyCheckPresenter) aObserverS263S0100000_33.l0).LJJJJZ(interfaceC1672090tVM, aweme, false);
                        return;
                    }
                    return;
                }
                return;
            }
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register but component exist ");
            sb.append(interfaceC1672090tVM.LLJJJJ());
            feedCommonLogger.e("FeedConsistencyCheck", StringBuilderCache.release(sb), null);
            return;
        }
        ((FeedConsistencyCheckPresenter) aObserverS263S0100000_33.l0).f9828t.remove(interfaceC1672090tVM);
    }

    public static final void onChanged$14(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Object objCreateFailure;
        Boolean it = (Boolean) obj;
        LivePhotoPlayer livePhotoPlayer = (LivePhotoPlayer) aObserverS263S0100000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleteObserver: ");
        sb.append(it);
        sb.append(" cur=");
        sb.append(((LivePhotoPlayer) aObserverS263S0100000_33.l0).LJIIIZ);
        livePhotoPlayer.LJI(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.booleanValue()) {
            final LivePhotoPlayer livePhotoPlayer2 = (LivePhotoPlayer) aObserverS263S0100000_33.l0;
            if ((livePhotoPlayer2.LJIIIZ instanceof C1663570tHc) && !livePhotoPlayer2.LIZLLL()) {
                final ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(livePhotoPlayer2, 15);
                livePhotoPlayer2.LJI("animToShowImage");
                AnimatorSet animatorSet = livePhotoPlayer2.LJIIIIZZ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                try {
                    FrameLayout frameLayout = livePhotoPlayer2.LIZ;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playerView");
                    }
                    objCreateFailure = frameLayout.getChildAt(0);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.hor.liv219.LivePhotoPlayer", "animToShowImage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                final View view = (View) objCreateFailure;
                if (view != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, view.getScaleX(), 1.0f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, view.getScaleY(), 1.0f);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setDuration(livePhotoPlayer2.LIZJ.LJFF);
                    animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0tHj
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            aLambdaS864S0100000_33.invoke();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            livePhotoPlayer2.LJIIIZ(view, false);
                        }
                    });
                    animatorSet2.start();
                    livePhotoPlayer2.LJIIIIZZ = animatorSet2;
                }
                C1662670tGA.Zk1(livePhotoPlayer2.LJFF(), 1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$141(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String jumpIcon;
        C1676200tbz c1676200tbz;
        FeedDirectPlayCardInfo feedDirectPlayCardInfo;
        BaseBundle it = (BaseBundle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1676390tcI c1676390tcIW = ((C1676140tbt) aObserverS263S0100000_33.l0).W();
        if (c1676390tcIW != null) {
            c1676390tcIW.LJIIIIZZ();
        }
        C1676140tbt c1676140tbt = (C1676140tbt) aObserverS263S0100000_33.l0;
        C1676090tbo c1676090tbo = c1676140tbt.b;
        if (c1676090tbo != null) {
            C1676390tcI c1676390tcIW2 = c1676140tbt.W();
            final File file = null;
            if (c1676390tcIW2 != null && (c1676200tbz = c1676390tcIW2.LJIIJ) != null && (feedDirectPlayCardInfo = c1676200tbz.LIZJ) != null) {
                jumpIcon = feedDirectPlayCardInfo.getJumpIcon();
            } else {
                jumpIcon = 0;
            }
            C0ZRB c0zrb = c1676090tbo.c;
            if (c0zrb == null) {
                Intrinsics.throwUninitializedPropertyAccessException("renderView");
                c0zrb = null;
            }
            c0zrb.setVisibility(8);
            String string = it.getString("playable_snapshot_path");
            if (string != null) {
                file = new File(string);
            }
            if (file == null && (jumpIcon == 0 || jumpIcon.length() == 0)) {
                return;
            }
            FrameLayout frameLayout = new FrameLayout(c1676090tbo.getContext());
            c1676090tbo.addView(frameLayout);
            SmartImageView smartImageView = new SmartImageView(c1676090tbo.getContext());
            frameLayout.addView(smartImageView);
            File file2 = jumpIcon;
            if (file != null) {
                file2 = file;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) file2);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.blur(new BlurOptions(12, 1));
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0tav
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    String message;
                    File file3 = file;
                    if (file3 != null) {
                        IOUtils.delete(file3);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load snapshot failed ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    File file3 = file;
                    if (file3 != null) {
                        IOUtils.delete(file3);
                    }
                }
            });
            View view = new View(c1676090tbo.getContext());
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
            view.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            frameLayout.addView(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$144(Y.AObserverS263S0100000_33 r11, java.lang.Object r12) {
        /*
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r0 = r12.booleanValue()
            if (r0 == 0) goto Lcc
            java.lang.Object r2 = r11.l0
            com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter r2 = (com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter) r2
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.videoItemParams
            com.ss.android.ugc.aweme.feed.model.Aweme r10 = r0.getAweme()
            java.lang.String r5 = "show_compilation_entrance"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "compilation_play"
            r3.appendParam(r1, r0)
            r4 = 0
            if (r10 == 0) goto Ld7
            java.lang.String r1 = r10.getAuthorUid()
        L26:
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r1)
            if (r10 == 0) goto Ld4
            java.lang.String r1 = r10.getMixId()
        L31:
            java.lang.String r0 = "compilation_id"
            r3.appendParam(r0, r1)
            X.0LhU r0 = r2.U()
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r0.Yk1()
            if (r0 == 0) goto Ld1
            java.lang.String r1 = r0.mixId
        L42:
            java.lang.String r0 = "pre_compilation_id"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.videoItemParams
            int r1 = r0.LJIJ()
            java.lang.String r0 = "compilation_more_rank"
            r3.appendParam(r0, r1)
            java.lang.String r1 = "compilation_more_reason"
            java.lang.String r0 = r2.c
            r3.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r10.getMixInfo()
            if (r0 == 0) goto Lcf
            int r0 = r0.mixType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L65:
            java.lang.String r0 = "mix_type"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r10.getMixInfo()
            if (r0 == 0) goto L78
            int r0 = r0.getSubType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L78:
            java.lang.String r0 = "mix_sub_type"
            r3.appendParam(r0, r4)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "more_compilation_tab"
            r3.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r10.getMixInfo()
            boolean r1 = X.C1699130uCy.LJIJ(r0)
            java.lang.String r0 = "is_playlet_compilation"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r10.getMixInfo()
            if (r0 == 0) goto Lcd
            boolean r0 = X.C1699130uCy.LJFF(r0)
            r1 = 1
            if (r0 != r1) goto Lcd
        L9e:
            java.lang.String r0 = "is_contain_vipvideo"
            r3.appendParam(r0, r1)
            java.util.Map r6 = r3.builder()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.videoItemParams
            java.lang.String r7 = r0.getEventType()
            java.lang.String r8 = "show_compilation_entrance"
            java.util.Map r9 = kotlin.collections.MapsKt.emptyMap()
            r11 = 0
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.util.Map r0 = X.C1697090u9g.LJII(r7, r8, r9, r10, r11, r12)
            if (r0 == 0) goto Lbf
            r6.putAll(r0)
        Lbf:
            java.lang.String r7 = "com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter"
            java.lang.String r8 = "com.ss.android.ugc.aweme.mix.recommend.quick.vh.presenter.CompilationRecommendUIPresenter"
            java.lang.String r9 = "onShowCompilationEntrance"
            java.lang.String r10 = "()V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
        Lcc:
            return
        Lcd:
            r1 = 0
            goto L9e
        Lcf:
            r1 = r4
            goto L65
        Ld1:
            r1 = r4
            goto L42
        Ld4:
            r1 = r4
            goto L31
        Ld7:
            r1 = r4
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS263S0100000_33.onChanged$144(Y.AObserverS263S0100000_33, java.lang.Object):void");
    }

    public static final void onChanged$160(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Context context;
        VideoItemParams videoItemParams;
        String longVideoFromGroupId;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        String eventType;
        Aweme aweme2;
        String eventType2;
        Aweme aweme3;
        String eventType3;
        Aweme aweme4;
        Aweme aweme5;
        ((Number) obj).intValue();
        PlaySelectPresenter playSelectPresenter = (PlaySelectPresenter) aObserverS263S0100000_33.l0;
        C1700320uEt c1700320uEt = playSelectPresenter.d;
        QContext qContext = playSelectPresenter.getQContext();
        Aweme aweme6 = null;
        if (qContext != null) {
            context = qContext.context();
        } else {
            context = null;
        }
        if (c1700320uEt.LIZ(context, ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams.getEventType()) && (videoItemParams = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams) != null && videoItemParams.getAweme() != null) {
            VideoItemParams videoItemParams3 = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams;
            if (videoItemParams3 != null && (aweme5 = videoItemParams3.getAweme()) != null) {
                longVideoFromGroupId = aweme5.getLongVideoFromGroupId();
            } else {
                longVideoFromGroupId = null;
            }
            if (TextUtils.isEmpty(longVideoFromGroupId) && (videoItemParams2 = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams) != null && (aweme = videoItemParams2.getAweme()) != null && aweme.isCopyRightLongVideo()) {
                MobTracker mobTracker = MobTracker.INSTANCE;
                VideoItemParams videoItemParams4 = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams;
                String str = "";
                if (videoItemParams4 == null || (eventType = videoItemParams4.getEventType()) == null) {
                    eventType = "";
                }
                VideoItemParams videoItemParams5 = ((PlaySelectPresenter) aObserverS263S0100000_33.l0).videoItemParams;
                if (videoItemParams5 != null) {
                    aweme2 = videoItemParams5.getAweme();
                } else {
                    aweme2 = null;
                }
                String strLIZ = C1301740js1.LIZ(mobTracker, eventType, aweme2);
                if (strLIZ != null) {
                    PlaySelectPresenter playSelectPresenter2 = (PlaySelectPresenter) aObserverS263S0100000_33.l0;
                    if (MobExp.LIZ()) {
                        List<InterfaceC1695680u7P> list = C1695660u7N.LIZ;
                        VideoItemParams videoItemParams6 = playSelectPresenter2.videoItemParams;
                        if (videoItemParams6 != null) {
                            eventType3 = videoItemParams6.getEventType();
                        } else {
                            eventType3 = null;
                        }
                        VideoItemParams videoItemParams7 = playSelectPresenter2.videoItemParams;
                        if (videoItemParams7 != null && (aweme4 = videoItemParams7.getAweme()) != null) {
                            aweme4.getAid();
                        }
                        VideoItemParams videoItemParams8 = playSelectPresenter2.videoItemParams;
                        if (videoItemParams8 != null) {
                            aweme6 = videoItemParams8.getAweme();
                        }
                        C1695660u7N.LIZ(aweme6, eventType3);
                        return;
                    }
                    VideoItemParams videoItemParams9 = playSelectPresenter2.videoItemParams;
                    if (videoItemParams9 != null && (aweme3 = videoItemParams9.getAweme()) != null) {
                        aweme3.setLongVideoFromGroupId(strLIZ);
                    }
                    VideoItemParams videoItemParams10 = playSelectPresenter2.videoItemParams;
                    if (videoItemParams10 != null && (eventType2 = videoItemParams10.getEventType()) != null) {
                        str = eventType2;
                    }
                    MobTracker.LIZJ(str, "from_group_id", strLIZ);
                    playSelectPresenter2.T();
                }
            }
        }
    }

    public static final void onChanged$162(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) throws Throwable {
        VideoItemParams videoItemParams;
        Fragment fragment;
        FragmentActivity activity;
        if (((Boolean) obj).booleanValue()) {
            final PoiCardPresenter poiCardPresenter = (PoiCardPresenter) aObserverS263S0100000_33.l0;
            poiCardPresenter.getClass();
            if (NunkiOptAB.LIZ()) {
                ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(poiCardPresenter, 979);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    C1277010jE8.LIZLLL(aLambdaS864S0100000_33, new ALambdaS209S1100000_33("enable_poi_card_degrade", aLambdaS864S0100000_33, 32));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS864S0100000_33.invoke();
                return;
            }
            if (BizDegradeStrategy.LIZ("enable_poi_card_degrade") || (videoItemParams = poiCardPresenter.videoItemParams) == null || (fragment = videoItemParams.fragment) == null || (activity = fragment.getActivity()) == null) {
                return;
            }
            C1670270tSQ c1670270tSQ = (C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class);
            Aweme aweme = poiCardPresenter.videoItemParams.getAweme();
            String eventType = poiCardPresenter.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c1670270tSQ.Zk1(aweme, eventType, new InterfaceC1670280tSR() { // from class: X.0t0y
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    View view = poiCardPresenter.b;
                    if (view != null) {
                        view.setTranslationX(-UIUtils.getScreenWidth(r0.getQContext().context()));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    VideoItemParams videoItemParams2 = poiCardPresenter.videoItemParams;
                    if (C1670170tSG.LJIJI(videoItemParams2.fragment, videoItemParams2.getAweme())) {
                        VideoItemParams videoItemParams3 = poiCardPresenter.videoItemParams;
                        C1670170tSG.LJIILJJIL(videoItemParams3.fragment, videoItemParams3.getAweme(), Boolean.TRUE);
                        PoiCardPresenter poiCardPresenter2 = poiCardPresenter;
                        View view = poiCardPresenter2.b;
                        if (view != null && poiCardPresenter2.a != null) {
                            Context context = poiCardPresenter2.getQContext().context();
                            PoiCardPresenter poiCardPresenter3 = poiCardPresenter;
                            VideoItemParams videoItemParams4 = poiCardPresenter3.videoItemParams;
                            C1670170tSG.LJIILL(true, view, context, videoItemParams4.fragment, videoItemParams4, poiCardPresenter3.a);
                        }
                    }
                }
            });
            ((C20168413p1) ViewModelProviders.of(activity).get(C20168413p1.class)).Yk1(poiCardPresenter.videoItemParams.getAweme(), new InterfaceC1670280tSR() { // from class: X.0t10
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    View view = poiCardPresenter.b;
                    if (view != null) {
                        view.setTranslationX(-UIUtils.getScreenWidth(r0.getQContext().context()));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    PoiCardPresenter poiCardPresenter2;
                    View view;
                    VideoItemParams videoItemParams2 = poiCardPresenter.videoItemParams;
                    if (C1670170tSG.LJIJ(videoItemParams2.fragment, videoItemParams2.getAweme()) && (view = (poiCardPresenter2 = poiCardPresenter).b) != null && poiCardPresenter2.a != null) {
                        Context context = poiCardPresenter2.getQContext().context();
                        PoiCardPresenter poiCardPresenter3 = poiCardPresenter;
                        VideoItemParams videoItemParams3 = poiCardPresenter3.videoItemParams;
                        C1670170tSG.LJIILL(true, view, context, videoItemParams3.fragment, videoItemParams3, poiCardPresenter3.a);
                    }
                }
            });
        }
    }

    public static final void onChanged$165(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        String str;
        String str2;
        String aid;
        RoundImageView roundImageView;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Aweme aweme;
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekBarVisibility = ");
        if (iIntValue != 0) {
            if (iIntValue != 4) {
                if (iIntValue != 8) {
                    str = "null";
                } else {
                    str = "GONE";
                }
            } else {
                str = "INVISIBLE";
            }
        } else {
            str = "VISIBLE";
        }
        sb.append(str);
        C901903Xq.LIZ(StringBuilderCache.release(sb));
        if (iIntValue == 0) {
            FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0;
            C1679780thl c1679780thl = feedPauseModeThumbPresenter.LJ;
            Drawable drawable = null;
            if (c1679780thl != null) {
                str2 = c1679780thl.p;
            } else {
                str2 = null;
            }
            VideoItemParams videoItemParams = feedPauseModeThumbPresenter.LIZIZ;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = (FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0;
                RoundImageView roundImageView2 = feedPauseModeThumbPresenter2.LJIIIIZZ;
                if (roundImageView2 != null && roundImageView2.getVisibility() == 0) {
                    RoundImageView roundImageView3 = feedPauseModeThumbPresenter2.LJIIIIZZ;
                    if (roundImageView3 != null) {
                        drawable = roundImageView3.getDrawable();
                    }
                    if ((!(drawable instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable) == null || (bitmap = bitmapDrawable.getBitmap()) == null || bitmap.isRecycled()) && (roundImageView = feedPauseModeThumbPresenter2.LJIIIIZZ) != null) {
                        roundImageView.setVisibility(8);
                    }
                }
                View view = ((FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0).LIZ;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
        }
        View view2 = ((FeedPauseModeThumbPresenter) aObserverS263S0100000_33.l0).LIZ;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public static final void onChanged$40(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        C1657820t8L c1657820t8LBh0;
        ICommonHorizonView iCommonHorizonView;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Boolean value;
        String aid;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = ((C1653960t27) aObserverS263S0100000_33.l0).g;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null && ((Number) it.getSecond()).intValue() == 0 && (feedItemFragmentVM = ((C1653960t27) aObserverS263S0100000_33.l0).e) != null && (qLiveData = feedItemFragmentVM.b) != null && (value = qLiveData.getValue()) != null && value.booleanValue() && ((C1653960t27) aObserverS263S0100000_33.l0).f3547m && iCommonHorizonView.isPaused()) {
            Lazy lazy = PhotosALog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SPPresenter feedViewPagerScrolledIdle resumeLoop ");
            Aweme aweme = ((C1653960t27) aObserverS263S0100000_33.l0).j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            PhotosALog.LIZIZ("slides_clip", StringBuilderCache.release(sb));
            C1657730t8C.LIZIZ(iCommonHorizonView);
            ((C1653960t27) aObserverS263S0100000_33.l0).f3547m = false;
        }
    }

    public static final void onChanged$64(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1655040t3r c1655040t3r = (C1655040t3r) aObserverS263S0100000_33.l0;
        QmiHandler.removeMessages2(c1655040t3r.r, 1001);
        if (zBooleanValue) {
            View view = c1655040t3r.n;
            if (view != null) {
                view.animate().cancel();
                view.animate().alpha(0.0f).setDuration(50L).start();
            }
            View view2 = c1655040t3r.o;
            if (view2 != null) {
                view2.animate().alpha(0.0f).setDuration(100L).start();
            }
            View view3 = c1655040t3r.p;
            if (view3 != null) {
                view3.animate().alpha(0.0f).setDuration(100L).start();
            }
            View view4 = c1655040t3r.q;
            if (view4 != null) {
                view4.animate().alpha(0.0f).setDuration(100L).start();
                return;
            }
            return;
        }
        View view5 = c1655040t3r.o;
        if (view5 != null) {
            view5.animate().alpha(1.0f).setDuration(300L).start();
        }
        View view6 = c1655040t3r.p;
        if (view6 != null) {
            view6.animate().alpha(1.0f).setDuration(300L).start();
        }
        View view7 = c1655040t3r.q;
        if (view7 != null) {
            view7.animate().alpha(1.0f).setDuration(300L).start();
        }
        c1655040t3r.r.sendEmptyMessageDelayed(1001, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011a A[PHI: r8
      0x011a: PHI (r8v1 long) = (r8v0 long), (r8v4 long) binds: [B:60:0x0116, B:18:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$161(Y.AObserverS263S0100000_33 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS263S0100000_33.onChanged$161(Y.AObserverS263S0100000_33, java.lang.Object):void");
    }

    public static final void onChanged$23(AObserverS263S0100000_33 aObserverS263S0100000_33, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ((VideoPlayerPresenter) aObserverS263S0100000_33.l0, "playStateObserver");
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "latest_play_state", Integer.valueOf(((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m));
            C1664430tJ0.LIZ(c1664430tJ0LIZ, "cur_play_state", Integer.valueOf(iIntValue));
            c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5 && ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m != 5) {
                            c1664430tJ0LIZ.LIZIZ("videoItemVM isVideoClipPlaying(false) & onStopPlay");
                            ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).k.Yk1(false, true);
                            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                            C1662030tF8 c1662030tF8 = videoPlayerPresenter.k;
                            String value = videoPlayerPresenter.l;
                            c1662030tF8.getClass();
                            Intrinsics.checkNotNullParameter(value, "value");
                            c1662030tF8.h.LJII(value);
                        }
                    } else {
                        if (((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m != 4) {
                            c1664430tJ0LIZ.LIZIZ("videoItemVM onPausePlay");
                            VideoPlayerPresenter videoPlayerPresenter2 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                            C1662030tF8 c1662030tF82 = videoPlayerPresenter2.k;
                            String value2 = videoPlayerPresenter2.l;
                            c1662030tF82.getClass();
                            Intrinsics.checkNotNullParameter(value2, "value");
                            c1662030tF82.b.LJII(value2);
                        }
                        c1664430tJ0LIZ.LIZIZ("videoItemVM isVideoClipPlaying(false)");
                        ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).k.Yk1(false, true);
                    }
                } else {
                    if (((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m == 4) {
                        c1664430tJ0LIZ.LIZIZ("videoItemVM onResumePlay");
                        VideoPlayerPresenter videoPlayerPresenter3 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                        C1662030tF8 c1662030tF83 = videoPlayerPresenter3.k;
                        String value3 = videoPlayerPresenter3.l;
                        c1662030tF83.getClass();
                        Intrinsics.checkNotNullParameter(value3, "value");
                        c1662030tF83.c.LJII(value3);
                    } else {
                        c1664430tJ0LIZ.LIZIZ("videoItemVM onPlaying");
                        VideoPlayerPresenter videoPlayerPresenter4 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                        C1662030tF8 c1662030tF84 = videoPlayerPresenter4.k;
                        String value4 = videoPlayerPresenter4.l;
                        c1662030tF84.getClass();
                        Intrinsics.checkNotNullParameter(value4, "value");
                        c1662030tF84.d.LJII(value4);
                        if (((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m == 2) {
                            c1664430tJ0LIZ.LIZIZ("videoItemVM onBufferingEnd");
                            VideoPlayerPresenter videoPlayerPresenter5 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                            C1662030tF8 c1662030tF85 = videoPlayerPresenter5.k;
                            String value5 = videoPlayerPresenter5.l;
                            c1662030tF85.getClass();
                            Intrinsics.checkNotNullParameter(value5, "value");
                            c1662030tF85.k.LJII(value5);
                        }
                    }
                    c1664430tJ0LIZ.LIZIZ("videoItemVM isVideoClipPlaying(true)");
                    ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).k.Yk1(true, true);
                    ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).LJJIJIIJI();
                }
            } else {
                c1664430tJ0LIZ.LIZIZ("videoItemVM onBuffering");
                VideoPlayerPresenter videoPlayerPresenter6 = (VideoPlayerPresenter) aObserverS263S0100000_33.l0;
                C1662030tF8 c1662030tF86 = videoPlayerPresenter6.k;
                String value6 = videoPlayerPresenter6.l;
                c1662030tF86.getClass();
                Intrinsics.checkNotNullParameter(value6, "value");
                c1662030tF86.j.LJII(value6);
            }
            ((VideoPlayerPresenter) aObserverS263S0100000_33.l0).f5542m = iIntValue;
            c1664430tJ0LIZ.LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$140(Y.AObserverS263S0100000_33 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS263S0100000_33.onChanged$140(Y.AObserverS263S0100000_33, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$158(Y.AObserverS263S0100000_33 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS263S0100000_33.onChanged$158(Y.AObserverS263S0100000_33, java.lang.Object):void");
    }

    public AObserverS263S0100000_33(VideoViewHolder videoViewHolder, String str, int i) {
        this.$t = i;
        this.l0 = videoViewHolder;
    }
}
