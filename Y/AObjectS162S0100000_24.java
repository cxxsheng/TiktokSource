package Y;

import X.AbstractC1040100d41;
import X.C05EM;
import X.C05EP;
import X.C0G0D;
import X.C0G61;
import X.C0K4B;
import X.C0QX3;
import X.C0UYS;
import X.C1020003s3;
import X.C1025120cfr;
import X.C1026970ciq;
import X.C1033220csv;
import X.C1033570ctU;
import X.C1033590ctW;
import X.C1037870d0Q;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1041130d5g;
import X.C1043180d8z;
import X.C1043270d98;
import X.C1043560d9b;
import X.C1044690dBQ;
import X.C1044770dBY;
import X.C1047240dFX;
import X.C1047890dGa;
import X.C1048120dGx;
import X.C1048150dH0;
import X.C1048170dH2;
import X.C1048760dHz;
import X.C1049420dJ3;
import X.C1050920dLT;
import X.C1052020dNF;
import X.C1052960dOl;
import X.C1053000dOp;
import X.C1053160dP5;
import X.C1053370dPQ;
import X.C1053400dPT;
import X.C1053600dPn;
import X.C1055130dSG;
import X.C1055690dTA;
import X.C1059880dZv;
import X.C1060110daI;
import X.C1061580dcf;
import X.C1063470dfi;
import X.C1063500dfl;
import X.C1063510dfm;
import X.C1063530dfo;
import X.C1063640dfz;
import X.C1064203zB;
import X.C1065390dio;
import X.C1067390dm2;
import X.C1072360du3;
import X.C1072380du5;
import X.C1072440duB;
import X.C1072450duC;
import X.C1072530duK;
import X.C1072540duL;
import X.C1072570duO;
import X.C1073380dvh;
import X.C1075740dzV;
import X.C1075750dzW;
import X.C1075890dzk;
import X.C1075930dzo;
import X.C1076420e0b;
import X.C1077540e2P;
import X.C1077580e2T;
import X.C1077590e2U;
import X.C1083060eBJ;
import X.C1083460eBx;
import X.C1083550eC6;
import X.C1091320eOd;
import X.C10W7;
import X.C10XR;
import X.C1303600jv1;
import X.C1353810lE0;
import X.C1390260mAn;
import X.C1573830qws;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658410t9I;
import X.C1664560tJD;
import X.C1665330tKS;
import X.C1665340tKT;
import X.C1686330tsK;
import X.C19312810aJ;
import X.C19436010uB;
import X.C19818112Zc;
import X.C1HGI;
import X.C1ISK;
import X.C21337418Vl;
import X.C21607219aV;
import X.C21629519e6;
import X.C2177108Yc;
import X.C818070VwI;
import X.C818410Vwq;
import X.InterfaceC1026950cio;
import X.InterfaceC1027440cjb;
import X.InterfaceC1039280d2h;
import X.InterfaceC1043230d94;
import X.InterfaceC1044830dBe;
import X.InterfaceC1045940dDR;
import X.InterfaceC1048780dI1;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049520dJD;
import X.InterfaceC1050950dLW;
import X.InterfaceC1065840djX;
import X.InterfaceC1065850djY;
import X.InterfaceC1065860djZ;
import X.InterfaceC1083380eBp;
import X.InterfaceC1658360t9D;
import X.InterfaceC1658650t9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC986203mb;
import X.RunnableC1078840e4V;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS16S0400000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.gamecp_business_impl.service.strategy.fragment.StrategyDialogActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core.CardDeletePresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdPhotoViewerDialog;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.DiggResultModel;
import com.ss.android.ugc.aweme.ad.feed.turnarounds.AdCNYTurnaroundsComponent;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.presenter.MixCardPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.back_ground_play.settings.BugFixConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.comment.CommentWrapperFragment;
import com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.ExposedVHAudioComponent;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentPreviewModule2;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.CommentListInputBarModule;
import com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.image.CommentInputBarImageModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListScrollModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.quickcomment.QuickEmojiCommentModule;
import com.ss.android.ugc.aweme.comment.manager.CommentBubbleManager;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.ui.list.monitor.CommentPushGuideMonitor;
import com.ss.android.ugc.aweme.comment.ui.publish.PublishRiskCheckBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.comment.util.CmtPlayController;
import com.ss.android.ugc.aweme.comment.util.CommentUserCallbackType;
import com.ss.android.ugc.aweme.comment.util.CommentUserServiceDelegate;
import com.ss.android.ugc.aweme.comment.widget.easteregg.CommentLynxEasterEggViewDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ECCommerceComponent;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotDiscussViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.NetRecoverOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPDanmakuSwitchModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.older_guide.GuideCommentComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomPresenter;
import com.ss.android.ugc.aweme.feed.presenter.QPadFeedBottomTempPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedItemBottomAbovePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigPinchMode;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.shareim.ShareWithImDialog;
import com.ss.android.ugc.aweme.feed.ui.shareim.bean.FakeMoreFriendIMContact;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.hotspot.discuss.adapter.HotSpotDiscussAdapter;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.hotspot.discuss.view.discuss.HotSpotDiscussOriginDiscussViewHolder;
import com.ss.android.ugc.aweme.im.feedguide.unreadshare.UnreadShareIMReplyPresenter;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.ContactChangeReason;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactListComponent;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsListAdapter;
import com.ss.android.ugc.aweme.interaction.comment.presenter.CommentBottomAnimationPresenter;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2CommentTextView;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.OSeekbarPresenter;
import com.ss.android.ugc.aweme.pinch.component.PinchComponent;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchButtonBarGroupPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoChapterBarPresenter;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoScaleRestorePresenter;
import com.ss.android.ugc.aweme.pinch.ui.PinchMoreView;
import com.ss.android.ugc.aweme.pinch.ui.PinchPIPView;
import com.ss.android.ugc.aweme.pinch.ui.PinchPlayPauseView;
import com.ss.android.ugc.aweme.pinch.ui.PinchSpeedView;
import com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchBar;
import com.ss.android.ugc.aweme.pinch.ui.VideoPlayPinchBar;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardBottomView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCmtBtnPresenter;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistoryCardNormalViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.vm.HistoryState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCmtBtnPresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.share.socialpanel.SocialActionsPanelController;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.CollapsibleTextView;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.HotCommentStruct;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class AObjectS162S0100000_24 implements Observer {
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
        }
    }

    public static final void onChanged$44(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((C1047240dFX) aObjectS162S0100000_24.l0).getClass();
    }

    public static final void onChanged$90(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).LJI();
    }

    public AObjectS162S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$100(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).LJIL(false);
    }

    public static final void onChanged$102(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).LJIJ(false);
    }

    public static final void onChanged$117(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((C1072380du5) aObjectS162S0100000_24.l0).LJIJ(null);
    }

    public static final void onChanged$124(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((VideoPinchUtil) aObjectS162S0100000_24.l0).LJJIIJZLJL((String) obj);
    }

    public static final void onChanged$134(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aObjectS162S0100000_24.l0;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
    }

    public static final void onChanged$135(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) throws JSONException {
        ((CommonShareDialogPanel) aObjectS162S0100000_24.l0).onTopViewStateChange((C21337418Vl) obj);
    }

    public static final void onChanged$136(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (obj == null) {
            BaseAtModule2 baseAtModule2 = (BaseAtModule2) aObjectS162S0100000_24.l0;
            baseAtModule2.G = true;
            baseAtModule2.M = true;
        }
    }

    public static final void onChanged$16(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((C1075930dzo) aObjectS162S0100000_24.l0).h2((Integer) obj);
    }

    public static final void onChanged$18(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (obj != null) {
            CommentStatusViewHolder commentStatusViewHolder = (CommentStatusViewHolder) aObjectS162S0100000_24.l0;
            commentStatusViewHolder.u2(commentStatusViewHolder.itemView, commentStatusViewHolder.n);
        }
    }

    public static final void onChanged$19(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((CommentStatusViewHolder) aObjectS162S0100000_24.l0).m2((C1043270d98) obj);
    }

    public static final void onChanged$27(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((CommentInputBarImageModule) aObjectS162S0100000_24.l0).LJJIIZI(false);
    }

    public static final void onChanged$28(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        CommentListDataFetchHelper commentListDataFetchHelper = (CommentListDataFetchHelper) aObjectS162S0100000_24.l0;
        commentListDataFetchHelper.LJJIII("retry");
        commentListDataFetchHelper.LJJIIJ();
    }

    public static final void onChanged$48(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((CmtPlayController) aObjectS162S0100000_24.l0).LIZIZ = (CommentRoot) obj;
    }

    public static final void onChanged$74(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((C21337418Vl) obj).LIZ) {
            ((OptionsDialogV2) aObjectS162S0100000_24.l0).dismiss("direct_exit");
        }
    }

    public static final void onChanged$79(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((HotSpotDiscussOriginDiscussViewHolder) aObjectS162S0100000_24.l0).m2((Integer) obj);
    }

    public static final void onChanged$82(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((SharePanelDialog) aObjectS162S0100000_24.l0).onTopViewStateChange((C21337418Vl) obj);
    }

    public static final void onChanged$9(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        DiggResultModel diggResultModel = (DiggResultModel) obj;
        AdPhotoViewerDialog adPhotoViewerDialog = (AdPhotoViewerDialog) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(diggResultModel);
        adPhotoViewerDialog.handleDiggResult(diggResultModel);
    }

    public static final void onChanged$0(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        C1076420e0b c1076420e0b = (C1076420e0b) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            c1076420e0b.V(true);
        } else {
            c1076420e0b.getClass();
        }
    }

    public static final void onChanged$113(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Triple triple = (Triple) obj;
        Float f = null;
        if (triple != null && triple.getThird() != null) {
            C1072380du5 c1072380du5 = (C1072380du5) aObjectS162S0100000_24.l0;
            if (triple != null) {
                f = (Float) triple.getThird();
            }
            c1072380du5.LJIJ(f);
        }
    }

    public static final void onChanged$12(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        C1353810lE0 c1353810lE0 = (C1353810lE0) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        c1353810lE0.LIZ(bool.booleanValue());
    }

    public static final void onChanged$126(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        Aweme aweme = ((SchoolFlowCardBottomView) aObjectS162S0100000_24.l0).l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, awemeCommentCount.LIZ)) {
            ((SchoolFlowCardBottomView) aObjectS162S0100000_24.l0).LIZIZ();
        }
    }

    public static final void onChanged$139(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1037870d0Q) aObjectS162S0100000_24.l0).hide();
            ((C1037870d0Q) aObjectS162S0100000_24.l0).LJJIIJ();
        }
    }

    public static final void onChanged$140(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        int i = ((CommentListState) obj).LIZ;
        if (i != 0) {
            if (i == 1) {
                ((StrategyDialogActivity) aObjectS162S0100000_24.l0).b = true;
            }
        } else {
            StrategyDialogActivity strategyDialogActivity = (StrategyDialogActivity) aObjectS162S0100000_24.l0;
            if (!strategyDialogActivity.b) {
                return;
            }
            strategyDialogActivity.finish();
        }
    }

    public static final void onChanged$17(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair pair = (Pair) obj;
        ((CmtManagerFetchDataHelper) aObjectS162S0100000_24.l0).LIZ().LJJLIIIJLLLLLLLZ((CommentReplyButtonStruct) pair.getFirst(), (InterfaceC1045940dDR) pair.getSecond());
    }

    public static final void onChanged$2(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        if (Intrinsics.areEqual(awemeCommentCount.LIZ, ((C1061580dcf) aObjectS162S0100000_24.l0).LIZ)) {
            ((C1061580dcf) aObjectS162S0100000_24.l0).LIZIZ = awemeCommentCount.LIZIZ;
        }
    }

    public static final void onChanged$20(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (obj != null && Intrinsics.areEqual(obj, Boolean.TRUE)) {
            CommentStatusViewHolder commentStatusViewHolder = (CommentStatusViewHolder) aObjectS162S0100000_24.l0;
            commentStatusViewHolder.u2(commentStatusViewHolder.itemView, commentStatusViewHolder.n);
        }
    }

    public static final void onChanged$26(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        MentionEditText mentionEditText = ((CommentListInputBarModule) aObjectS162S0100000_24.l0).g;
        if (mentionEditText != null) {
            Intrinsics.checkNotNull(mentionEditText);
            mentionEditText.setText("");
        }
    }

    public static final void onChanged$37(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        InterfaceC1048780dI1 interfaceC1048780dI1 = (InterfaceC1048780dI1) ((EmojiGifModule) aObjectS162S0100000_24.l0).k.getValue();
        if (interfaceC1048780dI1 != null) {
            interfaceC1048780dI1.DL();
        }
    }

    public static final void onChanged$38(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
        C1055690dTA c1055690dTA = (C1055690dTA) aObjectS162S0100000_24.l0;
        c1048760dHz.getClass();
        InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA);
        if (interfaceC1049390dJ0LIZ != null) {
            interfaceC1049390dJ0LIZ.So();
        }
    }

    public static final void onChanged$40(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1686330tsK c1686330tsK = (C1686330tsK) obj;
        if (!Intrinsics.areEqual(c1686330tsK.f, "lvideo_pay")) {
            CommentWrapperFragment commentWrapperFragment = (CommentWrapperFragment) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(c1686330tsK);
            commentWrapperFragment.xV(c1686330tsK);
        }
    }

    public static final void onChanged$42(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJFF()) {
            if (cleanModeCommand.LIZ) {
                ((CommentInputFragment) aObjectS162S0100000_24.l0).N8();
            } else {
                ((CommentInputFragment) aObjectS162S0100000_24.l0).mG();
            }
        }
    }

    public static final void onChanged$43(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        CommentListFragment commentListFragment = (CommentListFragment) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            C1053600dPn c1053600dPn = commentListFragment.A;
            if (c1053600dPn != null) {
                c1053600dPn.LIZ();
                return;
            }
            return;
        }
        C1053600dPn c1053600dPn2 = commentListFragment.A;
        if (c1053600dPn2 == null) {
            return;
        }
        c1053600dPn2.LIZIZ();
    }

    public static final void onChanged$46(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        CommentPushGuideMonitor commentPushGuideMonitor = (CommentPushGuideMonitor) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            C1053600dPn c1053600dPn = commentPushGuideMonitor.LIZIZ;
            if (c1053600dPn != null) {
                c1053600dPn.LIZ();
                return;
            }
            return;
        }
        C1053600dPn c1053600dPn2 = commentPushGuideMonitor.LIZIZ;
        if (c1053600dPn2 == null) {
            return;
        }
        c1053600dPn2.LIZIZ();
    }

    public static final void onChanged$49(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ((CmtPlayController) aObjectS162S0100000_24.l0).LIZJ = (VideoCommentPageParam) obj;
        Log.i("cmtPlayController", "page selected");
        ((CmtPlayController) aObjectS162S0100000_24.l0).LIZ();
    }

    public static final void onChanged$55(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ICommonHorizonView iCommonHorizonView = (ICommonHorizonView) obj;
        if (iCommonHorizonView != null) {
            final C818410Vwq c818410Vwq = (C818410Vwq) aObjectS162S0100000_24.l0;
            iCommonHorizonView.addImageLoadListener(new HorizonImageLoadListener() { // from class: X.0d7C
                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onFailed(HorizonImageLoadParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onStarted(int i) {
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onBlurHashCompleted(C1664360tIt params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onCompleted(HorizonImageLoadParams params) {
                    String str;
                    Intrinsics.checkNotNullParameter(params, "params");
                    final C818410Vwq c818410Vwq2 = c818410Vwq;
                    if (c818410Vwq2.n && params.LJ == 0 && Intrinsics.areEqual(params.getAid(), c818410Vwq2.videoItemParams.getAweme().getAid()) && (str = params.LJIIJ) != null) {
                        c818410Vwq2.n = false;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        lightenImageRequestBuilderLoad.with(c818410Vwq2.a);
                        lightenImageRequestBuilderLoad.callerId("ecom_product_img_hsv");
                        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.module.presenter.PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                if (bitmap == null) {
                                    return;
                                }
                                C818410Vwq c818410Vwq3 = c818410Vwq2;
                                BuildersKt__Builders_commonKt.launch$default(c818410Vwq3, null, null, new PhotoLeftProductLoadPresenter$handleSlideImageLoadComplete$1$onCompleted$1(bitmap, c818410Vwq3, null), 3, null);
                            }
                        });
                    }
                }
            });
        }
    }

    public static final void onChanged$6(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Object objLJJIJIIJIL = ((CardDeletePresenter) aObjectS162S0100000_24.l0).LJJIJIIJIL();
        Intrinsics.checkNotNull(objLJJIJIIJIL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Activity activity = (Activity) objLJJIJIIJIL;
        if (!activity.isFinishing()) {
            activity.finish();
        }
    }

    public static final void onChanged$70(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        VideoScalingParams scalingParams = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(scalingParams, "scalingParams");
        ((FeedVideoAbstractPresenter) aObjectS162S0100000_24.l0).y.onShowHeightChange(scalingParams.getShowHeight(), scalingParams.LIZIZ);
    }

    public static final void onChanged$71(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        VideoScalingParams scalingParams = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(scalingParams, "scalingParams");
        ((BaseFeedVideoAbstractPresenter) aObjectS162S0100000_24.l0).r.onShowHeightChange(scalingParams.getShowHeight(), scalingParams.LIZIZ);
    }

    public static final void onChanged$73(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair<Boolean, Float> pair = (Pair) obj;
        OptionsDialogV2 optionsDialogV2 = (OptionsDialogV2) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(pair);
        optionsDialogV2.insertSpeedSwitchPanel(pair);
        ((OptionsDialogV2) aObjectS162S0100000_24.l0).hasClickedButton = true;
    }

    public static final void onChanged$84(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        CommentEmoji commentEmoji = (CommentEmoji) ((Pair) obj).getSecond();
        if (commentEmoji != null) {
            ((CommentBottomAnimationPresenter) aObjectS162S0100000_24.l0).W(commentEmoji);
        }
    }

    public static final void onChanged$86(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Story2CommentTextView story2CommentTextView;
        Story2CommentListViewHolder story2CommentListViewHolder = (Story2CommentListViewHolder) aObjectS162S0100000_24.l0;
        Comment comment = story2CommentListViewHolder.d;
        if (comment != null && (story2CommentTextView = story2CommentListViewHolder.b) != null) {
            story2CommentTextView.LJIL(comment, story2CommentListViewHolder.a);
        }
    }

    public static final void onChanged$93(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (PhotosScaleService.INSTANCE.LJIILL() == 1) {
            ViewExtensionsKt.LJIIIIZZ(((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l);
        }
    }

    public static final void onChanged$95(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658410t9I c1658410t9I = ((PinchSubtitlePresenter) aObjectS162S0100000_24.l0).f;
        if (c1658410t9I != null && c1658410t9I.Sf0()) {
            ((PinchSubtitlePresenter) aObjectS162S0100000_24.l0).k.setVisibility(8);
        }
    }

    public static final void onChanged$10(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AdCNYTurnaroundsComponent adCNYTurnaroundsComponent = (AdCNYTurnaroundsComponent) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(obj);
        adCNYTurnaroundsComponent.getClass();
        adCNYTurnaroundsComponent.LJJZ("compass", "othershow_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", obj)));
    }

    public static final void onChanged$101(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        if (C1655760t51.LIZIZ.LIZIZ(((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).h)) {
            C1658410t9I c1658410t9I = ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).f;
            if (c1658410t9I != null && c1658410t9I.Sf0()) {
                return;
            }
            PinchVideoChapterBarPresenter pinchVideoChapterBarPresenter = (PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(bool);
            pinchVideoChapterBarPresenter.LJIJ(bool.booleanValue());
            return;
        }
        PinchVideoChapterBarPresenter pinchVideoChapterBarPresenter2 = (PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        pinchVideoChapterBarPresenter2.LJIJ(bool.booleanValue());
    }

    public static final void onChanged$119(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            PinchMoreView pinchMoreView = ((C1072540duL) aObjectS162S0100000_24.l0).f2904m;
            if (pinchMoreView != null) {
                pinchMoreView.setVisibility(8);
                return;
            }
            return;
        }
        PinchMoreView pinchMoreView2 = ((C1072540duL) aObjectS162S0100000_24.l0).f2904m;
        if (pinchMoreView2 == null) {
            return;
        }
        pinchMoreView2.setVisibility(0);
    }

    public static final void onChanged$120(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            PinchPIPView pinchPIPView = ((C1072540duL) aObjectS162S0100000_24.l0).n;
            if (pinchPIPView != null) {
                pinchPIPView.setVisibility(8);
                return;
            }
            return;
        }
        PinchPIPView pinchPIPView2 = ((C1072540duL) aObjectS162S0100000_24.l0).n;
        if (pinchPIPView2 == null) {
            return;
        }
        pinchPIPView2.setVisibility(0);
    }

    public static final void onChanged$121(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) ((Pair) obj).getFirst()).booleanValue()) {
            ((C1072530duK) aObjectS162S0100000_24.l0).k.setVisibility(8);
        } else {
            ((C1072530duK) aObjectS162S0100000_24.l0).k.setVisibility(0);
        }
    }

    public static final void onChanged$127(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, ((SearchAiOriginalCommentModule) aObjectS162S0100000_24.l0).e.getAid())) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, ((SearchAiOriginalCommentModule) aObjectS162S0100000_24.l0).e);
            SearchAiOriginalCommentModule searchAiOriginalCommentModule = (SearchAiOriginalCommentModule) aObjectS162S0100000_24.l0;
            DuxTextView duxTextView = searchAiOriginalCommentModule.o;
            if (duxTextView != null) {
                searchAiOriginalCommentModule.LLLJIL(duxTextView);
            }
        }
    }

    public static final void onChanged$13(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Integer num = (Integer) obj;
        C1353810lE0 c1353810lE0 = (C1353810lE0) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(num);
        switch (num.intValue()) {
            case 8:
            case 9:
            case 10:
                c1353810lE0.LIZ(false);
                break;
            default:
                c1353810lE0.getClass();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$130(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ImageView imageView;
        C1033570ctU c1033570ctU;
        ImageView imageView2;
        if (obj != HistoryState.NORMAL && obj != HistoryState.CLEAR) {
            if (obj == HistoryState.DELETE && (c1033570ctU = (C1033570ctU) ((Ref.ObjectRef) aObjectS162S0100000_24.l0).element) != null && (imageView2 = c1033570ctU.LIZIZ) != null) {
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        C1033570ctU c1033570ctU2 = (C1033570ctU) ((Ref.ObjectRef) aObjectS162S0100000_24.l0).element;
        if (c1033570ctU2 == null || (imageView = c1033570ctU2.LIZIZ) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public static final void onChanged$132(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        ArticleBottomCmtBtnPresenter articleBottomCmtBtnPresenter = (ArticleBottomCmtBtnPresenter) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(awemeCommentCount);
        articleBottomCmtBtnPresenter.getClass();
        String str = awemeCommentCount.LIZ;
        C2177108Yc c2177108Yc = articleBottomCmtBtnPresenter.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            articleBottomCmtBtnPresenter.Y(awemeCommentCount.LIZIZ);
        }
    }

    public static final void onChanged$137(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Activity currentActivity;
        if (TextUtils.equals((String) obj, "TEEN_TAB_PROFILE")) {
            C1303600jv1 c1303600jv1 = (C1303600jv1) aObjectS162S0100000_24.l0;
            if (c1303600jv1.getActivity() != null) {
                currentActivity = c1303600jv1.getActivity();
            } else {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (currentActivity != null) {
                LocalTest.get().openTestSetting(currentActivity);
            }
        }
    }

    public static final void onChanged$138(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Activity currentActivity;
        if (TextUtils.equals((String) obj, "TEEN_TAB_PROFILE")) {
            TeenMainPageFragment teenMainPageFragment = (TeenMainPageFragment) aObjectS162S0100000_24.l0;
            if (teenMainPageFragment.getActivity() != null) {
                currentActivity = teenMainPageFragment.getActivity();
            } else {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (currentActivity != null) {
                LocalTest.get().openTestSetting(currentActivity);
            }
        }
    }

    public static final void onChanged$15(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Aweme aweme = ((C1075740dzV) aObjectS162S0100000_24.l0).j;
        if (aweme != null && C21629519e6.LJJJIL(aweme)) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("slides");
            if (fpsMonitorLIZ != null) {
                ((C1075740dzV) aObjectS162S0100000_24.l0).getClass();
                if (C21629519e6.LJJJLZIJ(aweme)) {
                    fpsMonitorLIZ.LIZ(1, "is_story");
                }
                if (C21629519e6.LJJL(aweme)) {
                    fpsMonitorLIZ.LIZ(1, "is_24_story");
                }
            }
        }
    }

    public static final void onChanged$21(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        Aweme aweme = ((C1043180d8z) aObjectS162S0100000_24.l0).b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, awemeCommentCount.LIZ)) {
            ((C1043180d8z) aObjectS162S0100000_24.l0).h2(Long.valueOf(awemeCommentCount.LIZIZ));
        }
    }

    public static final void onChanged$23(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        long jLongValue;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        CommentRoot<?> commentRoot = ((C1043560d9b) aObjectS162S0100000_24.l0).c;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, awemeCommentCount.LIZ)) {
            C1043560d9b c1043560d9b = (C1043560d9b) aObjectS162S0100000_24.l0;
            Long lValueOf = Long.valueOf(awemeCommentCount.LIZIZ);
            TextView textView = c1043560d9b.d;
            if (textView != null) {
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                textView.setText(C0G61.LIZ(C1HGI.LIZ(jLongValue)));
            }
        }
    }

    public static final void onChanged$29(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        Aweme aweme = (Aweme) obj;
        CommentRoot<?> commentRoot = ((CommentListDataFetchHelper) aObjectS162S0100000_24.l0).f;
        String aid = null;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (!TextUtils.equals(str, aid)) {
            ((CommentListDataFetchHelper) aObjectS162S0100000_24.l0).v = true;
        }
    }

    public static final void onChanged$3(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, ((CommentListPresenter) aObjectS162S0100000_24.l0).LJJIJLIJ().getAid())) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, ((CommentListPresenter) aObjectS162S0100000_24.l0).LJJIJLIJ());
            ((CommentListPresenter) aObjectS162S0100000_24.l0).LJJJJ(awemeCommentCount.LIZIZ);
        }
    }

    public static final void onChanged$30(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair pair = (Pair) obj;
        if (((CommentListDataFetchHelper) aObjectS162S0100000_24.l0).s && ((Number) pair.getSecond()).intValue() > 4) {
            if (NetRecoverOptAB.LIZ()) {
                CommentListDataFetchHelper commentListDataFetchHelper = (CommentListDataFetchHelper) aObjectS162S0100000_24.l0;
                commentListDataFetchHelper.LJJIII("retry");
                commentListDataFetchHelper.LJJIIJ();
                NetRecoverOptAB.LIZIZ(true);
                return;
            }
            NetRecoverOptAB.LIZIZ(false);
        }
    }

    public static final void onChanged$33(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair pair = (Pair) obj;
        CommentListScrollModule commentListScrollModule = (CommentListScrollModule) aObjectS162S0100000_24.l0;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        CommentItemViewState commentItemViewState = (CommentItemViewState) pair.getSecond();
        commentListScrollModule.getClass();
        if (commentItemViewState != null) {
            RecyclerView.ViewHolder viewHolderLJJIIZI = commentListScrollModule.LJJIIZI(commentItemViewState.getComment(), true);
            if (viewHolderLJJIIZI instanceof AbstractC1040100d41) {
                ((AbstractC1040100d41) viewHolderLJJIIZI).k2(iIntValue, commentItemViewState);
            }
        }
    }

    public static final void onChanged$34(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair pair = (Pair) obj;
        CommentRVModule commentRVModule = (CommentRVModule) aObjectS162S0100000_24.l0;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        CommentItemViewState commentItemViewState = (CommentItemViewState) pair.getSecond();
        commentRVModule.getClass();
        if (commentItemViewState != null) {
            RecyclerView.ViewHolder viewHolderLIZLLL = commentRVModule.LIZLLL(commentItemViewState.getComment(), true);
            if (viewHolderLIZLLL instanceof AbstractC1040100d41) {
                ((AbstractC1040100d41) viewHolderLIZLLL).k2(iIntValue, commentItemViewState);
            }
        }
    }

    public static final void onChanged$36(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C10XR c10xr;
        if (((Boolean) obj).booleanValue() && (c10xr = ((C1044690dBQ) aObjectS162S0100000_24.l0).LIZ) != null) {
            Intrinsics.checkNotNull(c10xr);
            if (c10xr.isShowing()) {
                C1044690dBQ c1044690dBQ = (C1044690dBQ) aObjectS162S0100000_24.l0;
                C10XR c10xr2 = c1044690dBQ.LIZ;
                if (c10xr2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr2);
                }
                c1044690dBQ.LJ = true;
            }
        }
    }

    public static final void onChanged$4(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, ((FastCommentPresenter) aObjectS162S0100000_24.l0).LJJIJLIJ().getAid())) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, ((FastCommentPresenter) aObjectS162S0100000_24.l0).LJJIJLIJ());
            ((FastCommentPresenter) aObjectS162S0100000_24.l0).LJJJJ(awemeCommentCount.LIZIZ);
        }
    }

    public static final void onChanged$41(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        NextLiveData<C1686330tsK> nextLiveData;
        C1686330tsK value;
        String aid;
        RelatedVideoViewModel relatedVideoViewModel = ((CommentWrapperFragment) aObjectS162S0100000_24.l0).g;
        if (relatedVideoViewModel != null && (nextLiveData = relatedVideoViewModel.d) != null && (value = nextLiveData.getValue()) != null) {
            CommentWrapperFragment commentWrapperFragment = (CommentWrapperFragment) aObjectS162S0100000_24.l0;
            Aweme aweme = value.a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, obj)) {
                commentWrapperFragment.xV(value);
            }
        }
    }

    public static final void onChanged$47(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FragmentActivity activity = (FragmentActivity) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ((C1049420dJ3) ViewModelProviders.of(activity).get("CommentInputAnonymousViewModel", C1049420dJ3.class)).a = false;
        }
    }

    public static final void onChanged$5(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, ((FastCommentPresenter2) aObjectS162S0100000_24.l0).LJJIJLIJ().getAid())) {
            CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, ((FastCommentPresenter2) aObjectS162S0100000_24.l0).LJJIJLIJ());
        }
    }

    public static final void onChanged$50(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String userId;
        FollowStatus followStatus = (FollowStatus) obj;
        InterfaceC1050950dLW interfaceC1050950dLW = ((CommentUserServiceDelegate) aObjectS162S0100000_24.l0).LIZ;
        if (interfaceC1050950dLW != null) {
            if (followStatus != null) {
                userId = followStatus.getUserId();
            } else {
                userId = null;
            }
            interfaceC1050950dLW.LIZIZ(new C1047890dGa(userId, followStatus, null, null, null, CommentUserCallbackType.FOLLOW_STATUS, 188));
        }
    }

    public static final void onChanged$51(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        C19312810aJ c19312810aJ = (C19312810aJ) obj;
        InterfaceC1050950dLW interfaceC1050950dLW = ((CommentUserServiceDelegate) aObjectS162S0100000_24.l0).LIZ;
        if (interfaceC1050950dLW != null) {
            if (c19312810aJ != null) {
                str = c19312810aJ.LIZ;
            } else {
                str = null;
            }
            interfaceC1050950dLW.LIZIZ(new C1047890dGa(str, null, c19312810aJ, null, null, CommentUserCallbackType.FOLLOWER_STATUS, 186));
        }
    }

    public static final void onChanged$52(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        InterfaceC1050950dLW interfaceC1050950dLW = ((CommentUserServiceDelegate) aObjectS162S0100000_24.l0).LIZ;
        if (interfaceC1050950dLW != null) {
            if (c1050920dLT != null) {
                str = c1050920dLT.LIZ;
            } else {
                str = null;
            }
            interfaceC1050950dLW.LIZIZ(new C1047890dGa(str, null, null, c1050920dLT, null, CommentUserCallbackType.USER_BLOCK, 182));
        }
    }

    public static final void onChanged$53(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        C10W7 c10w7 = (C10W7) obj;
        InterfaceC1050950dLW interfaceC1050950dLW = ((CommentUserServiceDelegate) aObjectS162S0100000_24.l0).LIZ;
        if (interfaceC1050950dLW != null) {
            if (c10w7 != null) {
                str = c10w7.LIZ;
            } else {
                str = null;
            }
            interfaceC1050950dLW.LIZIZ(new C1047890dGa(str, null, null, null, c10w7, CommentUserCallbackType.REMARK_NAME, 174));
        }
    }

    public static final void onChanged$56(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Integer num = (Integer) obj;
        Iterator it = ((ArrayList) ((ECCommerceComponent) aObjectS162S0100000_24.l0).j).iterator();
        while (it.hasNext()) {
            InterfaceC1026950cio interfaceC1026950cio = (InterfaceC1026950cio) it.next();
            Intrinsics.checkNotNull(num);
            num.intValue();
            interfaceC1026950cio.LJFF();
        }
    }

    public static final void onChanged$58(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).i.getAdapter() != null) {
            if (num.intValue() != 0) {
                ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).i.stopScroll();
            } else {
                ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).i.LJJI();
            }
        }
    }

    public static final void onChanged$59(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ArrayList<Comment> arrayList;
        ArrayList arrayList2 = (ArrayList) obj;
        if (arrayList2 != null) {
            C1073380dvh c1073380dvh = ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).p;
            if (c1073380dvh != null) {
                arrayList = c1073380dvh.a;
            } else {
                arrayList = null;
            }
            Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.comment.model.Comment>");
            arrayList.addAll(arrayList2);
            C1073380dvh c1073380dvh2 = ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).p;
            Intrinsics.checkNotNull(c1073380dvh2);
            c1073380dvh2.notifyDataSetChanged();
            AutoLooperRecyclerView autoLooperRecyclerView = ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).i;
            autoLooperRecyclerView.c++;
            autoLooperRecyclerView.b = false;
            return;
        }
        ((SearchHotSpotDiscussViewHolder) aObjectS162S0100000_24.l0).i.b = false;
    }

    public static final void onChanged$60(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        User author;
        DuxTextView duxTextView;
        C10W7 c10w7 = (C10W7) obj;
        Aweme aweme = ((C1065390dio) aObjectS162S0100000_24.l0).j;
        String uid = null;
        if (aweme != null) {
            author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            }
        } else {
            author = null;
        }
        if (Intrinsics.areEqual(uid, c10w7.LIZ) && (duxTextView = ((C1065390dio) aObjectS162S0100000_24.l0).n) != null) {
            duxTextView.setText(UserNameUtils.LIZIZ(author, ""));
        }
    }

    public static final void onChanged$62(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        LongPressPanelViewModel longPressPanelViewModel;
        QLiveData<int[]> qLiveData;
        if (((Boolean) obj).booleanValue()) {
            int[] iArr = new int[2];
            View view = ((LPPDanmakuSwitchModule) aObjectS162S0100000_24.l0).getView();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            if (Intrinsics.areEqual(((LPPDanmakuSwitchModule) aObjectS162S0100000_24.l0).LJIL().R, "danmaku") && (longPressPanelViewModel = ((LPPDanmakuSwitchModule) aObjectS162S0100000_24.l0).h) != null && (qLiveData = longPressPanelViewModel.r) != null) {
                qLiveData.postValue(iArr);
            }
        }
    }

    public static final void onChanged$66(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            TimonTransmit.android_view_View_postDelayed(((QPadFeedBottomPresenter) aObjectS162S0100000_24.l0).getView(), new RunnableC1078840e4V(((QPadFeedBottomPresenter) aObjectS162S0100000_24.l0).f), 100L);
            return;
        }
        View view = ((QPadFeedBottomPresenter) aObjectS162S0100000_24.l0).getView();
        final QPadFeedBottomPresenter qPadFeedBottomPresenter = (QPadFeedBottomPresenter) aObjectS162S0100000_24.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e4W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                qPadFeedBottomPresenter.f.invoke();
            }
        });
    }

    public static final void onChanged$67(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            final QPadFeedBottomTempPresenter qPadFeedBottomTempPresenter = (QPadFeedBottomTempPresenter) aObjectS162S0100000_24.l0;
            qPadFeedBottomTempPresenter.f = new Runnable() { // from class: X.0e4b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    qPadFeedBottomTempPresenter.U();
                }
            };
            TimonTransmit.android_view_View_postDelayed(qPadFeedBottomTempPresenter.getView(), ((QPadFeedBottomTempPresenter) aObjectS162S0100000_24.l0).f, 100L);
        } else {
            View view = ((QPadFeedBottomTempPresenter) aObjectS162S0100000_24.l0).getView();
            final QPadFeedBottomTempPresenter qPadFeedBottomTempPresenter2 = (QPadFeedBottomTempPresenter) aObjectS162S0100000_24.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e4c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    qPadFeedBottomTempPresenter2.U();
                }
            });
        }
    }

    public static final void onChanged$68(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C21607219aV c21607219aV = (C21607219aV) aObjectS162S0100000_24.l0;
        c21607219aV.getClass();
        if (!((Boolean) obj).booleanValue()) {
            C1091320eOd.LIZ.LJII(c21607219aV.b.LJIIJ(R.id.x37).LJJIJL(), c21607219aV.a.activity(), c21607219aV.g.getEventType(), c21607219aV.h.getAid());
        }
    }

    public static final void onChanged$7(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        InterfaceC1027440cjb interfaceC1027440cjb;
        if (((Boolean) obj).booleanValue()) {
            C1075750dzW c1075750dzW = (C1075750dzW) aObjectS162S0100000_24.l0;
            c1075750dzW.getClass();
            if (!c1075750dzW.q) {
                c1075750dzW.q = true;
                VideoItemParams videoItemParams = c1075750dzW.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
                if (C21629519e6.LJJJJJ(videoItemParams.getAweme())) {
                    interfaceC1027440cjb = new InterfaceC1027440cjb() { // from class: X.0cja
                        @Override // X.InterfaceC1027440cjb
                        public final void LIZ(VideoItemParams params) {
                            String eventType;
                            SpecialImageStruct specialImageStruct;
                            ProductImagePriceInfo productImagePriceInfo;
                            int adType;
                            AwemeRawAd awemeRawAdLIZIZ;
                            Long creativeId;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Aweme aweme = params.getAweme();
                            if (aweme == null || (eventType = params.getEventType()) == null || (specialImageStruct = aweme.specialImageInfo) == null || (productImagePriceInfo = specialImageStruct.productInfo) == null || C1027220cjF.LIZIZ().canShowShopFeedAnchor(aweme)) {
                                return;
                            }
                            PageFinder pageFinderVia = PageFinder.via(params.fragment);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                            String ecomTuwenType = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
                            if (ecomTuwenType != null) {
                                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_type", ecomTuwenType);
                            }
                            String ecomTuwenGuideInfo = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
                            if (ecomTuwenGuideInfo != null) {
                                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_guide_info", ecomTuwenGuideInfo);
                            }
                            String ecomTuwenPostType = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
                            if (ecomTuwenPostType != null) {
                                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_post_type", ecomTuwenPostType);
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                            eventMapBuilderNewBuilder.appendParam("follow_status", aweme.getFollowStatus());
                            eventMapBuilderNewBuilder.appendParam("commodity_id", productImagePriceInfo.commodityId);
                            eventMapBuilderNewBuilder.appendParam("commodity_type", productImagePriceInfo.commodityType);
                            eventMapBuilderNewBuilder.appendParam("product_id", String.valueOf(productImagePriceInfo.productId));
                            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                                eventMapBuilderNewBuilder.appendParam("cid", String.valueOf(creativeId.longValue()));
                            }
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ2 != null) {
                                adType = awemeRawAdLIZIZ2.getAdType();
                            } else {
                                adType = 0;
                            }
                            eventMapBuilderNewBuilder.appendParam("ad_type", adType);
                            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
                            eventMapBuilderNewBuilder.appendParam("ecom_entrance_form", "video_cart_tag");
                            eventMapBuilderNewBuilder.appendParam("anchor_type", String.valueOf(productImagePriceInfo.anchorType));
                            eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
                            for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams("c70244.d67300", pageFinderVia).entrySet()) {
                                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.feed.util.ProductPhotoLeftTracker", "com.bytedance.ies.ugc.aweme.photos.feed.util.ProductPhotoLeftTracker", "logShowProductEntrance", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/ugc/aweme/ProductImagePriceInfo;Lcom/bytedance/android/btm/api/model/PageFinder;)V", "0");
                        }
                    };
                } else {
                    interfaceC1027440cjb = new InterfaceC1027440cjb() { // from class: X.0cjc
                        @Override // X.InterfaceC1027440cjb
                        public final void LIZ(VideoItemParams params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                        }
                    };
                }
                interfaceC1027440cjb.LIZ(videoItemParams);
                return;
            }
            return;
        }
        C1075750dzW c1075750dzW2 = (C1075750dzW) aObjectS162S0100000_24.l0;
        c1075750dzW2.getClass();
        c1075750dzW2.q = false;
    }

    public static final void onChanged$72(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        LinearLayout mOptionsView;
        if (((Boolean) obj).booleanValue() && ((OptionsDialogV2) aObjectS162S0100000_24.l0).getConfig().LJIIJJI() <= 0 && (mOptionsView = ((OptionsDialogV2) aObjectS162S0100000_24.l0).getMOptionsView()) != null) {
            mOptionsView.setPadding(mOptionsView.getPaddingLeft(), mOptionsView.getPaddingTop(), mOptionsView.getPaddingRight(), DuxUnitExtensionKt.dp2px(95));
        }
    }

    public static final void onChanged$76(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) throws Resources.NotFoundException {
        if (Intrinsics.areEqual(((LiveData) ((RedPacketDetailPanel) aObjectS162S0100000_24.l0).LJJIJ().f10306m.getValue()).getValue(), Boolean.FALSE)) {
            ((RedPacketDetailPanel) aObjectS162S0100000_24.l0).LJJIZ();
        }
    }

    public static final void onChanged$77(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        HotSpotDiscussAdapter mDiscussAdapter;
        ArrayList arrayList = (ArrayList) obj;
        HotSpotDiscussAdapter mDiscussAdapter2 = ((HotSpotDiscussView) aObjectS162S0100000_24.l0).getMDiscussAdapter();
        if (mDiscussAdapter2 != null) {
            mDiscussAdapter2.setData(arrayList);
        }
        HotSpotDiscussAdapter mDiscussAdapter3 = ((HotSpotDiscussView) aObjectS162S0100000_24.l0).getMDiscussAdapter();
        if (mDiscussAdapter3 == null || mDiscussAdapter3.d.size() != 0) {
            ((HotSpotDiscussView) aObjectS162S0100000_24.l0).LJII();
        }
        HotSpotDiscussView hotSpotDiscussView = (HotSpotDiscussView) aObjectS162S0100000_24.l0;
        if (hotSpotDiscussView.s == 1 && (mDiscussAdapter = hotSpotDiscussView.getMDiscussAdapter()) != null) {
            mDiscussAdapter.LLLLL();
        }
    }

    public static final void onChanged$78(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            HotSpotDiscussView hotSpotDiscussView = (HotSpotDiscussView) aObjectS162S0100000_24.l0;
            hotSpotDiscussView.l = true;
            hotSpotDiscussView.getMCommentListView().stopScroll();
        } else {
            if (bool.booleanValue()) {
                return;
            }
            HotSpotDiscussView hotSpotDiscussView2 = (HotSpotDiscussView) aObjectS162S0100000_24.l0;
            if (!hotSpotDiscussView2.l) {
                return;
            }
            hotSpotDiscussView2.l = false;
            hotSpotDiscussView2.LJII();
        }
    }

    public static final void onChanged$80(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        UnreadShareIMReplyPresenter unreadShareIMReplyPresenter = (UnreadShareIMReplyPresenter) aObjectS162S0100000_24.l0;
        VideoItemParams videoItemParams = unreadShareIMReplyPresenter.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-250550670(...)");
        boolean zShouldShow = unreadShareIMReplyPresenter.shouldShow(videoItemParams);
        if (!bool.booleanValue() && !zShouldShow) {
            ((UnreadShareIMReplyPresenter) aObjectS162S0100000_24.l0).unBind();
        }
        if (!bool.booleanValue()) {
            UnreadShareIMReplyPresenter unreadShareIMReplyPresenter2 = (UnreadShareIMReplyPresenter) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(bool);
            unreadShareIMReplyPresenter2.I = bool.booleanValue();
        }
    }

    public static final void onChanged$83(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        IMShareContactsListAdapter iMShareContactsListAdapter;
        Pair pair = (Pair) obj;
        if (pair.getFirst() == ContactChangeReason.REMOVE_ALL) {
            IMShareContactsListAdapter iMShareContactsListAdapter2 = ((IMShareContactListComponent) aObjectS162S0100000_24.l0).LIZJ;
            if (iMShareContactsListAdapter2 != null) {
                iMShareContactsListAdapter2.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (pair.getFirst() != ContactChangeReason.UPDATE_CONTACT_PICKER || (iMShareContactsListAdapter = ((IMShareContactListComponent) aObjectS162S0100000_24.l0).LIZJ) == null) {
            return;
        }
        iMShareContactsListAdapter.notifyDataSetChanged();
    }

    public static final void onChanged$85(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String uid;
        FollowStatus followStatus = (FollowStatus) obj;
        String userId = followStatus.getUserId();
        ProfileVisitorStruct profileVisitorStruct = ((C19436010uB) aObjectS162S0100000_24.l0).q;
        if (profileVisitorStruct != null) {
            uid = profileVisitorStruct.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(userId, uid)) {
            C19436010uB c19436010uB = (C19436010uB) aObjectS162S0100000_24.l0;
            c19436010uB.q2(followStatus.getFollowStatus(), c19436010uB.q);
        }
    }

    public static final void onChanged$96(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658270t94 c1658270t94;
        Pair pair = (Pair) obj;
        Aweme aweme = ((PinchSubtitlePresenter) aObjectS162S0100000_24.l0).h;
        if ((aweme != null && aweme.getAwemeType() == 134 && (c1658270t94 = ((PinchSubtitlePresenter) aObjectS162S0100000_24.l0).b) != null && c1658270t94.LJJIJIL) || ((Number) pair.getSecond()).intValue() != 0) {
            return;
        }
        ((PinchSubtitlePresenter) aObjectS162S0100000_24.l0).k.setVisibility(8);
    }

    public static final void onChanged$97(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        if (C1655760t51.LIZIZ.LIZIZ(((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).h)) {
            C1658410t9I c1658410t9I = ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).f;
            if (c1658410t9I != null && c1658410t9I.Sf0()) {
                return;
            }
            PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = (PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(bool);
            pinchVideoBelowBarPresenter.LJIL(bool.booleanValue());
            return;
        }
        PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter2 = (PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        pinchVideoBelowBarPresenter2.LJIL(bool.booleanValue());
    }

    public static final void onChanged$99(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658410t9I c1658410t9I;
        if (!((Boolean) ((Pair) obj).getSecond()).booleanValue() && ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).LJIILIIL()) {
            PinchVideoBelowBarPresenter pinchVideoBelowBarPresenter = (PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0;
            if (pinchVideoBelowBarPresenter.c != null && (c1658410t9I = pinchVideoBelowBarPresenter.f) != null && c1658410t9I.Eg1()) {
                ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).LJJIFFI();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r1 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObjectS162S0100000_24 r2, java.lang.Object r3) {
        /*
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            java.lang.Object r2 = r2.l0
            X.0e0b r2 = (X.C1076420e0b) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            boolean r1 = r3.booleanValue()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.d
            if (r0 == 0) goto L44
            X.0cfr r3 = r0.feedItemFragment
            if (r3 == 0) goto L44
            if (r1 == 0) goto L47
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r2.g
            if (r0 == 0) goto L26
            X.0t8L r1 = r0.GJ()
            if (r1 == 0) goto L26
            Y.AObjectS162S0100000_24 r0 = r2.n
            r1.LIZJ(r3, r0)
        L26:
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r2.g
            if (r0 == 0) goto L35
            X.0t8L r1 = r0.D31()
            if (r1 == 0) goto L35
            Y.AObjectS162S0100000_24 r0 = r2.n
            r1.LIZJ(r3, r0)
        L35:
            r0 = 1
            r2.o = r0
            r0 = 0
            r2.V(r0)
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r2.g
            if (r0 == 0) goto L43
            r0.ex()
        L43:
            return
        L44:
            if (r1 == 0) goto L65
            goto L35
        L47:
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r2.g
            if (r0 == 0) goto L56
            X.0t8L r1 = r0.GJ()
            if (r1 == 0) goto L56
            Y.AObjectS162S0100000_24 r0 = r2.n
            r1.LJFF(r0)
        L56:
            com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM r0 = r2.g
            if (r0 == 0) goto L65
            X.0t8L r1 = r0.D31()
            if (r1 == 0) goto L65
            Y.AObjectS162S0100000_24 r0 = r2.n
            r1.LJFF(r0)
        L65:
            r2.W()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS162S0100000_24.onChanged$1(Y.AObjectS162S0100000_24, java.lang.Object):void");
    }

    public static final void onChanged$103(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658270t94 c1658270t94;
        Pair pair = (Pair) obj;
        Aweme aweme = ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).h;
        if (aweme != null && aweme.getAwemeType() == 134 && (c1658270t94 = ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).b) != null && c1658270t94.LJJIJIL) {
            return;
        }
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (!C1655760t51.LIZIZ.LIZIZ(((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).h)) {
            return;
        }
        if (iIntValue == 0) {
            ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).LJIJ(false);
        } else {
            if (iIntValue != 3) {
                return;
            }
            ((PinchVideoChapterBarPresenter) aObjectS162S0100000_24.l0).LJIJ(true);
        }
    }

    public static final void onChanged$104(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        Pair pair = (Pair) obj;
        if (C1655760t51.LIZIZ.LIZIZ(((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).h)) {
            if (((Boolean) pair.getFirst()).booleanValue()) {
                PinchVideoScaleRestorePresenter pinchVideoScaleRestorePresenter = (PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0;
                C1658270t94 c1658270t94 = pinchVideoScaleRestorePresenter.b;
                if (c1658270t94 != null && (feedPlayerContext = c1658270t94.LJIILLIIL) != null && feedPlayerContext.LJIJI(pinchVideoScaleRestorePresenter.h)) {
                    ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).LJIIZILJ(false);
                }
                View view = ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).l;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            View view2 = ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).l;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    public static final void onChanged$106(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean boolValueOf;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        boolean z = false;
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(((C1072440duB) aObjectS162S0100000_24.l0).h)) {
            C1072440duB c1072440duB = (C1072440duB) aObjectS162S0100000_24.l0;
            C1658270t94 c1658270t94 = c1072440duB.b;
            if (c1658270t94 != null && (function0 = c1658270t94.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
                z = true;
            }
            c1072440duB.LJIJI(!z);
            return;
        }
        C1658270t94 c1658270t942 = ((C1072440duB) aObjectS162S0100000_24.l0).b;
        if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
        } else {
            boolValueOf = null;
        }
        ((C1072440duB) aObjectS162S0100000_24.l0).LJIJI(!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    public static final void onChanged$107(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        Boolean bool = (Boolean) obj;
        C1072440duB c1072440duB = (C1072440duB) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        c1072440duB.getClass();
        if (bool.booleanValue()) {
            C1658270t94 c1658270t94 = ((C1072440duB) aObjectS162S0100000_24.l0).b;
            boolean zIsPlaying = true;
            if (c1658270t94 == null || (function0 = c1658270t94.LJJIIJZLJL) == null || !function0.invoke().booleanValue()) {
                C1658270t94 c1658270t942 = ((C1072440duB) aObjectS162S0100000_24.l0).b;
                if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    zIsPlaying = iPlayerManagerLJIIJ.isPlaying();
                } else {
                    zIsPlaying = false;
                }
            }
            ((C1072440duB) aObjectS162S0100000_24.l0).LJIJI(zIsPlaying);
        }
    }

    public static final void onChanged$109(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean boolValueOf;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        boolean z = false;
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(((C1072360du3) aObjectS162S0100000_24.l0).h)) {
            C1072360du3 c1072360du3 = (C1072360du3) aObjectS162S0100000_24.l0;
            VideoPinchBar videoPinchBar = c1072360du3.l;
            if (videoPinchBar != null) {
                C1658270t94 c1658270t94 = c1072360du3.b;
                if (c1658270t94 != null && (function0 = c1658270t94.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
                    z = true;
                }
                videoPinchBar.LIZ(!z);
                return;
            }
            return;
        }
        C1658270t94 c1658270t942 = ((C1072360du3) aObjectS162S0100000_24.l0).b;
        if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
        } else {
            boolValueOf = null;
        }
        VideoPinchBar videoPinchBar2 = ((C1072360du3) aObjectS162S0100000_24.l0).l;
        if (videoPinchBar2 == null) {
            return;
        }
        videoPinchBar2.LIZ(!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    public static final void onChanged$11(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        int iDp2px;
        int[] iArr = (int[]) obj;
        MixCardPresenter mixCardPresenter = (MixCardPresenter) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(iArr);
        ViewGroup viewGroupU = mixCardPresenter.U();
        FrameLayout.LayoutParams layoutParams2 = null;
        if (viewGroupU != null) {
            layoutParams = viewGroupU.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            int i = iArr[0];
            int i2 = layoutParams2.leftMargin;
            if (i < 0) {
                i = i2;
            }
            int i3 = iArr[1];
            int i4 = layoutParams2.bottomMargin;
            if (i3 < 0) {
                i3 = i4;
            }
            if (mixCardPresenter.x != null) {
                iDp2px = UnitUtils.dp2px(12.0d);
            } else {
                iDp2px = UnitUtils.dp2px(95.0d);
            }
            layoutParams2.setMargins(i, layoutParams2.topMargin, iDp2px, i3);
        }
        ViewGroup viewGroupU2 = mixCardPresenter.U();
        if (viewGroupU2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupU2, layoutParams2);
        }
        ViewGroup viewGroupU3 = mixCardPresenter.U();
        if (viewGroupU3 != null) {
            viewGroupU3.invalidate();
        }
    }

    public static final void onChanged$110(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        Boolean bool = (Boolean) obj;
        C1072360du3 c1072360du3 = (C1072360du3) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        c1072360du3.getClass();
        if (bool.booleanValue()) {
            C1658270t94 c1658270t94 = ((C1072360du3) aObjectS162S0100000_24.l0).b;
            boolean zIsPlaying = true;
            if (c1658270t94 == null || (function0 = c1658270t94.LJJIIJZLJL) == null || !function0.invoke().booleanValue()) {
                C1658270t94 c1658270t942 = ((C1072360du3) aObjectS162S0100000_24.l0).b;
                if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    zIsPlaying = iPlayerManagerLJIIJ.isPlaying();
                } else {
                    zIsPlaying = false;
                }
            }
            VideoPinchBar videoPinchBar = ((C1072360du3) aObjectS162S0100000_24.l0).l;
            if (videoPinchBar != null) {
                videoPinchBar.LIZ(zIsPlaying);
            }
        }
    }

    public static final void onChanged$112(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        Boolean bool = (Boolean) obj;
        C1072450duC c1072450duC = (C1072450duC) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        c1072450duC.getClass();
        if (bool.booleanValue()) {
            C1658270t94 c1658270t94 = ((C1072450duC) aObjectS162S0100000_24.l0).b;
            boolean zIsPlaying = true;
            if (c1658270t94 == null || (function0 = c1658270t94.LJJIIJZLJL) == null || !function0.invoke().booleanValue()) {
                C1658270t94 c1658270t942 = ((C1072450duC) aObjectS162S0100000_24.l0).b;
                if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    zIsPlaying = iPlayerManagerLJIIJ.isPlaying();
                } else {
                    zIsPlaying = false;
                }
            }
            VideoPinchBar videoPinchBar = ((C1072450duC) aObjectS162S0100000_24.l0).l;
            if (videoPinchBar != null) {
                videoPinchBar.LIZ(zIsPlaying);
            }
            VideoPlayPinchBar videoPlayPinchBar = ((C1072450duC) aObjectS162S0100000_24.l0).n;
            if (videoPlayPinchBar != null) {
                videoPlayPinchBar.LIZ(zIsPlaying);
            }
        }
    }

    public static final void onChanged$114(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean boolValueOf;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        boolean z = false;
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(((C1072380du5) aObjectS162S0100000_24.l0).h)) {
            C1072380du5 c1072380du5 = (C1072380du5) aObjectS162S0100000_24.l0;
            C1658270t94 c1658270t94 = c1072380du5.b;
            if (c1658270t94 != null && (function0 = c1658270t94.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
                z = true;
            }
            c1072380du5.LJIIZILJ(!z);
            return;
        }
        C1658270t94 c1658270t942 = ((C1072380du5) aObjectS162S0100000_24.l0).b;
        if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
        } else {
            boolValueOf = null;
        }
        ((C1072380du5) aObjectS162S0100000_24.l0).LJIIZILJ(!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    public static final void onChanged$115(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        if (((Boolean) obj).booleanValue()) {
            C1658270t94 c1658270t94 = ((C1072380du5) aObjectS162S0100000_24.l0).b;
            boolean zIsPlaying = true;
            if (c1658270t94 == null || (function0 = c1658270t94.LJJIIJZLJL) == null || !function0.invoke().booleanValue()) {
                C1658270t94 c1658270t942 = ((C1072380du5) aObjectS162S0100000_24.l0).b;
                if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    zIsPlaying = iPlayerManagerLJIIJ.isPlaying();
                } else {
                    zIsPlaying = false;
                }
            }
            ((C1072380du5) aObjectS162S0100000_24.l0).LJIIZILJ(zIsPlaying);
        }
    }

    public static final void onChanged$116(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        Aweme aweme = ((C1072380du5) aObjectS162S0100000_24.l0).h;
        String strRu = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(str, aid) && ((C1072380du5) aObjectS162S0100000_24.l0).l.getVisibility() == 0) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                C1658410t9I c1658410t9I = ((C1072380du5) aObjectS162S0100000_24.l0).f;
                if (c1658410t9I != null) {
                    strRu = c1658410t9I.Ru();
                }
                if (C1020003s3.LIZ(strRu, "click")) {
                    ((C1072380du5) aObjectS162S0100000_24.l0).LJIIZILJ(false);
                    return;
                }
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            C1072380du5 c1072380du5 = (C1072380du5) aObjectS162S0100000_24.l0;
            if (c1072380du5.w) {
                return;
            }
            c1072380du5.LJIIZILJ(true);
        }
    }

    public static final void onChanged$118(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        String aid2;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Aweme aweme;
        Aweme aweme2 = (Aweme) obj;
        Boolean boolValueOf = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        C1658270t94 c1658270t94 = ((C1072570duO) aObjectS162S0100000_24.l0).b;
        if (c1658270t94 != null && (aweme = c1658270t94.LJII) != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            C1658270t94 c1658270t942 = ((C1072570duO) aObjectS162S0100000_24.l0).b;
            if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ((C1072570duO) aObjectS162S0100000_24.l0).getClass();
                ((C1072570duO) aObjectS162S0100000_24.l0).getClass();
            }
        }
    }

    public static final void onChanged$122(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        float fFloatValue;
        Triple triple = (Triple) obj;
        Aweme aweme = ((PinchSpeedView) aObjectS162S0100000_24.l0).f;
        if (aweme != null) {
            if (triple == null || (Intrinsics.areEqual(aweme.getAid(), triple.getFirst()) && Intrinsics.areEqual(((PinchSpeedView) aObjectS162S0100000_24.l0).e, triple.getSecond()))) {
                List<Float> list = ((PinchSpeedView) aObjectS162S0100000_24.l0).b;
                if (triple != null) {
                    fFloatValue = ((Number) triple.getThird()).floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                int iIndexOf = list.indexOf(Float.valueOf(fFloatValue));
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                PinchSpeedView pinchSpeedView = (PinchSpeedView) aObjectS162S0100000_24.l0;
                int i = pinchSpeedView.d;
                if (i >= 0 && i < pinchSpeedView.b.size()) {
                    PinchSpeedView pinchSpeedView2 = (PinchSpeedView) aObjectS162S0100000_24.l0;
                    pinchSpeedView2.d = iIndexOf;
                    pinchSpeedView2.setImageResource(pinchSpeedView2.getDrawableResourceId());
                    return;
                }
                ((PinchSpeedView) aObjectS162S0100000_24.l0).setVisibility(8);
            }
        }
    }

    public static final void onChanged$123(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        String str;
        Pair pair = (Pair) obj;
        String str2 = (String) pair.getFirst();
        Aweme aweme = ((SlidesPinchBar) aObjectS162S0100000_24.l0).c;
        String strRu = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(str2, aid) && ((SlidesPinchBar) aObjectS162S0100000_24.l0).getVisibility() == 0) {
            IPinchViewModel iPinchViewModel = ((SlidesPinchBar) aObjectS162S0100000_24.l0).f;
            if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                str = "click_picture";
            } else {
                str = "other";
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                IPinchViewModel iPinchViewModel2 = ((SlidesPinchBar) aObjectS162S0100000_24.l0).f;
                if (iPinchViewModel2 != null) {
                    strRu = iPinchViewModel2.Ru();
                }
                if (C1020003s3.LIZ(strRu, "click")) {
                    ((SlidesPinchBar) aObjectS162S0100000_24.l0).LJFF(Boolean.FALSE, str);
                    return;
                }
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            SlidesPinchBar slidesPinchBar = (SlidesPinchBar) aObjectS162S0100000_24.l0;
            if (slidesPinchBar.j) {
                return;
            }
            slidesPinchBar.LJFF(Boolean.TRUE, str);
        }
    }

    public static final void onChanged$125(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        InterfaceC1658360t9D pinchItemViewModel;
        Triple triple = (Triple) obj;
        if (triple.getFirst() == null) {
            ((VideoPinchUtil) aObjectS162S0100000_24.l0).LJJIIJZLJL((String) triple.getSecond());
            return;
        }
        if (((Boolean) triple.getThird()).booleanValue()) {
            C1658270t94 c1658270t94 = ((VideoPinchUtil) aObjectS162S0100000_24.l0).c;
            if (c1658270t94 == null || (interfaceC1659530tB6 = c1658270t94.LJIIZILJ) == null || (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) == null || (videoItemParams = currentViewHolderP.getVideoItemParams()) == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (pinchItemViewModel = FeedPinchService.INSTANCE.getPinchItemViewModel(c1025120cfr)) == null) {
                return;
            }
            pinchItemViewModel.MP0((String) triple.getSecond());
            return;
        }
        C1658270t94 c1658270t942 = ((VideoPinchUtil) aObjectS162S0100000_24.l0).c;
        if (c1658270t942 != null && (aweme = c1658270t942.LJII) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, triple.getFirst())) {
            return;
        }
        ((VideoPinchUtil) aObjectS162S0100000_24.l0).LJJIIJZLJL((String) triple.getSecond());
    }

    public static final void onChanged$128(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        String str = awemeCommentCount.LIZ;
        if (str != null && str.length() != 0) {
            Aweme aweme = ((AiOriginalCmtBtnPresenter) aObjectS162S0100000_24.l0).e;
            Aweme aweme2 = null;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            if (Intrinsics.areEqual(str, aweme.getAid())) {
                Aweme aweme3 = ((AiOriginalCmtBtnPresenter) aObjectS162S0100000_24.l0).e;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                } else {
                    aweme2 = aweme3;
                }
                CommonUtilsKt.LJJIIZI(awemeCommentCount.LIZIZ, aweme2);
                ((AiOriginalCmtBtnPresenter) aObjectS162S0100000_24.l0).LIZIZ(awemeCommentCount.LIZIZ);
            }
        }
    }

    public static final void onChanged$14(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Aweme aweme;
        C1075890dzk c1075890dzk = (C1075890dzk) obj;
        if (c1075890dzk != null && (aweme = ((C1075740dzV) aObjectS162S0100000_24.l0).j) != null && Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_selected")) {
            FpsMonitorFactory.Companion.getClass();
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ("story_viewpager");
            if (fpsMonitorLIZ != null) {
                ((C1075740dzV) aObjectS162S0100000_24.l0).getClass();
                if (C21629519e6.LJJJLZIJ(aweme)) {
                    fpsMonitorLIZ.LIZ(1, "is_story");
                }
                if (C21629519e6.LJJL(aweme)) {
                    fpsMonitorLIZ.LIZ(1, "is_24_story");
                }
            }
        }
    }

    public static final void onChanged$32(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Context context;
        Integer commentFoldTipsStatus;
        Pair pair = (Pair) obj;
        CommentFoldTipsStruct commentFoldTipsStruct = (CommentFoldTipsStruct) pair.getFirst();
        if (commentFoldTipsStruct != null && (commentFoldTipsStatus = commentFoldTipsStruct.getCommentFoldTipsStatus()) != null && commentFoldTipsStatus.intValue() == 1) {
            boolean z = C1044770dBY.LIZ;
            C1044770dBY.LJI(((CommentListDataFetchHelper) aObjectS162S0100000_24.l0).LJIILL(), ((CommentListDataFetchHelper) aObjectS162S0100000_24.l0).d.F);
        }
        ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(pair, (Pair<CommentFoldTipsStruct, ? extends InterfaceC1043230d94>) aObjectS162S0100000_24.l0, (CommentListDataFetchHelper) 25);
        CommentListDataFetchHelper commentListDataFetchHelper = (CommentListDataFetchHelper) aObjectS162S0100000_24.l0;
        commentListDataFetchHelper.getClass();
        if (!AccountProxyService.userService().isLogin()) {
            Fragment fragment = commentListDataFetchHelper.b;
            if (fragment != null) {
                context = fragment.getContext();
            } else {
                context = null;
            }
            C1052960dOl.LJIIIIZZ(context, "comment_fold_msg", commentListDataFetchHelper.LJIIL(), new ALambdaS855S0100000_24(aLambdaS549S0200000_24, 282));
            return;
        }
        aLambdaS549S0200000_24.invoke();
    }

    public static final void onChanged$39(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1055130dSG c1055130dSGYd;
        C1055130dSG c1055130dSGYd2;
        C1055130dSG c1055130dSGYd3;
        ((LinkedHashMap) ((QuickEmojiCommentModule) aObjectS162S0100000_24.l0).s).clear();
        InterfaceC1049520dJD interfaceC1049520dJD = ((QuickEmojiCommentModule) aObjectS162S0100000_24.l0).e.B;
        if (interfaceC1049520dJD != null && (c1055130dSGYd3 = interfaceC1049520dJD.yd()) != null) {
            c1055130dSGYd3.K = null;
        }
        InterfaceC1049520dJD interfaceC1049520dJD2 = ((QuickEmojiCommentModule) aObjectS162S0100000_24.l0).e.B;
        if (interfaceC1049520dJD2 != null && (c1055130dSGYd2 = interfaceC1049520dJD2.yd()) != null) {
            c1055130dSGYd2.L = null;
        }
        InterfaceC1049520dJD interfaceC1049520dJD3 = ((QuickEmojiCommentModule) aObjectS162S0100000_24.l0).e.B;
        if (interfaceC1049520dJD3 != null && (c1055130dSGYd = interfaceC1049520dJD3.yd()) != null) {
            c1055130dSGYd.M = null;
        }
    }

    public static final void onChanged$45(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Integer numValueOf;
        final C1053400dPT c1053400dPT = (C1053400dPT) obj;
        if (c1053400dPT != null) {
            Fragment fragment = ((C1053370dPQ) aObjectS162S0100000_24.l0).LIZ;
            if (fragment != null) {
                numValueOf = Integer.valueOf(fragment.hashCode());
            } else {
                numValueOf = null;
            }
            if (Intrinsics.areEqual((Object) null, numValueOf)) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("key_risk_info", null);
                if (C1044770dBY.LIZ) {
                    C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
                    C1053370dPQ c1053370dPQ = (C1053370dPQ) aObjectS162S0100000_24.l0;
                    LifecycleOwner lifecycleOwner = c1053370dPQ.LIZ;
                    if (lifecycleOwner == null) {
                        lifecycleOwner = c1053370dPQ.LIZIZ;
                    }
                    c1041130d5g.getClass();
                    InterfaceC1044830dBe interfaceC1044830dBeLIZ = C1041130d5g.LIZ(lifecycleOwner);
                    if (interfaceC1044830dBeLIZ != null) {
                        interfaceC1044830dBeLIZ.Vu0(null);
                    }
                }
                ((C1053370dPQ) aObjectS162S0100000_24.l0).LIZJ.getClass();
                C05EM c05em = PublishRiskCheckBottomSheetDialogFragment.Companion;
                FragmentManager supportFragmentManager = ((C1053370dPQ) aObjectS162S0100000_24.l0).LIZIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                final C1053370dPQ c1053370dPQ2 = (C1053370dPQ) aObjectS162S0100000_24.l0;
                C05EP c05ep = new C05EP() { // from class: X.0dPR
                    @Override // X.C05EP
                    public final void LIZ() {
                        C1053370dPQ c1053370dPQ3 = c1053370dPQ2;
                        c1053400dPT.getClass();
                        c1053370dPQ3.getClass();
                        C1053370dPQ c1053370dPQ4 = c1053370dPQ2;
                        c1053400dPT.getClass();
                        c1053370dPQ4.getClass();
                        C1054440dR9.LJI("reedit");
                    }

                    @Override // X.C05EP
                    public final void LIZIZ(boolean z) {
                        String str;
                        C1053370dPQ c1053370dPQ3 = c1053370dPQ2;
                        c1053400dPT.getClass();
                        c1053370dPQ3.getClass();
                        C1053370dPQ c1053370dPQ4 = c1053370dPQ2;
                        c1053400dPT.getClass();
                        c1053370dPQ4.getClass();
                        if (z) {
                            str = "still_send";
                        } else {
                            str = "space";
                        }
                        C1054440dR9.LJI(str);
                    }

                    @Override // X.C05EP
                    public final void onDismiss(boolean z) {
                        if (!z) {
                            C1053370dPQ c1053370dPQ3 = c1053370dPQ2;
                            c1053400dPT.getClass();
                            c1053370dPQ3.getClass();
                            C1053370dPQ c1053370dPQ4 = c1053370dPQ2;
                            c1053400dPT.getClass();
                            c1053370dPQ4.getClass();
                            C1054440dR9.LJI("space");
                        }
                    }
                };
                c05em.getClass();
                C05EM.LIZ(supportFragmentManager, bundle, c05ep);
            }
        }
    }

    public static final void onChanged$54(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        CommentEffectEgg commentEffectEgg = (CommentEffectEgg) obj;
        InterfaceC1065840djX interfaceC1065840djX = ((CommentLynxEasterEggViewDelegate) aObjectS162S0100000_24.l0).l;
        if (interfaceC1065840djX != null && interfaceC1065840djX.isShowing() && commentEffectEgg != null) {
            ((CommentLynxEasterEggViewDelegate) aObjectS162S0100000_24.l0).f = commentEffectEgg;
            InterfaceC1065860djZ interfaceC1065860djZ = CommentBubbleManager.LIZIZ;
            if (interfaceC1065860djZ != null) {
                CommentBubbleManager.LIZ = false;
                Intrinsics.checkNotNull(interfaceC1065860djZ);
                CommentBubbleManager.LIZJ(interfaceC1065860djZ);
            }
            final CommentLynxEasterEggViewDelegate bubbleView = (CommentLynxEasterEggViewDelegate) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNullParameter(bubbleView, "bubbleView");
            CommentBubbleManager.LIZLLL.put(bubbleView, new InterfaceC1065850djY() { // from class: X.0djW
                @Override // X.InterfaceC1065850djY
                public final void LIZ() {
                    CommentBubbleManager.LIZ = true;
                }

                @Override // X.InterfaceC1065850djY
                public final void LIZIZ() {
                    CommentBubbleManager.LIZLLL.remove(bubbleView);
                    Disposable disposable = CommentBubbleManager.LJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    CommentBubbleManager.LJ = null;
                    CommentBubbleManager.LIZ = false;
                    if (!CommentBubbleManager.LIZ) {
                        CommentBubbleManager.LIZLLL(CommentBubbleManager.LIZJ.poll());
                    }
                }
            });
            if (CommentBubbleManager.LIZ) {
                CommentBubbleManager.LIZJ.offer(bubbleView);
            } else {
                CommentBubbleManager.LIZLLL(bubbleView);
            }
        }
    }

    public static final void onChanged$57(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        ((C1665330tKS) aObjectS162S0100000_24.l0).c = ((Boolean) ((Triple) obj).getSecond()).booleanValue();
        C1665330tKS c1665330tKS = (C1665330tKS) aObjectS162S0100000_24.l0;
        if (c1665330tKS.c) {
            C1665340tKT c1665340tKT = c1665330tKS.k;
            if (c1665340tKT != null && (aweme = c1665340tKT.a) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            int i = ((C1665330tKS) aObjectS162S0100000_24.l0).h;
            C19818112Zc c19818112ZcLIZIZ = C1573830qws.LIZIZ(awemeRawAdLIZIZ, "pinch");
            c19818112ZcLIZIZ.LIZLLL("image", "refer");
            c19818112ZcLIZIZ.LIZJ(Integer.valueOf(i), "image_list");
            c19818112ZcLIZIZ.LJIIIZ();
        }
    }

    public static final void onChanged$61(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        List<FamiliarFeed> items;
        User author;
        String uid;
        User author2;
        C10W7 c10w7 = (C10W7) obj;
        String str = c10w7.LIZ;
        if (str != null && (interfaceC986203mbLIZIZ = ((C1067390dm2) aObjectS162S0100000_24.l0).b.LIZIZ()) != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : items) {
                Aweme aweme = ((BaseFlowFeed) obj2).getAweme();
                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, str)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                    author.setRemarkName(c10w7.LIZJ);
                }
            }
        }
    }

    public static final void onChanged$69(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        final Aweme awemeLJJIJLIJ = ((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            if (((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).LJJJZ(awemeLJJIJLIJ)) {
                ((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).LJJJJLL("observeLongDescShow: shouldSkipLayoutMarginChange return");
                return;
            }
            if (!C818070VwI.LIZ(((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).LJJIZ())) {
                ((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).LJJJJLL("observeLongDescShow: !isMarqueeHide return");
                return;
            }
            FeedItemBottomAbovePresenter feedItemBottomAbovePresenter = (FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(bool);
            feedItemBottomAbovePresenter.f10036t = bool.booleanValue();
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                final FeedItemBottomAbovePresenter feedItemBottomAbovePresenter2 = (FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0;
                feedItemBottomAbovePresenter2.u = new Runnable() { // from class: X.0e4g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedItemBottomAbovePresenter feedItemBottomAbovePresenter3 = feedItemBottomAbovePresenter2;
                        feedItemBottomAbovePresenter3.LJJJJLI(awemeLJJIJLIJ, feedItemBottomAbovePresenter3.f10036t);
                    }
                };
                TimonTransmit.android_view_View_postDelayed(feedItemBottomAbovePresenter2.getView(), ((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).u, 100L);
            } else {
                View view = ((FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0).getView();
                final FeedItemBottomAbovePresenter feedItemBottomAbovePresenter3 = (FeedItemBottomAbovePresenter) aObjectS162S0100000_24.l0;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0e4h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedItemBottomAbovePresenter feedItemBottomAbovePresenter4 = feedItemBottomAbovePresenter3;
                        feedItemBottomAbovePresenter4.LJJJJLI(awemeLJJIJLIJ, feedItemBottomAbovePresenter4.f10036t);
                    }
                });
            }
        }
    }

    public static final void onChanged$75(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1083060eBJ c1083060eBJ;
        List<? extends IMContact> list = (List) obj;
        if (((ShareWithImDialog) aObjectS162S0100000_24.l0).headerView == null && list.isEmpty()) {
            ((ShareWithImDialog) aObjectS162S0100000_24.l0).cancel("direct_exit");
            return;
        }
        ((ShareWithImDialog) aObjectS162S0100000_24.l0).fetchActiveStatus(list);
        ArrayList arrayList = new ArrayList();
        ShareWithImDialog shareWithImDialog = (ShareWithImDialog) aObjectS162S0100000_24.l0;
        Context context = shareWithImDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Pair<String, String> pairLJFF = C1390260mAn.LJFF(context, null);
        if (pairLJFF != null && (c1083060eBJ = shareWithImDialog.shareWithImAdapter) != null) {
            final Context context2 = shareWithImDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FrameLayout frameLayout = new FrameLayout(pairLJFF, context2) { // from class: X.03wl
                public Map<Integer, View> a;

                public final View LIZ() {
                    if (this.a == null) {
                        this.a = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.eq8));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eq8);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            this.a.put(Integer.valueOf(R.id.eq8), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            return null;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.shareim.hol.NoticeHeaderView", "com_ss_android_ugc_aweme_feed_ui_shareim_holder_NoticeHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, null, 0);
                    Intrinsics.checkNotNullParameter(pairLJFF, "noticeStr");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.a = new LinkedHashMap();
                    View.inflate(context2, R.layout.__res_0x7f0d08ba, this);
                    ((CollapsibleTextView) LIZ()).setSuffixText((String) pairLJFF.getSecond());
                    ((TextView) LIZ()).setText((CharSequence) pairLJFF.getFirst());
                    ViewGroup.LayoutParams layoutParams = LIZ().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(context2, 12.0f);
                    marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context2, 8.0f);
                    marginLayoutParams.topMargin = 0;
                }
            };
            ((ArrayList) c1083060eBJ.a).add(frameLayout);
            boolean z = frameLayout instanceof C1064203zB;
        }
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
        C0K4B shareWithImModel = shareWithImDialog.getShareWithImModel();
        if (shareWithImModel != null && shareWithImModel.a) {
            arrayList.add(new FakeMoreFriendIMContact());
        }
        ShareWithImDialog shareWithImDialog2 = (ShareWithImDialog) aObjectS162S0100000_24.l0;
        C1083060eBJ c1083060eBJ2 = shareWithImDialog2.shareWithImAdapter;
        if (c1083060eBJ2 != null) {
            c1083060eBJ2.b = arrayList;
        }
        shareWithImDialog2.expandLayout();
    }

    public static final void onChanged$8(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            TextView textView = ((C1075750dzW) aObjectS162S0100000_24.l0).o;
            if (textView != null) {
                textView.setVisibility(8);
            }
            int screenWidth = ((UIUtils.getScreenWidth(((C1075750dzW) aObjectS162S0100000_24.l0).a) - DimensUtilKt.LIZ(12)) - DimensUtilKt.LIZ(94)) - DimensUtilKt.LIZ(1);
            TextView textView2 = ((C1075750dzW) aObjectS162S0100000_24.l0).n;
            if (textView2 != null) {
                textView2.setMaxWidth(screenWidth);
            }
        }
    }

    public static final void onChanged$81(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        View view;
        Integer num = (Integer) obj;
        if (num != null) {
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aObjectS162S0100000_24.l0;
            num.intValue();
            TextView textView = commentSharePanelHorSharePanelViewHolder.LIZLLL;
            if (textView != null && commentSharePanelHorSharePanelViewHolder.LJIIIZ != null && commentSharePanelHorSharePanelViewHolder.LJIIL != null && commentSharePanelHorSharePanelViewHolder.LJII != null) {
                Intrinsics.checkNotNull(textView);
                TextView textView2 = commentSharePanelHorSharePanelViewHolder.LJIIIZ;
                Intrinsics.checkNotNull(textView2);
                ImageView imageView = commentSharePanelHorSharePanelViewHolder.LJII;
                Intrinsics.checkNotNull(imageView);
                IMContact iMContact = commentSharePanelHorSharePanelViewHolder.LJIIL;
                Intrinsics.checkNotNull(iMContact);
                commentSharePanelHorSharePanelViewHolder.LJIIIIZZ(textView2, imageView, iMContact);
                ImageView imageView2 = commentSharePanelHorSharePanelViewHolder.LJI;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                ImageView imageView3 = commentSharePanelHorSharePanelViewHolder.LJI;
                Object parent = null;
                if (imageView3 != null) {
                    parent = imageView3.getParent();
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    view.setVisibility(8);
                }
                ImageView imageView4 = commentSharePanelHorSharePanelViewHolder.LJ;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$87(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        User author;
        Aweme aweme = ((Story2FeedDiggListPresenter) aObjectS162S0100000_24.l0).j;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            Story2FeedDiggListPresenter story2FeedDiggListPresenter = (Story2FeedDiggListPresenter) aObjectS162S0100000_24.l0;
            for (C1060110daI c1060110daI : story2FeedDiggListPresenter.n) {
                if (Intrinsics.areEqual(c1060110daI.LIZ, author.getUid()) && !Intrinsics.areEqual(c1060110daI.LIZLLL, UserNameUtils.LIZIZ(author, ""))) {
                    c1060110daI.LIZLLL = UserNameUtils.LIZIZ(author, "");
                    story2FeedDiggListPresenter.X();
                }
            }
        }
    }

    public static final void onChanged$88(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() && ((OSeekbarPresenter) aObjectS162S0100000_24.l0).getView().getVisibility() != 0) {
            ViewExtensionsKt.LJIIIIZZ(((OSeekbarPresenter) aObjectS162S0100000_24.l0).getView());
        } else {
            if (bool.booleanValue() || ((OSeekbarPresenter) aObjectS162S0100000_24.l0).getView().getVisibility() != 0) {
                return;
            }
            ViewExtensionsKt.makeGone(((OSeekbarPresenter) aObjectS162S0100000_24.l0).getView());
        }
    }

    public static final void onChanged$89(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            C1664560tJD.LIZ.LIZ = !((PinchComponent) aObjectS162S0100000_24.l0).a.feedPlayerContext().LJIJJLI(((PinchComponent) aObjectS162S0100000_24.l0).getCurrentAweme()) ? 1 : 0;
            ((PinchComponent) aObjectS162S0100000_24.l0).a.feedPlayerContext().LJIILL(aweme, true);
            MobClickHelper.onEvent(((PinchComponent) aObjectS162S0100000_24.l0).getContext(), "click", UGCMonitor.TYPE_VIDEO, aweme.getAid(), 0L);
        }
    }

    public static final void onChanged$91(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (C1655760t51.LIZIZ.LIZIZ(((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).h)) {
                C1658410t9I c1658410t9I = ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).f;
                if (c1658410t9I != null && c1658410t9I.Sf0()) {
                    ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(8);
                    ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).q = false;
                    return;
                } else {
                    ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(0);
                    ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).LJI();
                    return;
                }
            }
            ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(0);
            ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).LJI();
            return;
        }
        ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(8);
        ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).q = false;
    }

    public static final void onChanged$98(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658270t94 c1658270t94;
        Pair pair = (Pair) obj;
        Aweme aweme = ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).h;
        if (aweme != null && aweme.getAwemeType() == 134 && (c1658270t94 = ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).b) != null && c1658270t94.LJJIJIL) {
            return;
        }
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (!C1655760t51.LIZIZ.LIZIZ(((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).h)) {
            return;
        }
        if (iIntValue == 0) {
            ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).LJIL(false);
        } else {
            if (iIntValue != 3) {
                return;
            }
            ((PinchVideoBelowBarPresenter) aObjectS162S0100000_24.l0).LJIL(true);
        }
    }

    public static final void onChanged$105(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        C1658270t94 c1658270t94 = ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).b;
        String strRu = null;
        if (c1658270t94 != null && (aweme = c1658270t94.LJII) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(str, aid)) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                C1658410t9I c1658410t9I = ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).f;
                if (c1658410t9I != null) {
                    strRu = c1658410t9I.Ru();
                }
                if (C1020003s3.LIZ(strRu, "click")) {
                    ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).LJIIZILJ(false);
                    return;
                }
            }
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                PinchVideoScaleRestorePresenter pinchVideoScaleRestorePresenter = (PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0;
                if (!pinchVideoScaleRestorePresenter.p) {
                    pinchVideoScaleRestorePresenter.LJIIZILJ(true);
                    return;
                }
            }
            if (!BugFixConfig.LIZ() || !C0QX3.LIZ(((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).e) || !((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            ((PinchVideoScaleRestorePresenter) aObjectS162S0100000_24.l0).LJIIZILJ(false);
        }
    }

    public static final void onChanged$108(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        PinchPlayPauseView pinchPlayPauseView;
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        Aweme aweme = ((C1072440duB) aObjectS162S0100000_24.l0).h;
        String strRu = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(str, aid) && (pinchPlayPauseView = ((C1072440duB) aObjectS162S0100000_24.l0).p) != null && pinchPlayPauseView.getVisibility() == 0) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                C1658410t9I c1658410t9I = ((C1072440duB) aObjectS162S0100000_24.l0).f;
                if (c1658410t9I != null) {
                    strRu = c1658410t9I.Ru();
                }
                if (C1020003s3.LIZ(strRu, "click")) {
                    ((C1072440duB) aObjectS162S0100000_24.l0).LJIJI(false);
                    return;
                }
            }
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                C1072440duB c1072440duB = (C1072440duB) aObjectS162S0100000_24.l0;
                if (!c1072440duB.q) {
                    c1072440duB.LJIJI(true);
                    return;
                }
            }
            if (!BugFixConfig.LIZ() || !C0QX3.LIZ(((C1072440duB) aObjectS162S0100000_24.l0).e) || !((Boolean) pair.getSecond()).booleanValue()) {
                return;
            }
            ((C1072440duB) aObjectS162S0100000_24.l0).LJIJI(false);
        }
    }

    public static final void onChanged$111(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Boolean boolValueOf;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Function0<Boolean> function0;
        boolean z;
        Function0<Boolean> function02;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        boolean z2 = false;
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJ(((C1072450duC) aObjectS162S0100000_24.l0).h)) {
            C1072450duC c1072450duC = (C1072450duC) aObjectS162S0100000_24.l0;
            VideoPinchBar videoPinchBar = c1072450duC.l;
            if (videoPinchBar != null) {
                C1658270t94 c1658270t94 = c1072450duC.b;
                if (c1658270t94 != null && (function02 = c1658270t94.LJJIIJZLJL) != null && function02.invoke().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                videoPinchBar.LIZ(!z);
            }
            C1072450duC c1072450duC2 = (C1072450duC) aObjectS162S0100000_24.l0;
            VideoPlayPinchBar videoPlayPinchBar = c1072450duC2.n;
            if (videoPlayPinchBar != null) {
                C1658270t94 c1658270t942 = c1072450duC2.b;
                if (c1658270t942 != null && (function0 = c1658270t942.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
                    z2 = true;
                }
                videoPlayPinchBar.LIZ(!z2);
                return;
            }
            return;
        }
        C1658270t94 c1658270t943 = ((C1072450duC) aObjectS162S0100000_24.l0).b;
        if (c1658270t943 != null && (feedPlayerContext = c1658270t943.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
        } else {
            boolValueOf = null;
        }
        VideoPinchBar videoPinchBar2 = ((C1072450duC) aObjectS162S0100000_24.l0).l;
        if (videoPinchBar2 != null) {
            videoPinchBar2.LIZ(!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
        }
        VideoPlayPinchBar videoPlayPinchBar2 = ((C1072450duC) aObjectS162S0100000_24.l0).n;
        if (videoPlayPinchBar2 == null) {
            return;
        }
        videoPlayPinchBar2.LIZ(!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    public static final void onChanged$131(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        HistoryState historyState = (HistoryState) obj;
        if (historyState != null) {
            int i = C1033220csv.LIZ[historyState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    RecyclerView recyclerView = ((C1059880dZv) aObjectS162S0100000_24.l0).f;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(8);
                    }
                    ImageView imageView = ((C1059880dZv) aObjectS162S0100000_24.l0).c;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    DmtTextView dmtTextView = ((C1059880dZv) aObjectS162S0100000_24.l0).d;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    DuxButton duxButton = ((C1059880dZv) aObjectS162S0100000_24.l0).e;
                    if (duxButton != null) {
                        duxButton.setVisibility(8);
                    }
                    DmtStatusView dmtStatusView = ((C1059880dZv) aObjectS162S0100000_24.l0).g;
                    if (dmtStatusView != null) {
                        dmtStatusView.showError();
                        return;
                    }
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = ((C1059880dZv) aObjectS162S0100000_24.l0).f;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
            ImageView imageView2 = ((C1059880dZv) aObjectS162S0100000_24.l0).c;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            DmtTextView dmtTextView2 = ((C1059880dZv) aObjectS162S0100000_24.l0).d;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            DuxButton duxButton2 = ((C1059880dZv) aObjectS162S0100000_24.l0).e;
            if (duxButton2 != null) {
                duxButton2.setVisibility(8);
            }
            DmtStatusView dmtStatusView2 = ((C1059880dZv) aObjectS162S0100000_24.l0).g;
            if (dmtStatusView2 == null) {
                return;
            }
            dmtStatusView2.showEmpty();
        }
    }

    public static final void onChanged$133(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Pair pair = (Pair) obj;
        int i = -1;
        int i2 = 0;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            Iterator<InterfaceC1083380eBp> it = ((SocialActionsPanelController) aObjectS162S0100000_24.l0).panelItems.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next() instanceof C1083550eC6) {
                    i = i3;
                    break;
                }
                i3++;
            }
            ((SocialActionsPanelController) aObjectS162S0100000_24.l0).components.LIZLLL.LJ(new C1083460eBx(((Number) pair.getSecond()).floatValue()), i + 1);
            ((SocialActionsPanelController) aObjectS162S0100000_24.l0).dialogCallback.onSpeedPlayItemChanged(0);
            return;
        }
        Iterator<InterfaceC1083380eBp> it2 = ((SocialActionsPanelController) aObjectS162S0100000_24.l0).panelItems.iterator();
        while (it2.hasNext()) {
            if (it2.next() instanceof C1083460eBx) {
                if (i2 == -1) {
                    return;
                }
                ((SocialActionsPanelController) aObjectS162S0100000_24.l0).components.LIZLLL.LIZIZ(i2);
                ((SocialActionsPanelController) aObjectS162S0100000_24.l0).dialogCallback.onSpeedPlayItemChanged(1);
                return;
            }
            i2++;
        }
    }

    public static final void onChanged$22(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String vid;
        AudioCommentPlayStateModel audioCommentPlayStateModel = (AudioCommentPlayStateModel) obj;
        Comment commentLIZ = audioCommentPlayStateModel.LIZ();
        if (commentLIZ != null) {
            CommentAudioStruct commentAudio = commentLIZ.getCommentAudio();
            if (commentAudio != null) {
                vid = commentAudio.getVid();
            } else {
                vid = null;
            }
            if (!TextUtils.equals(vid, ((ExposedVHAudioComponent) aObjectS162S0100000_24.l0).LJ)) {
                return;
            }
        }
        ExposedVHAudioComponent exposedVHAudioComponent = (ExposedVHAudioComponent) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(audioCommentPlayStateModel);
        exposedVHAudioComponent.getClass();
        int iLJ = audioCommentPlayStateModel.LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ != 2) {
                    return;
                }
                if (!exposedVHAudioComponent.LIZLLL().LJII() && !exposedVHAudioComponent.LIZLLL().LJI()) {
                    return;
                }
                exposedVHAudioComponent.LIZJ(audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false);
                C1063530dfo.LIZLLL(exposedVHAudioComponent.LJIIJ);
                return;
            }
            if (exposedVHAudioComponent.LIZLLL().LJII()) {
                ExposedVHAudioComponent.LIZIZ(exposedVHAudioComponent, audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false, false, 12);
                String str = exposedVHAudioComponent.LJ;
                if (str == null) {
                    str = "";
                }
                C1063530dfo.LIZJ(new C1063640dfz(str, exposedVHAudioComponent.LJIIJ, audioCommentPlayStateModel.LIZLLL()));
            }
            C1063530dfo.LIZ(exposedVHAudioComponent.LJIIJ, audioCommentPlayStateModel);
            return;
        }
        if (!TextUtils.equals(audioCommentPlayStateModel.LIZIZ(), exposedVHAudioComponent.LJ) || !TextUtils.equals(audioCommentPlayStateModel.LJII(), exposedVHAudioComponent.LJIIJ)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentAutoResume: resume audio -> ");
        sb.append(audioCommentPlayStateModel.LJII());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1063510dfm c1063510dfm = (C1063510dfm) exposedVHAudioComponent.LJIILIIL.getValue();
        if (c1063510dfm == null) {
            return;
        }
        c1063510dfm.LJIIZILJ();
    }

    public static final void onChanged$25(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        AudioCommentPlayStateModel audioCommentPlayStateModel = (AudioCommentPlayStateModel) obj;
        int iLJ = audioCommentPlayStateModel.LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ == 2) {
                    if (((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJJIJIIJIL().LJII() || ((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJJIJIIJIL().LJI()) {
                        ((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJJIJIIJI(audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false);
                        C1063530dfo.LIZLLL("input_preview");
                        return;
                    }
                    return;
                }
                return;
            }
            if (((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJJIJIIJIL().LJII()) {
                AudioCommentPreviewModule2.LJJIJ((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0, audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false, false, 12);
                C1063530dfo.LIZJ(new C1063640dfz(null, "input_preview", audioCommentPlayStateModel.LIZLLL()));
            }
            Intrinsics.checkNotNull(audioCommentPlayStateModel);
            C1063530dfo.LIZ("input_preview", audioCommentPlayStateModel);
            return;
        }
        if (!((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJJIJIIJIL().LJI() || !TextUtils.equals(audioCommentPlayStateModel.LJII(), "input_preview")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentAutoResume: resume audio -> ");
        sb.append(audioCommentPlayStateModel.LJII());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        ((AudioCommentPreviewModule2) aObjectS162S0100000_24.l0).LJIIZILJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$31(Y.AObjectS162S0100000_24 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS162S0100000_24.onChanged$31(Y.AObjectS162S0100000_24, java.lang.Object):void");
    }

    public static final void onChanged$35(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String str;
        Aweme awemeLIZIZ;
        AwemeStatistics statistics;
        long jLIZ;
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        CommentRoot<?> commentRoot = ((C1048170dH2) aObjectS162S0100000_24.l0).g.d;
        if (commentRoot != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, awemeCommentCount.LIZ)) {
            C1048170dH2 c1048170dH2 = (C1048170dH2) aObjectS162S0100000_24.l0;
            Intrinsics.checkNotNull(awemeCommentCount);
            c1048170dH2.getClass();
            if (!C1052020dNF.LJIILL(c1048170dH2.g.d)) {
                c1048170dH2.ll1(new ALambdaS497S0200000_24(c1048170dH2, awemeCommentCount, 41));
                return;
            }
            if (awemeCommentCount.LIZLLL == 1) {
                CommentRoot<?> commentRoot2 = c1048170dH2.g.d;
                if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null && (statistics = awemeLIZIZ.getStatistics()) != null) {
                    long j = awemeCommentCount.LJ;
                    CommentRoot<?> commentRoot3 = c1048170dH2.g.d;
                    if (commentRoot3 != null) {
                        jLIZ = CommentRoot.LIZ(commentRoot3);
                    } else {
                        jLIZ = 0;
                    }
                    statistics.setCommentCount(j + jLIZ);
                }
                c1048170dH2.h = C1048150dH0.LIZ(c1048170dH2.g.d, new C1048120dGx(c1048170dH2, -1L), 0L, 4);
                c1048170dH2.ll1(new ALambdaS908S0100000_24(c1048170dH2, 206));
                return;
            }
            c1048170dH2.ll1(new ALambdaS497S0200000_24(c1048170dH2, awemeCommentCount, 40));
        }
    }

    public static final void onChanged$64(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        Aweme aweme;
        C1026970ciq c1026970ciq = (C1026970ciq) obj;
        VideoItemParams videoItemParams = ((TabLandGuideModule) aObjectS162S0100000_24.l0).y;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        String str = ((TabLandGuideModule) aObjectS162S0100000_24.l0).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update btn title, event=");
        sb.append(c1026970ciq);
        sb.append(", textLen=");
        sb.append(c1026970ciq.LIZIZ.length());
        sb.append(", curAwemeAid=");
        sb.append(aid);
        ALog.i(str, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(c1026970ciq.LIZ, aid)) {
            if (c1026970ciq.LIZIZ.length() > 0) {
                ((TabLandGuideModule) aObjectS162S0100000_24.l0).LJJIIJ(c1026970ciq.LIZIZ);
            }
            UrlModel urlModel = c1026970ciq.LIZJ;
            if (urlModel != null) {
                ((TabLandGuideModule) aObjectS162S0100000_24.l0).LJJIII(urlModel);
            }
            CharSequence charSequence = c1026970ciq.LIZLLL;
            if (charSequence != null && charSequence.length() != 0) {
                TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aObjectS162S0100000_24.l0;
                CharSequence charSequence2 = c1026970ciq.LIZLLL;
                tabLandGuideModule.getClass();
                if (charSequence2 != null && charSequence2.length() != 0) {
                    DuxTextView duxTextView = tabLandGuideModule.h;
                    if (duxTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLandingVideoGuideTopTipText");
                        duxTextView = null;
                    }
                    duxTextView.setText(charSequence2);
                }
            }
        }
    }

    public static final void onChanged$65(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        String aid;
        C1026970ciq c1026970ciq = (C1026970ciq) obj;
        Aweme aweme = ((TabLandGuideVideoViewHolder) aObjectS162S0100000_24.l0).mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update btn title, event=");
        sb.append(c1026970ciq);
        sb.append(", textLen=");
        sb.append(c1026970ciq.LIZIZ.length());
        sb.append(", curAwemeAid=");
        sb.append(aid);
        ALog.i("TabLandGuideVideoViewHolder", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(c1026970ciq.LIZ, aid)) {
            if (c1026970ciq.LIZIZ.length() > 0) {
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = (TabLandGuideVideoViewHolder) aObjectS162S0100000_24.l0;
                CharSequence charSequence = c1026970ciq.LIZIZ;
                if (charSequence != null) {
                    tabLandGuideVideoViewHolder.getClass();
                    if (charSequence.length() > 0) {
                        tabLandGuideVideoViewHolder.u4.setMaxEms(charSequence.length());
                    }
                }
                tabLandGuideVideoViewHolder.u4.setText(charSequence);
            }
            UrlModel urlModel = c1026970ciq.LIZJ;
            if (urlModel != null) {
                ((TabLandGuideVideoViewHolder) aObjectS162S0100000_24.l0).LJLLL(urlModel);
            }
            CharSequence charSequence2 = c1026970ciq.LIZLLL;
            if (charSequence2 != null && charSequence2.length() != 0) {
                TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder2 = (TabLandGuideVideoViewHolder) aObjectS162S0100000_24.l0;
                CharSequence charSequence3 = c1026970ciq.LIZLLL;
                tabLandGuideVideoViewHolder2.getClass();
                if (charSequence3 != null && charSequence3.length() != 0) {
                    tabLandGuideVideoViewHolder2.r4.setText(charSequence3);
                }
            }
        }
    }

    public static final void onChanged$92(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        C1658270t94 c1658270t94;
        Pair pair = (Pair) obj;
        Aweme aweme = ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).h;
        if (aweme != null && aweme.getAwemeType() == 134 && (c1658270t94 = ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).b) != null && c1658270t94.LJJIJIL) {
            return;
        }
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (C1655760t51.LIZIZ.LIZIZ(((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).h)) {
            if (iIntValue == 0) {
                ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(8);
                return;
            } else {
                if (iIntValue != 3) {
                    return;
                }
                ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(0);
                ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).LJI();
                return;
            }
        }
        int iLJIILL = PhotosScaleService.INSTANCE.LJIILL();
        if (iLJIILL != 0) {
            if (iLJIILL != 1) {
                return;
            }
            if (iIntValue == 0) {
                ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(8);
                return;
            }
            if (iIntValue != 3 && iIntValue != 5 && iIntValue != 6 && iIntValue != 7 && iIntValue != 8) {
                return;
            }
            ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).l.setVisibility(0);
            return;
        }
        PinchButtonBarGroupPresenter pinchButtonBarGroupPresenter = (PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0;
        if (pinchButtonBarGroupPresenter.q) {
            return;
        }
        pinchButtonBarGroupPresenter.l.setVisibility(0);
        ((PinchButtonBarGroupPresenter) aObjectS162S0100000_24.l0).q = true;
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [T, android.view.ViewGroup$LayoutParams] */
    public static final void onChanged$129(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        VisualSearchHistoryViewModel visualSearchHistoryViewModel;
        com.bytedance.ies.sdk.widgets.NextLiveData<HistoryState> nextLiveDataZk1;
        C0UYS c0uys = (C0UYS) obj;
        if (!Intrinsics.areEqual(c0uys.LIZ, ((C1033590ctW) aObjectS162S0100000_24.l0).e)) {
            C1033590ctW c1033590ctW = (C1033590ctW) aObjectS162S0100000_24.l0;
            String str = c0uys.LIZ;
            c1033590ctW.e = str;
            int i = 0;
            for (Object obj2 : c1033590ctW.b) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((ScanHistory) it.next()).getId(), str)) {
                        if (i >= 0 && i < ((C1033590ctW) aObjectS162S0100000_24.l0).b.size()) {
                            if (((C1033590ctW) aObjectS162S0100000_24.l0).b.get(i).size() == 1 && c0uys.LIZIZ == 0) {
                                ((C1033590ctW) aObjectS162S0100000_24.l0).b.remove(i);
                                ((C1033590ctW) aObjectS162S0100000_24.l0).notifyItemRemoved(i);
                                if (((C1033590ctW) aObjectS162S0100000_24.l0).b.size() == 1 && (visualSearchHistoryViewModel = ((C1033590ctW) aObjectS162S0100000_24.l0).c) != null && (nextLiveDataZk1 = visualSearchHistoryViewModel.Zk1()) != null) {
                                    nextLiveDataZk1.setValue(HistoryState.EMPTY);
                                    return;
                                }
                                return;
                            }
                            if (((C1033590ctW) aObjectS162S0100000_24.l0).b.get(i).size() % 4 == 1) {
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((C1033590ctW) aObjectS162S0100000_24.l0).a.findViewHolderForAdapterPosition(i);
                                Intrinsics.checkNotNull(viewHolderFindViewHolderForAdapterPosition, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistoryCardNormalViewHolder");
                                VisualSearchHistoryCardNormalViewHolder visualSearchHistoryCardNormalViewHolder = (VisualSearchHistoryCardNormalViewHolder) viewHolderFindViewHolderForAdapterPosition;
                                int measuredHeight = visualSearchHistoryCardNormalViewHolder.a.getMeasuredHeight();
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, measuredHeight - 240);
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = visualSearchHistoryCardNormalViewHolder.a.getLayoutParams();
                                valueAnimatorOfInt.addUpdateListener(new AUListenerS221S0200000_24(objectRef, visualSearchHistoryCardNormalViewHolder, 3));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03b7
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationEnd(animation);
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        super.onAnimationStart(animation);
                                    }
                                });
                                valueAnimatorOfInt.setDuration(250L);
                                valueAnimatorOfInt.start();
                            }
                            ((C1033590ctW) aObjectS162S0100000_24.l0).b.get(i).remove(c0uys.LIZIZ);
                            return;
                        }
                        return;
                    }
                }
                i = i2;
            }
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (Object obj3 : c1033590ctW.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("index");
                sb2.append(i3);
                sb2.append(':');
                sb.append(StringBuilderCache.release(sb2));
                for (ScanHistory scanHistory : (List) obj3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(scanHistory.getId());
                    sb3.append(',');
                    sb.append(StringBuilderCache.release(sb3));
                }
                i3 = i4;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VisualSearchHistoryCardAdapter pos error.targetId: ");
            sb4.append(str);
            sb4.append(" allIdStr: ");
            sb4.append((Object) sb);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb4));
        }
    }

    public static final void onChanged$24(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        InterfaceC1039280d2h interfaceC1039280d2h3;
        Fragment fragment2;
        CommentItemViewState commentItemViewState;
        InterfaceC1039280d2h interfaceC1039280d2h4;
        Fragment fragment3;
        InterfaceC1039280d2h interfaceC1039280d2h5;
        InterfaceC1039280d2h interfaceC1039280d2h6;
        String vid;
        AudioCommentPlayStateModel audioCommentPlayStateModel = (AudioCommentPlayStateModel) obj;
        Comment commentLIZ = audioCommentPlayStateModel.LIZ();
        Fragment fragment4 = null;
        if (commentLIZ != null) {
            CommentAudioStruct commentAudio = commentLIZ.getCommentAudio();
            if (commentAudio != null) {
                vid = commentAudio.getVid();
            } else {
                vid = null;
            }
            if (!TextUtils.equals(vid, ((C1063470dfi) aObjectS162S0100000_24.l0).LJIIJ)) {
                return;
            }
        }
        C1063470dfi c1063470dfi = (C1063470dfi) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(audioCommentPlayStateModel);
        c1063470dfi.getClass();
        int iLJ = audioCommentPlayStateModel.LJ();
        int iHashCode = 0;
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ != 2) {
                    return;
                }
                if (!c1063470dfi.LJJIFFI().LJII() && !c1063470dfi.LJJIFFI().LJI()) {
                    return;
                }
                c1063470dfi.LJJI(audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false);
                Context contextLJIIIZ = c1063470dfi.LJIIIZ();
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(c1063470dfi);
                if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h6 = vHSharedDataComponentLIZIZ.LJII) != null) {
                    fragment4 = interfaceC1039280d2h6.getFragment();
                }
                C1063530dfo.LIZLLL(C1053160dP5.LIZLLL(contextLJIIIZ, fragment4));
                return;
            }
            if (c1063470dfi.LJJIFFI().LJII()) {
                C1063470dfi.LJJ(c1063470dfi, audioCommentPlayStateModel.LJI(), audioCommentPlayStateModel.LJFF(), false, false, 12);
                String str = c1063470dfi.LJIIJ;
                if (str == null) {
                    str = "";
                }
                Context contextLJIIIZ2 = c1063470dfi.LJIIIZ();
                VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(c1063470dfi);
                if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h5 = vHSharedDataComponentLIZIZ2.LJII) != null) {
                    fragment2 = interfaceC1039280d2h5.getFragment();
                } else {
                    fragment2 = null;
                }
                C1063640dfz c1063640dfz = new C1063640dfz(str, C1053160dP5.LIZLLL(contextLJIIIZ2, fragment2), audioCommentPlayStateModel.LIZLLL());
                C1037960d0Z c1037960d0Z = (C1037960d0Z) c1063470dfi.LIZLLL;
                if (c1037960d0Z != null) {
                    commentItemViewState = c1037960d0Z.LIZ;
                } else {
                    commentItemViewState = null;
                }
                c1063640dfz.LIZLLL = commentItemViewState;
                VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(c1063470dfi);
                if (vHSharedDataComponentLIZIZ3 != null && (interfaceC1039280d2h4 = vHSharedDataComponentLIZIZ3.LJII) != null && (fragment3 = interfaceC1039280d2h4.getFragment()) != null) {
                    iHashCode = fragment3.hashCode();
                }
                c1063640dfz.LJ = Integer.valueOf(iHashCode);
                C1063530dfo.LIZJ(c1063640dfz);
            }
            Context contextLJIIIZ3 = c1063470dfi.LJIIIZ();
            VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(c1063470dfi);
            if (vHSharedDataComponentLIZIZ4 != null && (interfaceC1039280d2h3 = vHSharedDataComponentLIZIZ4.LJII) != null) {
                fragment4 = interfaceC1039280d2h3.getFragment();
            }
            C1063530dfo.LIZ(C1053160dP5.LIZLLL(contextLJIIIZ3, fragment4), audioCommentPlayStateModel);
            return;
        }
        if (!TextUtils.equals(audioCommentPlayStateModel.LIZIZ(), c1063470dfi.LJIIJ)) {
            return;
        }
        String strLJII = audioCommentPlayStateModel.LJII();
        Context contextLJIIIZ4 = c1063470dfi.LJIIIZ();
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(c1063470dfi);
        if (vHSharedDataComponentLIZIZ5 != null && (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ5.LJII) != null) {
            fragment4 = interfaceC1039280d2h2.getFragment();
        }
        if (!TextUtils.equals(strLJII, C1053160dP5.LIZLLL(contextLJIIIZ4, fragment4))) {
            return;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(c1063470dfi);
        if (vHSharedDataComponentLIZIZ6 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ6.LJII) != null && (fragment = interfaceC1039280d2h.getFragment()) != null) {
            iHashCode = fragment.hashCode();
        }
        Integer numLIZJ = audioCommentPlayStateModel.LIZJ();
        if (numLIZJ == null || iHashCode != numLIZJ.intValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentAutoResume: resume audio -> ");
        sb.append(audioCommentPlayStateModel.LJII());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1063500dfl c1063500dfl = (C1063500dfl) c1063470dfi.LJIILL.getValue();
        if (c1063500dfl == null) {
            return;
        }
        c1063500dfl.LJIIZILJ();
    }

    public static final void onChanged$63(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Integer num;
        int duration;
        Number numberValueOf;
        Integer numValueOf;
        Integer numLJI;
        int iIntValue;
        HotCommentStruct hotCommentStruct;
        int iIntValue2;
        FeedPlayProgressParam feedPlayProgressParam = (FeedPlayProgressParam) obj;
        GuideCommentComponent guideCommentComponent = (GuideCommentComponent) aObjectS162S0100000_24.l0;
        Intrinsics.checkNotNull(feedPlayProgressParam);
        Aweme currentAweme = guideCommentComponent.getCurrentAweme();
        if (currentAweme != null) {
            String aid = currentAweme.getAid();
            int iIntValue3 = 0;
            if (aid != null && aid.length() != 0 && (num = currentAweme.duration) != null) {
                Intrinsics.checkNotNull(num);
                if (num.intValue() > 0) {
                    numberValueOf = currentAweme.duration;
                } else {
                    Music music = currentAweme.getMusic();
                    if (music != null) {
                        duration = music.getDuration();
                    } else {
                        duration = 0;
                    }
                    numberValueOf = Long.valueOf(duration * 1000);
                }
                if (numberValueOf != null) {
                    numValueOf = Integer.valueOf(numberValueOf.intValue());
                } else {
                    numValueOf = null;
                }
                long jLJI = (long) (((C0G0D.LJI(numValueOf) * feedPlayProgressParam.LJFF()) / 100.0f) / 1000);
                if (jLJI != guideCommentComponent.k) {
                    guideCommentComponent.k = jLJI;
                    C1077590e2U c1077590e2U = C1077580e2T.LIZ;
                    Keva repo = Keva.getRepo("hot_comment_guide_show");
                    if (!Intrinsics.areEqual(c1077590e2U.LIZ(), repo.getString("clear_cache_key", ""))) {
                        repo.storeInt("hot_comment_guide_mix_count", 0);
                        repo.storeString("clear_cache_key", c1077590e2U.LIZ());
                    }
                    long j = repo.getLong("older_guide_comment_click_time", 0L);
                    long j2 = repo.getLong("older_guide_comment_show_time", 0L);
                    int i = repo.getInt("hot_comment_guide_mix_count", 0);
                    if (jLJI == 5 && (numLJI = c1077590e2U.LJI()) != null && numLJI.intValue() == 1) {
                        C1077540e2P c1077540e2P = guideCommentComponent.j;
                        if (c1077540e2P == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideVM");
                            c1077540e2P = null;
                        }
                        if (!Intrinsics.areEqual(c1077540e2P.b.getValue(), currentAweme.getAid())) {
                            Integer numLJFF = c1077590e2U.LJFF();
                            if (numLJFF != null) {
                                iIntValue = numLJFF.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (i < iIntValue) {
                                long j3 = 86400000;
                                if (System.currentTimeMillis() / j3 != j2 / j3 && (hotCommentStruct = currentAweme.hotComment) != null) {
                                    int i2 = hotCommentStruct.diggCount;
                                    Integer numLIZIZ = c1077590e2U.LIZIZ();
                                    if (numLIZIZ != null) {
                                        iIntValue2 = numLIZIZ.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (i2 >= iIntValue2) {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                        Integer numLJ = c1077590e2U.LJ();
                                        if (numLJ != null) {
                                            iIntValue3 = numLJ.intValue();
                                        }
                                        if (jCurrentTimeMillis >= iIntValue3 * 3600000) {
                                            C1077540e2P c1077540e2P2 = guideCommentComponent.j;
                                            if (c1077540e2P2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("guideVM");
                                                c1077540e2P2 = null;
                                            }
                                            c1077540e2P2.b.setValue(currentAweme.getAid());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$94(AObjectS162S0100000_24 aObjectS162S0100000_24, Object obj) {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        boolean zIsPlaying;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        Aweme aweme4;
        Aweme aweme5;
        String aid;
        Aweme aweme6;
        Function0<Boolean> function0;
        DmtTextView dmtTextView = null;
        Aweme aweme7 = null;
        if (((Boolean) obj).booleanValue()) {
            C1658270t94 c1658270t94 = ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).b;
            boolean z = true;
            if (c1658270t94 != null && (function0 = c1658270t94.LJJIIJZLJL) != null && function0.invoke().booleanValue()) {
                zIsPlaying = true;
            } else {
                C1658270t94 c1658270t942 = ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).b;
                if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    zIsPlaying = iPlayerManagerLJIIJ.isPlaying();
                } else {
                    zIsPlaying = false;
                }
            }
            SlidesPinchBar slidesPinchBar = ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).f11563m;
            if (slidesPinchBar != null) {
                slidesPinchBar.LJFF(Boolean.valueOf(zIsPlaying), "other");
            }
            PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
            C1658270t94 c1658270t943 = pinchSlidesButtonBarPresenter.b;
            if (c1658270t943 != null) {
                aweme4 = c1658270t943.LJII;
            } else {
                aweme4 = null;
            }
            C1658410t9I c1658410t9I = pinchSlidesButtonBarPresenter.f;
            if (c1658410t9I != null) {
                aweme5 = c1658410t9I.H;
            } else {
                aweme5 = null;
            }
            if (Intrinsics.areEqual(aweme4, aweme5)) {
                PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter2 = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
                SlidesPinchBar slidesPinchBar2 = pinchSlidesButtonBarPresenter2.f11563m;
                if (slidesPinchBar2 != null) {
                    C1658410t9I c1658410t9I2 = pinchSlidesButtonBarPresenter2.f;
                    if (c1658410t9I2 != null && (aweme6 = c1658410t9I2.H) != null) {
                        aid = aweme6.getAid();
                    } else {
                        aid = null;
                    }
                    AppCompatImageView appCompatImageView = slidesPinchBar2.g;
                    if (appCompatImageView != null && appCompatImageView.getVisibility() == 0) {
                        slidesPinchBar2.LJ(null, "video_play", aid);
                    }
                    AppCompatImageView appCompatImageView2 = slidesPinchBar2.h;
                    if (appCompatImageView2 != null && appCompatImageView2.getVisibility() == 0) {
                        SheetAction sheetAction = slidesPinchBar2.k;
                        if (sheetAction == null || !sheetAction.enable()) {
                            z = false;
                        }
                        slidesPinchBar2.LJ(Boolean.valueOf(z), "download", aid);
                    }
                }
                final PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter3 = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
                C1658410t9I c1658410t9I3 = pinchSlidesButtonBarPresenter3.f;
                if (c1658410t9I3 != null) {
                    aweme7 = c1658410t9I3.H;
                }
                if (C21629519e6.LJJJIL(aweme7) && pinchSlidesButtonBarPresenter3.LJIJJLI().LJFF()) {
                    pinchSlidesButtonBarPresenter3.v = 0;
                    pinchSlidesButtonBarPresenter3.w = 0;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pinchSlidesButtonBarPresenter3.z, R.id.q_u_res_0x7f0a7221);
                    final RelativeLayout relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pinchSlidesButtonBarPresenter3.z, R.id._3i8_res_0x7f0abfcc);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    pinchSlidesButtonBarPresenter3.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    TimonTransmit.android_view_View_post(relativeLayout, new Runnable() { // from class: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Aweme aweme8;
                            String str;
                            relativeLayout.setVisibility(0);
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relativeLayout, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
                            PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter4 = pinchSlidesButtonBarPresenter3;
                            C1658410t9I c1658410t9I4 = pinchSlidesButtonBarPresenter4.f;
                            String aid2 = null;
                            if (c1658410t9I4 != null) {
                                aweme8 = c1658410t9I4.H;
                            } else {
                                aweme8 = null;
                            }
                            VSearchTextConfigPinchMode vSearchTextConfigPinchMode = VSearchTextConfigPinchMode.LIZ;
                            String strLIZLLL = pinchSlidesButtonBarPresenter4.LJIJJLI().LIZLLL(aweme8);
                            String strLIZIZ = vSearchTextConfigPinchMode.LIZIZ(aweme8);
                            if (strLIZIZ != null) {
                                strLIZLLL = strLIZIZ;
                            }
                            pinchSlidesButtonBarPresenter4.x = strLIZLLL;
                            PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter5 = pinchSlidesButtonBarPresenter3;
                            String strLJ = pinchSlidesButtonBarPresenter5.LJIJJLI().LJ(aweme8);
                            String strLIZ = vSearchTextConfigPinchMode.LIZ(aweme8);
                            if (strLIZ != null) {
                                strLJ = strLIZ;
                            }
                            pinchSlidesButtonBarPresenter5.y = strLJ;
                            RelativeLayout relativeLayout2 = relativeLayout;
                            Intrinsics.checkNotNull(relativeLayout2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS16S0400000_24(relativeLayout2, pinchSlidesButtonBarPresenter3, aweme8, relativeLayout, 16));
                            final PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter6 = pinchSlidesButtonBarPresenter3;
                            final int i = ((Keva) pinchSlidesButtonBarPresenter6.q.getValue()).getInt("v_search_img_pure_entrance_guide_show_cnt_", 0);
                            if (pinchSlidesButtonBarPresenter6.LJIJJLI().LIZJ() && i < pinchSlidesButtonBarPresenter6.LJIJJLI().LIZ()) {
                                CountDownTimer countDownTimer = new CountDownTimer(700L, 700L, new CountDownTimer.CountDownTimerListener() { // from class: X.0dtI
                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onStart() {
                                    }

                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onTick(long j) {
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r0v36, types: [com.bytedance.ies.dmt.ui.widget.DmtTextView] */
                                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                    public final void onFinish() {
                                        String str2;
                                        Aweme aweme9;
                                        String aid3 = null;
                                        if (pinchSlidesButtonBarPresenter6.LJIJ()) {
                                            DmtTextView dmtTextView2 = pinchSlidesButtonBarPresenter6.p;
                                            if (dmtTextView2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
                                                dmtTextView2 = null;
                                            }
                                            dmtTextView2.setVisibility(0);
                                            final PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter7 = pinchSlidesButtonBarPresenter6;
                                            DmtTextView dmtTextView3 = pinchSlidesButtonBarPresenter7.p;
                                            if (dmtTextView3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
                                                dmtTextView3 = null;
                                            }
                                            int iMeasureText = (int) dmtTextView3.getPaint().measureText(pinchSlidesButtonBarPresenter7.x);
                                            AnimatorSet animatorSet = new AnimatorSet();
                                            animatorSet.setDuration(400L);
                                            pinchSlidesButtonBarPresenter7.u = animatorSet;
                                            RelativeLayout relativeLayout3 = pinchSlidesButtonBarPresenter7.n;
                                            if (relativeLayout3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
                                                relativeLayout3 = null;
                                            }
                                            pinchSlidesButtonBarPresenter7.v = relativeLayout3.getWidth();
                                            RelativeLayout relativeLayout4 = pinchSlidesButtonBarPresenter7.n;
                                            if (relativeLayout4 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
                                                relativeLayout4 = null;
                                            }
                                            int width = iMeasureText + relativeLayout4.getWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            pinchSlidesButtonBarPresenter7.w = width;
                                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(pinchSlidesButtonBarPresenter7.v, width);
                                            valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(pinchSlidesButtonBarPresenter7, 38));
                                            ?? r0 = pinchSlidesButtonBarPresenter7.p;
                                            if (r0 == 0) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
                                            } else {
                                                aid3 = r0;
                                            }
                                            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfInt, ObjectAnimator.ofFloat(aid3, "alpha", 0.0f, 0.0f, 0.0f, 1.0f));
                                            AnimatorSet animatorSet2 = pinchSlidesButtonBarPresenter7.u;
                                            if (animatorSet2 != null) {
                                                animatorSet2.playTogether(listMutableListOf);
                                            }
                                            AnimatorSet animatorSet3 = pinchSlidesButtonBarPresenter7.u;
                                            if (animatorSet3 != null) {
                                                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0dtJ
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
                                                        long jLIZIZ = pinchSlidesButtonBarPresenter7.LJIJJLI().LIZIZ();
                                                        final PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter8 = pinchSlidesButtonBarPresenter7;
                                                        CountDownTimer countDownTimer2 = new CountDownTimer(jLIZIZ, jLIZIZ, new CountDownTimer.CountDownTimerListener() { // from class: X.0dtK
                                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                                            public final void onStart() {
                                                            }

                                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                                            public final void onTick(long j) {
                                                            }

                                                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                                                            public final void onFinish() {
                                                                PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter9 = pinchSlidesButtonBarPresenter8;
                                                                pinchSlidesButtonBarPresenter9.getClass();
                                                                AnimatorSet animatorSet4 = new AnimatorSet();
                                                                animatorSet4.setDuration(400L);
                                                                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(pinchSlidesButtonBarPresenter9.w, pinchSlidesButtonBarPresenter9.v);
                                                                valueAnimatorOfInt2.addUpdateListener(new AUListenerS209S0100000_24(pinchSlidesButtonBarPresenter9, 37));
                                                                DmtTextView dmtTextView4 = pinchSlidesButtonBarPresenter9.p;
                                                                if (dmtTextView4 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
                                                                    dmtTextView4 = null;
                                                                }
                                                                animatorSet4.playTogether(CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfInt2, ObjectAnimator.ofFloat(dmtTextView4, "alpha", 1.0f, 0.0f, 0.0f, 0.0f)));
                                                                animatorSet4.start();
                                                            }
                                                        });
                                                        countDownTimer2.start();
                                                        pinchSlidesButtonBarPresenter8.s = countDownTimer2;
                                                    }
                                                });
                                            }
                                            AnimatorSet animatorSet4 = pinchSlidesButtonBarPresenter7.u;
                                            if (animatorSet4 != null) {
                                                animatorSet4.start();
                                            }
                                            ((Keva) pinchSlidesButtonBarPresenter6.q.getValue()).storeInt("v_search_img_pure_entrance_guide_show_cnt_", i + 1);
                                            return;
                                        }
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        C1658270t94 c1658270t944 = pinchSlidesButtonBarPresenter6.b;
                                        if (c1658270t944 != null) {
                                            str2 = c1658270t944.LJ;
                                        } else {
                                            str2 = null;
                                        }
                                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                                        eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
                                        C1658410t9I c1658410t9I5 = pinchSlidesButtonBarPresenter6.f;
                                        if (c1658410t9I5 != null && (aweme9 = c1658410t9I5.H) != null) {
                                            aid3 = aweme9.getAid();
                                        }
                                        eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", pinchSlidesButtonBarPresenter6.x);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("intent", pinchSlidesButtonBarPresenter6.y);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("is_fail_reason", "文案过长");
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon_fail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter", "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter$tryShowGuideAnim$1", "onFinish", "()V", "0");
                                    }
                                });
                                countDownTimer.start();
                                pinchSlidesButtonBarPresenter6.r = countDownTimer;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            C1658270t94 c1658270t944 = pinchSlidesButtonBarPresenter3.b;
                            if (c1658270t944 != null) {
                                str = c1658270t944.LJ;
                            } else {
                                str = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", str);
                            eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
                            if (aweme8 != null) {
                                aid2 = aweme8.getAid();
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", pinchSlidesButtonBarPresenter3.LJIJJ());
                            eventMapBuilderNewBuilder.appendParamIfNotNull("intent", pinchSlidesButtonBarPresenter3.y);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter", "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSlidesButtonBarPresenter$tryShowVSearchIcon$1$1", "run", "()V", "0");
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
                    pinchSlidesButtonBarPresenter3.n = relativeLayout;
                    return;
                }
                return;
            }
            return;
        }
        if (!((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).LJIJJLI().LJFF()) {
            return;
        }
        PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter4 = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
        C1658270t94 c1658270t944 = pinchSlidesButtonBarPresenter4.b;
        if (c1658270t944 != null) {
            aweme = c1658270t944.LJII;
        } else {
            aweme = null;
        }
        C1658410t9I c1658410t9I4 = pinchSlidesButtonBarPresenter4.f;
        if (c1658410t9I4 != null) {
            aweme2 = c1658410t9I4.H;
        } else {
            aweme2 = null;
        }
        if (!Intrinsics.areEqual(aweme, aweme2)) {
            return;
        }
        C1658410t9I c1658410t9I5 = ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).f;
        if (c1658410t9I5 != null) {
            aweme3 = c1658410t9I5.H;
        } else {
            aweme3 = null;
        }
        if (!C21629519e6.LJJJIL(aweme3)) {
            return;
        }
        PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter5 = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
        CountDownTimer countDownTimer = pinchSlidesButtonBarPresenter5.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = pinchSlidesButtonBarPresenter5.s;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        AnimatorSet animatorSet = pinchSlidesButtonBarPresenter5.u;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        PinchSlidesButtonBarPresenter pinchSlidesButtonBarPresenter6 = (PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pinchSlidesButtonBarPresenter6.z, R.id._3i8_res_0x7f0abfcc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        pinchSlidesButtonBarPresenter6.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DmtTextView dmtTextView2 = ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).p;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
        } else {
            dmtTextView = dmtTextView2;
        }
        dmtTextView.setVisibility(8);
        ((PinchSlidesButtonBarPresenter) aObjectS162S0100000_24.l0).LJIL();
    }
}
