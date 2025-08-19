package Y;

import X.AbstractC767830TxS;
import X.C022P;
import X.C058Z;
import X.C059V;
import X.C05DI;
import X.C05DU;
import X.C05G0;
import X.C05LC;
import X.C05PR;
import X.C05YW;
import X.C0A9T;
import X.C0GSY;
import X.C0GSZ;
import X.C0QVZ;
import X.C0W1G;
import X.C0WUD;
import X.C0XNL;
import X.C1002310c54;
import X.C1029800cnP;
import X.C1035710cww;
import X.C1052803xL;
import X.C1075350dys;
import X.C1099704Bs;
import X.C1104404Dn;
import X.C1111090euW;
import X.C1199720hDT;
import X.C1245604nL;
import X.C1261504pu;
import X.C1261604pv;
import X.C1261704pw;
import X.C1262704q6;
import X.C1262904q8;
import X.C1264304qM;
import X.C126C;
import X.C1284704te;
import X.C1295004vJ;
import X.C1298304vq;
import X.C1329550kas;
import X.C1329580kav;
import X.C13354054j;
import X.C1335450kkO;
import X.C13355054k;
import X.C1335760kkt;
import X.C13361054q;
import X.C1367280lZj;
import X.C1367505Gs;
import X.C1373505Ja;
import X.C1377905Ks;
import X.C1396670mL8;
import X.C1396680mL9;
import X.C1396690mLA;
import X.C1402430mUQ;
import X.C1404805Vb;
import X.C1412505Ya;
import X.C1428205bh;
import X.C1439405dV;
import X.C1463705hQ;
import X.C1464905hc;
import X.C1472105im;
import X.C1499005n7;
import X.C1500305nK;
import X.C1518505qG;
import X.C1572400quZ;
import X.C1689080twl;
import X.C1689120twp;
import X.C1699130uCy;
import X.C1909400zg7;
import X.C19260510Gq;
import X.C19382910lc;
import X.C1B9D;
import X.C1DDW;
import X.C1DRD;
import X.C1IXO;
import X.C1IXW;
import X.C20670215nl;
import X.C20741615zH;
import X.C20742815zT;
import X.C21618619cL;
import X.C2196211Aqe;
import X.C2196471Ar4;
import X.C2203671B6k;
import X.C2204431B9i;
import X.C2223108gc;
import X.C2260271DSc;
import X.C2271641Dp1;
import X.C2271721Dp9;
import X.C2295408sH;
import X.C2585009xt;
import X.C289910BHu;
import X.C409370Fue;
import X.C739390Ssg;
import X.C797450V9w;
import X.C801270VOo;
import X.C925350a4w;
import X.InterfaceC1031800cqd;
import X.InterfaceC1245004nF;
import X.InterfaceC1272504rg;
import X.InterfaceC1428105bg;
import X.InterfaceC1621240sBL;
import X.InterfaceC1838970xqW;
import X.InterfaceC20565515So;
import X.InterfaceC2260331DSi;
import X.InterfaceC428000Gjb;
import X.InterfaceC801320VOt;
import X.InterfaceC904803Yt;
import X.InterfaceC918403bf;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.gamecp.business.props.PropDetailDialog;
import com.bytedance.android.gamecp.business.view.CommonBottomDialog;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.AnchorEffectFilterWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IBanUser;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestDebugger;
import com.bytedance.bdp.app.miniapp.se.debug.NetworkToolboxActivity;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.cpapi.impl.constant.legal.NetLegalConstant$SpecificDomain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hangout.feed.debug.HangoutDebugToolDialog;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter;
import com.bytedance.locallife.host.poi.view.PoiCityFeedDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dislike.panel.LynxDislikePanel;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.like.LikePresenter;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecLiveAdCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecPhotosAdCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.commercialize.C2RecVideoAdCard;
import com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter;
import com.ss.android.ugc.aweme.collect.component.PoiCollectStoreView;
import com.ss.android.ugc.aweme.collection.collectfolder.ui.QuickCollectPopupWindowHorizontal;
import com.ss.android.ugc.aweme.commerce.sdk.card.ECSingleProCardVPAdapter;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.Option;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSlidesHotAreaPresenter;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.im.format.rips.topbar.FormatSingleChatTopbarUI;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswWeChatCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.AddToProfileApi;
import com.ss.android.ugc.aweme.listen.guide.component.profile_guide.ProfileGuideComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules.LandscapeCacheVideoPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSelectEpisodePresenter$bind$1$1$1;
import com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedVerticalDetailPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedEpisodeActionPresenter;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history.item.BaseHolderV2;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.pad.PadRecommendVideoVH;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbum;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.ml.video.channel.debug.ShowTextDebugDialog;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.subpresenters.FeedPaymentCard2BtnPresenter;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView;
import com.ss.android.ugc.aweme.poi.detail.bottom.BottomPoiWidget;
import com.ss.android.ugc.aweme.poi.model.KeyuserFeedGuide;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.QAInfo;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiImgUploadPreviewList;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImgPreviewAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.search.vision.loading.view.LoadingLottieView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.c2.TeenRecommendC2Card;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation.UnifyEditorNavigationScene;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.ui.LottieActionButton;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard;
import com.ss.android.ugc.aweme.watchlater.utils.WatchLaterDiversionUtils;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog;
import com.ss.android.ugc.playerkit.feedback.FeedbackActivity;
import com.ss.android.ugc.playerkit.feedback.IssueGroup;
import com.ss.android.ugc.playerkit.feedback.PlayerFeedbackDialogFragment;
import com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ACListenerS4S0300000_2 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
            case 77:
                onClick$77(this, view);
                break;
            case 78:
                onClick$78(this, view);
                break;
            case 79:
                onClick$79(this, view);
                break;
            case 80:
                onClick$80(this, view);
                break;
            case 81:
                onClick$81(this, view);
                break;
            case 82:
                onClick$82(this, view);
                break;
            case 83:
                onClick$83(this, view);
                break;
            case 84:
                onClick$84(this, view);
                break;
            case 85:
                onClick$85(this, view);
                break;
            case 86:
                onClick$86(this, view);
                break;
            case 87:
                onClick$87(this, view);
                break;
            case 88:
                onClick$88(this, view);
                break;
            case 89:
                onClick$89(this, view);
                break;
            case 90:
                onClick$90(this, view);
                break;
            case 91:
                onClick$91(this, view);
                break;
            case 92:
                onClick$92(this, view);
                break;
            case 93:
                onClick$93(this, view);
                break;
            case 94:
                onClick$94(this, view);
                break;
            case 95:
                onClick$95(this, view);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onClick$96(this, view);
                break;
            case 97:
                onClick$97(this, view);
                break;
            case 98:
                onClick$98(this, view);
                break;
            case 99:
                onClick$99(this, view);
                break;
            case 100:
                onClick$100(this, view);
                break;
            case 101:
                onClick$101(this, view);
                break;
            case 102:
                onClick$102(this, view);
                break;
            case 103:
                onClick$103(this, view);
                break;
            case 104:
                onClick$104(this, view);
                break;
            case 105:
                onClick$105(this, view);
                break;
            case 106:
                onClick$106(this, view);
                break;
            case 107:
                onClick$107(this, view);
                break;
            case 108:
                onClick$108(this, view);
                break;
            case 109:
                onClick$109(this, view);
                break;
            case 110:
                onClick$110(this, view);
                break;
            case 111:
                onClick$111(this, view);
                break;
            case 112:
                onClick$112(this, view);
                break;
            case 113:
                onClick$113(this, view);
                break;
            case 114:
                onClick$114(this, view);
                break;
            case 115:
                onClick$115(this, view);
                break;
            case 116:
                onClick$116(this, view);
                break;
            case 117:
                onClick$117(this, view);
                break;
            case 118:
                onClick$118(this, view);
                break;
            case 119:
                onClick$119(this, view);
                break;
            case 120:
                onClick$120(this, view);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onClick$121(this, view);
                break;
            case 122:
                onClick$122(this, view);
                break;
            case 123:
                onClick$123(this, view);
                break;
            case 124:
                onClick$124(this, view);
                break;
            case 125:
                onClick$125(this, view);
                break;
            case 126:
                onClick$126(this, view);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                onClick$127(this, view);
                break;
            case 128:
                onClick$128(this, view);
                break;
            case 129:
                onClick$129(this, view);
                break;
            case 130:
                onClick$130(this, view);
                break;
            case 131:
                onClick$131(this, view);
                break;
            case 132:
                onClick$132(this, view);
                break;
            case 133:
                onClick$133(this, view);
                break;
            case 134:
                onClick$134(this, view);
                break;
            case 135:
                onClick$135(this, view);
                break;
            case 136:
                onClick$136(this, view);
                break;
            case 137:
                onClick$137(this, view);
                break;
            case 138:
                onClick$138(this, view);
                break;
            case 139:
                onClick$139(this, view);
                break;
            case 140:
                onClick$140(this, view);
                break;
            case 141:
                onClick$141(this, view);
                break;
            case 142:
                onClick$142(this, view);
                break;
            case 143:
                onClick$143(this, view);
                break;
            case 144:
                onClick$144(this, view);
                break;
            case 145:
                onClick$145(this, view);
                break;
            case 146:
                onClick$146(this, view);
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                onClick$147(this, view);
                break;
            case 148:
                onClick$148(this, view);
                break;
            case 149:
                onClick$149(this, view);
                break;
            case 150:
                onClick$150(this, view);
                break;
            case 151:
                onClick$151(this, view);
                break;
            case 152:
                onClick$152(this, view);
                break;
            case 153:
                onClick$153(this, view);
                break;
            case 154:
                onClick$154(this, view);
                break;
            case 155:
                onClick$155(this, view);
                break;
            case 156:
                onClick$156(this, view);
                break;
            case 157:
                onClick$157(this, view);
                break;
            case 158:
                onClick$158(this, view);
                break;
            case 159:
                onClick$159(this, view);
                break;
            case BalanceExecutionNormalLow.ID /* 160 */:
                onClick$160(this, view);
                break;
            case 161:
                onClick$161(this, view);
                break;
            case 162:
                onClick$162(this, view);
                break;
            case 163:
                onClick$163(this, view);
                break;
            case 164:
                onClick$164(this, view);
                break;
            case 165:
                onClick$165(this, view);
                break;
            case 166:
                onClick$166(this, view);
                break;
            case 167:
                onClick$167(this, view);
                break;
            case 168:
                onClick$168(this, view);
                break;
            case 169:
                onClick$169(this, view);
                break;
            case 170:
                onClick$170(this, view);
                break;
            case 171:
                onClick$171(this, view);
                break;
            case 172:
                onClick$172(this, view);
                break;
            case 173:
                onClick$173(this, view);
                break;
            case 174:
                onClick$174(this, view);
                break;
            case 175:
                onClick$175(this, view);
                break;
            case 176:
                onClick$176(this, view);
                break;
            case 177:
                onClick$177(this, view);
                break;
            case 178:
                onClick$178(this, view);
                break;
            case 179:
                onClick$179(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$0(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$1(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$10(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$100(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$100(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$100(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$101(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$101(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$101(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$102(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$102(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$102(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$103(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$103(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$103(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$104(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$104(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$104(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$105(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$105(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$105(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$106(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$106(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$106(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$107(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$107(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$107(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$108(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$108(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$108(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$109(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$109(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$109(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$11(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$110(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$110(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$110(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$111(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$111(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$111(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$112(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$112(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$112(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$113(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$113(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$113(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$114(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$114(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$114(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$115(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$115(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$115(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$116(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$116(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$116(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$117(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$117(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$117(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$118(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$118(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$118(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$119(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$119(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$119(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$12(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$120(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$120(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$120(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$121(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$121(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$121(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$122(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$122(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$122(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$123(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$123(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$123(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$124(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$124(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$124(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$125(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$125(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$125(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$126(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$126(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$126(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$127(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$127(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$127(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$128(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$128(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$128(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$129(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$129(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$129(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$13(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$130(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$130(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$130(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$131(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$131(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$131(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$132(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$132(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$132(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$133(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$133(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$133(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$134(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$134(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$134(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$135(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$135(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$135(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$136(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$136(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$136(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$137(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$137(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$137(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$138(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$138(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$138(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$139(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$139(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$139(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$14(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$140(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$140(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$140(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$141(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$141(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$141(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$142(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$142(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$142(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$143(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$143(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$143(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$144(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$144(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$144(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$145(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$145(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$145(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$146(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$146(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$146(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$147(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$147(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$147(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$148(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$148(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$148(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$149(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$149(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$149(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$15(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$150(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$150(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$150(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$151(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$151(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$151(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$152(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$152(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$152(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$153(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$153(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$153(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$154(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$154(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$154(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$155(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$155(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$155(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$156(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$156(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$156(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$157(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$157(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$157(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$158(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$158(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$158(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$159(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$159(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$159(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$16(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$160(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$160(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$160(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$161(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$161(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$161(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$162(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$162(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$162(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$163(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$163(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$163(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$164(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$164(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$164(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$165(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$165(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$165(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$166(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$166(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$166(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$167(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$167(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$167(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$168(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$168(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$168(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$169(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$169(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$169(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$17(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$170(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$170(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$170(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$171(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$171(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$171(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$172(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$172(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$172(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$173(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$173(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$173(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$174(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$174(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$174(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$175(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$175(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$175(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$176(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$176(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$176(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$177(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$177(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$177(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$178(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$178(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$178(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$179(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$179(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$179(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$18(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$19(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$2(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$20(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$21(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$22(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$23(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$24(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$25(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$26(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$27(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$27(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$28(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$28(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$29(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$29(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$3(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$30(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$30(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$31(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$31(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$32(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$32(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$33(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$33(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$34(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$34(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$35(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$35(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$36(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$36(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$37(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$37(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$38(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$38(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$39(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$39(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$4(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$40(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$40(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$41(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$41(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$42(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$42(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$43(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$43(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$44(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$44(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$45(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$45(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$46(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$46(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$47(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$47(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$48(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$48(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$49(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$49(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$5(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$50(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$50(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$51(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$51(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$52(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$52(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$53(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$53(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$54(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$54(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$55(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$55(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$56(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$56(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$57(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$57(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$58(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$58(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$59(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$59(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$6(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$60(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$60(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$61(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$61(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$62(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$62(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$63(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$63(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$64(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$64(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$65(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$65(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$66(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$66(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$67(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$67(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$68(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$68(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$69(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$69(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$7(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$70(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$70(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$71(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$71(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$72(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$72(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$73(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$73(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$74(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$74(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$75(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$75(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$75(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$76(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$76(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$76(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$77(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$77(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$77(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$78(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$78(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$78(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$79(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$79(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$79(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$8(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$80(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$80(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$80(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$81(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$81(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$81(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$82(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$82(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$82(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$83(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$83(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$83(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$84(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$84(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$84(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$85(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$85(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$85(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$86(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$86(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$86(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$87(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$87(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$87(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$88(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$88(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$88(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$89(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$89(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$89(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$9(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$90(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$90(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$90(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$91(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$91(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$91(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$92(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$92(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$92(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$93(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$93(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$93(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$94(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$94(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$94(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$95(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$95(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$95(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$96(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$96(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$96(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$97(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$97(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$97(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$98(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$98(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$98(aCListenerS4S0300000_2, view);
        }
    }

    public static final void onClick$99(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$99(aCListenerS4S0300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0300000_2.class.getName());
            LIZ$99(aCListenerS4S0300000_2, view);
        }
    }

    public static void LIZ$10(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function2<Dialog, View, Unit> function2 = ((C1261604pv) aCListenerS4S0300000_2.l0).LIZIZ;
        if (function2 != null) {
            function2.invoke((CommonBottomDialog) aCListenerS4S0300000_2.l1, (TextView) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.v.CommonBottomDialog$getDefaultItemTextView$1$1", "com_bytedance_android_gamecp_business_view_CommonBottomDialog$getDefaultItemTextView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$100(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            ((CreateGroupShareEntrance) aCListenerS4S0300000_2.l0).openCreateGroupPanel((Context) aCListenerS4S0300000_2.l1, view, (InterfaceC1838970xqW) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.ent.CreateGroupShareEntrance$getContentView$1$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_entrance_CreateGroupShareEntrance$getContentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$101(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((PswWeChatCreateOrInviteGroupEntrance) aCListenerS4S0300000_2.l0).startGroupInvitePswDialog(((View) aCListenerS4S0300000_2.l1).getContext(), (InterfaceC1838970xqW) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.ent.PswWeChatCreateOrInviteGroupEntrance$bindContentView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_entrance_PswWeChatCreateOrInviteGroupEntrance$bindContentView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$103(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && !((EffectGame) aCListenerS4S0300000_2.l1).isMockData()) {
            ((C1DDW) aCListenerS4S0300000_2.l2).b.invoke((EffectGame) aCListenerS4S0300000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.man10.EffectGameRecommendViewHolder$bindRealData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_media_mango_EffectGameRecommendViewHolder$bindRealData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$104(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((Function0) aCListenerS4S0300000_2.l1).invoke();
            MediaProcessDialogHelper.LIZ((AlertDialog) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.med.ut.MediaProcessDialogHelper$showDialog$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_media_utils_MediaProcessDialogHelper$showDialog$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$106(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS4S0300000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        ((ProfileGuideComponent) aCListenerS4S0300000_2.l1).LJI((ProfileGuideComponent.GuideEntrance) aCListenerS4S0300000_2.l2, "close");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.gu.com3.profile_guide.ProfileGuideComponent$showDuxPopupNotice$1$2$1", "com_ss_android_ugc_aweme_listen_guide_component_profile_guide_ProfileGuideComponent$showDuxPopupNotice$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$111(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1689080twl) aCListenerS4S0300000_2.l1).LLLILZ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$12$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$12$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$112(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1689080twl) aCListenerS4S0300000_2.l1).LLLILZ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$5$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$5$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$113(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1689080twl) aCListenerS4S0300000_2.l1).LLLILZ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$9$lambda$8$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_presenter_fragment_LandscapeAdsPaymentBlockPresenterV2$init$lambda$13$lambda$9$lambda$8$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$117(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((LongVideoFeedVerticalDetailPresenter) aCListenerS4S0300000_2.l1).V((VideoItemParams) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoFeedVerticalDetailPresenter$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideo_presenter_LongVideoFeedVerticalDetailPresenter$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$118(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedEpisodeActionPresenter) aCListenerS4S0300000_2.l1).LJJJJLI((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.mod1.pre.FeedEpisodeActionPresenter$onSyncBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideoplus_feed_modules_presenter_FeedEpisodeActionPresenter$onSyncBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$119(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((BaseHolderV2) aCListenerS4S0300000_2.l1).m2((EntItemStruct) aCListenerS4S0300000_2.l2, (View) aCListenerS4S0300000_2.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.fac.blo.hi.it.BaseHolderV2$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvideo_theater_newui_factory_block_history_item_BaseHolderV2$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_FANS_CLUB_MODE_DOT_SHOWN;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        C1439405dV c1439405dV = FansClubSettingDetailDialog.Companion;
        Context context = (Context) aCListenerS4S0300000_2.l0;
        C2585009xt c2585009xt = (C2585009xt) aCListenerS4S0300000_2.l1;
        c1439405dV.getClass();
        C1439405dV.LIZ(context, c2585009xt);
        ((PrivilegeSettingDialog) aCListenerS4S0300000_2.l2).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.PrivilegeSettingDialog$initFansClubView$2", "com_bytedance_android_live_broadcast_dialog_PrivilegeSettingDialog$initFansClubView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$120(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((PadRecommendVideoVH) aCListenerS4S0300000_2.l1).r2((Function2) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.rec2.pad1.PadRecommendVideoVH$playVideo$1$3$invoke$lambda$3$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_lvideo_theater_recommend_pad_PadRecommendVideoVH$playVideo$1$3$invoke$lambda$3$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$121(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((PadRecommendVideoVH) aCListenerS4S0300000_2.l1).r2((Function2) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.rec2.pad1.PadRecommendVideoVH$playVideo$1$3$invoke$lambda$3$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_lvideo_theater_recommend_pad_PadRecommendVideoVH$playVideo$1$3$invoke$lambda$3$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$122(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            RelationLog.i(((C1463705hQ) aCListenerS4S0300000_2.l1).LJIIJJI, "closeIcView clicked");
            ((Function0) aCListenerS4S0300000_2.l2).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.add25.di.AddMatePanelHeader$setCloseClickAction$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_mate_add_dialog_AddMatePanelHeader$setCloseClickAction$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$125(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CommentTabUgcFlowFeedView) aCListenerS4S0300000_2.l1).LJJLI((PoiUgcFeedItem) aCListenerS4S0300000_2.l2, "rate", false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.CommentTabUgcFlowFeedView$bindBury$lambda$18$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_CommentTabUgcFlowFeedView$bindBury$lambda$18$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$126(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CommentTabUgcFlowFeedView) aCListenerS4S0300000_2.l1).LJJLI((PoiUgcFeedItem) aCListenerS4S0300000_2.l2, "rate", true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.CommentTabUgcFlowFeedView$bindDigg$lambda$15$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_CommentTabUgcFlowFeedView$bindDigg$lambda$15$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$127(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            View view2 = (View) aCListenerS4S0300000_2.l0;
            CommentTabUgcFlowFeedView commentTabUgcFlowFeedView = (CommentTabUgcFlowFeedView) aCListenerS4S0300000_2.l1;
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            commentTabUgcFlowFeedView.LJJLIIIJ(context, (PoiUgcFeedItem) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.CommentTabUgcFlowFeedView$bindUserInfo$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_CommentTabUgcFlowFeedView$bindUserInfo$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$128(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            View view2 = (View) aCListenerS4S0300000_2.l0;
            PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aCListenerS4S0300000_2.l1;
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            poiUgcFlowFeedView.LJJLL(context, (PoiUgcFeedItem) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiUgcFlowFeedView$bindUserInfo$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcFlowFeedView$bindUserInfo$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$129(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedPaymentCard2BtnPresenter) aCListenerS4S0300000_2.l1).LJJLIIIJ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.subpresenters.FeedPaymentCard2BtnPresenter$initViews$lambda$11$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_subpresenters_FeedPaymentCard2BtnPresenter$initViews$lambda$11$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function2<Dialog, View, Unit> function2 = ((C1261504pu) aCListenerS4S0300000_2.l0).LIZIZ;
        if (function2 != null) {
            function2.invoke((com.bytedance.android.live.draggablecomponent.CommonBottomDialog) aCListenerS4S0300000_2.l1, (TextView) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.draggablecomponent.CommonBottomDialog$getDefaultItemTextView$1$1", "com_bytedance_android_live_draggablecomponent_CommonBottomDialog$getDefaultItemTextView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$130(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedPaymentCard2BtnPresenter) aCListenerS4S0300000_2.l1).LJJLIIIJ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.subpresenters.FeedPaymentCard2BtnPresenter$initViews$lambda$14$lambda$13$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_subpresenters_FeedPaymentCard2BtnPresenter$initViews$lambda$14$lambda$13$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$131(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedPaymentCard2BtnPresenter) aCListenerS4S0300000_2.l1).LJJLIIIJ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.subpresenters.FeedPaymentCard2BtnPresenter$initViews$lambda$5$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_subpresenters_FeedPaymentCard2BtnPresenter$initViews$lambda$5$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$132(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedPaymentCard2BtnPresenter) aCListenerS4S0300000_2.l1).LJJLIIIJ((EntertainmentButtonInfo) aCListenerS4S0300000_2.l2, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.qp.ads8.subpresenters.FeedPaymentCard2BtnPresenter$initViews$lambda$8$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_payment_qpresenter_ads_subpresenters_FeedPaymentCard2BtnPresenter$initViews$lambda$8$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$133(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((Function0) aCListenerS4S0300000_2.l1).invoke();
            ((BaseCollectView) aCListenerS4S0300000_2.l2).onRootViewClicked();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla.col.ba.def.BaseCollectView$setClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_platform_collect_base_defaults_BaseCollectView$setClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$137(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String rulesUrl;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = ((C1909400zg7) aCListenerS4S0300000_2.l1).getContext();
            PoiUgcFeedHead poiUgcFeedHead = (PoiUgcFeedHead) aCListenerS4S0300000_2.l2;
            if (poiUgcFeedHead != null) {
                rulesUrl = poiUgcFeedHead.getRulesUrl();
            } else {
                rulesUrl = null;
            }
            SmartRouter.buildRoute(context, rulesUrl).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiUgcCommentTitle$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcCommentTitle$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$138(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            SmartRouter.buildRoute(((C1518505qG) aCListenerS4S0300000_2.l1).getContext(), ((QAInfo) aCListenerS4S0300000_2.l2).getRedirectUrl()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiUgcRecommendEmptyLayout$onBindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiUgcRecommendEmptyLayout$onBindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$139(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = (Context) aCListenerS4S0300000_2.l1;
            PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget = (PoiFlippedRestaurantBottomWidget) aCListenerS4S0300000_2.l2;
            C20742815zT.LIZ(context, poiFlippedRestaurantBottomWidget.c, 2, poiFlippedRestaurantBottomWidget.getFeedParam());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiFlippedRestaurantBottomWidget$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiFlippedRestaurantBottomWidget$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$140(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = (Context) aCListenerS4S0300000_2.l1;
            C2223108gc c2223108gc = (C2223108gc) aCListenerS4S0300000_2.l2;
            C20742815zT.LIZ(context, c2223108gc.d, 1, c2223108gc.b);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiFlippedRestaurantWidget$addClickEvent$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiFlippedRestaurantWidget$addClickEvent$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$147(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1075350dys) aCListenerS4S0300000_2.l1).a.invoke((SheetAction) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.v.ChannelAdapter$ChannelHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_share_qrcode_view_ChannelAdapter$ChannelHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$149(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ViewExtensionsKt.makeGone((View) aCListenerS4S0300000_2.l1);
            ((PaymentInfoSettingActivity) aCListenerS4S0300000_2.l2).r4("remind_close");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentInfoSettingActivity$checkGuideHintView$1$1$invokeSuspend$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity$checkGuideHintView$1$1$invokeSuspend$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$150(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((AnchorPublishExtension) aCListenerS4S0300000_2.l0).LJJIJIIJI("continue");
        Function0 function0 = (Function0) aCListenerS4S0300000_2.l1;
        if (function0 != null) {
            function0.invoke();
        }
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS4S0300000_2.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.AnchorPublishExtension$openConflictDialog$2$1$rightListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_AnchorPublishExtension$openConflictDialog$2$1$rightListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$152(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((VideoSyncSettingItemV2) aCListenerS4S0300000_2.l1).LJJIIJ((View) aCListenerS4S0300000_2.l2, null, "synchro_entrance");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.VideoSyncSettingItemV2$onCreateView$2$invoke$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_VideoSyncSettingItemV2$onCreateView$2$invoke$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$153(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        TeenRecommendC2Card teenRecommendC2Card = (TeenRecommendC2Card) aCListenerS4S0300000_2.l0;
        C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) aCListenerS4S0300000_2.l1;
        Aweme aweme = (Aweme) aCListenerS4S0300000_2.l2;
        teenRecommendC2Card.getClass();
        TeenRecommendC2Card.LIZLLL(view, c2ItemViewHolder, aweme, "click_head");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ui.c2.TeenRecommendC2Card$onBindData$3", "com_ss_android_ugc_aweme_teen_recommendfeed_ui_c2_TeenRecommendC2Card$onBindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$154(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        TeenRecommendC2Card teenRecommendC2Card = (TeenRecommendC2Card) aCListenerS4S0300000_2.l0;
        C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) aCListenerS4S0300000_2.l1;
        Aweme aweme = (Aweme) aCListenerS4S0300000_2.l2;
        teenRecommendC2Card.getClass();
        TeenRecommendC2Card.LIZLLL(view, c2ItemViewHolder, aweme, "click_name");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.ui.c2.TeenRecommendC2Card$onBindData$4", "com_ss_android_ugc_aweme_teen_recommendfeed_ui_c2_TeenRecommendC2Card$onBindData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$156(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C0QVZ) aCListenerS4S0300000_2.l1).a.invoke((InfiniClipOriginalData) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.cro2.UnifyCropThumbnailItemAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_crop_UnifyCropThumbnailItemAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$157(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((UnifyEditorNavigationScene) aCListenerS4S0300000_2.l1).getUiActions().LIZ.invoke((AbstractC767830TxS) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.navigation.UnifyEditorNavigationScene$onActivityCreated$2$invoke$lambda$6$lambda$5$lambda$4$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_navigation_UnifyEditorNavigationScene$onActivityCreated$2$invoke$lambda$6$lambda$5$lambda$4$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$158(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C1329580kav) aCListenerS4S0300000_2.l0).LIZ((User) aCListenerS4S0300000_2.l1, (Challenge) aCListenerS4S0300000_2.l2, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.vie.TopicDetailDescViewHolder$bindAttrs$1", "com_ss_android_ugc_aweme_topic_ui_viewholder_TopicDetailDescViewHolder$bindAttrs$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$159(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C1329580kav) aCListenerS4S0300000_2.l0).LIZ((User) aCListenerS4S0300000_2.l1, (Challenge) aCListenerS4S0300000_2.l2, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.vie.TopicDetailDescViewHolder$bindAttrs$2", "com_ss_android_ugc_aweme_topic_ui_viewholder_TopicDetailDescViewHolder$bindAttrs$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        int adapterPosition = ((C13355054k) aCListenerS4S0300000_2.l0).getAdapterPosition();
        ((C1404805Vb) aCListenerS4S0300000_2.l1).th(adapterPosition, false, (Room) ((ArrayList) ((C13354054j) aCListenerS4S0300000_2.l2).a).get(adapterPosition));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.LiveEndRecommendPadWidget$LiveEndRecommendContainerAdapter$onCreateViewHolder$1", "com_bytedance_android_livesdk_chatroom_end_LiveEndRecommendPadWidget$LiveEndRecommendContainerAdapter$onCreateViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$160(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C1329580kav) aCListenerS4S0300000_2.l0).LIZJ((Challenge) aCListenerS4S0300000_2.l1, false);
        Context context = ((ViewGroup) aCListenerS4S0300000_2.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1472105im.LIZ(context, (Challenge) aCListenerS4S0300000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.vie.TopicDetailDescViewHolder$bindDesc$1", "com_ss_android_ugc_aweme_topic_ui_viewholder_TopicDetailDescViewHolder$bindDesc$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$162(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function3 function3 = (Function3) aCListenerS4S0300000_2.l0;
        Intrinsics.checkNotNull(view);
        function3.invoke(view, (C2271641Dp1) aCListenerS4S0300000_2.l1, Integer.valueOf(((C2271721Dp9) aCListenerS4S0300000_2.l2).getLayoutPosition()));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.bot.con4.VisionSearchItemLiveViewHolder$bindView$1", "com_ss_android_ugc_aweme_visionsearch_ui_bottom_content_VisionSearchItemLiveViewHolder$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$163(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((WatchLaterVideoBaseCard) aCListenerS4S0300000_2.l0).LJI((C1B9D) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.pa.WatchLaterVideoBaseCard$onBindData$1", "com_ss_android_ugc_aweme_watchlater_ui_panel_WatchLaterVideoBaseCard$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$165(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((View) aCListenerS4S0300000_2.l1).setVisibility(8);
            C1499005n7 c1499005n7 = (C1499005n7) ((Ref.ObjectRef) aCListenerS4S0300000_2.l2).element;
            if (c1499005n7 != null) {
                c1499005n7.Yk1(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ut.WatchLaterDiversionUtils$initDiversionInfoView$2$invoke$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_watchlater_utils_WatchLaterDiversionUtils$initDiversionInfoView$2$invoke$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$166(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((PendantClosedSignalCollectDialog) aCListenerS4S0300000_2.l0).changeOptionSelected((DuxTextView) aCListenerS4S0300000_2.l1, (C1284704te) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.po.gol3.PendantClosedSignalCollectDialog$initView$2$1$1", "com_ss_android_ugc_campaign_popup_gold_PendantClosedSignalCollectDialog$initView$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$170(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        InterfaceC801320VOt interfaceC801320VOt = (InterfaceC801320VOt) aCListenerS4S0300000_2.l0;
        C801270VOo c801270VOo = (C801270VOo) interfaceC801320VOt;
        c801270VOo.LIZ(aCListenerS4S0300000_2.l2, (Map) aCListenerS4S0300000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BDAccountCoreApiImpl$2", "com_bytedance_sdk_account_impl_BDAccountCoreApiImpl$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$171(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C2196471Ar4) aCListenerS4S0300000_2.l1).a.onArtistClick(((NetAlbum) aCListenerS4S0300000_2.l2).getArtists());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.al.vie.MusicCardAlbumHeadHolder$bindAlbumInfo$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_musiccard_album_viewholder_MusicCardAlbumHeadHolder$bindAlbumInfo$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$172(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C2196211Aqe) aCListenerS4S0300000_2.l1).a.onMusicClick(((Track) aCListenerS4S0300000_2.l2).getId(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.al.vie.MusicCardAlbumSongHolder$bindSongWithCopyRight$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_musiccard_album_viewholder_MusicCardAlbumSongHolder$bindSongWithCopyRight$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$173(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function1<IMarkdownTextView, Unit> function1;
        aCListenerS4S0300000_2.getClass();
        if (((C1IXW) aCListenerS4S0300000_2.l0).getEnableClick() && (function1 = ((C1IXO) aCListenerS4S0300000_2.l1).LJFF) != null) {
            function1.invoke((IMarkdownTextView) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.widgethandlers.MarkdownCustomViewWidgetHandler$setWidgetClickListener$2", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_widgethandlers_MarkdownCustomViewWidgetHandler$setWidgetClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$174(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1572400quZ c1572400quZ = (C1572400quZ) aCListenerS4S0300000_2.l0;
        Intrinsics.checkNotNull(view);
        Aweme aweme = (Aweme) aCListenerS4S0300000_2.l1;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS4S0300000_2.l2;
        c1572400quZ.getClass();
        C1572400quZ.LJI(view, aweme, onClickListener, "blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.c2.com3.C2AdOuterBottomCardComponent$onBind$1", "com_ss_android_ugc_aweme_ad_c2_component_C2AdOuterBottomCardComponent$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$175(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1572400quZ c1572400quZ = (C1572400quZ) aCListenerS4S0300000_2.l0;
        Intrinsics.checkNotNull(view);
        Aweme aweme = (Aweme) aCListenerS4S0300000_2.l1;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS4S0300000_2.l2;
        c1572400quZ.getClass();
        C1572400quZ.LJI(view, aweme, onClickListener, "name");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.c2.com3.C2AdOuterBottomCardComponent$onBind$3$1", "com_ss_android_ugc_aweme_ad_c2_component_C2AdOuterBottomCardComponent$onBind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$176(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1572400quZ c1572400quZ = (C1572400quZ) aCListenerS4S0300000_2.l0;
        Intrinsics.checkNotNull(view);
        Aweme aweme = (Aweme) aCListenerS4S0300000_2.l1;
        View.OnClickListener onClickListener = (View.OnClickListener) aCListenerS4S0300000_2.l2;
        c1572400quZ.getClass();
        C1572400quZ.LJI(view, aweme, onClickListener, UGCMonitor.TYPE_PHOTO);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.c2.com3.C2AdOuterBottomCardComponent$onBind$4$1", "com_ss_android_ugc_aweme_ad_c2_component_C2AdOuterBottomCardComponent$onBind$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$179(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        Editable text;
        EditText editText = ((C05DU) aCListenerS4S0300000_2.l0).g;
        String simpleName = null;
        if (editText != null) {
            EditText editText2 = (EditText) aCListenerS4S0300000_2.l1;
            if (editText2 != null) {
                text = editText2.getText();
            } else {
                text = null;
            }
            editText.setText(text);
        }
        ((AlertDialog) aCListenerS4S0300000_2.l2).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.msg5.ms.UpdateVewHolder$showDialog$3$4", "com_ss_android_ugc_aweme_im_sdk_debug_msgmock_msg_UpdateVewHolder$showDialog$3$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!((Boolean) ((Function0) aCListenerS4S0300000_2.l0).invoke()).booleanValue()) {
            ((Function1) aCListenerS4S0300000_2.l1).invoke(Integer.valueOf(((C1264304qM) aCListenerS4S0300000_2.l2).getAdapterPosition()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.MarkHighlightController$HighlightViewAdapter$HighlightPreviewViewHolder$1", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_MarkHighlightController$HighlightViewAdapter$HighlightPreviewViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function2<Dialog, View, Unit> function2 = ((C1261704pw) aCListenerS4S0300000_2.l0).LIZIZ;
        if (function2 != null) {
            function2.invoke((com.bytedance.android.livesdk.ktvimpl.base.view.CommonBottomDialog) aCListenerS4S0300000_2.l1, (TextView) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.v.CommonBottomDialog$getDefaultItemTextView$1$1", "com_bytedance_android_livesdk_ktvimpl_base_view_CommonBottomDialog$getDefaultItemTextView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C13361054q) aCListenerS4S0300000_2.l0).h2((C409370Fue) aCListenerS4S0300000_2.l1, (C409370Fue) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.lin18.v.AnchorLinkVideoListViewHolder$bindLinkVideo$1", "com_bytedance_android_livesdk_linkvideo_view_AnchorLinkVideoListViewHolder$bindLinkVideo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C13361054q) aCListenerS4S0300000_2.l0).h2((C409370Fue) aCListenerS4S0300000_2.l1, (C409370Fue) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.lin18.v.AnchorLinkVideoListViewHolder$bindLinkVideo$2", "com_bytedance_android_livesdk_linkvideo_view_AnchorLinkVideoListViewHolder$bindLinkVideo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((InterfaceC1272504rg) aCListenerS4S0300000_2.l0).onClose();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C126C) aCListenerS4S0300000_2.l1, (View) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.CGLynxCard$showErrorView$2", "com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxCard$showErrorView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS4S0300000_2.l0, 800L)) {
            ((Function1) aCListenerS4S0300000_2.l1).invoke((View) aCListenerS4S0300000_2.l0);
            DuxToast.showText(((View) aCListenerS4S0300000_2.l2).getContext(), "已清除");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.deb.HangoutDebugToolDialog$setClearKevaListener$$inlined$setDebounceClickListener$default$1", "com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog$setClearKevaListener$$inlined$setDebounceClickListener$default$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS4S0300000_2.l0, 800L)) {
            DuxToast.showText((Activity) aCListenerS4S0300000_2.l1, "图片暂时无法下载");
            ((PinchBtmBarPresenter) aCListenerS4S0300000_2.l2).LJJJ(Boolean.FALSE, "download");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.bar6.PinchBtmBarPresenter$setupDownload$$inlined$setDebounceClickListener$default$2", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_bar_PinchBtmBarPresenter$setupDownload$$inlined$setDebounceClickListener$default$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_host_poi_view_PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$2", "com_bytedance_locallife_host_poi_view_PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickAnchorListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.PoiCityFeedDitoView$onBindData$lambda$5$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_host_poi_view_PoiCityFeedDitoView$onBindData$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((Dialog) aCListenerS4S0300000_2.l0).dismiss();
        ((BdpAnchorConfig.PopupWindowListener) aCListenerS4S0300000_2.l1).onCancel((HashMap) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pag.MiniAnchorView$update$1$1", "com_minigame_merge_miniapp_page_MiniAnchorView$update$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((AbsMoreMenuDialog) aCListenerS4S0300000_2.l0).openAwemeUserProfile((FollowAwemeModel) aCListenerS4S0300000_2.l1, (Function1) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.AbsMoreMenuDialog$setClickToOpenAwemeUserProfile$1$1$1", "com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog$setClickToOpenAwemeUserProfile$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        ((Ref.BooleanRef) aCListenerS4S0300000_2.l0).element = true;
        ((Function0) aCListenerS4S0300000_2.l1).invoke();
        View view2 = ((VideoImageMixedController) aCListenerS4S0300000_2.l2).LJIIIZ;
        String simpleName = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchCutsameLayout");
            view2 = null;
        }
        view2.setVisibility(8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.mix7.VideoImageMixedController$initSmartVideoAnchorViewStub$7", "com_ss_android_ugc_aweme_album_ui_mixed_VideoImageMixedController$initSmartVideoAnchorViewStub$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((Function1) aCListenerS4S0300000_2.l1).invoke(((C20670215nl) aCListenerS4S0300000_2.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.ShareTokenPlatformViewFactory$createSharePlatformItems$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_backflow_textcode_ShareTokenPlatformViewFactory$createSharePlatformItems$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((Function0) aCListenerS4S0300000_2.l1).invoke();
            ((LynxDislikePanel) aCListenerS4S0300000_2.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.com.new8.dis1.pa.LynxDislikePanel$show$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_common_newarchitecture_dislike_panel_LynxDislikePanel$show$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((LikePresenter) aCListenerS4S0300000_2.l1).LIZ((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.car.ba.int5.lik.LikePresenter$bindDiggClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_card_base_interactive_like_LikePresenter$bindDiggClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function1<C2204431B9i, Unit> function1;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && (function1 = ((C2RecommendHolder) aCListenerS4S0300000_2.l1).h.LJIIJJI) != null) {
            function1.invoke((C2204431B9i) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.C2RecommendHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_ui_C2RecommendHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecLiveAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecLiveAdCard$onBindData$1", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecLiveAdCard$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecLiveAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecLiveAdCard$onBindData$2", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecLiveAdCard$onBindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecPhotosAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecPhotosAdCard$onBindData$1", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecPhotosAdCard$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecPhotosAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecPhotosAdCard$onBindData$2", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecPhotosAdCard$onBindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecVideoAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecVideoAdCard$onBindData$1", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecVideoAdCard$onBindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemTopView$bindData$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C2RecVideoAdCard) aCListenerS4S0300000_2.l0).onClick((C2Model) aCListenerS4S0300000_2.l1, (C2ItemViewHolder) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2RecVideoAdCard$onBindData$2", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2RecVideoAdCard$onBindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1329550kas c1329550kas = (C1329550kas) aCListenerS4S0300000_2.l0;
        User user = (User) aCListenerS4S0300000_2.l1;
        Challenge challenge = (Challenge) aCListenerS4S0300000_2.l2;
        c1329550kas.getClass();
        C1329550kas.LJIJJLI(user, challenge, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.NormalAttrsWidget$observeAttr$1$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_NormalAttrsWidget$observeAttr$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1329550kas c1329550kas = (C1329550kas) aCListenerS4S0300000_2.l0;
        User user = (User) aCListenerS4S0300000_2.l1;
        Challenge challenge = (Challenge) aCListenerS4S0300000_2.l2;
        c1329550kas.getClass();
        C1329550kas.LJIJJLI(user, challenge, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.NormalAttrsWidget$observeAttr$1$2", "com_ss_android_ugc_aweme_challenge_ui_header_widget_NormalAttrsWidget$observeAttr$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1329550kas c1329550kas = (C1329550kas) aCListenerS4S0300000_2.l0;
        User user = (User) aCListenerS4S0300000_2.l1;
        Challenge challenge = (Challenge) aCListenerS4S0300000_2.l2;
        c1329550kas.getClass();
        C1329550kas.LJIJJLI(user, challenge, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.NormalAttrsWidget$observeAttr$1$3", "com_ss_android_ugc_aweme_challenge_ui_header_widget_NormalAttrsWidget$observeAttr$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C19382910lc) aCListenerS4S0300000_2.l1).j2((User) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_closefriends_CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C19382910lc) aCListenerS4S0300000_2.l1).j2((User) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_closefriends_CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((RecyclerView.ViewHolder) aCListenerS4S0300000_2.l0).getAdapterPosition();
        C059V c059v = ((MomentListAdapter) aCListenerS4S0300000_2.l1).c;
        if (c059v != null) {
            c059v.LIZ((C1402430mUQ) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ada.MomentListAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_closefriends_moment_adapter_MomentListAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C19382910lc) aCListenerS4S0300000_2.l1).j2((User) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_closefriends_CloseFriendsItemHolder$bindOnChange$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((QuickCollectPopupWindowHorizontal) aCListenerS4S0300000_2.l1).LJIILIIL(((QuickCollectPopupWindowHorizontal.AvatarViewHolder) aCListenerS4S0300000_2.l2).LIZJ, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.collectfolder.ui.QuickCollectPopupWindowHorizontal$AvatarViewHolder$bindHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_collection_collectfolder_ui_QuickCollectPopupWindowHorizontal$AvatarViewHolder$bindHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function2<? super DetailPromotion, ? super Integer, Unit> function2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && (function2 = ((ECSingleProCardVPAdapter) aCListenerS4S0300000_2.l1).b) != null) {
            function2.invoke((DetailPromotion) aCListenerS4S0300000_2.l2, 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.car.ECSingleProCardVPAdapter$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_card_ECSingleProCardVPAdapter$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function1<? super DetailPromotion, Unit> function1;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && (function1 = ((ECSingleProCardVPAdapter) aCListenerS4S0300000_2.l1).c) != null) {
            function1.invoke((DetailPromotion) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.car.ECSingleProCardVPAdapter$special$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_commerce_sdk_card_ECSingleProCardVPAdapter$special$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function2<? super C1029800cnP, ? super Integer, Unit> function2 = ((C1099704Bs) aCListenerS4S0300000_2.l0).b;
        if (function2 != null) {
            C1029800cnP c1029800cnP = (C1029800cnP) aCListenerS4S0300000_2.l1;
            function2.invoke(c1029800cnP, Integer.valueOf(((List) aCListenerS4S0300000_2.l2).indexOf(c1029800cnP)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.pro14.ProductCardViewPagerAdapter$1$1", "com_ss_android_ugc_aweme_commerce_sdk_feed_video_product_ProductCardViewPagerAdapter$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C05G0) aCListenerS4S0300000_2.l1).a.invoke((Option) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFeelGoodBottomBarView$ResultAdapter$ViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_discover_widget_SearchFeelGoodBottomBarView$ResultAdapter$ViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityFeedDitoView$onBindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aCListenerS4S0300000_2.l1).getClickAnchorListener().invoke((Aweme) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiCityFeedDitoView$onBindData$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityFeedDitoView$onBindData$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$68(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            AppCompatDialog appCompatDialog = (AppCompatDialog) ((Ref.ObjectRef) aCListenerS4S0300000_2.l1).element;
            if (appCompatDialog != null) {
                appCompatDialog.dismiss();
            }
            ((C05DI) aCListenerS4S0300000_2.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.v.DefaultDownloadDialog$show$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_diversion_view_DefaultDownloadDialog$show$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$69(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            AppCompatDialog appCompatDialog = (AppCompatDialog) ((Ref.ObjectRef) aCListenerS4S0300000_2.l1).element;
            if (appCompatDialog != null) {
                appCompatDialog.dismiss();
            }
            ((C05DI) aCListenerS4S0300000_2.l2).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.div.v.DefaultDownloadDialog$show$$inlined$setDebounceClickListener$5", "com_ss_android_ugc_aweme_diversion_view_DefaultDownloadDialog$show$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C19260510Gq) aCListenerS4S0300000_2.l1).y.onClick((View) aCListenerS4S0300000_2.l0, (Aweme) aCListenerS4S0300000_2.l2, "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ada.FavoritesFolderVideoListAdapter$onBindBasicViewHolder$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_adapter_FavoritesFolderVideoListAdapter$onBindBasicViewHolder$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 800L)) {
            ((FavoritesSubFragmentVideoList) aCListenerS4S0300000_2.l0).WV((Context) aCListenerS4S0300000_2.l2, (TextView) aCListenerS4S0300000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$updateTitleBar$3$1$3", "com_ss_android_ugc_aweme_favorites_ui_video_sub_FavoritesSubFragmentVideoList$updateTitleBar$3$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$72(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1335450kkO) aCListenerS4S0300000_2.l1).h2((TrendCollectInfoStruct) aCListenerS4S0300000_2.l2, "flash_collection_camera");
            ((C1335450kkO) aCListenerS4S0300000_2.l1).i2("flash_collection_camera");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_favorites_viewholder_TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            C1335760kkt c1335760kkt = (C1335760kkt) aCListenerS4S0300000_2.l1;
            FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) aCListenerS4S0300000_2.l2;
            c1335760kkt.getClass();
            C1335760kkt.i2(flashMobInfoStruct, "flash_collection_other");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            C1335760kkt c1335760kkt = (C1335760kkt) aCListenerS4S0300000_2.l1;
            FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) aCListenerS4S0300000_2.l2;
            c1335760kkt.getClass();
            C1335760kkt.i2(flashMobInfoStruct, "flash_collection_camera");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_favorites_viewholder_FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$75(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1335760kkt) aCListenerS4S0300000_2.l1).h2((FlashMobInfoStruct) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_favorites_viewholder_FlashMobCollectViewHolder$bindViewHolder$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$76(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1335760kkt) aCListenerS4S0300000_2.l1).h2((FlashMobInfoStruct) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FlashMobCollectViewHolder$updateUIStyle$lambda$8$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_FlashMobCollectViewHolder$updateUIStyle$lambda$8$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$77(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1335450kkO) aCListenerS4S0300000_2.l1).h2((TrendCollectInfoStruct) aCListenerS4S0300000_2.l2, "flash_collection_other");
            ((C1335450kkO) aCListenerS4S0300000_2.l1).i2("flash_collection_other");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$78(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1335450kkO) aCListenerS4S0300000_2.l1).h2((TrendCollectInfoStruct) aCListenerS4S0300000_2.l2, "flash_collection_camera");
            ((C1335450kkO) aCListenerS4S0300000_2.l1).i2("flash_collection_camera");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_favorites_viewholder_TrendCollectViewHolder$bindTrend$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CoCreateActionPresenter) aCListenerS4S0300000_2.l1).LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.v.CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_feed_cocreate_panel_view_CoCreateVerticalItemView$bindData$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$80(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C21618619cL) aCListenerS4S0300000_2.l1).a.LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_cocreate_panel_BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$81(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C21618619cL) aCListenerS4S0300000_2.l1).a.LJII((CoCreatorStruct) aCListenerS4S0300000_2.l2, "co_publish_panel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_feed_cocreate_panel_BaseCoCreatorItem$onBind$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$82(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function0 function0;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && ((function0 = (Function0) aCListenerS4S0300000_2.l1) == null || function0.invoke() == null)) {
            ((C1245604nL) aCListenerS4S0300000_2.l2).LIZIZ.invoke(C1245604nL.LIZLLL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.blocking.BlockingWordsTipBinder$bindViewHolder$$inlined$debounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_blocking_BlockingWordsTipBinder$bindViewHolder$$inlined$debounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$83(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Function0 function0;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0) && ((function0 = (Function0) aCListenerS4S0300000_2.l1) == null || function0.invoke() == null)) {
            ((C1245604nL) aCListenerS4S0300000_2.l2).LIZJ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.blocking.BlockingWordsTipBinder$bindViewHolder$$inlined$debounceClickListener$2", "com_ss_android_ugc_aweme_feed_danmaku_blocking_BlockingWordsTipBinder$bindViewHolder$$inlined$debounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$84(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((C1262704q6) aCListenerS4S0300000_2.l1).b.invoke((C1262904q8) aCListenerS4S0300000_2.l2, (View) aCListenerS4S0300000_2.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuPermissionPanel$SimpleAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuPermissionPanel$SimpleAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$85(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((LongPressPanelAbsModule) aCListenerS4S0300000_2.l1).LJJII();
            ((Function1) aCListenerS4S0300000_2.l2).invoke((View) aCListenerS4S0300000_2.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.LongPressPanelAbsModule$setOnClickHideListener$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_LongPressPanelAbsModule$setOnClickHideListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$86(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((InterfaceC918403bf) aCListenerS4S0300000_2.l1).LIZ((InterfaceC904803Yt) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pause_mode.fra1.f.ui.FeedPauseModeBottomTabModule$show$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_pause_mode_framework_feed_ui_FeedPauseModeBottomTabModule$show$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$87(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((InterfaceC918403bf) aCListenerS4S0300000_2.l1).LIZ((InterfaceC904803Yt) aCListenerS4S0300000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pause_mode.fra1.f.ui.FeedPauseModeBottomTabModule$showUseBottomTabApi$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_pause_mode_framework_feed_ui_FeedPauseModeBottomTabModule$showUseBottomTabApi$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$89(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((InterfaceC1031800cqd) aCListenerS4S0300000_2.l1).LJIILLIIL(((FeedSlidesHotAreaPresenter) aCListenerS4S0300000_2.l2).h);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSlidesHotAreaPresenter$initEventListener$lambda$12$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedSlidesHotAreaPresenter$initEventListener$lambda$12$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(((PropDetailDialog) aCListenerS4S0300000_2.l0).newAccountListDialog((ViewGroup) aCListenerS4S0300000_2.l1, (C0A9T) aCListenerS4S0300000_2.l2));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.pro24.PropDetailDialog$setAccountInfo$1", "com_bytedance_android_gamecp_business_props_PropDetailDialog$setAccountInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$90(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((InterfaceC1031800cqd) aCListenerS4S0300000_2.l1).LJJIIJZLJL(((FeedSlidesHotAreaPresenter) aCListenerS4S0300000_2.l2).h);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSlidesHotAreaPresenter$initEventListener$lambda$12$lambda$11$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedSlidesHotAreaPresenter$initEventListener$lambda$12$lambda$11$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$91(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((FeedQuickSharePopupWindow) aCListenerS4S0300000_2.l1).LIZJ(((C058Z) aCListenerS4S0300000_2.l2).LIZLLL, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.long_click.FeedQuickSharePopupWindow$AvatarViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_share_long_click_FeedQuickSharePopupWindow$AvatarViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$93(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1367280lZj c1367280lZj = (C1367280lZj) aCListenerS4S0300000_2.l0;
        c1367280lZj.LJII.onNext(aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.v.in.mai.FilterTabListView$appendExtraViewActual$1", "com_ss_android_ugc_aweme_filter_view_internal_main_FilterTabListView$appendExtraViewActual$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$94(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        FlashMobDetailBottomSheet flashMobDetailBottomSheet = (FlashMobDetailBottomSheet) aCListenerS4S0300000_2.l0;
        flashMobDetailBottomSheet.onBottomItemClick((FrameLayout) aCListenerS4S0300000_2.l1, (LinearLayout) aCListenerS4S0300000_2.l2, flashMobDetailBottomSheet.getOnCreateFlashMob());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$configBottomLayoutNewStyle$createLayout$1$1", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailBottomSheet$configBottomLayoutNewStyle$createLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$95(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        FlashMobDetailBottomSheet flashMobDetailBottomSheet = (FlashMobDetailBottomSheet) aCListenerS4S0300000_2.l0;
        flashMobDetailBottomSheet.onBottomItemClick((FrameLayout) aCListenerS4S0300000_2.l1, (LinearLayout) aCListenerS4S0300000_2.l2, flashMobDetailBottomSheet.getOnJoinFlashMob());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailBottomSheet$configBottomLayoutNewStyle$joinLayout$1$1", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailBottomSheet$configBottomLayoutNewStyle$joinLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$97(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((DebugPanelManager) aCListenerS4S0300000_2.l0).LJIILJJIL((FragmentActivity) aCListenerS4S0300000_2.l1, (View) aCListenerS4S0300000_2.l2, !r3.LIZIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$4", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$98(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C0WUD) aCListenerS4S0300000_2.l0).LIZ((FragmentActivity) aCListenerS4S0300000_2.l1, (View) aCListenerS4S0300000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.MoreDebugPanel$initView$3", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_MoreDebugPanel$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        LottieAnimationView lottieAnimationView;
        aCListenerS4S0300000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((AlertDialog) aCListenerS4S0300000_2.l0).hide();
            LoadingLottieView loadingLottieView = ((C1199720hDT) aCListenerS4S0300000_2.l1).c;
            if (loadingLottieView != null && (lottieAnimationView = loadingLottieView.a) != null) {
                lottieAnimationView.playAnimation();
            }
            ((Function0) aCListenerS4S0300000_2.l2).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.loa5.fra.SearchLoadingFragment$isNetworkAvailable$3", "com_ss_android_ugc_aweme_search_vision_loading_fragment_SearchLoadingFragment$isNetworkAvailable$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS4S0300000_2 r4, android.view.View r5) {
        /*
            java.lang.Object r0 = r4.l0
            X.0ke3 r0 = (X.C1331520ke3) r0
            T r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.l0
            X.0ke3 r0 = (X.C1331520ke3) r0
            T r0 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isDelete()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.l1
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            android.content.Context r1 = r0.getContext()
            r0 = 2131867363(0x7f11b6e3, float:1.9368766E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            goto L60
        L36:
            java.lang.Object r2 = r4.l2
            X.05jg r2 = (X.InterfaceC1477705jg) r2
            if (r2 == 0) goto L49
            java.lang.Object r0 = r4.l0
            X.0ke3 r0 = (X.C1331520ke3) r0
            T r1 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            java.lang.String r0 = r0.h
            r2.onClick(r5, r1, r0)
        L49:
            java.lang.Object r3 = r4.l2
            X.05jg r3 = (X.InterfaceC1477705jg) r3
            if (r3 == 0) goto L60
            java.lang.Object r0 = r4.l0
            X.0ke3 r0 = (X.C1331520ke3) r0
            T r2 = r0.a
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            java.lang.String r1 = r0.h
            int r0 = r0.getItemViewType()
            r3.onClickWithType(r5, r2, r1, r0)
        L60:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Laf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lbb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Laf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lbb
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Laf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laf
            r2.<init>()     // Catch: java.lang.Exception -> Laf
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Laf
            r2.append(r0)     // Catch: java.lang.Exception -> Laf
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Laf
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> Laf
            r2.append(r0)     // Catch: java.lang.Exception -> Laf
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Laf
            if (r5 == 0) goto L92
            goto L94
        L92:
            r0 = 0
            goto L9c
        L94:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> Laf
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Laf
        L9c:
            r2.append(r0)     // Catch: java.lang.Exception -> Laf
            r2.append(r1)     // Catch: java.lang.Exception -> Laf
            r2.append(r3)     // Catch: java.lang.Exception -> Laf
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Laf
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Laf
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Laf
            return
        Laf:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.cha2.ada.DetailAwemeViewHolderV2$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_challenge_adapter_DetailAwemeViewHolderV2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS4S0300000_2.LIZ$1(Y.ACListenerS4S0300000_2, android.view.View):void");
    }

    public static void LIZ$102(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            Intrinsics.checkNotNull(view);
            if (((Boolean) ((Function2) aCListenerS4S0300000_2.l0).invoke((AIDoubleTopic) aCListenerS4S0300000_2.l1, Boolean.valueOf(!((C1298304vq) aCListenerS4S0300000_2.l2).b.isSelected()))).booleanValue()) {
                ((C1298304vq) aCListenerS4S0300000_2.l2).b.setSelected(((AIDoubleTopic) aCListenerS4S0300000_2.l1).isSelected());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.AIDoubleTopicDialog$TopicHolder$bind$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_aidouble_AIDoubleTopicDialog$TopicHolder$bind$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$105(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((FamiliarInviteShareDialog) aCListenerS4S0300000_2.l0).reportOnClick(((InterfaceC1245004nF) aCListenerS4S0300000_2.l1).getPlatform());
        ((InterfaceC1245004nF) aCListenerS4S0300000_2.l1).LIZ(((ViewGroup) aCListenerS4S0300000_2.l2).getContext());
        ((FamiliarInviteShareDialog) aCListenerS4S0300000_2.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.di.FamiliarInviteShareDialog$inflateChannels$1$1$1", "com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog$inflateChannels$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$108(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C1689120twp.LJ("landscape", ((LandscapeFeedItem) aCListenerS4S0300000_2.l1).getAweme(), (HashMap) aCListenerS4S0300000_2.l0);
            ((C2295408sH) aCListenerS4S0300000_2.l2).LLJZ().Ol1(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.con7.bo.LandscapeLVPlusIconPresenterV2$init$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_control_bottombar_LandscapeLVPlusIconPresenterV2$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$109(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            LandscapeCacheVideoPresenter landscapeCacheVideoPresenter = (LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1;
            if (!landscapeCacheVideoPresenter.c) {
                Aweme aweme = landscapeCacheVideoPresenter.a;
                if (aweme != null) {
                    DownLoadUtils.LIZ.LIZIZ(landscapeCacheVideoPresenter.getQContext().context(), CollectionsKt__CollectionsJVMKt.listOf(aweme), new ALambdaS277S0300000_2(aweme, (LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1, (FragmentActivity) aCListenerS4S0300000_2.l2, 3));
                }
            } else {
                DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
                Aweme aweme2 = landscapeCacheVideoPresenter.a;
                downLoadUtils.getClass();
                if (DownLoadUtils.LIZLLL(aweme2) && ((LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1).c) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "视频已加入缓存", null, null, 0, true, null, false, 220, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.LandscapeCacheVideoPresenter$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_LandscapeCacheVideoPresenter$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$11(Y.ACListenerS4S0300000_2 r7, android.view.View r8) {
        /*
            java.lang.Object r0 = r7.l0
            com.bytedance.android.live.broadcast.AnnouncementDataSource r0 = (com.bytedance.android.live.broadcast.AnnouncementDataSource) r0
            r4 = 0
            if (r0 == 0) goto L58
            X.09B5<com.bytedance.android.livesdk.announce.AnnouncementInfo> r0 = r0.b
            if (r0 == 0) goto L58
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.announce.AnnouncementInfo r0 = (com.bytedance.android.livesdk.announce.AnnouncementInfo) r0
            r5 = 0
            if (r0 == 0) goto L58
            java.lang.Long r0 = r0.groupRemindTime
            if (r0 == 0) goto L58
            long r2 = r0.longValue()
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L58
            java.lang.Object r0 = r7.l2
            com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog r0 = (com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog) r0
            java.util.List<java.lang.Long> r1 = r0.fanGroupMentionTimeList
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            int r1 = r1.indexOf(r0)
            r0 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.Object r0 = r7.l1
            X.0WEI r0 = (X.C0WEI) r0
            if (r0 == 0) goto L45
            r0.LIZJ(r1)
        L45:
            java.lang.Object r0 = r7.l1
            X.0WEI r0 = (X.C0WEI) r0
            if (r0 == 0) goto L4e
            r0.LIZIZ()
        L4e:
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.String r0 = "livesdk_livenoticetime_click"
            r1.sendLog(r0)
            goto L6b
        L58:
            java.lang.Object r1 = r7.l1
            X.0WEI r1 = (X.C0WEI) r1
            if (r1 == 0) goto L45
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r1.LIZJ(r0)
            goto L45
        L6b:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb7
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lc3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb7
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb7
            if (r0 == 0) goto Lc3
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb7
            r2.<init>()     // Catch: java.lang.Exception -> Lb7
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb7
            r2.append(r0)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> Lb7
            r2.append(r0)     // Catch: java.lang.Exception -> Lb7
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb7
            if (r8 == 0) goto La4
            java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb7
        La4:
            r2.append(r4)     // Catch: java.lang.Exception -> Lb7
            r2.append(r1)     // Catch: java.lang.Exception -> Lb7
            r2.append(r3)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb7
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb7
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb7
            return
        Lb7:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.di.AnnounceShowSettingDialog$initFansGroupNotifyClick$2"
            java.lang.String r2 = "com_bytedance_android_live_broadcast_dialog_AnnounceShowSettingDialog$initFansGroupNotifyClick$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS4S0300000_2.LIZ$11(Y.ACListenerS4S0300000_2, android.view.View):void");
    }

    public static void LIZ$110(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter landscapeCacheVideoPresenter = (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1;
            if (!landscapeCacheVideoPresenter.b) {
                Aweme aweme = landscapeCacheVideoPresenter.a;
                if (aweme != null) {
                    DownLoadUtils.LIZ.LIZIZ(landscapeCacheVideoPresenter.getQContext().context(), CollectionsKt__CollectionsJVMKt.listOf(aweme), new ALambdaS277S0300000_2(aweme, (com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1, (FragmentActivity) aCListenerS4S0300000_2.l2, 4));
                }
            } else {
                DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
                Aweme aweme2 = landscapeCacheVideoPresenter.a;
                downLoadUtils.getClass();
                if (DownLoadUtils.LIZLLL(aweme2) && ((com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeCacheVideoPresenter) aCListenerS4S0300000_2.l1).b) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "视频已加入缓存", null, null, 0, true, null, false, 220, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.modulesv2.LandscapeCacheVideoPresenter$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modulesv2_LandscapeCacheVideoPresenter$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$114(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String authorUid;
        Aweme aweme;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            LandscapeFeedItem landscapeFeedItem = ((CoCreatorInfoPresenter) aCListenerS4S0300000_2.l1).l;
            if (landscapeFeedItem != null) {
                landscapeFeedItem.setCoCreatorModel((CoCreatorStruct) aCListenerS4S0300000_2.l2);
            }
            CoCreatorInfoPresenter coCreatorInfoPresenter = (CoCreatorInfoPresenter) aCListenerS4S0300000_2.l1;
            String str = ((CoCreatorStruct) aCListenerS4S0300000_2.l2).uid;
            LandscapeFeedItem landscapeFeedItem2 = coCreatorInfoPresenter.l;
            if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            coCreatorInfoPresenter.LLLJIL(Intrinsics.areEqual(str, authorUid));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.uim.cocreator.CoCreatorInfoPresenter$bindCoCreators$lambda$7$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_longervideo_landscape_home_uimodule_cocreator_CoCreatorInfoPresenter$bindCoCreators$lambda$7$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$115(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String authorUid;
        Aweme aweme;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            LandscapeFeedItem landscapeFeedItem = ((CoCreatorInfoPresenter) aCListenerS4S0300000_2.l1).l;
            if (landscapeFeedItem != null) {
                landscapeFeedItem.setCoCreatorModel((CoCreatorStruct) aCListenerS4S0300000_2.l2);
            }
            CoCreatorInfoPresenter coCreatorInfoPresenter = (CoCreatorInfoPresenter) aCListenerS4S0300000_2.l1;
            String str = ((CoCreatorStruct) aCListenerS4S0300000_2.l2).uid;
            LandscapeFeedItem landscapeFeedItem2 = coCreatorInfoPresenter.l;
            if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            coCreatorInfoPresenter.LLLJIL(Intrinsics.areEqual(str, authorUid));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.uim.cocreator.CoCreatorInfoPresenter$bindCoCreators$lambda$7$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_longervideo_landscape_home_uimodule_cocreator_CoCreatorInfoPresenter$bindCoCreators$lambda$7$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$116(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            if (!NetworkUtils.isNetworkAvailable(((LongVideoFeedSelectEpisodePresenter) aCListenerS4S0300000_2.l1).getQContext().context())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(QPresenterKt.getContext((LongVideoFeedSelectEpisodePresenter) aCListenerS4S0300000_2.l1), R.string.__res_0x7f117533, 0));
            } else {
                BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ((LongVideoFeedSelectEpisodePresenter) aCListenerS4S0300000_2.l1), null, null, new LongVideoFeedSelectEpisodePresenter$bind$1$1$1((LongVideoFeedSelectEpisodePresenter) aCListenerS4S0300000_2.l1, (VideoItemParams) aCListenerS4S0300000_2.l2, ((LongVideoFeedSelectEpisodePresenter) aCListenerS4S0300000_2.l1).getQContext().activity().getSupportFragmentManager(), null), 3, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoFeedSelectEpisodePresenter$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideo_presenter_LongVideoFeedSelectEpisodePresenter$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$123(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        Object systemService;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = (Context) aCListenerS4S0300000_2.l1;
            if (context != null) {
                systemService = context.getSystemService("clipboard");
            } else {
                systemService = null;
            }
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            ClipData clipDataNewPlainText = ClipData.newPlainText("show_text_dialog", C022P.LIZ(GsonUtil.toJson(((ShowTextDebugDialog) aCListenerS4S0300000_2.l2).aweme)));
            if (clipboardManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipDataNewPlainText);
            }
            if (((Context) aCListenerS4S0300000_2.l1) != null) {
                DuxToast.showText((Context) aCListenerS4S0300000_2.l1, "已复制到剪切板", 2);
            }
            ((ShowTextDebugDialog) aCListenerS4S0300000_2.l2).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.deb.ShowTextDebugDialog$bindClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_debug_ShowTextDebugDialog$bindClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$124(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            StringBuilder sb = StringBuilderCache.get();
            ((C2203671B6k) aCListenerS4S0300000_2.l1).getClass();
            sb.append("aweme://lynxview?hide_nav_bar=1&should_full_screen=1&use_gecko_first=1&channel=fe_lynx_history&use_bdx=1&dynamic=1&group=fe_lynx_history&enable_animax=1&trans_status_bar=1&enable_prefetch=1&bundle=template.js&landing=video&use_bdx_since=16.9.0&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_arch%2Ffe_lynx_history%2Ftemplate.js&hunter_redirect_success=1&enable_canvas_optimize=1&fallback_url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Ffe_lynx_main_web%2Flong_video_history%2Findex.html%3Fhide_nav_bar%3D1");
            sb.append("&enter_from=homepage_mediumvideo&is_reddot=");
            sb.append(((C2203671B6k) aCListenerS4S0300000_2.l1).LIZJ ? 1 : 0);
            SmartRouter.buildRoute(((View) aCListenerS4S0300000_2.l2).getContext(), StringBuilderCache.release(sb)).open();
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS4S0300000_2.l2, R.id.history_dot);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.052c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS4S0300000_2.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.MLVChannelHistoryEntranceHeaderHelper$createHeaderView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_ui_MLVChannelHistoryEntranceHeaderHelper$createHeaderView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$134(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            C20741615zH c20741615zH = ((BottomPoiWidget) aCListenerS4S0300000_2.l1).f;
            if (c20741615zH != null) {
                c20741615zH.LIZJ();
            }
            if (((BottomPoiWidget) aCListenerS4S0300000_2.l1).getContext() instanceof Activity) {
                Context context = ((BottomPoiWidget) aCListenerS4S0300000_2.l1).getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).finish();
            } else {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((BottomPoiWidget) aCListenerS4S0300000_2.l1).getContext(), ((PoiServiceButtonStruct) aCListenerS4S0300000_2.l2).getUrl());
                smartRouteBuildRoute.addFlags(603979776);
                smartRouteBuildRoute.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.de.bot.BottomPoiWidget$handleServiceBtn$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_detail_bottom_BottomPoiWidget$handleServiceBtn$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$135(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            PoiUgcRateDecorateView poiUgcRateDecorateView = (PoiUgcRateDecorateView) aCListenerS4S0300000_2.l1;
            poiUgcRateDecorateView.l = true;
            poiUgcRateDecorateView.I1();
            PoiUgcRateDecorateView poiUgcRateDecorateView2 = (PoiUgcRateDecorateView) aCListenerS4S0300000_2.l1;
            Function3<? super Boolean, ? super PoiUgcFeedItem, ? super Integer, Unit> function3 = poiUgcRateDecorateView2.h;
            if (function3 != null) {
                function3.invoke(Boolean.TRUE, (PoiUgcFeedItem) aCListenerS4S0300000_2.l2, Integer.valueOf(poiUgcRateDecorateView2.e));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.PoiUgcRateDecorateView$bindDiggBury$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PoiUgcRateDecorateView$bindDiggBury$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$136(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            PoiUgcRateDecorateView poiUgcRateDecorateView = (PoiUgcRateDecorateView) aCListenerS4S0300000_2.l1;
            poiUgcRateDecorateView.l = true;
            poiUgcRateDecorateView.I1();
            PoiUgcRateDecorateView poiUgcRateDecorateView2 = (PoiUgcRateDecorateView) aCListenerS4S0300000_2.l1;
            Function3<? super Boolean, ? super PoiUgcFeedItem, ? super Integer, Unit> function3 = poiUgcRateDecorateView2.h;
            if (function3 != null) {
                function3.invoke(Boolean.FALSE, (PoiUgcFeedItem) aCListenerS4S0300000_2.l2, Integer.valueOf(poiUgcRateDecorateView2.e));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.PoiUgcRateDecorateView$bindDiggBury$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_PoiUgcRateDecorateView$bindDiggBury$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        String string;
        String url = ((IBanUser) aCListenerS4S0300000_2.l0).getUrl();
        String simpleName = null;
        if (url != null) {
            Context context = (Context) aCListenerS4S0300000_2.l1;
            BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS4S0300000_2.l2;
            IFullScreenWebPageBuilder iFullScreenWebPageBuilderBuildFullScreenWebPage = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).buildFullScreenWebPage(context, url);
            Resources resources = context.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f1190ec);
            } else {
                string = null;
            }
            iFullScreenWebPageBuilderBuildFullScreenWebPage.setTitle(string).setHideNavBar(true).jump();
            bannedTipsDialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.LinkBannedUtil$showAnchorLinkBanDialog$bannedTipsDialog$1$1", "com_bytedance_android_live_liveinteract_utils_LinkBannedUtil$showAnchorLinkBanDialog$bannedTipsDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$141(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            View view2 = (View) aCListenerS4S0300000_2.l0;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            duxActionSheetBuilder.addAction(view2.getResources().getString(R.string.__res_0x7f116ad2), null, new ALambdaS588S0200000_12((PoiImgUploadPreviewList) aCListenerS4S0300000_2.l2, (Context) aCListenerS4S0300000_2.l1, 22));
            duxActionSheetBuilder.addAction(view2.getResources().getString(R.string.__res_0x7f116ad3), null, new ALambdaS588S0200000_12((PoiImgUploadPreviewList) aCListenerS4S0300000_2.l2, (Context) aCListenerS4S0300000_2.l1, 23));
            Context context = (Context) aCListenerS4S0300000_2.l1;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                duxActionSheetBuilder.build().show(supportFragmentManager, ((PoiImgUploadPreviewList) aCListenerS4S0300000_2.l2).b);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.up.PoiImgUploadPreviewList$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_upload_PoiImgUploadPreviewList$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$142(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            int adapterPosition = ((PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder) aCListenerS4S0300000_2.l1).getAdapterPosition();
            boolean z = false;
            if (adapterPosition >= 0 && adapterPosition < ((ArrayList) ((PoiUploadImgPreviewAdapter) aCListenerS4S0300000_2.l2).c).size()) {
                PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder poiUploadImgPreviewViewHolder = (PoiUploadImgPreviewAdapter.PoiUploadImgPreviewViewHolder) aCListenerS4S0300000_2.l1;
                if (adapterPosition > 0 && adapterPosition == ((ArrayList) poiUploadImgPreviewViewHolder.d.c).size() - 1) {
                    z = true;
                }
                ((ArrayList) poiUploadImgPreviewViewHolder.d.c).remove(adapterPosition);
                poiUploadImgPreviewViewHolder.d.notifyItemRemoved(adapterPosition);
                if (z) {
                    poiUploadImgPreviewViewHolder.d.notifyItemChanged(adapterPosition - 1, Boolean.FALSE);
                }
                PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = poiUploadImgPreviewViewHolder.d;
                Function1<? super Integer, Unit> function1 = poiUploadImgPreviewAdapter.d;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(((ArrayList) poiUploadImgPreviewAdapter.c).size()));
                }
                poiUploadImgPreviewViewHolder.d.LLLLIL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.up.PoiUploadImgPreviewAdapter$PoiUploadImgPreviewViewHolder$bind$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_poi_ui_upload_PoiUploadImgPreviewAdapter$PoiUploadImgPreviewViewHolder$bind$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$143(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        WindowManager.LayoutParams attributes;
        aCListenerS4S0300000_2.getClass();
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aCListenerS4S0300000_2.l0;
        PublicationExamineConfig config = (PublicationExamineConfig) aCListenerS4S0300000_2.l1;
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII("item_check_pop_show", new ALambdaS491S0200000_18(baseShortVideoContext, config, 25));
        Context context = ((CommonItemView) aCListenerS4S0300000_2.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String guideText = ((PublicationExamineConfig) aCListenerS4S0300000_2.l1).getGuideText();
        String simpleName = null;
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1f44, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e5z);
        C1DRD c1drd = new C1DRD();
        textView.setText(guideText);
        c1drd.LIZ.LJIILL = false;
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.05Vz
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context2, FrameLayout parentView) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                parentView.addView(viewInflate);
            }
        });
        c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f114e01), new DialogInterface.OnClickListener() { // from class: X.05Vy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    dialogInterface.dismiss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.PublicationExamineController$tryRenderPublicationExamineItem$showExamineTips$2$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, -1, c1drd);
        Window window = interfaceC428000GjbLIZ.LIZIZ().getWindow();
        int i = context.getResources().getDisplayMetrics().heightPixels;
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.height = i / 2;
            window.setAttributes(attributes);
        }
        interfaceC428000GjbLIZ.show();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pub12.pub13.PublicationExamineController$tryRenderPublicationExamineItem$3", "com_ss_android_ugc_aweme_publishcheck_publicationexamine_PublicationExamineController$tryRenderPublicationExamineItem$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$144(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            C0GSY c0gsy = (C0GSY) aCListenerS4S0300000_2.l1;
            C0GSZ c0gsz = (C0GSZ) aCListenerS4S0300000_2.l2;
            int iIndexOf = ((ArrayList) c0gsy.c).indexOf(c0gsz);
            ((ArrayList) c0gsy.c).remove(c0gsz);
            c0gsy.notifyItemRemoved(iIndexOf);
            ((C0GSY) aCListenerS4S0300000_2.l1).b.invoke(((C0GSZ) aCListenerS4S0300000_2.l2).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.AICreationLoraUploadResultAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_AICreationLoraUploadResultAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$145(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            String string = ((SettingChatProtocolActivity) aCListenerS4S0300000_2.l1).getString(R.string.__res_0x7f117cfe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1464905hc c1464905hc = new C1464905hc(string);
            boolean z = false;
            c1464905hc.LIZLLL = 0;
            String string2 = ((SettingChatProtocolActivity) aCListenerS4S0300000_2.l1).getString(R.string.__res_0x7f117cfc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1464905hc.LIZLLL(string2);
            c1464905hc.LIZJ(R.drawable.__res_0x7f085838);
            if (((Ref.IntRef) aCListenerS4S0300000_2.l2).element != -1) {
                z = true;
            }
            c1464905hc.LJIIIZ = z;
            c1464905hc.LIZIZ = ((SettingChatProtocolActivity) aCListenerS4S0300000_2.l1).getString(R.string.__res_0x7f117cfd);
            c1464905hc.LJII = AFLambdaS354S0000000_2.get$arr$(166);
            c1464905hc.LJI = new ALambdaS520S0200000_48((Ref.IntRef) aCListenerS4S0300000_2.l2, (SettingChatProtocolActivity) aCListenerS4S0300000_2.l1, 110);
            C0W1G c0w1gLIZ = c1464905hc.LIZ();
            FragmentManager supportFragmentManager = ((SettingChatProtocolActivity) aCListenerS4S0300000_2.l1).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c0w1gLIZ.showDialog(supportFragmentManager, "read_state_setting_dialog");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingChatProtocolActivity$initShowReadStateView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_setting_ui_SettingChatProtocolActivity$initShowReadStateView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$146(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            ((CommonItemView) aCListenerS4S0300000_2.l1).setChecked(!r1.LJIIIZ());
            MultiDeviceResumeManager.LIZIZ((SettingPlayerManagerActivity) aCListenerS4S0300000_2.l2, !MultiDeviceResumeManager.LIZJ(), true, new ALambdaS886S0100000_2((CommonItemView) aCListenerS4S0300000_2.l1, 345));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingPlayerManagerActivity$initMultiDeviceResume$lambda$24$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_setting_ui_SettingPlayerManagerActivity$initMultiDeviceResume$lambda$24$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$148(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = ((C1412505Ya) aCListenerS4S0300000_2.l1).b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f1171c4);
            c1drd.LIZJ((C05YW) aCListenerS4S0300000_2.l2);
            c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1171df), new DialogInterface.OnClickListener() { // from class: X.05Ui
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 1807, c1drd).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.CoCreatorFooterViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorFooterViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        String string;
        String url = ((IBanUser) aCListenerS4S0300000_2.l0).getUrl();
        String simpleName = null;
        if (url != null) {
            Context context = (Context) aCListenerS4S0300000_2.l1;
            BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS4S0300000_2.l2;
            IFullScreenWebPageBuilder iFullScreenWebPageBuilderBuildFullScreenWebPage = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).buildFullScreenWebPage(context, url);
            Resources resources = context.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f1190ec);
            } else {
                string = null;
            }
            iFullScreenWebPageBuilderBuildFullScreenWebPage.setTitle(string).setHideNavBar(true).jump();
            bannedTipsDialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.LinkBannedUtil$showAudienceLinkBanDialog$bannedTipsDialog$1$1", "com_bytedance_android_live_liveinteract_utils_LinkBannedUtil$showAudienceLinkBanDialog$bannedTipsDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$151(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws Resources.NotFoundException {
        String string;
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        Context context = (Context) aCListenerS4S0300000_2.l0;
        PublishDeclareData data = ((PublishDeclareModel) aCListenerS4S0300000_2.l1).getData();
        if (data == null || (string = data.getAnnotationFloor()) == null) {
            string = ((ImagesPublishFragment) aCListenerS4S0300000_2.l2).getResources().getString(R.string.__res_0x7f1171e4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Intrinsics.checkNotNullParameter(context, "context");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = string;
        c1drd.LIZIZ("知道了", new DialogInterface.OnClickListener() { // from class: X.05Ea
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILL = false;
        c2260271DSc.LJIILLIIL = false;
        CreativeStyleDialogFactory.LIZ(context, 1807, c1drd).show();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$initPublishDeclare$1$1$1", "com_ss_android_ugc_aweme_shortvideo_ui_ImagesPublishFragment$initPublishDeclare$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$155(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        CustomSticker customSticker = (CustomSticker) aCListenerS4S0300000_2.l0;
        if (customSticker != null) {
            Function1 function1 = (Function1) aCListenerS4S0300000_2.l1;
            C05LC c05lc = (C05LC) aCListenerS4S0300000_2.l2;
            function1.invoke(customSticker);
            if (customSticker.getExtend()) {
                c05lc.h2(0.0f, 180.0f, c05lc.c);
            } else {
                c05lc.h2(180.0f, 0.0f, c05lc.c);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.listview.IMStickerListView$IMStickerHeader$bindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_sticker_panel_feature_ui_listview_IMStickerListView$IMStickerHeader$bindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$161(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        LottieAnimationView animView;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            LottieAnimationView animView2 = ((LottieActionButton) aCListenerS4S0300000_2.l1).getAnimView();
            if (animView2 != null && animView2.getVisibility() == 0 && AccountProxyService.userService().isLogin()) {
                if (((LottieActionButton) aCListenerS4S0300000_2.l1).isSelected()) {
                    ((LottieActionButton) aCListenerS4S0300000_2.l1).getClass();
                } else {
                    ((LottieActionButton) aCListenerS4S0300000_2.l1).getClass();
                }
            }
            if (!AccountProxyService.userService().isLogin() && (animView = ((LottieActionButton) aCListenerS4S0300000_2.l1).getAnimView()) != null) {
                LottieActionButton lottieActionButton = (LottieActionButton) aCListenerS4S0300000_2.l1;
                new ALambdaS527S0200000_2(animView, lottieActionButton, 51);
                lottieActionButton.getClass();
            }
            ((Function0) aCListenerS4S0300000_2.l2).invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.LottieActionButton$setClickListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ui_LottieActionButton$setClickListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$164(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            boolean z = WatchLaterDiversionUtils.LIZ;
            String title = ((DiversionInfo) aCListenerS4S0300000_2.l1).getTitle();
            if (title == null) {
                title = "";
            }
            WatchLaterDiversionUtils.LIZ("douyin_select_diversion_click", title);
            SmartRouter.buildRoute(((DuxTextView) aCListenerS4S0300000_2.l2).getContext(), ((DiversionInfo) aCListenerS4S0300000_2.l1).getOpenUrl()).open();
            WatchLaterDiversionUtils.LIZIZ().storeInt("watch_later_diversion_show_cnt", -1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ut.WatchLaterDiversionUtils$initDiversionInfoView$2$invoke$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_watchlater_utils_WatchLaterDiversionUtils$initDiversionInfoView$2$invoke$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$167(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        CustomSticker customSticker = (CustomSticker) aCListenerS4S0300000_2.l0;
        if (customSticker != null) {
            Function1 function1 = (Function1) aCListenerS4S0300000_2.l1;
            C1377905Ks c1377905Ks = (C1377905Ks) aCListenerS4S0300000_2.l2;
            function1.invoke(customSticker);
            if (customSticker.getExtend()) {
                c1377905Ks.h2(0.0f, 180.0f, c1377905Ks.c);
            } else {
                c1377905Ks.h2(180.0f, 0.0f, c1377905Ks.c);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.ui.IMStickerRecyclerViewContainer$IMStickerHeader$bindViewHolder$1", "com_ss_android_ugc_gamora_editor_sticker_panel_ui_IMStickerRecyclerViewContainer$IMStickerHeader$bindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$168(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        Context context = (Context) aCListenerS4S0300000_2.l0;
        IssueGroup issueGroup = (IssueGroup) aCListenerS4S0300000_2.l1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(issueGroup, "issueGroup");
        Intent intent = new Intent();
        intent.setClass(context, FeedbackActivity.class);
        intent.putExtra("issue_group", issueGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        ((PlayerFeedbackDialogFragment) aCListenerS4S0300000_2.l2).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.fee2.PlayerFeedbackDialogFragment$initFeedbackItems$1$2$1", "com_ss_android_ugc_playerkit_feedback_PlayerFeedbackDialogFragment$initFeedbackItems$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        View viewM01 = ((AnchorEffectFilterWidget) aCListenerS4S0300000_2.l0).m01();
        if (viewM01 != null) {
            viewM01.setVisibility(8);
        }
        View view2 = (View) aCListenerS4S0300000_2.l1;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = (View) aCListenerS4S0300000_2.l2;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View viewM012 = ((AnchorEffectFilterWidget) aCListenerS4S0300000_2.l0).m01();
        if (viewM012 != null) {
            viewM012.setClickable(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.AnchorEffectFilterWidget$initTips$1$1$1", "com_bytedance_android_livesdk_chatroom_ui_framework_widget_AnchorEffectFilterWidget$initTips$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$177(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!C1428205bh.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{view, (RemoteImageView) aCListenerS4S0300000_2.l0, (View) aCListenerS4S0300000_2.l1}))) {
            ((InterfaceC1428105bg) aCListenerS4S0300000_2.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.roo.InitUIUtils$initHorDux56$2", "com_ss_android_ugc_aweme_shareplatform_root_InitUIUtils$initHorDux56$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$178(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!C1428205bh.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{view, (RemoteImageView) aCListenerS4S0300000_2.l0, (TextView) aCListenerS4S0300000_2.l1}))) {
            ((InterfaceC1428105bg) aCListenerS4S0300000_2.l2).LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha13.roo.InitUIUtils$initVerticalLong$1", "com_ss_android_ugc_aweme_shareplatform_root_InitUIUtils$initVerticalLong$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1367505Gs c1367505Gs = (C1367505Gs) aCListenerS4S0300000_2.l0;
        String string = ((TextView) aCListenerS4S0300000_2.l1).getText().toString();
        c1367505Gs.getClass();
        C1367505Gs.LIZ("livesdk_live_opt_gift_cache_click", string);
        ((C1367505Gs) aCListenerS4S0300000_2.l0).getClass();
        ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).cleanGiftDishCache();
        ((InterfaceC1621240sBL) aCListenerS4S0300000_2.l2).getPanelContext().Sw();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.exp39.CleanGiftCacheItem$CleanGiftCacheItemOptionProvider$provide$1$2$1$bindData$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_experencepanel_CleanGiftCacheItem$CleanGiftCacheItemOptionProvider$provide$1$2$1$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = (Ref.LongRef) aCListenerS4S0300000_2.l0;
        if (jCurrentTimeMillis - longRef.element >= ((Ref.IntRef) aCListenerS4S0300000_2.l1).element) {
            longRef.element = jCurrentTimeMillis;
            Function1 function1 = (Function1) aCListenerS4S0300000_2.l2;
            Intrinsics.checkNotNull(view);
            function1.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.ut.ViewUtilsKt$setOnSingleClickListener$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_utils_ViewUtilsKt$setOnSingleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!((Boolean) ((Function0) aCListenerS4S0300000_2.l0).invoke()).booleanValue()) {
            int adapterPosition = ((C1264304qM) aCListenerS4S0300000_2.l1).getAdapterPosition();
            C1295004vJ c1295004vJ = (C1295004vJ) aCListenerS4S0300000_2.l2;
            int i = c1295004vJ.a;
            c1295004vJ.a = adapterPosition;
            Bundle bundle = new Bundle();
            bundle.putBoolean("SELECTED", true);
            c1295004vJ.notifyItemChanged(adapterPosition, bundle);
            if (i != -1) {
                C1295004vJ c1295004vJ2 = (C1295004vJ) aCListenerS4S0300000_2.l2;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("SELECTED", false);
                c1295004vJ2.notifyItemChanged(i, bundle2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.MarkHighlightController$HighlightViewAdapter$HighlightPreviewViewHolder$2", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_MarkHighlightController$HighlightViewAdapter$HighlightPreviewViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0049, code lost:
    
        ((com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r6.l0).selectableLabels.add((com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel) r6.l2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS4S0300000_2 r6, android.view.View r7) {
        /*
            java.lang.Object r1 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r1 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r1
            r0 = 2131405107(0x7f0aa933, float:1.84312E38)
            android.view.View r1 = r1._$_findCachedViewById(r0)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            java.lang.Object r0 = r6.l1
            android.view.View r0 = (android.view.View) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r0)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r0 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel> r1 = r0.selectedLabels
            java.lang.Object r0 = r6.l2
            com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel r0 = (com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel) r0
            r1.remove(r0)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r0 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel> r0 = r0.selectableLabels
            java.lang.Object r5 = r6.l2
            com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel r5 = (com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel) r5
            java.util.Iterator r3 = r0.iterator()
        L2f:
            boolean r0 = r3.hasNext()
            r4 = 0
            if (r0 == 0) goto L49
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel r0 = (com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel) r0
            java.lang.String r1 = r0.labelName
            java.lang.String r0 = r5.labelName
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
            if (r2 != 0) goto L56
        L49:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r0 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r0
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel> r1 = r0.selectableLabels
            java.lang.Object r0 = r6.l2
            com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel r0 = (com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel) r0
            r1.add(r0)
        L56:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r0 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r0
            r0.insertAddButton()
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog r0 = (com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialog) r0
            r0.logTagDelete()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lbc
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb0
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb0
            if (r0 == 0) goto Lbc
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb0
            r2.<init>()     // Catch: java.lang.Exception -> Lb0
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb0
            r2.append(r0)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lb0
            r2.append(r0)     // Catch: java.lang.Exception -> Lb0
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb0
            if (r7 == 0) goto L9d
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lb0
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb0
        L9d:
            r2.append(r4)     // Catch: java.lang.Exception -> Lb0
            r2.append(r1)     // Catch: java.lang.Exception -> Lb0
            r2.append(r3)     // Catch: java.lang.Exception -> Lb0
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb0
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb0
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb0
            return
        Lb0:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.int.roo8.v.RoomIntroDialog$obtainTagView$3"
            java.lang.String r2 = "com_bytedance_android_livesdk_interactivity_roomintro_view_RoomIntroDialog$obtainTagView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS4S0300000_2.LIZ$21(Y.ACListenerS4S0300000_2, android.view.View):void");
    }

    public static void LIZ$25(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String userPageSchema;
        String simpleName;
        CommentHeaderView commentHeaderView = (CommentHeaderView) aCListenerS4S0300000_2.l0;
        CommentNodeVO commentNodeVO = (CommentNodeVO) aCListenerS4S0300000_2.l1;
        if (commentNodeVO == null || (userPageSchema = commentNodeVO.getUserPageSchema()) == null) {
            userPageSchema = "";
        }
        CommentNodeVO commentNodeVO2 = (CommentNodeVO) aCListenerS4S0300000_2.l1;
        InterfaceC20565515So interfaceC20565515So = (InterfaceC20565515So) aCListenerS4S0300000_2.l2;
        commentHeaderView.getClass();
        String strLIZIZ = CommentHeaderView.LIZIZ(commentNodeVO2, interfaceC20565515So, userPageSchema);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            ECRouterService.INSTANCE.openSchema(((CommentHeaderView) aCListenerS4S0300000_2.l0).getContext(), strLIZIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentHeaderView$bind$5", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentHeaderView$bind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        NetworkToolboxActivity networkToolboxActivity = (NetworkToolboxActivity) aCListenerS4S0300000_2.l0;
        boolean z = !networkToolboxActivity.b;
        networkToolboxActivity.b = z;
        if (z) {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(0.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(8);
        } else {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(90.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(0);
            Map<String, String> bdpCommonParams = BdpRequestHelper.INSTANCE.getBdpCommonParams(((NetworkToolboxActivity) aCListenerS4S0300000_2.l0).mAppContext);
            TextView textView = (TextView) aCListenerS4S0300000_2.l2;
            ArrayList arrayList = new ArrayList(bdpCommonParams.size());
            for (Map.Entry<String, String> entry : bdpCommonParams.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                arrayList.add(StringBuilderCache.release(sb));
            }
            textView.setText(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS4S0300000_2.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showBDPCommonParams$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showBDPCommonParams$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        NetworkToolboxActivity networkToolboxActivity = (NetworkToolboxActivity) aCListenerS4S0300000_2.l0;
        boolean z = !networkToolboxActivity.f;
        networkToolboxActivity.f = z;
        if (z) {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(0.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(8);
        } else {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(90.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(0);
            ((TextView) aCListenerS4S0300000_2.l2).setText(CollectionsKt___CollectionsKt.joinToString$default(CpRequestDebugger.INSTANCE.getCaptureCpRequests(), "\n ----- \n", null, null, 0, null, null, 62, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showCaptureRequest$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showCaptureRequest$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        NetworkToolboxActivity networkToolboxActivity = (NetworkToolboxActivity) aCListenerS4S0300000_2.l0;
        boolean z = !networkToolboxActivity.e;
        networkToolboxActivity.e = z;
        if (z) {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(0.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(8);
        } else {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(90.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(0);
            ((TextView) aCListenerS4S0300000_2.l2).setText(CollectionsKt___CollectionsKt.joinToString$default(NetLegalConstant$SpecificDomain.INNER_DOMAIN, "\n", null, null, 0, null, null, 62, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showInnerDomain$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showInnerDomain$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS4S0300000_2.l0;
        boolean z = false;
        if (booleanRef.element) {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(0.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(8);
        } else {
            ((ImageView) aCListenerS4S0300000_2.l1).setRotation(90.0f);
            ((TextView) aCListenerS4S0300000_2.l2).setVisibility(0);
            z = true;
        }
        booleanRef.element = z;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.NetworkToolboxActivity$showWhitelist$1", "com_bytedance_bdp_app_miniapp_se_debug_NetworkToolboxActivity$showWhitelist$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS4S0300000_2.l0, 800L)) {
            ((HangoutDebugToolDialog) aCListenerS4S0300000_2.l2).getToolVM().a.setValue(Unit.INSTANCE);
            DuxToast.showText(((View) aCListenerS4S0300000_2.l1).getContext(), "已清除");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.deb.HangoutDebugToolDialog$initKevaTools$$inlined$setClearKevaListener$2", "com_bytedance_ies_ugc_aweme_hangout_feed_debug_HangoutDebugToolDialog$initKevaTools$$inlined$setClearKevaListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Function0 function0 = (Function0) aCListenerS4S0300000_2.l1;
            if (function0 != null) {
                function0.invoke();
            }
            C797450V9w c797450V9w = (C797450V9w) aCListenerS4S0300000_2.l2;
            c797450V9w.getClass();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            c797450V9w.YV(eventMapBuilder);
            eventMapBuilder.appendParam("button", FetchV3Method.METHOD_GET);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_rule_page_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileOriginPhoneDetailFragment", "mobRuleClick", "(Ljava/lang/String;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileOriginPhoneDetailFragment$buildRulesDetailView$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileOriginPhoneDetailFragment$buildRulesDetailView$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        String mulApplicablePoiPageUrl = ((PoiSpuStruct) aCListenerS4S0300000_2.l0).getMulApplicablePoiPageUrl();
        if (mulApplicablePoiPageUrl != null) {
            SmartRouter.buildRoute(((PoiCollectStoreView) aCListenerS4S0300000_2.l1).getContext(), mulApplicablePoiPageUrl).open();
            C1002310c54.LIZJ("click_shop_logo", (Map) ((Function0) aCListenerS4S0300000_2.l2).invoke());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.PoiCollectStoreView$bindData$1", "com_ss_android_ugc_aweme_collect_component_PoiCollectStoreView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1396680mL9 c1396680mL9 = (C1396680mL9) aCListenerS4S0300000_2.l0;
        c1396680mL9.d = true;
        c1396680mL9.a.LIZLLL().invoke(((C1396680mL9) aCListenerS4S0300000_2.l0).c, Integer.valueOf(((C1396670mL8) aCListenerS4S0300000_2.l1).LJ), ((C1396690mLA) aCListenerS4S0300000_2.l2).LIZ);
        PopupWindow popupWindow = ((C1396680mL9) aCListenerS4S0300000_2.l0).k;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.collectfolder.ui.QuickCollectPopupWindowVertical$AvatarViewHolder$bindHolder$1", "com_ss_android_ugc_aweme_collection_collectfolder_ui_QuickCollectPopupWindowVertical$AvatarViewHolder$bindHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$79(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        aCListenerS4S0300000_2.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((C1500305nK) aCListenerS4S0300000_2.l0).getClass();
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith((List) aCListenerS4S0300000_2.l1, new AComparatorS56S0000000_2(5));
            Context context = ((C1500305nK) aCListenerS4S0300000_2.l0).itemView.getContext();
            MixVideoParam mixVideoParam = new MixVideoParam();
            Aweme aweme = (Aweme) aCListenerS4S0300000_2.l2;
            mixVideoParam.setMixId(aweme.getMixId());
            mixVideoParam.setMixInfo(aweme.getMixInfo());
            mixVideoParam.setPreviousPage("offline_active_download");
            mixVideoParam.setOfflineType(1);
            mixVideoParam.setCacheFromDisk(true);
            mixVideoParam.setShowDialogMixList(false);
            C1699130uCy.LJJIIJ(context, mixVideoParam, (Aweme) aCListenerS4S0300000_2.l2, listSortedWith, 16);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.ada.DownloadedAdapter$CompilationVideoItemViewHolder$bind$4", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_adapter_DownloadedAdapter$CompilationVideoItemViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$88(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        ((C1035710cww) aCListenerS4S0300000_2.l0).LJJJJLL("to_settle");
        String schemaUrl = ((KeyuserFeedGuide) aCListenerS4S0300000_2.l1).getSchemaUrl();
        if (schemaUrl != null) {
            DuxTextView duxTextView = (DuxTextView) aCListenerS4S0300000_2.l2;
            C1035710cww c1035710cww = (C1035710cww) aCListenerS4S0300000_2.l0;
            SmartRouter.buildRoute(duxTextView.getContext(), schemaUrl).open();
            c1035710cww.s = true;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.p.FeedPoiKeyUserGuideCardPresenter$onSyncBind$5$2", "com_ss_android_ugc_aweme_feed_presenter_poi_FeedPoiKeyUserGuideCardPresenter$onSyncBind$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$92(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        C1052803xL c1052803xL = (C1052803xL) aCListenerS4S0300000_2.l0;
        C925350a4w c925350a4w = (C925350a4w) aCListenerS4S0300000_2.l1;
        c1052803xL.getClass();
        String strLIZIZ = c925350a4w.LIZIZ();
        if (strLIZIZ != null) {
            SmartRouter.buildRoute(c1052803xL.getContext(), strLIZIZ).open();
        }
        ((Function1) aCListenerS4S0300000_2.l2).invoke((C925350a4w) aCListenerS4S0300000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roomback.promotioncard.ECRoomBackPromotionSubCardView$bindData$1", "com_ss_android_ugc_aweme_feed_widget_roomback_promotioncard_ECRoomBackPromotionSubCardView$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$96(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            Context context = ((LinearLayout) aCListenerS4S0300000_2.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            QuestionAnswerUtil.LIZ(context, new ALambdaS527S0200000_2((QuestionAnswerDetailBottomSheet) aCListenerS4S0300000_2.l2, (LinearLayout) aCListenerS4S0300000_2.l1, 39));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailBottomSheet$configBottomButton$lambda$28$lambda$20$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailBottomSheet$configBottomButton$lambda$28$lambda$20$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$99(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        String simpleName = null;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0300000_2.l0)) {
            HashMap map = new HashMap();
            map.put("enter_from", "ai_private");
            map.put("enter_method", "avatar_status_guidance");
            map.put("open_guide", ProfileManager.VERSION);
            IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
            if (formatSDKService != null) {
                formatSDKService.openMyManagerPage((Context) ((FormatSingleChatTopbarUI) aCListenerS4S0300000_2.l1).getInjectionAware().get(Context.class, null), map);
            }
            ((View) aCListenerS4S0300000_2.l2).setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.top2.FormatSingleChatTopbarUI$onViewCreated$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_format_rips_topbar_FormatSingleChatTopbarUI$onViewCreated$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, java.lang.Object] */
    public static void LIZ$107(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) {
        FragmentActivity activity = ((ProfileGuideComponent) aCListenerS4S0300000_2.l0).a.getActivity();
        boolean z = false;
        if (activity != null) {
            z = false;
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(objectRef, 3020);
            duxInfoPanelSingleBtnActionView.setBtnText("我知道了");
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(aCListenerS40S0100000_2);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            topBannerView.getLayoutParams().width = -1;
            ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
            Context context = topBannerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = DuxUnitExtensionKt.LIZJ(context) / 2;
            topBannerView.setImageResource(R.drawable.__res_0x7f084299);
            duxInfoPanelView.setTitle("听视频添加成功");
            duxInfoPanelView.setDesc("已添加到“我-常用功能”，\n后续可在“编辑资料-编辑服务”中移除");
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.content(duxInfoPanelView);
            builder.allowHeaderFloating(true);
            builder.header(basicPanelDefaultHeader);
            builder.LJIIIZ = true;
            ?? Build = builder.build();
            objectRef.element = Build;
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((Object) Build, 3019));
            Build.show(activity.getSupportFragmentManager(), "");
        }
        ((ProfileGuideComponent) aCListenerS4S0300000_2.l0).LJI((ProfileGuideComponent.GuideEntrance) aCListenerS4S0300000_2.l1, "add");
        ((ProfileGuideComponent) aCListenerS4S0300000_2.l0).getClass();
        AddToProfileApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(z).create(CommonConstants.LIZIZ).create(AddToProfileApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Intrinsics.checkNotNullExpressionValue(((AddToProfileApi) objCreate).addEntry(1).subscribeOn(Schedulers.io()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(145), 84), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(146), 84)), "subscribe(...)");
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS4S0300000_2.l2).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.gu.com3.profile_guide.ProfileGuideComponent$showDuxPopupNotice$1$3$1", "com_ss_android_ugc_aweme_listen_guide_component_profile_guide_ProfileGuideComponent$showDuxPopupNotice$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$169(ACListenerS4S0300000_2 aCListenerS4S0300000_2, View view) throws NumberFormatException {
        int i;
        ViewGroup viewGroup;
        String string;
        final DuxImageView duxImageView;
        int i2;
        String unselectedImageUrl;
        Map<String, Integer> updateSettingsMap = ((BasePermissionDynamicFragment) aCListenerS4S0300000_2.l0).getUpdateSettingsMap();
        PushDynamicActionInfo pushDynamicActionInfo = (PushDynamicActionInfo) aCListenerS4S0300000_2.l1;
        updateSettingsMap.clear();
        String key = pushDynamicActionInfo.getKey();
        if (key == null) {
            key = "";
        }
        String value = pushDynamicActionInfo.getValue();
        if (value != null) {
            i = Integer.parseInt(value);
        } else {
            i = -1;
        }
        updateSettingsMap.put(key, Integer.valueOf(i));
        String optionTag = C05PR.LIZ((PushDynamicActionInfo) aCListenerS4S0300000_2.l1);
        View view2 = (View) aCListenerS4S0300000_2.l2;
        BasePermissionDynamicFragment fragment = (BasePermissionDynamicFragment) aCListenerS4S0300000_2.l0;
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(optionTag, "optionTag");
        ViewParent parent = view2.getParent();
        String simpleName = null;
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.u8v);
                if (tag != null && (string = tag.toString()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxImageView) && (duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(fragment.getSelectedImageUrl());
                    boolean zIsNotNullOrEmpty2 = StringExtKt.isNotNullOrEmpty(fragment.getUnselectedImageUrl());
                    final boolean zAreEqual = Intrinsics.areEqual(string, optionTag);
                    if (zIsNotNullOrEmpty && zIsNotNullOrEmpty2) {
                        if (zAreEqual) {
                            unselectedImageUrl = fragment.getSelectedImageUrl();
                        } else {
                            unselectedImageUrl = fragment.getUnselectedImageUrl();
                        }
                        C1111090euW.LIZ(unselectedImageUrl, new Function2<Bitmap, Drawable, Unit>() { // from class: com.ss.android.ugc.push.permission_dialog.dynamic.PushDynamicOptionHelper$updateOptionContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Drawable drawable) {
                                int i4;
                                Drawable drawable2 = drawable;
                                int width = (duxImageView.getWidth() - duxImageView.getPaddingLeft()) - duxImageView.getPaddingRight();
                                int height = (duxImageView.getHeight() - duxImageView.getPaddingTop()) - duxImageView.getPaddingBottom();
                                if (drawable2 != null && width > 0 && height > 0) {
                                    duxImageView.setImageBitmap(C1104404Dn.LIZ(drawable2, width, height, new ArrayList(), 0.0f));
                                } else {
                                    if (zAreEqual) {
                                        i4 = R.drawable.__res_0x7f0851be;
                                    } else {
                                        i4 = R.drawable.__res_0x7f0851bd;
                                    }
                                    duxImageView.setImageResource(i4);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        if (zAreEqual) {
                            i2 = R.drawable.__res_0x7f0851be;
                        } else {
                            i2 = R.drawable.__res_0x7f0851bd;
                        }
                        duxImageView.setImageResource(i2);
                    }
                    duxImageView.getId();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0300000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.dy.PushDynamicActionHelper$setAction$2", "com_ss_android_ugc_push_permission_dialog_dynamic_PushDynamicActionHelper$setAction$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0300000_2(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ACListenerS4S0300000_2(RecyclerView.ViewHolder viewHolder, MomentListAdapter momentListAdapter, int i, C1402430mUQ c1402430mUQ, int i2) {
        this.$t = i2;
        this.l0 = viewHolder;
        this.l1 = momentListAdapter;
        this.l2 = c1402430mUQ;
    }

    public ACListenerS4S0300000_2(View view, VideoSyncSettingItemV2 videoSyncSettingItemV2, View view2, DisplayPosition displayPosition, int i, int i2) {
        this.$t = i2;
        this.l0 = view;
        this.l1 = videoSyncSettingItemV2;
        this.l2 = view2;
    }
}
