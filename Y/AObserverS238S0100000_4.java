package Y;

import X.AnonymousClass1454;
import X.C08JW;
import X.C08YH;
import X.C08YI;
import X.C08YO;
import X.C08YS;
import X.C090Q;
import X.C092M;
import X.C098I;
import X.C099C;
import X.C09DR;
import X.C09EO;
import X.C09HE;
import X.C09HG;
import X.C09HI;
import X.C09HY;
import X.C09L5;
import X.C1007120cCp;
import X.C1015280cPz;
import X.C1231970i3U;
import X.C1362660lSH;
import X.C1362690lSK;
import X.C1656380t61;
import X.C1670630tT0;
import X.C1671060tTh;
import X.C1692800u2l;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C1909000zfT;
import X.C1910330zhc;
import X.C1917490ztA;
import X.C20234413zf;
import X.C2044107sq;
import X.C2055107uc;
import X.C207574164j;
import X.C20816416Rb;
import X.C215181192y;
import X.C21629519e6;
import X.C2195208c7;
import X.C2198008cZ;
import X.C2202008dD;
import X.C2205208dj;
import X.C2220508gC;
import X.C2231208hv;
import X.C2231708i0;
import X.C2250208kz;
import X.C2264901De9;
import X.C2276008p9;
import X.C2279908pm;
import X.C2299108ss;
import X.C2299208st;
import X.C2299308su;
import X.C2302508tQ;
import X.C2303308tY;
import X.C2306008tz;
import X.C2307508uE;
import X.C2337008yz;
import X.C23571095i;
import X.C2376609Cv;
import X.C2378209Dl;
import X.C2379309Dw;
import X.C2397509Kw;
import X.C977480bR1;
import X.C977490bR2;
import X.InterfaceC1659530tB6;
import X.InterfaceC1684230tow;
import X.InterfaceC1916990zsM;
import X.InterfaceC2195308c8;
import X.InterfaceC818090VwK;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageBackgroundView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.detail.widget.FakeCoverTransitionView;
import com.ss.android.ugc.aweme.detail.widget.HideReason;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleBasePresenter;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior.DPPPanelQuitPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.MaskBackgroundPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidEntranceBtnPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidFormatPicturesPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidLVideoRootPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter.PaidTryoutEndPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.ActivityResultPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatHighLightPresenter;
import com.ss.android.ugc.aweme.feed.formatlvideo.presenter.TopPicPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeVideoCalcPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.adaptation.FeedVideoPlayerCtrlAdaptionPresenter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMixPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.vm.FeedLoadCoverInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.SkylightInteractiveFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentBarragePresenter;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentListPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapeFunctionPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.LandscapeBelowControlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.loading.LandscapeNetLoadingModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.DanmakuEntranceModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical.LandscapeBrightnessIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.CastVideoPresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoHighlightTextTimeRangeExp;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.ControlVisiblePresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.HistoryReportPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.LongVideoHighlightTagPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.LongVideoFeedPlayerListenerPresenter;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightListDialogFragment;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockStyle;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.LongVideoDetailInfoDialog;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import com.ss.android.ugc.aweme.payment.qpresenter.FeedPaymentMaskLayoutPresenter;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlaySelectPresenter;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import defpackage.IPDetailPageCacheManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS151S0101000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProducerScope;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class AObserverS238S0100000_4 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$0(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((ProducerScope) aObserverS238S0100000_4.l0).mo3514trySendJP2dKIU(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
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
        }
    }

    public static final void onChanged$2(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((C1007120cCp) aObserverS238S0100000_4.l0).LJJIL();
    }

    public static final void onChanged$48(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((SkylightInteractiveFragment) aObserverS238S0100000_4.l0).dismissAllowingStateLoss();
    }

    public AObserverS238S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$27(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).LJJJJIZL();
    }

    public static final void onChanged$31(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).LJJJIL((Aweme) obj);
    }

    public static final void onChanged$38(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        ((FormatHighLightPresenter) aObserverS238S0100000_4.l0).LJJJIL();
    }

    public static final void onChanged$39(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FormatHighLightPresenter) aObserverS238S0100000_4.l0).LJJJIL();
        }
    }

    public static final void onChanged$4(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((MenuGoodsHeaderView) aObserverS238S0100000_4.l0).LJJJI();
        ((MenuGoodsHeaderView) aObserverS238S0100000_4.l0).LJJIL();
    }

    public static final void onChanged$44(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((C2205208dj) aObserverS238S0100000_4.l0).a.setEnableScrollLeft(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$6(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((C20816416Rb) aObserverS238S0100000_4.l0).LJJJI();
        ((C20816416Rb) aObserverS238S0100000_4.l0).LJJIL();
    }

    public static final void onChanged$66(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((ControlVisiblePresenter) aObserverS238S0100000_4.l0).T();
    }

    public static final void onChanged$67(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ControlVisiblePresenter) aObserverS238S0100000_4.l0).T();
        }
    }

    public static final void onChanged$7(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((OldGoodsHeaderView) aObserverS238S0100000_4.l0).LJJJI();
        ((OldGoodsHeaderView) aObserverS238S0100000_4.l0).LJJIL();
    }

    public static final void onChanged$75(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        C2299108ss c2299108ss = (C2299108ss) aObserverS238S0100000_4.l0;
        c2299108ss.T(c2299108ss.videoItemParams);
    }

    public static final void onChanged$76(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C2299108ss c2299108ss = (C2299108ss) aObserverS238S0100000_4.l0;
        c2299108ss.T(c2299108ss.videoItemParams);
    }

    public static final void onChanged$77(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2299308su) aObserverS238S0100000_4.l0).T();
    }

    public static final void onChanged$78(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2299308su) aObserverS238S0100000_4.l0).T();
        }
    }

    public static final void onChanged$83(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        C2299308su c2299308su = (C2299308su) aObserverS238S0100000_4.l0;
        c2299308su.U(c2299308su.b);
    }

    public static final void onChanged$85(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C2299308su c2299308su = (C2299308su) aObserverS238S0100000_4.l0;
        c2299308su.U(c2299308su.b);
    }

    public static final void onChanged$92(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AbsBottomDialogPanel) aObserverS238S0100000_4.l0).dismissAllowingStateLoss();
        }
    }

    public static final void onChanged$99(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1671060tTh c1671060tTh = (C1671060tTh) aObserverS238S0100000_4.l0;
        c1671060tTh.C2 = true;
        c1671060tTh.u();
    }

    public static final void onChanged$15(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C08YS) aObserverS238S0100000_4.l0).LJJJJIZL(((Number) it.getSecond()).intValue(), (String) it.getFirst());
    }

    public static final void onChanged$23(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((DPPPanelQuitPresenter) aObserverS238S0100000_4.l0).LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.a) != null) {
            qArchLiveData.postValue(TuplesKt.to("internal_click", Boolean.FALSE));
        }
    }

    public static final void onChanged$36(AObserverS238S0100000_4 aObserverS238S0100000_4, Object e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Aweme aweme = ((FormatHighLightPresenter) aObserverS238S0100000_4.l0).h;
        if (aweme != null && C1695730u7U.LJJIII(aweme)) {
            C2378209Dl.LIZ.onHighLightPlayEvent(aweme);
        }
    }

    public static final void onChanged$40(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        TopPicPresenter topPicPresenter = (TopPicPresenter) aObserverS238S0100000_4.l0;
        topPicPresenter.getQuery().LJJ(new ALambdaS835S0100000_4(topPicPresenter, 246));
    }

    public static final void onChanged$41(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        C2379309Dw c2379309Dw = (C2379309Dw) aObserverS238S0100000_4.l0;
        c2379309Dw.getQuery().LJJ(new ALambdaS835S0100000_4(c2379309Dw, 237));
    }

    public static final void onChanged$51(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2279908pm) aObserverS238S0100000_4.l0).getQuery().gone();
        } else {
            ((C2279908pm) aObserverS238S0100000_4.l0).getQuery().visible();
        }
    }

    public static final void onChanged$54(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        C092M it = (C092M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == 1 && (interfaceC1684230tow = ((OVideoPlayerPresenter) aObserverS238S0100000_4.l0).h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
    }

    public static final void onChanged$56(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLIL(false);
            return;
        }
        LandscapeBrightnessIconPresenter landscapeBrightnessIconPresenter = (LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0;
        if (!landscapeBrightnessIconPresenter.b) {
            return;
        }
        landscapeBrightnessIconPresenter.LLLILZ(false);
    }

    public static final void onChanged$59(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C2264901De9 c2264901De9;
        if (((Boolean) obj).booleanValue() && (c2264901De9 = ((CastVideoPresenter2) aObserverS238S0100000_4.l0).d) != null) {
            ICastService.LIZ.getInstance().LJIJJLI(new JSONObject(), c2264901De9);
        }
    }

    public static final void onChanged$62(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<? super String, Unit> function1 = ((C2376609Cv) aObserverS238S0100000_4.l0).h;
        if (function1 != null) {
            function1.invoke(it);
        }
    }

    public static final void onChanged$65(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        LongVideoFeedVerticalDetailPresenter longVideoFeedVerticalDetailPresenter = (LongVideoFeedVerticalDetailPresenter) aObserverS238S0100000_4.l0;
        VideoItemParams videoItemParams = longVideoFeedVerticalDetailPresenter.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s1356855492(...)");
        longVideoFeedVerticalDetailPresenter.V(videoItemParams);
    }

    public static final void onChanged$68(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedBottomDescPresenter) aObserverS238S0100000_4.l0).videoItemParams.getAweme();
        if (aweme != null) {
            ((FeedBottomDescPresenter) aObserverS238S0100000_4.l0).U(aweme);
        }
    }

    public static final void onChanged$80(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2303308tY) aObserverS238S0100000_4.l0).getQuery().gone();
        } else {
            ((C2303308tY) aObserverS238S0100000_4.l0).getQuery().visible();
        }
    }

    public static final void onChanged$87(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).longValue();
        final TheaterDynamicPageListLoadPresenter theaterDynamicPageListLoadPresenter = (TheaterDynamicPageListLoadPresenter) aObserverS238S0100000_4.l0;
        theaterDynamicPageListLoadPresenter.f.postDelayed(new Runnable() { // from class: X.09Ki
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OScrollStateHelper oScrollStateHelper = theaterDynamicPageListLoadPresenter.LLJL().B;
                if (oScrollStateHelper != null) {
                    oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
                }
            }
        }, 300L);
    }

    public static final void onChanged$89(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).longValue();
        final TheaterPageListLoadPresenter theaterPageListLoadPresenter = (TheaterPageListLoadPresenter) aObserverS238S0100000_4.l0;
        theaterPageListLoadPresenter.h.postDelayed(new Runnable() { // from class: X.09Kj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OScrollStateHelper oScrollStateHelper = theaterPageListLoadPresenter.LLJL().A;
                if (oScrollStateHelper != null) {
                    oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
                }
            }
        }, 300L);
    }

    public static final void onChanged$95(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Number) obj).intValue();
        FeedPaymentMaskLayoutPresenter feedPaymentMaskLayoutPresenter = (FeedPaymentMaskLayoutPresenter) aObserverS238S0100000_4.l0;
        feedPaymentMaskLayoutPresenter.T(feedPaymentMaskLayoutPresenter.getView());
    }

    public static final void onChanged$98(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C20234413zf c20234413zf;
        C1231970i3U c1231970i3U;
        MotionEvent onDoubleClickEvent = (MotionEvent) obj;
        Intrinsics.checkNotNullParameter(onDoubleClickEvent, "onDoubleClickEvent");
        Fragment fragment = ((C215181192y) aObserverS238S0100000_4.l0).LIZLLL;
        if ((fragment instanceof C20234413zf) && (c20234413zf = (C20234413zf) fragment) != null && (c1231970i3U = c20234413zf.v) != null) {
            c1231970i3U.handleDoubleClick(onDoubleClickEvent);
        }
    }

    public static final void onChanged$1(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String str;
        C1910330zhc c1910330zhc;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1917490ztA c1917490ztA = (C1917490ztA) aObserverS238S0100000_4.l0;
        Object first = it.getFirst();
        int iIntValue = ((Number) it.getSecond()).intValue();
        if (first != null) {
            DitoLoadMoreModel model = c1917490ztA.getModel();
            if (model != null && (c1910330zhc = model.LIZIZ) != null) {
                str = c1910330zhc.LIZIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(first, str)) {
                return;
            }
        }
        if (iIntValue == 1) {
            c1917490ztA.z = true;
        } else {
            c1917490ztA.getClass();
        }
    }

    public static final void onChanged$11(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        PoiQuickPageBackgroundView poiQuickPageBackgroundView = (PoiQuickPageBackgroundView) aObserverS238S0100000_4.l0;
        poiQuickPageBackgroundView.LJJJJIZL(poiQuickPageBackgroundView.P, "click_photo", null, 0, false, false, null, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public static final void onChanged$19(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        C23571095i it = (C23571095i) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.LIZ.getAid();
        Aweme aweme = ((FeedCocreateStatusTitlePresenter) aObserverS238S0100000_4.l0).LJJIZ().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid2, aid) && it.LIZJ) {
            FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter = (FeedCocreateStatusTitlePresenter) aObserverS238S0100000_4.l0;
            feedCocreateStatusTitlePresenter.LJJJJLL(it.LIZ, feedCocreateStatusTitlePresenter.LJJIZ().getEventType());
        }
    }

    public static final void onChanged$24(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View viewLJJIJL = ((MaskBackgroundPresenter) aObserverS238S0100000_4.l0).getQuery().LJJIJL();
        if (viewLJJIJL != null) {
            int i = 0;
            if (!C1692800u2l.LIZJ(((MaskBackgroundPresenter) aObserverS238S0100000_4.l0).g.getAweme()) && !zBooleanValue) {
                i = 8;
            }
            viewLJJIJL.setVisibility(i);
        }
    }

    public static final void onChanged$25(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        PaidLVideoVideoModel paidLVideoVideoModel;
        QLiveData<Boolean> qLiveData;
        if (((Boolean) obj).booleanValue()) {
            PaidEntranceBtnPresenter paidEntranceBtnPresenter = (PaidEntranceBtnPresenter) aObserverS238S0100000_4.l0;
            if (!paidEntranceBtnPresenter.u && (paidLVideoVideoModel = paidEntranceBtnPresenter.v) != null && (qLiveData = paidLVideoVideoModel.f) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE)) {
                C2378209Dl.LIZJ(((PaidEntranceBtnPresenter) aObserverS238S0100000_4.l0).g.getAweme(), "trail_toast");
            }
        }
    }

    public static final void onChanged$28(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PaidLVideoRootPresenter paidLVideoRootPresenter = (PaidLVideoRootPresenter) aObserverS238S0100000_4.l0;
        if (paidLVideoRootPresenter.A >= 0.0f) {
            paidLVideoRootPresenter.g.mFeedContext.feedPlayerContext().seek(((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).g.getAweme(), ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).A);
            ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).A = -1.0f;
        }
    }

    public static final void onChanged$29(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PaidLVideoRootPresenter paidLVideoRootPresenter = (PaidLVideoRootPresenter) aObserverS238S0100000_4.l0;
        if (paidLVideoRootPresenter.A == 0.0f) {
            paidLVideoRootPresenter.g.mFeedContext.feedPlayerContext().seek(((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).g.getAweme(), ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).A);
            ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).A = -1.0f;
        }
    }

    public static final void onChanged$30(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PaidLVideoRootPresenter) aObserverS238S0100000_4.l0).LJJJJ(((Boolean) it.getFirst()).booleanValue(), ((Boolean) it.getSecond()).booleanValue());
    }

    public static final void onChanged$33(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PaidLVideoVideoModel paidLVideoVideoModel = ((PaidTryoutEndPresenter) aObserverS238S0100000_4.l0).u;
        if (paidLVideoVideoModel != null && (qLiveData = paidLVideoVideoModel.f) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && zBooleanValue) {
            C2378209Dl.LIZJ(((PaidTryoutEndPresenter) aObserverS238S0100000_4.l0).g.getAweme(), "video_over");
        }
    }

    public static final void onChanged$34(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String eventType;
        ((Number) obj).intValue();
        FragmentActivity fragmentActivityActivity = ((ActivityResultPresenter) aObserverS238S0100000_4.l0).getQContext().activity();
        VideoItemParams videoItemParams = ((ActivityResultPresenter) aObserverS238S0100000_4.l0).g;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        C2198008cZ c2198008cZLIZ = C2202008dD.LIZ(fragmentActivityActivity, eventType);
        if (c2198008cZLIZ != null) {
            c2198008cZLIZ.b = false;
        }
    }

    public static final void onChanged$35(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String eventType;
        ((Boolean) obj).booleanValue();
        FragmentActivity fragmentActivityActivity = ((ActivityResultPresenter) aObserverS238S0100000_4.l0).getQContext().activity();
        VideoItemParams videoItemParams = ((ActivityResultPresenter) aObserverS238S0100000_4.l0).g;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        C2198008cZ c2198008cZLIZ = C2202008dD.LIZ(fragmentActivityActivity, eventType);
        if (c2198008cZLIZ != null) {
            c2198008cZLIZ.b = false;
        }
    }

    public static final void onChanged$42(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) throws Resources.NotFoundException {
        Aweme aweme;
        Configuration it = (Configuration) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS238S0100000_4.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme)) {
            ((FeedLandscapeEntranceBottomStylePresenterV2) aObserverS238S0100000_4.l0).Y(it);
        }
    }

    public static final void onChanged$43(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Aweme aweme;
        Configuration it = (Configuration) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        VideoItemParams videoItemParams = ((FeedLandscapeVideoCalcPresenter) aObserverS238S0100000_4.l0).videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        c1670630tT0.getClass();
        if (C1670630tT0.LIZJ(aweme)) {
            ((FeedLandscapeVideoCalcPresenter) aObserverS238S0100000_4.l0).X(it);
        }
    }

    public static final void onChanged$49(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        List<Comment> list;
        if (((Boolean) obj).booleanValue()) {
            if (((FeedStoryCommentBarragePresenter) aObserverS238S0100000_4.l0).getQuery().view().getVisibility() == 0 && (list = ((FeedStoryCommentBarragePresenter) aObserverS238S0100000_4.l0).f) != null && list.size() > 0) {
                ((FeedStoryCommentBarragePresenter) aObserverS238S0100000_4.l0).U();
                return;
            }
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(((FeedStoryCommentBarragePresenter) aObserverS238S0100000_4.l0).c, null);
    }

    public static final void onChanged$50(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        List<Comment> list;
        if (((Boolean) obj).booleanValue() && ((FeedStoryCommentListPresenter) aObserverS238S0100000_4.l0).getQuery().view().getVisibility() == 0 && (list = ((FeedStoryCommentListPresenter) aObserverS238S0100000_4.l0).c) != null && list.size() > 0) {
            ((FeedStoryCommentListPresenter) aObserverS238S0100000_4.l0).U();
        }
    }

    public static final void onChanged$55(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2307508uE) aObserverS238S0100000_4.l0).LLLIILIL(false);
        } else {
            if (!Intrinsics.areEqual(((C2307508uE) aObserverS238S0100000_4.l0).LLJZIJLIL().Z.getValue(), Boolean.TRUE)) {
                return;
            }
            ((C2307508uE) aObserverS238S0100000_4.l0).LLLIL(false);
        }
    }

    public static final void onChanged$57(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C2302508tQ c2302508tQ = (C2302508tQ) obj;
        if (!Intrinsics.areEqual(((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLJLLL().B.getValue(), Boolean.TRUE)) {
            int i = c2302508tQ.LIZ;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLIL(c2302508tQ.LIZIZ);
                        return;
                    }
                    return;
                }
                ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLIL(c2302508tQ.LIZIZ);
                return;
            }
            ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLILZ(c2302508tQ.LIZIZ);
        }
    }

    public static final void onChanged$58(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLIL(false);
        } else {
            if (!Intrinsics.areEqual(((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLJZIJLIL().Z.getValue(), Boolean.TRUE)) {
                return;
            }
            ((LandscapeBrightnessIconPresenter) aObserverS238S0100000_4.l0).LLLILZ(false);
        }
    }

    public static final void onChanged$63(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        BottomSheetDialogFragment bottomSheetDialogFragment;
        Dialog dialog;
        BottomSheetDialogFragment bottomSheetDialogFragment2;
        if (!((Boolean) obj).booleanValue() && (bottomSheetDialogFragment = ((LongVideoFeedSelectEpisodePresenter) aObserverS238S0100000_4.l0).b) != null && (dialog = bottomSheetDialogFragment.getDialog()) != null && dialog.isShowing() && (bottomSheetDialogFragment2 = ((LongVideoFeedSelectEpisodePresenter) aObserverS238S0100000_4.l0).b) != null) {
            bottomSheetDialogFragment2.dismissAllowingStateLoss();
        }
    }

    public static final void onChanged$64(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        LongVideoDetailInfoDialog longVideoDetailInfoDialog;
        Dialog dialog;
        LongVideoDetailInfoDialog longVideoDetailInfoDialog2;
        if (!((Boolean) obj).booleanValue() && (longVideoDetailInfoDialog = ((LongVideoFeedVerticalDetailPresenter) aObserverS238S0100000_4.l0).b) != null && (dialog = longVideoDetailInfoDialog.getDialog()) != null && dialog.isShowing() && (longVideoDetailInfoDialog2 = ((LongVideoFeedVerticalDetailPresenter) aObserverS238S0100000_4.l0).b) != null) {
            longVideoDetailInfoDialog2.dismissAllowingStateLoss();
        }
    }

    public static final void onChanged$71(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        FeedPlayerContext feedPlayerContext;
        HistoryReportPresenter historyReportPresenter;
        Aweme aweme;
        ((Number) obj).intValue();
        InterfaceC1659530tB6 interfaceC1659530tB6 = ((HistoryReportPresenter) aObserverS238S0100000_4.l0).g.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (aweme = (historyReportPresenter = (HistoryReportPresenter) aObserverS238S0100000_4.l0).h) != null) {
            historyReportPresenter.v = feedPlayerContext.currentPosition(aweme);
            ((HistoryReportPresenter) aObserverS238S0100000_4.l0).LJJJIL();
        }
    }

    public static final void onChanged$72(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String eventType;
        Aweme aweme;
        if (((Boolean) obj).booleanValue()) {
            VideoItemParams videoItemParams = ((LongVideoHighlightTagPresenter) aObserverS238S0100000_4.l0).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams2 = ((LongVideoHighlightTagPresenter) aObserverS238S0100000_4.l0).videoItemParams;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            C1697090u9g.LJIILJJIL(eventType, "highlight_panel_entrance_show", null, aweme, null);
            return;
        }
        HighlightListDialogFragment highlightListDialogFragment = ((LongVideoHighlightTagPresenter) aObserverS238S0100000_4.l0).b;
        if (highlightListDialogFragment != null) {
            highlightListDialogFragment.release();
        }
        ((LongVideoHighlightTagPresenter) aObserverS238S0100000_4.l0).b = null;
    }

    public static final void onChanged$73(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        IPDetailPageCacheManager.LIZLLL(((C098I) aObserverS238S0100000_4.l0).videoItemParams.getAweme(), "player_id_title", ((C098I) aObserverS238S0100000_4.l0).videoItemParams.getEventType(), null, "ysz_ip_detail_page_from_video_profile");
    }

    public static final void onChanged$81(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Aweme aweme;
        int iIntValue = ((Number) obj).intValue();
        C2303308tY c2303308tY = (C2303308tY) aObserverS238S0100000_4.l0;
        long j = iIntValue;
        c2303308tY.getClass();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        LandscapeFeedItem landscapeFeedItem = c2303308tY.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        Pair<List<EpisodeHighlight>, Long> pairLIZIZ = anonymousClass1454.LIZIZ(aweme, c2303308tY.w, j);
        if (pairLIZIZ != null) {
            c2303308tY.x = pairLIZIZ.getFirst();
            c2303308tY.w = pairLIZIZ.getSecond().longValue();
        }
    }

    public static final void onChanged$86(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C2337008yz trackingEvent = (C2337008yz) obj;
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        OSeekbarTrackEvent oSeekbarTrackEvent = trackingEvent.LIZ;
        if (oSeekbarTrackEvent != null) {
            int i = C2231208hv.LIZ[oSeekbarTrackEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C1362660lSH) aObserverS238S0100000_4.l0).getView().setVisibility(8);
                    return;
                }
                return;
            }
            ((C1362660lSH) aObserverS238S0100000_4.l0).getView().setVisibility(0);
        }
    }

    public static final void onChanged$9(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C207574164j c207574164j = (C207574164j) aObserverS238S0100000_4.l0;
        c207574164j.LJJJJJ(c207574164j.P, "click_photo", null, 0, false, false, null, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public static final void onChanged$93(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        View view;
        if (((Boolean) obj).booleanValue() && (view = ((AbsBottomDialogPanel) aObserverS238S0100000_4.l0).getView()) != null) {
            final AbsBottomDialogPanel absBottomDialogPanel = (AbsBottomDialogPanel) aObserverS238S0100000_4.l0;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.092k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Class<?> cls;
                    Fragment fragmentFindFragmentByTag;
                    FragmentManager fragmentManager = absBottomDialogPanel.getFragmentManager();
                    if (fragmentManager != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("AbsBottomDialogPanel")) != null) {
                        cls = fragmentFindFragmentByTag.getClass();
                    } else {
                        cls = null;
                    }
                    if (Intrinsics.areEqual(cls, absBottomDialogPanel.getClass())) {
                        absBottomDialogPanel.dismissAllowingStateLoss();
                    }
                }
            }, 300L);
        }
    }

    public static final void onChanged$94(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C2337008yz trackingEvent = (C2337008yz) obj;
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        OSeekbarTrackEvent oSeekbarTrackEvent = trackingEvent.LIZ;
        if (oSeekbarTrackEvent != null) {
            int i = C2231708i0.LIZ[oSeekbarTrackEvent.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C1362690lSK) aObserverS238S0100000_4.l0).getView().setVisibility(8);
                    return;
                }
                return;
            }
            ((C1362690lSK) aObserverS238S0100000_4.l0).getView().setVisibility(0);
        }
    }

    public static final void onChanged$96(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        C2299208st it = (C2299208st) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams2 = ((FeedPaymentMaskLayoutPresenter) aObserverS238S0100000_4.l0).getView().getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (it.LIZ == 80) {
                layoutParams.gravity = 80;
            } else {
                layoutParams.gravity = 17;
            }
            layoutParams.bottomMargin = it.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((FeedPaymentMaskLayoutPresenter) aObserverS238S0100000_4.l0).getView(), layoutParams);
        }
    }

    public static final void onChanged$10(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String str;
        String strOptString = ((JSONObject) obj).optString("node_tag");
        C977490bR2 model = ((C207574164j) aObserverS238S0100000_4.l0).getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(strOptString, str)) {
            C207574164j c207574164j = (C207574164j) aObserverS238S0100000_4.l0;
            c207574164j.LJJJJJ(c207574164j.P, "click_photo", null, 0, false, false, null, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        }
    }

    public static final void onChanged$100(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (((Boolean) obj).booleanValue()) {
            ((C2195208c7) aObserverS238S0100000_4.l0).LJJJIL().b.postValue(1);
            return;
        }
        VideoItemParams videoItemParams = ((C2195208c7) aObserverS238S0100000_4.l0).g;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || !feedPlayerContext.LJIJJLI(((C2195208c7) aObserverS238S0100000_4.l0).g.getAweme())) {
            return;
        }
        ((C2195208c7) aObserverS238S0100000_4.l0).LJJJIL().b.postValue(0);
    }

    public static final void onChanged$12(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String str;
        String strOptString = ((JSONObject) obj).optString("node_tag");
        C1909000zfT model = ((PoiQuickPageBackgroundView) aObserverS238S0100000_4.l0).getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(strOptString, str)) {
            PoiQuickPageBackgroundView poiQuickPageBackgroundView = (PoiQuickPageBackgroundView) aObserverS238S0100000_4.l0;
            poiQuickPageBackgroundView.LJJJJIZL(poiQuickPageBackgroundView.P, "click_photo", null, 0, false, false, null, null, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        }
    }

    public static final void onChanged$14(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        View view;
        JSONObject jSONObject = (JSONObject) obj;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) aObserverS238S0100000_4.l0;
        try {
            int iOptInt = jSONObject.optInt("corner_dp", 0);
            Object parent = poiQuickPageNavigationBar.getParent();
            View view2 = null;
            if ((parent instanceof View) && (view = (View) parent) != null) {
                view.setOutlineProvider(new C08JW(DuxUnitExtensionKt.dp2px(iOptInt)));
                view.setClipToOutline(true);
                view.invalidate();
                view2 = view;
            }
            Result.m1866constructorimpl(view2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.PoiQuickPageNavigationBar$observePageInteract$5", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onChanged$17(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        FeedLoadCoverInfo it = (FeedLoadCoverInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it, FeedLoadCoverInfo.LIZJ) && Intrinsics.areEqual(it.LIZ, ((FakeCoverTransitionView) aObserverS238S0100000_4.l0).i)) {
            int i = C2220508gC.LIZ[it.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((FakeCoverTransitionView) aObserverS238S0100000_4.l0).LIZIZ(HideReason.FEED_COVER_SHOW);
                }
            } else {
                FakeCoverTransitionView fakeCoverTransitionView = (FakeCoverTransitionView) aObserverS238S0100000_4.l0;
                if (fakeCoverTransitionView.e) {
                    return;
                }
                fakeCoverTransitionView.LIZIZ(HideReason.FEED_COVER_LOAD);
            }
        }
    }

    public static final void onChanged$18(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Face2FaceAddFriendActivity face2FaceAddFriendActivity = (Face2FaceAddFriendActivity) aObserverS238S0100000_4.l0;
        face2FaceAddFriendActivity.getClass();
        boolean zLIZ = NetworkStateManager.getInstance().LIZ();
        C2044107sq c2044107sq = (C2044107sq) ViewModelProviders.of(face2FaceAddFriendActivity).get(C2044107sq.class);
        if (c2044107sq.a.getValue() == null) {
            c2044107sq.a.setValue(Boolean.valueOf(zLIZ));
        } else {
            if (c2044107sq.a.getValue().booleanValue() == zLIZ) {
                return;
            }
            c2044107sq.a.setValue(Boolean.valueOf(zLIZ));
        }
    }

    public static final void onChanged$20(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        C23571095i it = (C23571095i) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.LIZ.getAid();
        Aweme aweme = ((FeedCocreatorsNewStyleBasePresenter) aObserverS238S0100000_4.l0).LJJIZ().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid2, aid) && it.LIZJ && it.LIZIZ == CoCreatorInvitationAction.Accept) {
            ((FeedCocreatorsNewStyleBasePresenter) aObserverS238S0100000_4.l0).LJJJZ();
            ((FeedCocreatorsNewStyleBasePresenter) aObserverS238S0100000_4.l0).LJJL(it.LIZ);
        }
    }

    public static final void onChanged$21(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        View view;
        C23571095i it = (C23571095i) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = ((FeedCocreatorsNewStyleThreePresenter) aObserverS238S0100000_4.l0).LJJIZ().getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (TextUtils.equals(aid, aid2) && it.LIZJ && it.LIZIZ == CoCreatorInvitationAction.Accept) {
            FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aObserverS238S0100000_4.l0;
            InterfaceC818090VwK interfaceC818090VwK = feedCocreatorsNewStyleThreePresenter.f;
            if (interfaceC818090VwK != null && (view = interfaceC818090VwK.getView()) != null) {
                view.setVisibility(0);
            } else {
                new ALambdaS151S0101000_4(feedCocreatorsNewStyleThreePresenter, 0, 3);
            }
        }
    }

    public static final void onChanged$22(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        AsyncQuery asyncQueryLJJJJLL;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object first = it.getFirst();
        Aweme awemeLJJIJLIJ = ((FeedCocreatorsNewStyleThreePresenter) aObserverS238S0100000_4.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(first, aid) && !((Boolean) it.getSecond()).booleanValue() && (asyncQueryLJJJJLL = ((FeedCocreatorsNewStyleThreePresenter) aObserverS238S0100000_4.l0).LJJJJLL()) != null) {
            asyncQueryLJJJJLL.LJJ(new ALambdaS835S0100000_4((FeedCocreatorsNewStyleThreePresenter) aObserverS238S0100000_4.l0, 199));
        }
    }

    public static final void onChanged$3(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Boolean it = (Boolean) obj;
        InterfaceC1916990zsM interfaceC1916990zsMLJJJJ = HostServiceUtilsKt.LJJJJ();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.booleanValue()) {
            ((GoodsShelvesContentFragment) aObserverS238S0100000_4.l0).getLoadingView().setVisibility(0);
            interfaceC1916990zsMLJJJJ.LJ(((GoodsShelvesContentFragment) aObserverS238S0100000_4.l0).getLoadingView());
            if (interfaceC1916990zsMLJJJJ.LIZJ(((GoodsShelvesContentFragment) aObserverS238S0100000_4.l0).getLoadingView())) {
                C1015280cPz.LIZJ("life_slogan_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "livebroadcasting"), TuplesKt.to("enter_method", "livebroadcasting")));
                return;
            }
            return;
        }
        ((GoodsShelvesContentFragment) aObserverS238S0100000_4.l0).getLoadingView().setVisibility(8);
        interfaceC1916990zsMLJJJJ.LIZ(((GoodsShelvesContentFragment) aObserverS238S0100000_4.l0).getLoadingView());
    }

    public static final void onChanged$32(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C09EO value;
        QLiveData<Boolean> qLiveData;
        MutableLiveData<C09EO> mutableLiveData;
        if (((Boolean) obj).booleanValue()) {
            PaidTryoutEndPresenter paidTryoutEndPresenter = (PaidTryoutEndPresenter) aObserverS238S0100000_4.l0;
            PaidLVideoVideoModel paidLVideoVideoModel = paidTryoutEndPresenter.u;
            if (paidLVideoVideoModel != null && (mutableLiveData = paidLVideoVideoModel.d) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            paidTryoutEndPresenter.LJJJIL(value);
            PaidTryoutEndPresenter paidTryoutEndPresenter2 = (PaidTryoutEndPresenter) aObserverS238S0100000_4.l0;
            PaidLVideoVideoModel paidLVideoVideoModel2 = paidTryoutEndPresenter2.u;
            if (paidLVideoVideoModel2 != null) {
                paidLVideoVideoModel2.Yk1(C1695730u7U.LJIIZILJ(paidTryoutEndPresenter2.g.getAweme()));
            }
            FeedItemFragmentVM feedItemFragmentVM = ((PaidTryoutEndPresenter) aObserverS238S0100000_4.l0).v;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                C2378209Dl.LIZJ(((PaidTryoutEndPresenter) aObserverS238S0100000_4.l0).g.getAweme(), "video_over");
            }
        }
    }

    public static final void onChanged$37(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getSecond(), ((FormatHighLightPresenter) aObserverS238S0100000_4.l0).h.getAid()) && (interfaceC1659530tB6 = ((FormatHighLightPresenter) aObserverS238S0100000_4.l0).g.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            FormatHighLightPresenter formatHighLightPresenter = (FormatHighLightPresenter) aObserverS238S0100000_4.l0;
            formatHighLightPresenter.v = feedPlayerContext.currentPosition(formatHighLightPresenter.h);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoProgressChangeWithAid currentPos:");
            sb.append(((FormatHighLightPresenter) aObserverS238S0100000_4.l0).v);
            StringBuilderCache.release(sb);
        }
    }

    public static final void onChanged$45(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iIntValue = ((Number) it.getFirst()).intValue();
        int iIntValue2 = ((Number) it.getSecond()).intValue();
        if (iIntValue2 != 0) {
            if (iIntValue2 == 2) {
                ObjectAnimator.ofFloat(((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).getView(), "alpha", 1.0f).start();
            }
        } else {
            if (iIntValue == 0) {
                ObjectAnimator.ofFloat(((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).getView(), "alpha", 1.0f).start();
                return;
            }
            View viewLJJIJL = ((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).getQuery().LJJIJL();
            if (viewLJJIJL != null && viewLJJIJL.getAlpha() >= 1.0f) {
                return;
            }
            ObjectAnimator.ofFloat(((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).getView(), "alpha", 1.0f).start();
        }
    }

    public static final void onChanged$46(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder viewHolderByAwemeId;
        InterfaceC2195308c8 feedUGView;
        View rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!((Boolean) obj).booleanValue()) {
            Aweme aweme = ((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).g.getAweme();
            VideoItemParams videoItemParams = ((FeedVideoPlayerCtrlAdaptionPresenter) aObserverS238S0100000_4.l0).g;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aweme.getAid())) != null && (feedUGView = viewHolderByAwemeId.getFeedUGView()) != null && (rootView = feedUGView.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4hi_res_0x7f0ac5d9)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObserverS238S0100000_4 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            java.lang.Object r0 = r4.l0
            X.08Yh r0 = (X.C2177608Yh) r0
            X.0zsE r0 = r0.v
            com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment r0 = r0.g1()
            X.08Yi r3 = r0.J3()
            java.lang.Object r0 = r4.l0
            X.08Yh r0 = (X.C2177608Yh) r0
            X.0zsE r0 = r0.v
            com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment r0 = r0.g1()
            X.16Po r0 = r0.LLLZZIL()
            r3.LJ(r0)
            boolean r0 = r3.LIZLLL()
            r2 = 0
            if (r0 == 0) goto L64
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto L64
            r1 = 1
        L34:
            java.lang.Object r0 = r4.l0
            X.08Yh r0 = (X.C2177608Yh) r0
            if (r1 != 0) goto L3c
            r2 = 8
        L3c:
            r0.setVisibility(r2)
            if (r1 == 0) goto L63
            java.lang.Object r1 = r4.l0
            X.08Yh r1 = (X.C2177608Yh) r1
            r0 = 2131367658(0x7f0a16ea, float:1.8355244E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = r3.LIZJ()
            r1.setText(r0)
            java.lang.Object r2 = r4.l0
            X.08Yh r2 = (X.C2177608Yh) r2
            Y.ACListenerS18S0200000_4 r1 = new Y.ACListenerS18S0200000_4
            r0 = 67
            r1.<init>(r2, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L63:
            return
        L64:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS238S0100000_4.onChanged$5(Y.AObserverS238S0100000_4, java.lang.Object):void");
    }

    public static final void onChanged$52(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Aweme aweme;
        if (((Boolean) obj).booleanValue()) {
            C2276008p9 c2276008p9 = (C2276008p9) aObserverS238S0100000_4.l0;
            if (!c2276008p9.x) {
                c2276008p9.x = true;
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                LandscapeFeedItem landscapeFeedItem = c2276008p9.u;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (iDanmakuServiceLIZ.v0(aweme)) {
                    ALog.i("LandscapeMLVideoMidAdsGroupPresenter", "processWhenEnterInsertionAd");
                    c2276008p9.getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 8);
                    c2276008p9.getQContext().getUiManager().setVisibility(LandscapeDanmakuModule.class, 8);
                    c2276008p9.y = true;
                    return;
                }
                return;
            }
            return;
        }
        ((C2276008p9) aObserverS238S0100000_4.l0).LLLIILIL();
    }

    public static final void onChanged$53(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C092M it = (C092M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == 0) {
            ((OLandscapeFunctionPresenter) aObserverS238S0100000_4.l0).getQContext().getUiManager().setVisibility(LandscapeNetLoadingModule.class, 8);
        } else {
            ((OLandscapeFunctionPresenter) aObserverS238S0100000_4.l0).getQContext().getUiManager().setVisibility(LandscapeBelowControlModule.class, 0);
            ((OLandscapeFunctionPresenter) aObserverS238S0100000_4.l0).getQContext().getUiManager().setVisibility(LandscapeNetLoadingModule.class, 0);
        }
    }

    public static final void onChanged$60(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C092M it = (C092M) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.LIZ;
        DmtStatusView dmtStatusView = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    DmtStatusView dmtStatusView2 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
                    if (dmtStatusView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        dmtStatusView2 = null;
                    }
                    dmtStatusView2.setVisibility(0);
                    DmtStatusView dmtStatusView3 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
                    if (dmtStatusView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    } else {
                        dmtStatusView = dmtStatusView3;
                    }
                    dmtStatusView.showError(false);
                    return;
                }
                return;
            }
            DmtStatusView dmtStatusView4 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
            if (dmtStatusView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView4 = null;
            }
            dmtStatusView4.setVisibility(0);
            DmtStatusView dmtStatusView5 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
            if (dmtStatusView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView5;
            }
            dmtStatusView.showLoading();
            return;
        }
        DmtStatusView dmtStatusView6 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
        if (dmtStatusView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView6 = null;
        }
        dmtStatusView6.setVisibility(8);
        DmtStatusView dmtStatusView7 = ((C2306008tz) aObserverS238S0100000_4.l0).u;
        if (dmtStatusView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView7;
        }
        dmtStatusView.reset();
    }

    public static final void onChanged$61(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        C2376609Cv c2376609Cv;
        Function2<? super Aweme, ? super Boolean, Unit> function2;
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C2376609Cv) aObserverS238S0100000_4.l0).getVm().b;
        if (aweme != null && (function2 = (c2376609Cv = (C2376609Cv) aObserverS238S0100000_4.l0).g) != null) {
            MetaInfo2 value = c2376609Cv.getVm().e.getValue();
            if (value != null && value.getEpisodePageType() == 2) {
                z = true;
            } else {
                z = false;
            }
            function2.invoke(aweme, Boolean.valueOf(z));
        }
        ((C2376609Cv) aObserverS238S0100000_4.l0).getVm().b = null;
    }

    public static final void onChanged$69(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Aweme aweme = ((FeedBottomDescPresenter) aObserverS238S0100000_4.l0).videoItemParams.getAweme();
            if (aweme != null) {
                ((FeedBottomDescPresenter) aObserverS238S0100000_4.l0).U(aweme);
            }
            FeedBottomDescPresenter feedBottomDescPresenter = (FeedBottomDescPresenter) aObserverS238S0100000_4.l0;
            Iterator<C2250208kz> it = feedBottomDescPresenter.d.iterator();
            while (it.hasNext()) {
                C2250208kz next = it.next();
                next.LIZJ = false;
                if (next.LIZIZ < feedBottomDescPresenter.c) {
                    feedBottomDescPresenter.T(feedBottomDescPresenter.videoItemParams.getAweme(), next.LIZ);
                    next.LIZJ = true;
                }
            }
        }
    }

    public static final void onChanged$70(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getSecond(), ((HistoryReportPresenter) aObserverS238S0100000_4.l0).h.getAid()) && (interfaceC1659530tB6 = ((HistoryReportPresenter) aObserverS238S0100000_4.l0).g.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            HistoryReportPresenter historyReportPresenter = (HistoryReportPresenter) aObserverS238S0100000_4.l0;
            historyReportPresenter.v = feedPlayerContext.currentPosition(historyReportPresenter.h);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoProgressChangeWithAid currentPos:");
            sb.append(((HistoryReportPresenter) aObserverS238S0100000_4.l0).v);
            StringBuilderCache.release(sb);
        }
    }

    public static final void onChanged$74(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        C2299208st it = (C2299208st) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((C2299108ss) aObserverS238S0100000_4.l0).a;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams2 = frameLayout.getLayoutParams();
        }
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        if (it.LIZ == 80) {
            layoutParams.gravity = 80;
        } else {
            layoutParams.gravity = 17;
        }
        int i = layoutParams.bottomMargin;
        int i2 = it.LIZIZ;
        if (i != i2) {
            layoutParams.bottomMargin = i2;
            FrameLayout frameLayout2 = ((C2299108ss) aObserverS238S0100000_4.l0).a;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            C2299108ss c2299108ss = (C2299108ss) aObserverS238S0100000_4.l0;
            c2299108ss.T(c2299108ss.videoItemParams);
        }
    }

    public static final void onChanged$82(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        C2299208st it = (C2299208st) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = ((C2299308su) aObserverS238S0100000_4.l0).d;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams2 = frameLayout.getLayoutParams();
        }
        if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        if (it.LIZ == 80) {
            layoutParams.gravity = 80;
        } else {
            layoutParams.gravity = 17;
        }
        int i = layoutParams.bottomMargin;
        int i2 = it.LIZIZ;
        if (i != i2) {
            layoutParams.bottomMargin = i2;
            FrameLayout frameLayout2 = ((C2299308su) aObserverS238S0100000_4.l0).d;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            C2299308su c2299308su = (C2299308su) aObserverS238S0100000_4.l0;
            c2299308su.U(c2299308su.b);
        }
    }

    public static final void onChanged$84(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        Aweme aweme;
        Pair item = (Pair) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (((CharSequence) item.getFirst()).length() > 0) {
            Object first = item.getFirst();
            VideoItemParams videoItemParams = ((LongVideoFeedPlayerListenerPresenter) aObserverS238S0100000_4.l0).videoItemParams;
            Aweme aweme2 = null;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(first, aid)) {
                LongVideoFeedPlayerListenerPresenter longVideoFeedPlayerListenerPresenter = (LongVideoFeedPlayerListenerPresenter) aObserverS238S0100000_4.l0;
                long jLongValue = ((Number) item.getSecond()).longValue();
                longVideoFeedPlayerListenerPresenter.getClass();
                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                VideoItemParams videoItemParams2 = longVideoFeedPlayerListenerPresenter.videoItemParams;
                if (videoItemParams2 != null) {
                    aweme2 = videoItemParams2.getAweme();
                }
                Pair<List<EpisodeHighlight>, Long> pairLIZIZ = anonymousClass1454.LIZIZ(aweme2, longVideoFeedPlayerListenerPresenter.c, jLongValue);
                if (pairLIZIZ != null) {
                    longVideoFeedPlayerListenerPresenter.d = pairLIZIZ.getFirst();
                    longVideoFeedPlayerListenerPresenter.c = pairLIZIZ.getSecond().longValue();
                }
            }
        }
    }

    public static final void onChanged$88(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        BaseAdapter baseAdapter;
        ((Boolean) obj).booleanValue();
        RecyclerView.Adapter adapter = ((NestedScrollingRecyclerView) aObserverS238S0100000_4.l0).getAdapter();
        if ((adapter instanceof C2397509Kw) && (baseAdapter = (BaseAdapter) adapter) != null) {
            Collection collection = baseAdapter.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                if (obj2 instanceof C09L5) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C09L5) next).LIZ == CardType.LV_THEATER_DIRECT.getVALUE()) {
                    if (next != null) {
                        int iIndexOf = baseAdapter.mItems.indexOf(next);
                        baseAdapter.mItems.remove(next);
                        baseAdapter.notifyItemRemoved(iIndexOf);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void onChanged$91(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        ((Boolean) obj).booleanValue();
        Collection collection = ((LVTheaterPageFragmentV2) aObserverS238S0100000_4.l0).wV().mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collection) {
            if (obj2 instanceof BlockBeanInfo) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((BlockBeanInfo) next).getBlockStyle() == BlockStyle.GuideEntrance.getValue()) {
                if (next != null) {
                    LVTheaterPageFragmentV2 lVTheaterPageFragmentV2 = (LVTheaterPageFragmentV2) aObserverS238S0100000_4.l0;
                    int iIndexOf = lVTheaterPageFragmentV2.wV().mItems.indexOf(next);
                    lVTheaterPageFragmentV2.wV().mItems.remove(next);
                    lVTheaterPageFragmentV2.wV().notifyItemRemoved(iIndexOf);
                    return;
                }
                return;
            }
        }
    }

    public static final void onChanged$101(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        C1656380t61 c1656380t61 = (C1656380t61) aObserverS238S0100000_4.l0;
        Triple triple = (Triple) obj;
        if (triple != null) {
            VideoItemParams videoItemParams = c1656380t61.videoItemParams;
            if (videoItemParams != null && videoItemParams.getAweme() != null && TextUtils.equals((CharSequence) triple.getFirst(), c1656380t61.videoItemParams.getAweme().getAid()) && TextUtils.equals(c1656380t61.videoItemParams.getEventType(), (CharSequence) triple.getSecond())) {
                VideoSpeedService.LJIIL().LIZIZ(c1656380t61.qContext.activity(), c1656380t61.videoItemParams.getAweme(), c1656380t61.videoItemParams.getEventType(), c1656380t61.videoItemParams.LJJ().getPreviousPage(), c1656380t61.videoItemParams.LJJ().getFrom(), c1656380t61.videoItemParams.LJJ().getTabName(), ((Float) triple.getThird()).floatValue());
                c1656380t61.B0(((Float) triple.getThird()).floatValue());
                C2055107uc c2055107uc = c1656380t61.f3559m;
                if (c2055107uc != null) {
                    c2055107uc.LIZIZ(((Float) triple.getThird()).floatValue());
                }
            }
            c1656380t61.getClass();
            return;
        }
        c1656380t61.B0(1.0f);
        C2055107uc c2055107uc2 = c1656380t61.f3559m;
        if (c2055107uc2 == null) {
            return;
        }
        c2055107uc2.LIZIZ(1.0f);
    }

    public static final void onChanged$13(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtStatusView dmtStatusView = ((C08YO) aObserverS238S0100000_4.l0).A;
        SimpleDraweeView simpleDraweeView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
            dmtStatusView = null;
        }
        dmtStatusView.setBackgroundColor(((Number) it.getSecond()).intValue());
        int iIntValue = ((Number) it.getFirst()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    DmtStatusView dmtStatusView2 = ((C08YO) aObserverS238S0100000_4.l0).A;
                    if (dmtStatusView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status_view");
                        dmtStatusView2 = null;
                    }
                    dmtStatusView2.showEmpty();
                    SimpleDraweeView simpleDraweeView2 = ((C08YO) aObserverS238S0100000_4.l0).z;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status_shelf_img");
                    } else {
                        simpleDraweeView = simpleDraweeView2;
                    }
                    simpleDraweeView.setVisibility(8);
                    return;
                }
                return;
            }
            DmtStatusView dmtStatusView3 = ((C08YO) aObserverS238S0100000_4.l0).A;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_view");
                dmtStatusView3 = null;
            }
            dmtStatusView3.showError();
            SimpleDraweeView simpleDraweeView3 = ((C08YO) aObserverS238S0100000_4.l0).z;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status_shelf_img");
            } else {
                simpleDraweeView = simpleDraweeView3;
            }
            simpleDraweeView.setVisibility(8);
            return;
        }
        DmtStatusView dmtStatusView4 = ((C08YO) aObserverS238S0100000_4.l0).A;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
            dmtStatusView4 = null;
        }
        dmtStatusView4.showLoading();
        SimpleDraweeView simpleDraweeView4 = ((C08YO) aObserverS238S0100000_4.l0).z;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_shelf_img");
        } else {
            simpleDraweeView = simpleDraweeView4;
        }
        simpleDraweeView.setVisibility(0);
    }

    public static final void onChanged$16(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String aid;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedCollectPresenterV2) aObserverS238S0100000_4.l0).LJJJJL((Float) it.getFirst(), (String) it.getSecond());
        Object second = it.getSecond();
        Aweme aweme = ((FeedCollectPresenterV2) aObserverS238S0100000_4.l0).h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(second, aid)) {
            Map<? extends String, ? extends Float> map = FeedCollectPresenterV2.H;
            if (map.containsKey(it.getSecond())) {
                Float f = (Float) ((LinkedHashMap) map).get(it.getSecond());
                if (f != null) {
                    map.put(it.getSecond(), Float.valueOf(Math.max(((Number) it.getFirst()).floatValue(), f.floatValue())));
                    return;
                }
                return;
            }
            map.put(it.getSecond(), it.getFirst());
            if (map.size() <= 100) {
                return;
            }
            Map<String, Float> map2 = FeedCollectPresenterV2.I;
            ((LinkedHashMap) map2).clear();
            map2.putAll(map);
            ((LinkedHashMap) map).clear();
        }
    }

    public static final void onChanged$26(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        QLiveData<Boolean> qLiveData;
        ViewGroup.LayoutParams layoutParams;
        Context context;
        C2299208st p = (C2299208st) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.LIZIZ > 0) {
            View view = (View) ((PaidFormatPicturesPresenter) aObserverS238S0100000_4.l0).w.getValue();
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                if (p.LIZ == 80) {
                    layoutParams3.topToTop = -1;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = p.LIZIZ;
                } else {
                    layoutParams3.topToTop = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ((PaidFormatPicturesPresenter) aObserverS238S0100000_4.l0).x.getValue();
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.r6) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                SmartImageView smartImageViewLJJJIL = ((PaidFormatPicturesPresenter) aObserverS238S0100000_4.l0).LJJJIL();
                if (smartImageViewLJJJIL != null) {
                    layoutParams = smartImageViewLJJJIL.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                PaidFormatPicturesPresenter paidFormatPicturesPresenter = (PaidFormatPicturesPresenter) aObserverS238S0100000_4.l0;
                QContext qContext = paidFormatPicturesPresenter.getQContext();
                if (qContext != null && (context = qContext.context()) != null) {
                    marginLayoutParams.topMargin = (int) C099C.LIZ(context, 32.0f);
                    SmartImageView smartImageViewLJJJIL2 = paidFormatPicturesPresenter.LJJJIL();
                    if (smartImageViewLJJJIL2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewLJJJIL2, marginLayoutParams);
                    }
                }
            }
        }
    }

    public static final void onChanged$47(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        VideoControl videoControl;
        User curUser;
        String aid;
        C090Q it = (C090Q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme awemeLJJIJLIJ = ((FeedBottomMixPresenter) aObserverS238S0100000_4.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getAwemeType() != 68 && awemeLJJIJLIJ.getAwemeType() != 13 && !awemeLJJIJLIJ.isStory() && !awemeLJJIJLIJ.isMeteor() && !awemeLJJIJLIJ.isAwemeFromXiGua() && ((videoControl = awemeLJJIJLIJ.getVideoControl()) == null || videoControl.timerStatus != 0)) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if ((privacyPermissionService.LJFF(awemeLJJIJLIJ) || privacyPermissionService.LJJJJLI(awemeLJJIJLIJ)) && !awemeLJJIJLIJ.isDelete() && !awemeLJJIJLIJ.isSelfSee() && !awemeLJJIJLIJ.isProhibited() && !awemeLJJIJLIJ.isInReviewing() && awemeLJJIJLIJ.seriesInfo == null && C21629519e6.LJJJJLL(awemeLJJIJLIJ) && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.getMixCreatePermission() != 0 && StringUtilsKt.isNonNullOrEmpty(it.LIZIZ.mixName)) {
                Aweme awemeLJJIJLIJ2 = ((FeedBottomMixPresenter) aObserverS238S0100000_4.l0).LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    aid = awemeLJJIJLIJ2.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(aid, it.LIZ)) {
                    return;
                }
                ((FeedBottomMixPresenter) aObserverS238S0100000_4.l0).getQuery().LJJIJLIJ(0);
                AsyncQuery asyncQueryLJIIJ = ((FeedBottomMixPresenter) aObserverS238S0100000_4.l0).getQuery().LJIIJ(R.id.z0q);
                String str = it.LIZIZ.mixName;
                if (str == null) {
                    str = "";
                }
                asyncQueryLJIIJ.LJJIII(str);
                return;
            }
        }
        ((FeedBottomMixPresenter) aObserverS238S0100000_4.l0).getQuery().LJIIL();
    }

    public static final void onChanged$79(AObserverS238S0100000_4 aObserverS238S0100000_4, Object it) {
        Aweme aweme;
        int iCurrentPosition;
        long j;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((C2299308su) aObserverS238S0100000_4.l0).b;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams2 = ((C2299308su) aObserverS238S0100000_4.l0).b;
        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            iCurrentPosition = feedPlayerContext.currentPosition(aweme);
        } else {
            iCurrentPosition = 0;
        }
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (lVideoHighLight = lVideoBriefStruct.highLightInfo) != null) {
            j = lVideoHighLight.startTimeMsec;
        } else {
            j = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pos:");
        sb.append(iCurrentPosition);
        sb.append(" startTime:");
        sb.append(j);
        Log.e("observerPlayStatus", StringBuilderCache.release(sb));
        if (iCurrentPosition > 0 && j > 0 && Math.abs(iCurrentPosition - j) < ((Number) LongVideoHighlightTextTimeRangeExp.LIZ.getValue()).intValue()) {
            ((C2299308su) aObserverS238S0100000_4.l0).V();
            return;
        }
        C2299308su c2299308su = (C2299308su) aObserverS238S0100000_4.l0;
        if (c2299308su.b == null) {
            return;
        }
        LinearLayout linearLayout = c2299308su.h;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
        c2299308su.i = false;
        AnimatorSet animatorSet = c2299308su.f;
        if (animatorSet == null) {
            return;
        }
        animatorSet.cancel();
    }

    public static final void onChanged$8(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        DmtStatusView dmtStatusView;
        C08YI c08yiLIZJ;
        C08YI c08yiLIZJ2;
        DmtStatusView dmtStatusView2;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DmtStatusView dmtStatusView3 = ((C08YH) aObserverS238S0100000_4.l0).z;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setBackgroundColor(((Number) it.getSecond()).intValue());
        }
        int iIntValue = ((Number) it.getFirst()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 2) {
                if (iIntValue == 3 && (dmtStatusView2 = ((C08YH) aObserverS238S0100000_4.l0).z) != null) {
                    dmtStatusView2.showEmpty();
                    return;
                }
                return;
            }
            C977480bR1 model = ((C08YH) aObserverS238S0100000_4.l0).getModel();
            if (model != null && (c08yiLIZJ2 = model.LIZJ()) != null && c08yiLIZJ2.LIZJ) {
                DmtStatusView dmtStatusView4 = ((C08YH) aObserverS238S0100000_4.l0).z;
                if (dmtStatusView4 == null) {
                    return;
                }
                dmtStatusView4.reset();
                return;
            }
            DmtStatusView dmtStatusView5 = ((C08YH) aObserverS238S0100000_4.l0).z;
            if (dmtStatusView5 == null) {
                return;
            }
            dmtStatusView5.showError();
            return;
        }
        C977480bR1 model2 = ((C08YH) aObserverS238S0100000_4.l0).getModel();
        if ((model2 != null && (c08yiLIZJ = model2.LIZJ()) != null && c08yiLIZJ.LIZIZ) || (dmtStatusView = ((C08YH) aObserverS238S0100000_4.l0).z) == null) {
            return;
        }
        dmtStatusView.showLoading();
    }

    public static final void onChanged$90(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        String schema;
        String strLIZLLL;
        ((Number) obj).longValue();
        EntTheaterSkinConfig entTheaterSkinConfigBl1 = ((C09HY) ((TheaterPageSkinPresenter) aObserverS238S0100000_4.l0).a.getValue()).bl1();
        if (entTheaterSkinConfigBl1 != null) {
            schema = entTheaterSkinConfigBl1.getSchema();
        } else {
            schema = null;
        }
        if (StringExtKt.isNotNullOrEmpty(schema)) {
            FragmentActivity activity = ((TheaterPageSkinPresenter) aObserverS238S0100000_4.l0).getFragment().getActivity();
            if (activity != null) {
                TheaterPageSkinPresenter theaterPageSkinPresenter = (TheaterPageSkinPresenter) aObserverS238S0100000_4.l0;
                String strLJIILJJIL = TrackUtils.LJIILJJIL(schema, "lvideo_page");
                if (strLJIILJJIL == null || (strLIZLLL = C09HG.LIZLLL(strLJIILJJIL, "page_skin_click")) == null) {
                    strLIZLLL = "";
                }
                C09HI c09hiLLJJL = theaterPageSkinPresenter.LLJJL();
                c09hiLLJJL.getClass();
                C09HG.LJIIIIZZ(activity, strLIZLLL, new C09HE(c09hiLLJJL));
            }
            TheaterPageSkinPresenter theaterPageSkinPresenter2 = (TheaterPageSkinPresenter) aObserverS238S0100000_4.l0;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", theaterPageSkinPresenter2.LLJJL().g);
            eventMapBuilderNewBuilder.appendParam("previous_page", theaterPageSkinPresenter2.LLJJL().h);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_map_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageSkinPresenter$onBind$3", "onChanged", "(J)V", "0");
        }
    }

    public static final void onChanged$97(AObserverS238S0100000_4 aObserverS238S0100000_4, Object obj) {
        Aweme aweme;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        String aid;
        String str;
        long j;
        EpisodeInfoStructNew episodeInfoStructNew;
        EpisodeInfoStructNew episodeInfoStructNew2;
        String str2;
        AlbumInfoStruct albumInfoStruct;
        float fFloatValue = ((Number) obj).floatValue();
        VideoItemParams videoItemParams2 = ((PlaySelectPresenter) aObserverS238S0100000_4.l0).videoItemParams;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && aweme.isCopyRightLongVideo() && (videoItemParams = ((PlaySelectPresenter) aObserverS238S0100000_4.l0).videoItemParams) != null && (aweme2 = videoItemParams.getAweme()) != null && (aid = aweme2.getAid()) != null) {
            LVideoBriefStruct lVideoBriefStruct = ((PlaySelectPresenter) aObserverS238S0100000_4.l0).videoItemParams.getAweme().lvideoBrief;
            String str3 = "";
            if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
                str = "";
            }
            LVideoBriefStruct lVideoBriefStruct2 = ((PlaySelectPresenter) aObserverS238S0100000_4.l0).videoItemParams.getAweme().lvideoBrief;
            if (lVideoBriefStruct2 != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && (str2 = episodeInfoStructNew2.episodeId) != null) {
                str3 = str2;
            }
            double d = fFloatValue * 0.01d;
            LVideoBriefStruct lVideoBriefStruct3 = aweme2.lvideoBrief;
            if (lVideoBriefStruct3 != null && (episodeInfoStructNew = lVideoBriefStruct3.episodeInfo) != null) {
                j = episodeInfoStructNew.duration;
            } else {
                j = 0;
            }
            long j2 = (long) (d * j * 1000);
            if (!TextUtils.isEmpty(aid)) {
                RelatedVideoServiceImpl.LIZ().LJJIZ(j2, aweme2, aid);
            } else {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
                    return;
                }
                RelatedVideoServiceImpl.LIZ().LJJIJIIJIL(str, aweme2, str3, j2);
            }
        }
    }
}
