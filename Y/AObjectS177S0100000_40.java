package Y;

import X.AbstractC20295414Mr;
import X.AbstractC21573019Ob;
import X.AnonymousClass1417;
import X.AnonymousClass1472;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1610;
import X.C09DR;
import X.C1050920dLT;
import X.C1062680deR;
import X.C1300030jpG;
import X.C141R;
import X.C145Q;
import X.C146D;
import X.C14B9;
import X.C14C1;
import X.C14C6;
import X.C1656760t6d;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C191Z;
import X.C192H;
import X.C19911712oi;
import X.C1AFW;
import X.C1B63;
import X.C1BCM;
import X.C1BCQ;
import X.C1HGI;
import X.C20026013Hb;
import X.C20026613Hh;
import X.C20027213Hn;
import X.C20027413Hp;
import X.C20140813kZ;
import X.C20189313sO;
import X.C20199613u3;
import X.C20231413zB;
import X.C202480144l;
import X.C202522146b;
import X.C20282814Hv;
import X.C20283114Hy;
import X.C20293114Lu;
import X.C20293314Lw;
import X.C21318818Oh;
import X.C2253651D2q;
import X.C788780Uq9;
import X.C831460Wcn;
import X.C929260aBF;
import X.InterfaceC1667240tNX;
import X.InterfaceC20026313He;
import X.InterfaceC20026413Hf;
import X.InterfaceC202478144j;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewPageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewCardStyleFallbackHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewFrameStyleFallbackHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewFrameStyleHelper;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.component.CoverLoadComponent;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.LandInLabelPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.RouteGroupPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.downloadorder.AdFeedOrderCenterGuideComponent;
import com.ss.android.ugc.aweme.ad.video.AdVideoBrandUIPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendPlayableHolder;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdStatus;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoTaskParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiPreloadPresenter;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tablandback.TabLandBackCloseReason;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.components.base.ListenComponentRoot;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.live.feedpage.LiveGiftPreDownloadComponent;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.HeightWrapContentViewPager;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.j1;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentPresenter;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.poi.anchor.preload.PoiPreloadServiceImp;
import com.ss.android.ugc.aweme.poi.bean.LiveLifePitayaPreloadInfo;
import com.ss.android.ugc.aweme.poi.service.IPoiPreloadServer;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapNewBottomLayout;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionFollowTabComponent;
import com.ss.android.ugc.tc.api.video.VideoParam;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AObjectS177S0100000_40 implements Observer {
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
        }
    }

    public static final void onChanged$15(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).LLLFF();
    }

    public static final void onChanged$16(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).LLLFF();
    }

    public static final void onChanged$17(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).LLLFF();
    }

    public static final void onChanged$18(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).LLLFZ();
    }

    public static final void onChanged$49(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((FollowSkyLightUnreadBiz) aObjectS177S0100000_40.l0).LJJ();
    }

    public AObjectS177S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ((C14B9) aObjectS177S0100000_40.l0).LJJLIIIJLJLI(((C929260aBF) obj).LIZ);
    }

    public static final void onChanged$22(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        C1AFW<Aweme, ?, ?> c1afw = (C1AFW) obj;
        AbstractC20295414Mr abstractC20295414Mr = (AbstractC20295414Mr) aObjectS177S0100000_40.l0;
        abstractC20295414Mr.g = c1afw;
        Intrinsics.checkNotNull(c1afw);
        abstractC20295414Mr.LLJZ(c1afw);
    }

    public static final void onChanged$28(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (obj == Lifecycle.Event.ON_STOP) {
            ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LJII();
        }
    }

    public static final void onChanged$32(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (obj == Lifecycle.Event.ON_STOP) {
            ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).x2();
        }
    }

    public static final void onChanged$4(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            ((BasePreviewPageView) aObjectS177S0100000_40.l0).LJII(pair.getFirst());
        }
    }

    public static final void onChanged$5(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((BasePreviewPageView) aObjectS177S0100000_40.l0).LJIIIIZZ(bool.booleanValue());
        }
    }

    public static final void onChanged$54(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C202480144l) aObjectS177S0100000_40.l0).onRenderFirstFrameEvent();
        }
    }

    public static final void onChanged$55(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C202480144l) aObjectS177S0100000_40.l0).onRenderPlayPreparedEvent();
        }
    }

    public static final void onChanged$57(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C202522146b) aObjectS177S0100000_40.l0).onRenderLiveFirstFrameEvent();
        }
    }

    public static final void onChanged$6(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (!((C929260aBF) obj).LIZ) {
            ((TopViewCardStyleFallbackHelper) aObjectS177S0100000_40.l0).LJIIJ();
        }
    }

    public static final void onChanged$75(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((C788780Uq9) obj).LIZIZ) {
            PushPermissionFollowTabComponent.LJJZ((PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0);
        }
    }

    public static final void onChanged$13(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Disposable disposable;
        if (!((Boolean) obj).booleanValue() && (disposable = ((LandInLabelPresenter) aObjectS177S0100000_40.l0).i) != null) {
            disposable.dispose();
        }
    }

    public static final void onChanged$14(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Disposable disposable;
        if (((MotionEvent) obj).getAction() == 0 && (disposable = ((LandInLabelPresenter) aObjectS177S0100000_40.l0).i) != null) {
            disposable.dispose();
        }
    }

    public static final void onChanged$19(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        int action = ((MotionEvent) obj).getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return;
                }
            } else {
                ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).n = true;
                return;
            }
        }
        ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).n = false;
    }

    public static final void onChanged$23(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        AdDetailFeedParam feedParam = ((AbstractC21573019Ob) aObjectS177S0100000_40.l0).getFeedParam();
        boolean z = true;
        if (((CommentListState) obj).LIZ != 1) {
            z = false;
        }
        feedParam.setCommentListShowing(z);
    }

    public static final void onChanged$24(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && ((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).B) {
            ((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).LJJLIIIJL();
            ((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).B = false;
        }
    }

    public static final void onChanged$26(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AdVideoBrandUIPresenter) aObjectS177S0100000_40.l0).U();
        } else {
            ((AdVideoBrandUIPresenter) aObjectS177S0100000_40.l0).X();
        }
    }

    public static final void onChanged$31(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (obj == Lifecycle.Event.ON_RESUME) {
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObjectS177S0100000_40.l0;
            if (videoPlayerPresenter.u) {
                videoPlayerPresenter.LJII();
                VideoPlayerPresenter videoPlayerPresenter2 = (VideoPlayerPresenter) aObjectS177S0100000_40.l0;
                videoPlayerPresenter2.u = false;
                Aweme aweme = videoPlayerPresenter2.getAweme();
                if (aweme != null) {
                    C1BCM.LJJ(aweme, false);
                }
            }
        }
    }

    public static final void onChanged$35(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (obj == Lifecycle.Event.ON_RESUME) {
            C2RecommendPlayableHolder c2RecommendPlayableHolder = (C2RecommendPlayableHolder) aObjectS177S0100000_40.l0;
            if (c2RecommendPlayableHolder.K) {
                c2RecommendPlayableHolder.x2();
                C2RecommendPlayableHolder c2RecommendPlayableHolder2 = (C2RecommendPlayableHolder) aObjectS177S0100000_40.l0;
                c2RecommendPlayableHolder2.K = false;
                Aweme aweme = c2RecommendPlayableHolder2.getAweme();
                if (aweme != null) {
                    C1BCM.LJJ(aweme, false);
                }
            }
        }
    }

    public static final void onChanged$39(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            ((SimilarAdFeedComponent) aObjectS177S0100000_40.l0).LJJLIIIJLJLI();
        }
    }

    public static final void onChanged$41(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((CleanModeCommand) obj).LJI()) {
            ((FollowPageSkylightComponent) aObjectS177S0100000_40.l0).LJJ(!r2.LIZ);
        }
    }

    public static final void onChanged$7(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (!((Boolean) obj).booleanValue() && CommonAdDataBaseUtils.LJJJI(((TopViewCardStyleFallbackHelper) aObjectS177S0100000_40.l0).LIZLLL)) {
            ((TopViewCardStyleFallbackHelper) aObjectS177S0100000_40.l0).LJIIJ();
        }
    }

    public static final void onChanged$72(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Function2<QModel, Boolean, Unit> function2;
        IconCommentPresenter iconCommentPresenter = (IconCommentPresenter) aObjectS177S0100000_40.l0;
        QModel qModel = iconCommentPresenter.g;
        if (qModel != null && (function2 = iconCommentPresenter.j.LJIIIIZZ) != null) {
            Intrinsics.checkNotNull(obj);
            function2.invoke(qModel, obj);
        }
    }

    public static final void onChanged$74(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((Boolean) ((Pair) obj).getSecond()).booleanValue()) {
            final PushPermissionFollowTabComponent pushPermissionFollowTabComponent = (PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0;
            pushPermissionFollowTabComponent.l.postDelayed(new Runnable() { // from class: X.13Hr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PushPermissionFollowTabComponent.LJJZ(pushPermissionFollowTabComponent);
                }
            }, 5000L);
        }
    }

    public static final void onChanged$77(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        final PushPermissionFollowTabComponent pushPermissionFollowTabComponent = (PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0;
        pushPermissionFollowTabComponent.l.postDelayed(new Runnable() { // from class: X.13Hs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushPermissionFollowTabComponent.LJJZ(pushPermissionFollowTabComponent);
            }
        }, 3500L);
    }

    public static final void onChanged$9(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF c929260aBF = (C929260aBF) obj;
        if (!c929260aBF.LIZ && c929260aBF.LIZIZ != 1) {
            TopViewFrameStyleHelper topViewFrameStyleHelper = (TopViewFrameStyleHelper) aObjectS177S0100000_40.l0;
            topViewFrameStyleHelper.LJIIJJI();
            C1673740tY1 c1673740tY1 = topViewFrameStyleHelper.LJIIZILJ;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.g) != null) {
                c1673830tYA.removeObserver(topViewFrameStyleHelper.LJIJJ);
            }
        }
    }

    public static final void onChanged$0(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        final C14B9 c14b9 = (C14B9) aObjectS177S0100000_40.l0;
        c14b9.LJJJJI((String) obj);
        String str = c14b9.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemRenderFirstFrame   isSurface = ");
        sb.append(c14b9.LJJLIIIJL());
        Log.d(str, StringBuilderCache.release(sb));
        IPlayerManager iPlayerManager = c14b9.E;
        if (iPlayerManager != null) {
            iPlayerManager.execCommand(c14b9.W);
        }
        c14b9.D.postDelayed(new Runnable() { // from class: X.14BD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14B9 c14b92 = c14b9;
                IPlayerManager iPlayerManager2 = c14b92.E;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.execCommand(c14b92.W);
                }
            }
        }, 700L);
    }

    public static final void onChanged$11(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        final CoverLoadComponent coverLoadComponent = (CoverLoadComponent) aObjectS177S0100000_40.l0;
        C1B63 c1b63 = coverLoadComponent.LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJII(new C1BCQ() { // from class: X.14Mt
                @Override // X.C1BCQ
                public final void LIZIZ(C2ItemViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void LIZJ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                }

                @Override // X.C1BCQ
                public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    coverLoadComponent.getClass();
                    vh.itemView.setTag(R.id.cws, null);
                }

                @Override // X.C1BCQ
                public final void LIZ(RecyclerView.ViewHolder vh) {
                    C2ItemViewHolder c2ItemViewHolder;
                    C1B9D c1b9d;
                    Aweme aweme;
                    int iIntValue;
                    String uri;
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    coverLoadComponent.getClass();
                    Object tag = vh.itemView.getTag(R.id.cws);
                    if (!(tag instanceof Boolean)) {
                        tag = null;
                    }
                    if (!Intrinsics.areEqual(tag, Boolean.FALSE)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if ((vh instanceof C2ItemViewHolder) && (c2ItemViewHolder = (C2ItemViewHolder) vh) != null) {
                        C2Model mCurrentData = ((C2ItemViewHolder) vh).getMCurrentData();
                        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null) {
                            C1006900cCT c1006900cCTLIZIZ = C996940bwP.LIZIZ(aweme);
                            C20295714Mu c20295714MuLJJIIJZLJL = coverLoadComponent.LJJIIJZLJL();
                            Integer num = c2ItemViewHolder.c;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            UrlModel urlModel = c1006900cCTLIZIZ.LIZ;
                            if (urlModel == null || (uri = urlModel.getUri()) == null) {
                                uri = "";
                            }
                            c20295714MuLJJIIJZLJL.ln0(new C14M8(uri, Integer.valueOf(coverLoadComponent.LJJIJ()), Integer.valueOf(coverLoadComponent.LJJIIZI(aweme, c1006900cCTLIZIZ)), Integer.valueOf(c1006900cCTLIZIZ.LIZIZ), Integer.valueOf(c1006900cCTLIZIZ.LIZJ), 1, 2, coverLoadComponent.b, Long.valueOf(jCurrentTimeMillis)), aweme, numValueOf);
                        }
                    }
                }

                @Override // X.C1BCQ
                public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    coverLoadComponent.getClass();
                    Object tag = vh.itemView.getTag(R.id.cws);
                    if (!(tag instanceof Boolean) || tag == null) {
                        CoverLoadComponent coverLoadComponent2 = coverLoadComponent;
                        Boolean bool = Boolean.FALSE;
                        coverLoadComponent2.getClass();
                        vh.itemView.setTag(R.id.cws, bool);
                    }
                }
            });
        }
        CoverLoadComponent coverLoadComponent2 = (CoverLoadComponent) aObjectS177S0100000_40.l0;
        coverLoadComponent2.LJIILIIL().y31().LJIIIZ(new ALambdaS924S0100000_40(coverLoadComponent2, 10));
    }

    public static final void onChanged$12(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(Boolean.FALSE, obj)) {
            C20293114Lu c20293114Lu = (C20293114Lu) ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).h.getValue();
            c20293114Lu.getClass();
            c20293114Lu.d.removeObserver(aObjectS177S0100000_40);
            ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).getClass();
            ((BackHotGuidePresenter) aObjectS177S0100000_40.l0).LLL();
        }
    }

    public static final void onChanged$2(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS177S0100000_40.l0;
        C831460Wcn c831460Wcn = c20282814Hv.h;
        VideoParam videoParam = null;
        if (c831460Wcn != null && c20282814Hv.wV()) {
            c831460Wcn.LJ();
        }
        VideoParam videoParam2 = ((C20282814Hv) aObjectS177S0100000_40.l0).d;
        if (videoParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParams");
        } else {
            videoParam = videoParam2;
        }
        if (videoParam != null && videoParam.LIZ() != null && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null) {
            iCommerceNationalTaskServiceLJJIIJZLJL.LIZIZ("activity_video_play", C20283114Hy.LIZ(videoParam));
        }
    }

    public static final void onChanged$20(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            HangoutRouteService hangoutRouteService = HangoutRouteService.a;
            HangoutRouteService.e = new C20293314Lw();
            ((StaggeredFeedRequestVM) ((RouteGroupPresenter) aObjectS177S0100000_40.l0).b.getValue()).d.getAndSet(null);
        }
    }

    public static final void onChanged$21(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        RouteGroupPresenter routeGroupPresenter = (RouteGroupPresenter) aObjectS177S0100000_40.l0;
        if (!routeGroupPresenter.f && !((C20293114Lu) routeGroupPresenter.a.getValue()).Zk1()) {
            HangoutRouteService hangoutRouteService = HangoutRouteService.a;
            Lazy lazy = HangoutRouteService.c;
            if (!((CopyOnWriteArrayList) lazy.getValue()).contains(routeGroupPresenter)) {
                ((CopyOnWriteArrayList) lazy.getValue()).add(routeGroupPresenter);
            }
            routeGroupPresenter.f = true;
        }
    }

    public static final void onChanged$36(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) throws JSONException {
        FollowStatus followStatus = (FollowStatus) obj;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("follow_status", followStatus.getFollowStatus());
        jSONObject.put("user_id", followStatus.getUserId());
        jSONObject.put("sec_user_id", followStatus.getSecUserId());
        IECLiveHybridComponent iECLiveHybridComponent = ((EcomFollowStoreFragment) aObjectS177S0100000_40.l0).f9059m;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("ecom.follow.followStatusChange", jSONObject);
        }
    }

    public static final void onChanged$38(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        InterfaceC1667240tNX monitor;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2) {
            SimilarAdFeedComponent similarAdFeedComponent = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0;
            MonitorScrollFrameLayout monitorScrollFrameLayout = similarAdFeedComponent.P;
            if (monitorScrollFrameLayout != null) {
                monitor = monitorScrollFrameLayout.getMonitor();
            } else {
                monitor = null;
            }
            similarAdFeedComponent.V = monitor;
            SimilarAdFeedComponent similarAdFeedComponent2 = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0;
            MonitorScrollFrameLayout monitorScrollFrameLayout2 = similarAdFeedComponent2.P;
            if (monitorScrollFrameLayout2 != null) {
                monitorScrollFrameLayout2.setMonitor(similarAdFeedComponent2.R);
            }
        }
    }

    public static final void onChanged$46(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Aweme aweme;
        if (obj != null) {
            IPoiPreloadServer iPoiPreloadServerLJI = PoiPreloadServiceImp.LJI();
            VideoItemParams videoItemParams = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
            String eventType = null;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            } else {
                aweme = null;
            }
            VideoItemParams videoItemParams2 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            }
            iPoiPreloadServerLJI.LIZ(aweme, eventType);
        }
    }

    public static final void onChanged$56(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        C202480144l c202480144l = (C202480144l) aObjectS177S0100000_40.l0;
        InterfaceC202478144j interfaceC202478144j = c202480144l.g;
        View selfView = c202480144l.h.getRenderView().getSelfView();
        Intrinsics.checkNotNullExpressionValue(selfView, "getSelfView(...)");
        interfaceC202478144j.LIZ(iIntValue, iIntValue2, selfView);
    }

    public static final void onChanged$58(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        C202522146b c202522146b = (C202522146b) aObjectS177S0100000_40.l0;
        View selfView = c202522146b.LJIIIIZZ().getRenderView().getSelfView();
        Intrinsics.checkNotNullExpressionValue(selfView, "getSelfView(...)");
        C202522146b.LJIJI(c202522146b, selfView, null, iIntValue, iIntValue2, 18);
    }

    public static final void onChanged$59(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        View viewLLII;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJII() && cleanModeCommand.LJI() && cleanModeCommand.LJFF()) {
            int i = cleanModeCommand.LJII;
            if ((i & 16) != 16 && (i & 8) != 8 && (viewLLII = ((MPFTabLandBackComponent) aObjectS177S0100000_40.l0).LLII()) != null) {
                ((MPFTabLandBackComponent) aObjectS177S0100000_40.l0).LLI(viewLLII, TabLandBackCloseReason.INVISIBLE);
            }
        }
    }

    public static final void onChanged$60(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ListenAwemeNewPlayer listenAwemeNewPlayer = (ListenAwemeNewPlayer) aObjectS177S0100000_40.l0;
        int i = listenAwemeNewPlayer.LJIIL;
        if (i != 0) {
            if (i == 1) {
                listenAwemeNewPlayer.LJIJJLI(listenAwemeNewPlayer.LJIILIIL);
            }
        } else {
            listenAwemeNewPlayer.LJJ(listenAwemeNewPlayer.LJIILIIL);
        }
        ((ListenAwemeNewPlayer) aObjectS177S0100000_40.l0).LJIILJJIL(-1);
        ((ListenAwemeNewPlayer) aObjectS177S0100000_40.l0).LJIILIIL = PlayMethod.DEFAULT;
    }

    public static final void onChanged$62(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ListenFeedCompilationItem listenFeedCompilationItem;
        PlayingItemInfo playingItemInfo = (PlayingItemInfo) obj;
        if (Intrinsics.areEqual(playingItemInfo.LIZ, ((LACompilationBaseScrollPresenter) aObjectS177S0100000_40.l0).b) && playingItemInfo.LIZJ == PlayingItemInfo.UpdateReason.COMPILATION_CHANGED) {
            LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = (LACompilationBaseScrollPresenter) aObjectS177S0100000_40.l0;
            C20140813kZ c20140813kZ = lACompilationBaseScrollPresenter.b;
            if ((c20140813kZ instanceof ListenFeedCompilationItem) && (listenFeedCompilationItem = (ListenFeedCompilationItem) c20140813kZ) != null) {
                lACompilationBaseScrollPresenter.n0(listenFeedCompilationItem.k, false);
            }
        }
    }

    public static final void onChanged$63(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Float f = (Float) obj;
        LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter = (LACompilationBaseScrollPresenter) aObjectS177S0100000_40.l0;
        Intrinsics.checkNotNull(f);
        lACompilationBaseScrollPresenter.o0((1 - f.floatValue()) * 0.3f);
        ViewPager2 viewPager2 = ((LACompilationBaseScrollPresenter) aObjectS177S0100000_40.l0).i;
        if (viewPager2 != null) {
            viewPager2.requestTransform();
        }
    }

    public static final void onChanged$65(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ((ListenAwemeFragment) aObjectS177S0100000_40.l0).wV().c = true;
        } else {
            ((ListenAwemeFragment) aObjectS177S0100000_40.l0).wV().c = false;
        }
        ListenComponentRoot listenComponentRoot = ((ListenAwemeFragment) aObjectS177S0100000_40.l0).d;
        if (listenComponentRoot != null) {
            listenComponentRoot.LJ(zBooleanValue);
        }
    }

    public static final void onChanged$66(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        TransmitHandler transmitHandler;
        if (((VideoTaskParams) obj).LIZJ() == 3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveGiftPreDownloadComponent liveGiftPreDownloadComponent = (LiveGiftPreDownloadComponent) aObjectS177S0100000_40.l0;
            if (jCurrentTimeMillis - liveGiftPreDownloadComponent.r >= liveGiftPreDownloadComponent.p && (transmitHandler = liveGiftPreDownloadComponent.j) != null) {
                transmitHandler.post(liveGiftPreDownloadComponent.y);
            }
        }
    }

    public static final void onChanged$73(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        AnonymousClass1610 anonymousClass1610 = ((PoiMapNewBottomLayout) aObjectS177S0100000_40.l0).f;
        if (anonymousClass1610 != null) {
            Intrinsics.checkNotNull(obj);
            anonymousClass1610.setData(CollectionsKt__CollectionsKt.mutableListOf(new C19911712oi(5, obj), new C19911712oi(4, "")));
        }
    }

    public static final void onChanged$76(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0).j.size() >= 10 && PushPermissionFollowTabComponent.LJJZ((PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0)) {
            ((PushPermissionFollowTabComponent) aObjectS177S0100000_40.l0).j.clear();
        }
    }

    public static final void onChanged$10(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        C1673830tYA<Boolean> c1673830tYA;
        FrameLayout.LayoutParams layoutParams2;
        AwemeSplashInfo splashInfo;
        if (!((Boolean) obj).booleanValue() && CommonAdDataBaseUtils.LJJJI(((TopViewFrameStyleHelper) aObjectS177S0100000_40.l0).LIZLLL)) {
            TopViewFrameStyleHelper topViewFrameStyleHelper = (TopViewFrameStyleHelper) aObjectS177S0100000_40.l0;
            topViewFrameStyleHelper.LJIIJJI();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(topViewFrameStyleHelper.LIZLLL);
            if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                splashInfo.setShouldResizeVideoView(false);
            }
            View view = topViewFrameStyleHelper.LJIIIIZZ;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.topMargin = 0;
                layoutParams2.gravity = 17;
                View view2 = topViewFrameStyleHelper.LJII;
                if (view2 != null) {
                    view2.requestLayout();
                }
            }
            C1673740tY1 c1673740tY1 = topViewFrameStyleHelper.LJIIZILJ;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
                c1673830tYA.removeObserver(topViewFrameStyleHelper.LJIJI);
            }
            topViewFrameStyleHelper.LJIIIIZZ = null;
        }
    }

    public static final void onChanged$25(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        C929260aBF c929260aBF = (C929260aBF) obj;
        if (((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).B && c929260aBF.LIZ) {
            ((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).LJJLIIIJLJLI();
        }
        AdFeedOrderCenterGuideComponent adFeedOrderCenterGuideComponent = (AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0;
        if (adFeedOrderCenterGuideComponent.C && c929260aBF.LIZ) {
            if (!TextUtils.equals(AccountProxyService.get().userService().getCurUserId(), "0")) {
                adFeedOrderCenterGuideComponent.LJJLIIIJJIZ(OrderType.CLUES);
            }
            ((AdFeedOrderCenterGuideComponent) aObjectS177S0100000_40.l0).C = false;
        }
    }

    public static final void onChanged$27(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Query query;
        AdVideoBrandUIPresenter adVideoBrandUIPresenter = (AdVideoBrandUIPresenter) aObjectS177S0100000_40.l0;
        C145Q c145q = adVideoBrandUIPresenter.c;
        if (c145q != null) {
            int i = c145q.LJIIIZ + ((int) (c145q.LJIIJJI / 1000.0f));
            int i2 = c145q.LJII - i;
            int i3 = c145q.LJIIIIZZ - i;
            if (i2 >= 0 && (query = adVideoBrandUIPresenter.j) != null) {
                query.text(String.valueOf(i2));
            }
            if (i3 > 0) {
                Query query2 = adVideoBrandUIPresenter.k;
                if (query2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i3);
                    sb.append("s 后可关闭广告");
                    query2.text(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            Query query3 = adVideoBrandUIPresenter.k;
            if (query3 == null) {
                return;
            }
            query3.text("关闭广告");
        }
    }

    public static final void onChanged$29(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        DPlayerState playerState;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObjectS177S0100000_40.l0;
            if (videoPlayerPresenter.j != null && videoPlayerPresenter.getAweme() != null && videoPlayerPresenter.l && !videoPlayerPresenter.n && videoPlayerPresenter.A && !videoPlayerPresenter.f8804m) {
                C09DR c09drLIZIZ = ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LIZIZ();
                if (c09drLIZIZ != null) {
                    playerState = c09drLIZIZ.getPlayerState();
                } else {
                    playerState = null;
                }
                if (playerState == DPlayerState.STATE_PAUSED) {
                    ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LJI();
                    return;
                }
                return;
            }
            return;
        }
        C09DR c09drLIZIZ2 = ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LIZIZ();
        if (c09drLIZIZ2 == null) {
            return;
        }
        c09drLIZIZ2.pause();
    }

    public static final void onChanged$30(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C09DR c09drLIZIZ = ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LIZIZ();
            if (c09drLIZIZ != null) {
                c09drLIZIZ.pause();
            }
            ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).LJII();
            VideoPlayerPresenter videoPlayerPresenter = (VideoPlayerPresenter) aObjectS177S0100000_40.l0;
            videoPlayerPresenter.n = true;
            if (videoPlayerPresenter.getAweme() == null) {
                Aweme aweme = ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).k;
                if (aweme != null) {
                    C1BCM.LJIL(aweme);
                    return;
                }
                return;
            }
            Aweme aweme2 = ((VideoPlayerPresenter) aObjectS177S0100000_40.l0).getAweme();
            if (aweme2 == null) {
                return;
            }
            C1BCM.LJIL(aweme2);
        }
    }

    public static final void onChanged$33(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        DPlayerState playerState;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C2RecommendPlayableHolder c2RecommendPlayableHolder = (C2RecommendPlayableHolder) aObjectS177S0100000_40.l0;
            if (c2RecommendPlayableHolder.B != null && c2RecommendPlayableHolder.getAweme() != null && c2RecommendPlayableHolder.D && !c2RecommendPlayableHolder.F && c2RecommendPlayableHolder.Q && !c2RecommendPlayableHolder.E) {
                C09DR c09drW2 = ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).w2();
                if (c09drW2 != null) {
                    playerState = c09drW2.getPlayerState();
                } else {
                    playerState = null;
                }
                if (playerState == DPlayerState.STATE_PAUSED) {
                    ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).play();
                    return;
                }
                return;
            }
            return;
        }
        C09DR c09drW22 = ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).w2();
        if (c09drW22 == null) {
            return;
        }
        c09drW22.pause();
    }

    public static final void onChanged$34(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C09DR c09drW2 = ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).w2();
            if (c09drW2 != null) {
                c09drW2.pause();
            }
            ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).x2();
            C2RecommendPlayableHolder c2RecommendPlayableHolder = (C2RecommendPlayableHolder) aObjectS177S0100000_40.l0;
            c2RecommendPlayableHolder.F = true;
            if (c2RecommendPlayableHolder.getMCurrentData() == null) {
                Aweme aweme = ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).C;
                if (aweme != null) {
                    C1BCM.LJIL(aweme);
                    return;
                }
                return;
            }
            Aweme aweme2 = ((C2RecommendPlayableHolder) aObjectS177S0100000_40.l0).getAweme();
            if (aweme2 == null) {
                return;
            }
            C1BCM.LJIL(aweme2);
        }
    }

    public static final void onChanged$37(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        SimilarAdFeedComponent similarAdFeedComponent;
        MonitorScrollFrameLayout monitorScrollFrameLayout;
        InterfaceC1667240tNX monitor;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                SimilarAdFeedComponent similarAdFeedComponent2 = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0;
                similarAdFeedComponent2.K = true;
                C191Z c191z = similarAdFeedComponent2.A;
                if (c191z != null && c191z.LIZ() != null) {
                    SimilarAdFeedComponent similarAdFeedComponent3 = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0;
                    MonitorScrollFrameLayout monitorScrollFrameLayout2 = similarAdFeedComponent3.P;
                    if (monitorScrollFrameLayout2 != null) {
                        monitor = monitorScrollFrameLayout2.getMonitor();
                    } else {
                        monitor = null;
                    }
                    similarAdFeedComponent3.V = monitor;
                    SimilarAdFeedComponent similarAdFeedComponent4 = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0;
                    MonitorScrollFrameLayout monitorScrollFrameLayout3 = similarAdFeedComponent4.P;
                    if (monitorScrollFrameLayout3 != null) {
                        monitorScrollFrameLayout3.setMonitor(similarAdFeedComponent4.Q);
                    }
                    SimilarAdInfo similarAdInfoLJJLIIIJL = ((SimilarAdFeedComponent) aObjectS177S0100000_40.l0).LJJLIIIJL();
                    if (similarAdInfoLJJLIIIJL != null) {
                        similarAdInfoLJJLIIIJL.setAsyncSimilarStatus(SimilarAdStatus.GAP_0_SUCCESS);
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() != 2 || (monitorScrollFrameLayout = (similarAdFeedComponent = (SimilarAdFeedComponent) aObjectS177S0100000_40.l0).P) == null) {
                return;
            }
            monitorScrollFrameLayout.setMonitor(similarAdFeedComponent.R);
        }
    }

    public static final void onChanged$40(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        SimilarAdGapType similarAdGapType;
        InterfaceC20026413Hf interfaceC20026413Hf;
        Surface surface;
        InterfaceC20026313He interfaceC20026313He;
        if (((C929260aBF) obj).LIZ) {
            SimilarAdInfo similarAdInfoLJJLIIIJL = ((SimilarAdFeedComponent) aObjectS177S0100000_40.l0).LJJLIIIJL();
            SimilarAdStatus asyncSimilarStatus = null;
            if (similarAdInfoLJJLIIIJL != null) {
                similarAdGapType = similarAdInfoLJJLIIIJL.getSimilarAdGapType();
            } else {
                similarAdGapType = null;
            }
            if (similarAdGapType == SimilarAdGapType.GAP_0) {
                SimilarAdInfo similarAdInfoLJJLIIIJL2 = ((SimilarAdFeedComponent) aObjectS177S0100000_40.l0).LJJLIIIJL();
                if (similarAdInfoLJJLIIIJL2 != null) {
                    asyncSimilarStatus = similarAdInfoLJJLIIIJL2.getAsyncSimilarStatus();
                }
                if (asyncSimilarStatus == SimilarAdStatus.GAP_0_SUCCESS) {
                    C20026013Hb.LIZ.getClass();
                    C20027213Hn c20027213Hn = C20026013Hb.LIZJ;
                    if (c20027213Hn != null && c20027213Hn.b && !c20027213Hn.d && (interfaceC20026413Hf = c20027213Hn.a) != null && (surface = interfaceC20026413Hf.getSurface()) != null && (interfaceC20026313He = C20026613Hh.LIZ) != null) {
                        interfaceC20026313He.setSurface(surface);
                    }
                }
            }
        }
    }

    public static final void onChanged$45(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        List<RelationLabelUser> userList;
        RelationLabelUser relationLabelUser;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS177S0100000_40.l0;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        Aweme awemeLJJIJLIJ = c2253651D2q.LJJIJLIJ();
        if (c1050920dLT != null && awemeLJJIJLIJ != null) {
            c2253651D2q.w.LJIIJ(c1050920dLT);
            RelationDynamicLabel relationLabel = awemeLJJIJLIJ.getRelationLabel();
            if (relationLabel != null && (userList = relationLabel.getUserList()) != null && !userList.isEmpty() && (relationLabelUser = userList.get(0)) != null && c1050920dLT.LIZJ == 1 && c1050920dLT.LIZ.equals(String.valueOf(relationLabelUser.getUid())) && relationLabel.getType() == 102) {
                awemeLJJIJLIJ.setRelationLabel(null);
                c2253651D2q.LJJJJLI(c2253651D2q.k);
            }
        }
    }

    public static final void onChanged$48(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        Aweme aweme;
        String aid;
        Aweme aweme2;
        LiveLifePitayaPreloadInfo liveLifePitayaPreloadInfo = (LiveLifePitayaPreloadInfo) obj;
        FeedPoiPreloadPresenter feedPoiPreloadPresenter = (FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0;
        Intrinsics.checkNotNull(liveLifePitayaPreloadInfo);
        VideoItemParams videoItemParams = feedPoiPreloadPresenter.videoItemParams;
        String aid2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewHolder校验数据, 当前aid = ");
        VideoItemParams videoItemParams2 = feedPoiPreloadPresenter.videoItemParams;
        if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", pitay id ");
        sb.append(liveLifePitayaPreloadInfo.getAid());
        sb.append(", preload ");
        sb.append(liveLifePitayaPreloadInfo.getNeedPreload());
        ALog.d("FeedPoiPreloadPresenter", StringBuilderCache.release(sb));
        String aid3 = liveLifePitayaPreloadInfo.getAid();
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid3, aid2) && !Intrinsics.areEqual(liveLifePitayaPreloadInfo.getNeedPreload(), Boolean.FALSE)) {
            PoiPreloadServiceImp.LJI().LIZLLL(aweme, liveLifePitayaPreloadInfo);
        } else {
            ALog.d("FeedPoiPreloadPresenter", "不是同一个视频 或不需要预加载放弃加载");
        }
    }

    public static final void onChanged$50(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        boolean z;
        FollowStatus followStatus = (FollowStatus) obj;
        AnonymousClass1417 anonymousClass1417 = (AnonymousClass1417) aObjectS177S0100000_40.l0;
        Intrinsics.checkNotNull(followStatus);
        anonymousClass1417.getClass();
        if (followStatus.getFollowStatus() == 0) {
            Iterator<T> it = anonymousClass1417.LJIILL.LIZLLL.iterator();
            loop0: while (true) {
                z = false;
                while (it.hasNext()) {
                    boolean zLJIIIIZZ = ((C141R) it.next()).LJIIIIZZ(CollectionsKt__CollectionsKt.arrayListOf(followStatus.getUserId()));
                    if (z || zLJIIIIZZ) {
                        z = true;
                    }
                }
            }
            if (z) {
                anonymousClass1417.LJIILIIL(null);
            }
        }
    }

    public static final void onChanged$51(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            AbsSkylightComponent absSkylightComponent = (AbsSkylightComponent) aObjectS177S0100000_40.l0;
            absSkylightComponent.getClass();
            CleanModeService.INSTANCE.toggleCleanMode(absSkylightComponent.getFragment(), absSkylightComponent.getEventType(), (CleanModeCommand) absSkylightComponent.f10199t.getValue());
        } else {
            AbsSkylightComponent absSkylightComponent2 = (AbsSkylightComponent) aObjectS177S0100000_40.l0;
            absSkylightComponent2.getClass();
            CleanModeService.INSTANCE.toggleCleanMode(absSkylightComponent2.getFragment(), absSkylightComponent2.getEventType(), ((CleanModeCommand) absSkylightComponent2.f10199t.getValue()).LJ());
        }
    }

    public static final void onChanged$52(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        String enterFrom;
        if (((Number) ((Pair) obj).getFirst()).intValue() == 2) {
            FeedShareFragment feedShareFragment = (FeedShareFragment) aObjectS177S0100000_40.l0;
            FeedParam feedParamP = feedShareFragment.TV().getFeedParamP();
            Integer numValueOf = null;
            if (feedParamP != null) {
                FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
                if (feedShareCommandViewModel != null) {
                    enterFrom = feedShareCommandViewModel.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                feedParamP.setEventType(enterFrom);
                feedShareFragment.TV().setParam(feedParamP);
            }
            feedShareFragment.TV().showLoading();
            C1300030jpG c1300030jpG = feedShareFragment.D;
            if (c1300030jpG != null) {
                FeedShareCommandViewModel feedShareCommandViewModel2 = AnonymousClass1477.n;
                if (feedShareCommandViewModel2 != null) {
                    numValueOf = Integer.valueOf(feedShareCommandViewModel2.cl1());
                }
                c1300030jpG.c = numValueOf;
            }
            feedShareFragment.XV();
        }
    }

    public static final void onChanged$61(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        View view;
        View view2;
        if (((Boolean) obj).booleanValue()) {
            ViewGroup viewGroup = ((C20199613u3) aObjectS177S0100000_40.l0).i;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = ((C20199613u3) aObjectS177S0100000_40.l0).j;
            if (lottieAnimationView != null) {
                lottieAnimationView.playAnimation();
            }
            ViewGroup viewGroup2 = ((C20199613u3) aObjectS177S0100000_40.l0).f4117m;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(4);
            }
            if (ListenAwemePlayerUIShootOptExperiment.LIZ() && (view2 = ((C20199613u3) aObjectS177S0100000_40.l0).n) != null) {
                view2.setVisibility(4);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = ((C20199613u3) aObjectS177S0100000_40.l0).i;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = ((C20199613u3) aObjectS177S0100000_40.l0).j;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.cancelAnimation();
        }
        ViewGroup viewGroup4 = ((C20199613u3) aObjectS177S0100000_40.l0).f4117m;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        if (!ListenAwemePlayerUIShootOptExperiment.LIZ() || (view = ((C20199613u3) aObjectS177S0100000_40.l0).n) == null) {
            return;
        }
        view.setVisibility(0);
    }

    public static final void onChanged$64(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        DuxTextView duxTextView;
        int i;
        int i2;
        int i3;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            View view = ((LABaseSeekBarPresenter) aObjectS177S0100000_40.l0).n;
            int i4 = 4;
            if (view != null) {
                if (bool.booleanValue()) {
                    i3 = 4;
                } else {
                    i3 = 0;
                }
                view.setVisibility(i3);
            }
            View view2 = ((LABaseSeekBarPresenter) aObjectS177S0100000_40.l0).o;
            if (view2 != null) {
                if (bool.booleanValue()) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                view2.setVisibility(i2);
            }
            View view3 = ((LABaseSeekBarPresenter) aObjectS177S0100000_40.l0).l;
            if (view3 != null) {
                if (bool.booleanValue()) {
                    i = 0;
                } else {
                    i = 8;
                }
                view3.setVisibility(i);
            }
            if (ListenAwemePlayerUIShootOptExperiment.LIZ() && (duxTextView = ((LABaseSeekBarPresenter) aObjectS177S0100000_40.l0).p) != null) {
                if (!bool.booleanValue()) {
                    i4 = 0;
                }
                duxTextView.setVisibility(i4);
            }
        }
    }

    public static final void onChanged$68(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        MiniAppGuidancePopupInfo miniAppGuidancePopupInfo = (MiniAppGuidancePopupInfo) obj;
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(miniAppLandingPageActivityV2, C21318818Oh.LIZIZ);
        builder.setLeftTitle(miniAppGuidancePopupInfo.getTitle());
        builder.setLeftSubTitle(miniAppGuidancePopupInfo.getSubTitle());
        SmartImageView smartImageView = new SmartImageView(miniAppLandingPageActivityV2);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) miniAppGuidancePopupInfo.getImageUrl());
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        builder.setLeftView(smartImageView);
        builder.setRightTitle(miniAppGuidancePopupInfo.getButtonMsg());
        builder.setUseButtonStyleAtEnd(true);
        builder.setOutsideTouchable(false);
        builder.setEnableAutoDismiss(false);
        builder.setAutoSwitchDayNight(true);
        builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.setRightAction(new ALambdaS513S0200000_40(miniAppLandingPageActivityV2, miniAppGuidancePopupInfo, 40));
        builder.build().show();
        C20231413zB.LJIILL(((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).L);
        ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).W = true;
    }

    public static final void onChanged$71(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        IconCommentPresenter iconCommentPresenter;
        QModel qModel;
        C14C6 c14c6;
        String strLJJIJLIJ;
        if (obj != null && (qModel = (iconCommentPresenter = (IconCommentPresenter) aObjectS177S0100000_40.l0).g) != null && (c14c6 = iconCommentPresenter.h) != null && !iconCommentPresenter.l) {
            try {
                strLJJIJLIJ = iconCommentPresenter.LJJIJLIJ(qModel, c14c6);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com4.ico10.ico11", "ucom1te", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                strLJJIJLIJ = "0";
            }
            iconCommentPresenter.getQuery().LJIIJ(R.id.eki).LJJIII(strLJJIJLIJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("评论");
            sb.append(strLJJIJLIJ);
            sb.append("，按钮");
            String strRelease = StringBuilderCache.release(sb);
            iconCommentPresenter.getQuery().LJIIJ(R.id.ekk).LJJIJIL().setContentDescription(strRelease);
            iconCommentPresenter.getQuery().LJIIJ(R.id.ekj).LJJIJIL().setContentDescription(strRelease);
        }
    }

    public static final void onChanged$8(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        AwemeSplashInfo splashInfo;
        C1673830tYA<Boolean> c1673830tYA;
        if (!((Boolean) obj).booleanValue()) {
            TopViewFrameStyleFallbackHelper topViewFrameStyleFallbackHelper = (TopViewFrameStyleFallbackHelper) aObjectS177S0100000_40.l0;
            View view = topViewFrameStyleFallbackHelper.LJI;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.topMargin = 0;
                layoutParams2.gravity = 17;
                View view2 = topViewFrameStyleFallbackHelper.LJI;
                if (view2 != null) {
                    view2.requestLayout();
                }
                topViewFrameStyleFallbackHelper.LJI = null;
                C1673740tY1 c1673740tY1 = topViewFrameStyleFallbackHelper.LJIILIIL;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
                    c1673830tYA.removeObserver(topViewFrameStyleFallbackHelper.LJIILL);
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(topViewFrameStyleFallbackHelper.LIZLLL);
                if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                    splashInfo.setShouldResizeVideoView(false);
                }
            }
        }
    }

    public static final void onChanged$3(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        ViewGroup viewGroup;
        int i;
        int iIntValue;
        Float f = (Float) obj;
        C20282814Hv c20282814Hv = (C20282814Hv) aObjectS177S0100000_40.l0;
        Intrinsics.checkNotNull(f);
        float fFloatValue = f.floatValue();
        if (c20282814Hv.getContext() != null && (viewGroup = c20282814Hv.g) != null) {
            C20189313sO c20189313sO = c20282814Hv.e;
            C20189313sO c20189313sO2 = null;
            if (c20189313sO == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                c20189313sO = null;
            }
            if (!Intrinsics.areEqual(c20189313sO.c.getValue(), Boolean.TRUE)) {
                if (viewGroup.getVisibility() == 0) {
                    VideoParam videoParam = c20282814Hv.d;
                    if (videoParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mParams");
                        videoParam = null;
                    }
                    Integer numLIZJ = videoParam.LIZJ();
                    if (numLIZJ != null && numLIZJ.intValue() == -1) {
                        AObjectS177S0100000_40 aObjectS177S0100000_402 = c20282814Hv.k;
                        if (aObjectS177S0100000_402 != null) {
                            C20189313sO c20189313sO3 = c20282814Hv.e;
                            if (c20189313sO3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            } else {
                                c20189313sO2 = c20189313sO3;
                            }
                            c20189313sO2.a.removeObserver(aObjectS177S0100000_402);
                            return;
                        }
                        return;
                    }
                }
                VideoParam videoParam2 = c20282814Hv.d;
                if (videoParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParams");
                    videoParam2 = null;
                }
                Integer numLJII = videoParam2.LJII();
                if (numLJII != null) {
                    int iIntValue2 = numLJII.intValue();
                    if (viewGroup.getVisibility() == 8 && (i = (int) fFloatValue) >= iIntValue2) {
                        VideoParam videoParam3 = c20282814Hv.d;
                        if (videoParam3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mParams");
                            videoParam3 = null;
                        }
                        Integer numLIZJ2 = videoParam3.LIZJ();
                        if (numLIZJ2 != null) {
                            iIntValue = numLIZJ2.intValue();
                        } else {
                            iIntValue = UserPublishActiveness.INVALID_VALUE;
                        }
                        if (i < iIntValue) {
                            numLJII.intValue();
                            viewGroup.setVisibility(0);
                            c20282814Hv.uV(true);
                            return;
                        }
                    }
                }
                VideoParam videoParam4 = c20282814Hv.d;
                if (videoParam4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParams");
                    videoParam4 = null;
                }
                Integer numLIZJ3 = videoParam4.LIZJ();
                if (numLIZJ3 == null) {
                    return;
                }
                int iIntValue3 = numLIZJ3.intValue();
                if (viewGroup.getVisibility() != 0 || ((int) fFloatValue) < iIntValue3 || viewGroup.hasTransientState()) {
                    return;
                }
                numLIZJ3.intValue();
                c20282814Hv.uV(false);
            }
        }
    }

    public static final void onChanged$44(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        int i;
        C14C1 c14c1;
        String strY;
        Function2<QModel, C1062680deR, String> function2;
        C1062680deR c1062680deR = (C1062680deR) obj;
        if (c1062680deR != null) {
            Context context = ((IconDiggPresenter) aObjectS177S0100000_40.l0).getQContext().context();
            if (c1062680deR.LIZIZ) {
                i = R.string.__res_0x7f110dc7;
            } else {
                i = R.string.__res_0x7f110dc9;
            }
            String string = context.getString(i, C1HGI.LIZ(c1062680deR.LIZ));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Query queryFind = ((IconDiggPresenter) aObjectS177S0100000_40.l0).getQuery().find(R.id.f55);
            queryFind.select(c1062680deR.LIZIZ);
            queryFind.view().setContentDescription(string);
            Query queryFind2 = ((IconDiggPresenter) aObjectS177S0100000_40.l0).getQuery().find(R.id.f6g);
            IconDiggPresenter iconDiggPresenter = (IconDiggPresenter) aObjectS177S0100000_40.l0;
            QModel qModel = iconDiggPresenter.b;
            if (qModel == null || (c14c1 = iconDiggPresenter.d) == null || (function2 = c14c1.LJ) == null || (strY = function2.invoke(qModel, c1062680deR)) == null) {
                strY = iconDiggPresenter.Y(c1062680deR);
            }
            queryFind2.text(strY);
            ((IconDiggPresenter) aObjectS177S0100000_40.l0).getQuery().find(R.id.f64).view().setContentDescription(string);
        }
    }

    public static final void onChanged$47(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        String eventType;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        String eventType2;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            String eventType3 = null;
            if (!bool.booleanValue()) {
                IPoiPreloadServer iPoiPreloadServerLJI = PoiPreloadServiceImp.LJI();
                VideoItemParams videoItemParams = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                if (videoItemParams != null) {
                    aweme3 = videoItemParams.getAweme();
                } else {
                    aweme3 = null;
                }
                VideoItemParams videoItemParams2 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                if (videoItemParams2 != null) {
                    eventType2 = videoItemParams2.getEventType();
                } else {
                    eventType2 = null;
                }
                iPoiPreloadServerLJI.LIZ(aweme3, eventType2);
            }
            if (bool.booleanValue()) {
                VideoItemParams videoItemParams3 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                if (videoItemParams3 != null) {
                    eventType = videoItemParams3.getEventType();
                } else {
                    eventType = null;
                }
                VideoItemParams videoItemParams4 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                if (videoItemParams4 != null) {
                    aweme = videoItemParams4.getAweme();
                } else {
                    aweme = null;
                }
                if (PoiAnchorPreloadAb.LIZ(aweme, eventType)) {
                    ALog.d("FeedPoiPreloadPresenter", "selected 触发 runPitayaTask");
                    IPoiPreloadServer iPoiPreloadServerLJI2 = PoiPreloadServiceImp.LJI();
                    VideoItemParams videoItemParams5 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                    if (videoItemParams5 != null) {
                        aweme2 = videoItemParams5.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    VideoItemParams videoItemParams6 = ((FeedPoiPreloadPresenter) aObjectS177S0100000_40.l0).videoItemParams;
                    if (videoItemParams6 != null) {
                        eventType3 = videoItemParams6.getEventType();
                    }
                    iPoiPreloadServerLJI2.LIZIZ(aweme2, eventType3);
                }
            }
        }
    }

    public static final void onChanged$53(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        String uid;
        String aid;
        User author;
        String str;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            anonymousClass1478.updatePinchMode(cleanModeCommand.LIZ);
        }
        if (!cleanModeCommand.LIZ && AnonymousClass1477.p != null) {
            String currentAwemeId = ((FeedShareFragment) aObjectS177S0100000_40.l0).TV().getCurrentAwemeId();
            C1656760t6d c1656760t6d = AnonymousClass1477.p;
            if (c1656760t6d != null) {
                str = c1656760t6d.LIZIZ;
            } else {
                str = null;
            }
            if (TextUtils.equals(currentAwemeId, str)) {
                EventBusWrapper.post(AnonymousClass1477.p);
            }
            AnonymousClass1477.p = null;
        }
        FeedShareFragment feedShareFragment = (FeedShareFragment) aObjectS177S0100000_40.l0;
        if (cleanModeCommand.LIZ) {
            Aweme currentAweme = feedShareFragment.TV().getCurrentAweme();
            AnonymousClass1472 anonymousClass1472 = new AnonymousClass1472();
            anonymousClass1472.LIZ = System.currentTimeMillis();
            String str2 = "";
            if (currentAweme == null || (author = currentAweme.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            anonymousClass1472.LIZJ = uid;
            if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                aid = "";
            }
            anonymousClass1472.LIZLLL = aid;
            String strLJ = anonymousClass1477.LJ();
            if (strLJ != null) {
                str2 = strLJ;
            }
            anonymousClass1472.LJ = str2;
            feedShareFragment.F = anonymousClass1472;
            return;
        }
        AnonymousClass1472 anonymousClass14722 = feedShareFragment.F;
        if (anonymousClass14722.LIZ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AnonymousClass1472 anonymousClass14723 = feedShareFragment.F;
        anonymousClass14722.LIZIZ = jCurrentTimeMillis - anonymousClass14723.LIZ;
        anonymousClass14723.LIZ = 0L;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("watch_type", "call_co_play");
        eventMapBuilderNewBuilder.appendParam("duration", anonymousClass14723.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("author_id", anonymousClass14723.LIZJ);
        eventMapBuilderNewBuilder.appendParam("group_id", anonymousClass14723.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("room_id", anonymousClass14723.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_pinch_zoom", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "livesdkCoPlayPinchZoom", "(Lcom/ss/android/ugc/aweme/feedliveshare/report/PinchReportParams;)V", "0");
    }

    public static final void onChanged$78(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        C20027413Hp c20027413Hp = (C20027413Hp) obj;
        if (c20027413Hp.LIZIZ == -1) {
            RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("ad_action").LIZ(c20027413Hp.LIZ, "ad_action");
            realFpsMonitorLIZ.LIZ(C192H.LIZ(((C146D) aObjectS177S0100000_40.l0).getAweme()), "ad_info");
            for (Map.Entry<String, String> entry : c20027413Hp.LIZJ.entrySet()) {
                realFpsMonitorLIZ.LIZ(entry.getValue(), entry.getKey());
            }
            realFpsMonitorLIZ.start();
            return;
        }
        RealFpsMonitor realFpsMonitorLIZ2 = FpsMonitorFactory.Companion.create("ad_action").LIZ(c20027413Hp.LIZ, "ad_action");
        realFpsMonitorLIZ2.LIZ(C192H.LIZ(((C146D) aObjectS177S0100000_40.l0).getAweme()), "ad_info");
        for (Map.Entry<String, String> entry2 : c20027413Hp.LIZJ.entrySet()) {
            realFpsMonitorLIZ2.LIZ(entry2.getValue(), entry2.getKey());
        }
        realFpsMonitorLIZ2.LJIIIIZZ(c20027413Hp.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$42(Y.AObjectS177S0100000_40 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS177S0100000_40.onChanged$42(Y.AObjectS177S0100000_40, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$43(Y.AObjectS177S0100000_40 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS177S0100000_40.onChanged$43(Y.AObjectS177S0100000_40, java.lang.Object):void");
    }

    public static final void onChanged$69(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        List<LandingPageMiniAppInfo> list = (List) obj;
        j1 j1Var = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
        j1 j1Var2 = null;
        if (j1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            j1Var = null;
        }
        Intrinsics.checkNotNull(list);
        j1Var.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        j1Var.h = list;
        j1 j1Var3 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
        if (j1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            j1Var3 = null;
        }
        if (j1Var3.h.size() != 0) {
            LinearLayout linearLayout = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).p;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("revisitMiniAppView");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).Y3(true, true);
        } else {
            ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).Y3(true, false);
            j1 j1Var4 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
            if (j1Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
                j1Var4 = null;
            }
            if (j1Var4.h.size() == 0) {
                LinearLayout linearLayout2 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).p;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("revisitMiniAppView");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
            }
        }
        j1 j1Var5 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
        if (j1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            j1Var5 = null;
        }
        if (j1Var5.h.size() > 8) {
            LinearLayout linearLayout3 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).q;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("revisitMoreBtnView");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(0);
        } else {
            j1 j1Var6 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
            if (j1Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
                j1Var6 = null;
            }
            if (j1Var6.h.size() <= 8) {
                LinearLayout linearLayout4 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).q;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("revisitMoreBtnView");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
            }
        }
        j1 j1Var7 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
        if (j1Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            j1Var7 = null;
        }
        j1Var7.notifyDataSetChanged();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0;
        miniAppLandingPageActivityV2.G++;
        miniAppLandingPageActivityV2.X3();
        HeightWrapContentViewPager heightWrapContentViewPager = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).r;
        if (heightWrapContentViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager = null;
        }
        if (heightWrapContentViewPager.getCurrentItem() == 0) {
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22 = (MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0;
            int i = miniAppLandingPageActivityV22.L;
            String str = miniAppLandingPageActivityV22.f11252O;
            j1 j1Var8 = miniAppLandingPageActivityV22.b;
            if (j1Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
            } else {
                j1Var2 = j1Var8;
            }
            MiniAppLandingPageUtil.LJFF(i, str, j1Var2, ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).P);
        }
    }

    public static final void onChanged$70(AObjectS177S0100000_40 aObjectS177S0100000_40, Object obj) {
        List<LandingPageMiniAppInfo> list = (List) obj;
        j1 j1Var = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
        j1 j1Var2 = null;
        if (j1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            j1Var = null;
        }
        Intrinsics.checkNotNull(list);
        j1Var.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        j1Var.h = list;
        j1 j1Var3 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
        if (j1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            j1Var3 = null;
        }
        if (j1Var3.h.size() != 0) {
            LinearLayout linearLayout = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).p;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("revisitMiniAppView");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).Y3(false, true);
        } else {
            ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).Y3(false, false);
            j1 j1Var4 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
            if (j1Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
                j1Var4 = null;
            }
            if (j1Var4.h.size() == 0) {
                LinearLayout linearLayout2 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).p;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("revisitMiniAppView");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
            }
        }
        j1 j1Var5 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
        if (j1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            j1Var5 = null;
        }
        if (j1Var5.h.size() > 8) {
            LinearLayout linearLayout3 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).q;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("revisitMoreBtnView");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(0);
        } else {
            j1 j1Var6 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).b;
            if (j1Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
                j1Var6 = null;
            }
            if (j1Var6.h.size() <= 8) {
                LinearLayout linearLayout4 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).q;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("revisitMoreBtnView");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
            }
        }
        j1 j1Var7 = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).c;
        if (j1Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            j1Var7 = null;
        }
        j1Var7.notifyDataSetChanged();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0;
        miniAppLandingPageActivityV2.H++;
        miniAppLandingPageActivityV2.X3();
        HeightWrapContentViewPager heightWrapContentViewPager = ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).r;
        if (heightWrapContentViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager = null;
        }
        if (heightWrapContentViewPager.getCurrentItem() == 1) {
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22 = (MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0;
            int i = miniAppLandingPageActivityV22.L;
            String str = miniAppLandingPageActivityV22.f11252O;
            j1 j1Var8 = miniAppLandingPageActivityV22.c;
            if (j1Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
            } else {
                j1Var2 = j1Var8;
            }
            MiniAppLandingPageUtil.LIZ(i, str, j1Var2, ((MiniAppLandingPageActivityV2) aObjectS177S0100000_40.l0).P);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:18|(1:20)|21|(1:70)(3:25|(1:27)(1:69)|28)|29|(1:31)|32|81|33|(1:35)|(2:85|36)|41|(1:43)|44|83|45|(1:47)|48|(2:87|49)|54|(1:56)|57|(2:61|(2:63|(1:92)(4:65|(1:67)|68|93))(1:91))(1:90)|60|16) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0169, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$67(Y.AObjectS177S0100000_40 r16, java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS177S0100000_40.onChanged$67(Y.AObjectS177S0100000_40, java.lang.Object):void");
    }
}
