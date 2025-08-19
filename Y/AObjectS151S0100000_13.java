package Y;

import X.AbstractC547750LTm;
import X.AbstractC550300LbN;
import X.AbstractC554310Lhq;
import X.AbstractC900130ZCu;
import X.C0G0D;
import X.C0LMC;
import X.C0LO8;
import X.C0LR9;
import X.C0M0F;
import X.C0M1X;
import X.C0M5T;
import X.C0M5U;
import X.C0M99;
import X.C0MB0;
import X.C0MEF;
import X.C0MOH;
import X.C1050920dLT;
import X.C1279704sq;
import X.C1319820kLB;
import X.C1351240l9r;
import X.C1370320led;
import X.C1472450oJM;
import X.C1499105n8;
import X.C1640820sgv;
import X.C1659030tAI;
import X.C1693640u47;
import X.C1697090u9g;
import X.C1710510uVK;
import X.C1723450uqC;
import X.C1727080uw3;
import X.C1740710vI2;
import X.C1750140vXF;
import X.C1857330yK8;
import X.C1857460yKL;
import X.C1987907jm;
import X.C1BTL;
import X.C1GP6;
import X.C1GP7;
import X.C439630H5q;
import X.C546670LPi;
import X.C548980LYf;
import X.C549860Laf;
import X.C550240LbH;
import X.C550860LcH;
import X.C552320Led;
import X.C552500Lev;
import X.C553540Lgb;
import X.C553630Lgk;
import X.C554180Lhd;
import X.C554340Lht;
import X.C554960Lit;
import X.C556300Ll3;
import X.C556320Ll5;
import X.C556340Ll7;
import X.C556690Llg;
import X.C558160Lo3;
import X.C558270LoE;
import X.C558670Los;
import X.C558690Lou;
import X.C558700Lov;
import X.C560950LsY;
import X.C564810Lym;
import X.C564870Lys;
import X.C565000Lz5;
import X.C565010Lz6;
import X.C566920M5f;
import X.C567100M5x;
import X.C568500MBh;
import X.C577590MeI;
import X.C580780MjR;
import X.C601190NbG;
import X.InterfaceC1659530tB6;
import X.InterfaceC2264641Ddj;
import X.InterfaceC546960LQl;
import X.InterfaceC547740LTl;
import X.InterfaceC550250LbI;
import X.ViewOnClickListenerC549640LaJ;
import X.ViewOnClickListenerC549650LaK;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live.LiveShelfManagementActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.view.internal.MultiSelectStrategy;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.CommonDiskCacheComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenEpisodeBarPresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.episode.TeenEpisodeBottomDialogFragment;
import com.ss.android.ugc.aweme.detail.c2recommend.guide.C2InternalFlowOpt2Component;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailRequestType;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.detail.layer.CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.AwemeStatusComponent;
import com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView;
import com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingPanelFragment;
import com.ss.android.ugc.aweme.following.unread.FollowingListUnreadFeedComponent;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$followTabSwitchOff$1$1;
import com.ss.android.ugc.aweme.im.abtest.IMBgCardRefreshBugfixExp;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.SingleRoleNoticeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectCoverCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.DressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble.SelfDressUpCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide.GroupMuteGuideCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.loadmore.LoadMoreCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonlyforref.TextOnlyForRefCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanoerecell.XPlanOeRecallCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.CollectCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.RecallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyForRefViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanOeRecallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatWallpaperServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleConversationLabelServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.customerservice.CustomerServiceViewModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MixMediaChooseFragment2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMEditPreviewFragment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMMediaEditThumbAdapter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lvideo.DiversionInfo;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.MixListDialog;
import com.ss.android.ugc.aweme.newui.mvideo.modules.relatedList.MVideoRelatedListFragment;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.PadMFAutoPlayComponent;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoPlayCloseIconExperiment;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterFinishedFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterPlayPanelFragment;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomPresenter;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.young.SchoolDailyButtonBottomView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS13S0010000_2;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class AObjectS151S0100000_13 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws NumberFormatException {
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
        }
    }

    public static final void onChanged$66(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((CollectCellUI) aObjectS151S0100000_13.l0).requestsShowCollectBtn();
    }

    public static final void onChanged$73(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((IMMsgTextView) aObjectS151S0100000_13.l0).LIZIZ();
    }

    public static final void onChanged$89(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((IMEditPreviewFragment) aObjectS151S0100000_13.l0).getClass();
    }

    public AObjectS151S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$102(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C1693640u47 c1693640u47 = (C1693640u47) obj;
        PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = (PlayletVideoAutoPlayComponent) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(c1693640u47);
        playletVideoAutoPlayComponent.LLIIIL(c1693640u47);
    }

    public static final void onChanged$106(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((ViewOnClickListenerC549650LaK) aObjectS151S0100000_13.l0).a = (Aweme) obj;
    }

    public static final void onChanged$11(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            ((C0MB0) aObjectS151S0100000_13.l0).LIZIZ(pair.getFirst());
        }
    }

    public static final void onChanged$111(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List<C565010Lz6> list = (List) obj;
        WatchLaterListFragment watchLaterListFragment = (WatchLaterListFragment) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(list);
        watchLaterListFragment.uV(list);
    }

    public static final void onChanged$116(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((SchoolDailyButtonBottomView) aObjectS151S0100000_13.l0).i.W6(164);
    }

    public static final void onChanged$19(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment) aObjectS151S0100000_13.l0).hW(!((Boolean) obj).booleanValue());
    }

    public static final void onChanged$27(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((IMCommonDetailBottomView) aObjectS151S0100000_13.l0).LJJIII();
        ((IMCommonDetailBottomView) aObjectS151S0100000_13.l0).LJJIFFI();
    }

    public static final void onChanged$28(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((AbstractC550300LbN) aObjectS151S0100000_13.l0).a = (Aweme) obj;
    }

    public static final void onChanged$29(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((AbstractC550300LbN) aObjectS151S0100000_13.l0).LJFF((VideoItemParams) obj);
    }

    public static final void onChanged$30(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((AbstractC550300LbN) aObjectS151S0100000_13.l0).o = (FeedParam) obj;
    }

    public static final void onChanged$32(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        AbstractC550300LbN abstractC550300LbN = (AbstractC550300LbN) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(num);
        abstractC550300LbN.n = num.intValue();
    }

    public static final void onChanged$37(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List list = (List) obj;
        C556300Ll3 c556300Ll3 = ((C553630Lgk) aObjectS151S0100000_13.l0).f;
        if (c556300Ll3 != null) {
            c556300Ll3.setData(list);
        }
    }

    public static final void onChanged$42(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List list = (List) obj;
        C556300Ll3 c556300Ll3 = ((C558700Lov) aObjectS151S0100000_13.l0).f;
        if (c556300Ll3 != null) {
            c556300Ll3.setData(list);
        }
    }

    public static final void onChanged$53(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        BasicViewHolder basicViewHolder = (BasicViewHolder) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(chatRoomState);
        basicViewHolder.L3(chatRoomState);
    }

    public static final void onChanged$56(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        MsgSelectBoxCellLogic msgSelectBoxCellLogic = (MsgSelectBoxCellLogic) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(chatRoomState);
        msgSelectBoxCellLogic.onChatRoomStateChange(chatRoomState);
    }

    public static final void onChanged$59(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((DressUpCellUI) aObjectS151S0100000_13.l0).requestShowDressUpBtn();
        }
    }

    public static final void onChanged$60(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SelfDressUpCellUI) aObjectS151S0100000_13.l0).requestShowDressUpBtn();
        }
    }

    public static final void onChanged$64(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (obj != null) {
            TextOnlyForRefCellUI textOnlyForRefCellUI = (TextOnlyForRefCellUI) aObjectS151S0100000_13.l0;
            if (!textOnlyForRefCellUI.hasReportShow) {
                textOnlyForRefCellUI.logChatShareVideo();
            }
        }
    }

    public static final void onChanged$7(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((BaseMediaSelectListView) aObjectS151S0100000_13.l0).LJFF().notifyDataSetChanged();
    }

    public static final void onChanged$72(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (obj != null) {
            TextOnlyForRefViewHolder textOnlyForRefViewHolder = (TextOnlyForRefViewHolder) aObjectS151S0100000_13.l0;
            if (!textOnlyForRefViewHolder.O4) {
                textOnlyForRefViewHolder.o4();
            }
        }
    }

    public static final void onChanged$79(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C549860Laf c549860Laf = (C549860Laf) aObjectS151S0100000_13.l0;
        c549860Laf.h2(c549860Laf.h, (C550860LcH) obj);
    }

    public static final void onChanged$83(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).LIZIZ(false);
    }

    public static final void onChanged$84(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((MediaChooseActivity) aObjectS151S0100000_13.l0).d4();
        ((MediaChooseActivity) aObjectS151S0100000_13.l0).c4();
    }

    public static final void onChanged$85(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((MediaChooseActivity) aObjectS151S0100000_13.l0).d4();
        ((MediaChooseActivity) aObjectS151S0100000_13.l0).c4();
    }

    public static final void onChanged$86(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        MediaChooseViewHolder2 mediaChooseViewHolder2 = (MediaChooseViewHolder2) aObjectS151S0100000_13.l0;
        if (!mediaChooseViewHolder2.l) {
            mediaChooseViewHolder2.v2();
        }
    }

    public static final void onChanged$87(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).LIZIZ(false);
    }

    public static final void onChanged$91(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((IMMediaEditBaseHolder) aObjectS151S0100000_13.l0).p2(true);
    }

    public static final void onChanged$10(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Object objLIZ = ((C0MB0) aObjectS151S0100000_13.l0).LIZ();
        if (objLIZ != null) {
            ((C0MB0) aObjectS151S0100000_13.l0).LIZIZ(objLIZ);
        }
    }

    public static final void onChanged$107(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        ViewOnClickListenerC549650LaK viewOnClickListenerC549650LaK = (ViewOnClickListenerC549650LaK) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(bool);
        viewOnClickListenerC549650LaK.LJJI(bool.booleanValue());
    }

    public static final void onChanged$108(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        ViewOnClickListenerC549640LaJ viewOnClickListenerC549640LaJ = (ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(bool);
        viewOnClickListenerC549640LaJ.LJJI(bool.booleanValue());
    }

    public static final void onChanged$114(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter = (WatchLaterPageAnimationPresenter) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(bool);
        watchLaterPageAnimationPresenter.Y(bool.booleanValue());
    }

    public static final void onChanged$117(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C548980LYf c548980LYf = ((ImageEditItemSceneV2) aObjectS151S0100000_13.l0).LLLLZLLIL().h;
        if (c548980LYf != null && !c548980LYf.LIZJ) {
            c548980LYf.LIZIZ.setSyntheticData(null);
            c548980LYf.LIZLLL = true;
        }
    }

    public static final void onChanged$118(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List list = (List) obj;
        C556690Llg c556690Llg = (C556690Llg) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(list);
        List<Object> list2 = CollectionsKt___CollectionsKt.toList(list);
        BaseAdapter<Object> baseAdapter = c556690Llg.c;
        if (baseAdapter != null) {
            baseAdapter.setData(list2);
        }
    }

    public static final void onChanged$12(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        BrowseRecordView browseRecordView = (BrowseRecordView) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(bool);
        browseRecordView.LJJI(bool.booleanValue());
    }

    public static final void onChanged$120(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C0LMC c0lmc = (C0LMC) aObjectS151S0100000_13.l0;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        c0lmc.getClass();
        if (cleanModeCommand.LJI()) {
            c0lmc.LLLLJ().LIZLLL(cleanModeCommand.LIZ);
        }
    }

    public static final void onChanged$13(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            BaseDataFlowViewModel.this.l.removeObserver(aObjectS151S0100000_13);
        }
    }

    public static final void onChanged$18(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJFF()) {
            ((CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment) aObjectS151S0100000_13.l0).hW(cleanModeCommand.LIZ);
        }
    }

    public static final void onChanged$21(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        PocketRefreshLayout pocketRefreshLayout;
        if (!((Boolean) obj).booleanValue() && (pocketRefreshLayout = ((AbsPocketComponent) aObjectS151S0100000_13.l0).c) != null) {
            pocketRefreshLayout.setRefreshing(false);
        }
    }

    public static final void onChanged$22(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        DmtStatusView dmtStatusView;
        if (!((Boolean) obj).booleanValue() && (dmtStatusView = ((AbsPocketComponent) aObjectS151S0100000_13.l0).e) != null) {
            dmtStatusView.setVisibility(8);
        }
    }

    public static final void onChanged$24(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJFF()) {
            ((DetailBottomManagerFragment) aObjectS151S0100000_13.l0).wV(cleanModeCommand.LIZ);
        }
    }

    public static final void onChanged$31(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        AbstractC550300LbN abstractC550300LbN = (AbstractC550300LbN) aObjectS151S0100000_13.l0;
        if (abstractC550300LbN.p) {
            Intrinsics.checkNotNull(bool);
            abstractC550300LbN.LJJI(bool.booleanValue());
        }
    }

    public static final void onChanged$36(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        InterfaceC550250LbI interfaceC550250LbI = ((C550240LbH) aObjectS151S0100000_13.l0).LIZ;
        Intrinsics.checkNotNull(bool);
        interfaceC550250LbI.Of(bool.booleanValue());
    }

    public static final void onChanged$43(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C556300Ll3 c556300Ll3;
        if (!((Boolean) obj).booleanValue() && (c556300Ll3 = ((C558700Lov) aObjectS151S0100000_13.l0).f) != null) {
            c556300Ll3.setShowFooter(false);
        }
    }

    public static final void onChanged$44(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C556300Ll3 c556300Ll3 = ((C558700Lov) aObjectS151S0100000_13.l0).f;
            if (c556300Ll3 != null) {
                c556300Ll3.showLoadMoreLoading();
                return;
            }
            return;
        }
        C556300Ll3 c556300Ll32 = ((C558700Lov) aObjectS151S0100000_13.l0).f;
        if (c556300Ll32 == null) {
            return;
        }
        c556300Ll32.resetLoadMoreState();
    }

    public static final void onChanged$46(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        FollowingListUnreadFeedComponent followingListUnreadFeedComponent = (FollowingListUnreadFeedComponent) aObjectS151S0100000_13.l0;
        followingListUnreadFeedComponent.getClass();
        if (p0.LIZJ == 1) {
            followingListUnreadFeedComponent.getDetailFeedContext().getActivity().finish();
        }
    }

    public static final void onChanged$48(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (cleanModeCommand.LJI()) {
            C0LMC c0lmc = ((C1319820kLB) aObjectS151S0100000_13.l0).e;
            boolean z = cleanModeCommand.LIZ;
            IFeedViewHolder curFeedViewHolderExcludeLive = c0lmc.getCurFeedViewHolderExcludeLive();
            if (curFeedViewHolderExcludeLive != null) {
                curFeedViewHolderExcludeLive.openCleanMode(z);
            }
        }
    }

    public static final void onChanged$49(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            BaseDataFlowViewModel.this.l.removeObserver(aObjectS151S0100000_13);
        }
    }

    public static final void onChanged$51(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        InterceptTouchLinearLayout interceptTouchLinearLayoutP4;
        SayHelloBarUI.SayHelloBarViewHolder sayHelloBarViewHolder = (SayHelloBarUI.SayHelloBarViewHolder) aObjectS151S0100000_13.l0;
        boolean z = true;
        if (sayHelloBarViewHolder.M4 != null && (interceptTouchLinearLayoutP4 = sayHelloBarViewHolder.p4()) != null) {
            if (obj == ChatRoomState.NORMAL) {
                z = false;
            }
            interceptTouchLinearLayoutP4.setIntercept(z);
        }
    }

    public static final void onChanged$57(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean z;
        if (obj != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        ((MsgSelectCoverCellLogic) aObjectS151S0100000_13.l0).setState(new ALambdaS13S0010000_2(z, 4));
    }

    public static final void onChanged$6(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((C601190NbG) aObjectS151S0100000_13.l0).getView().setAlpha(RangesKt___RangesKt.coerceAtLeast(((Float) obj).floatValue() - 0.5f, 0.0f) / 0.5f);
    }

    public static final void onChanged$61(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = ((GroupMuteGuideCellUI) aObjectS151S0100000_13.l0).getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (obj != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    public static final void onChanged$62(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        DmtStatusView dmtStatusView = ((LoadMoreCellUI) aObjectS151S0100000_13.l0).statusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        Intrinsics.checkNotNull(num);
        dmtStatusView.setStatus(num.intValue());
    }

    public static final void onChanged$65(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = ((XPlanOeRecallCellUI) aObjectS151S0100000_13.l0).interceptLinearLayout;
        if (obj != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchLinearLayout.setIntercept(z);
    }

    public static final void onChanged$69(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        DmtStatusView dmtStatusView = ((C577590MeI) aObjectS151S0100000_13.l0).b;
        Intrinsics.checkNotNull(num);
        dmtStatusView.setStatus(num.intValue());
    }

    public static final void onChanged$70(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = ((RecallViewHolder) aObjectS151S0100000_13.l0).Q4;
        if (obj != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchLinearLayout.setIntercept(z);
    }

    public static final void onChanged$74(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = ((XPlanOeRecallViewHolder) aObjectS151S0100000_13.l0).O4;
        if (obj != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchLinearLayout.setIntercept(z);
    }

    public static final void onChanged$76(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            C560950LsY.LIZIZ(C1723450uqC.LIZ().LJII(((SingleConversationLabelServiceLogic) aObjectS151S0100000_13.l0).c.getConversationId()), iMUser);
        }
    }

    public static final void onChanged$77(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (((CustomerServiceViewModel) aObjectS151S0100000_13.l0).al1()) {
            ((CustomerServiceViewModel) aObjectS151S0100000_13.l0).Yk1();
        }
    }

    public static final void onChanged$92(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Boolean bool = (Boolean) obj;
        FormatChatRoomRootUI formatChatRoomRootUI = (FormatChatRoomRootUI) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(bool);
        formatChatRoomRootUI.updateBackground(bool.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$93(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ((TabPushBannerUIV2) aObjectS151S0100000_13.l0).getRipsContext().LIZLLL(((TabPushBannerUIV2) aObjectS151S0100000_13.l0).getClass());
    }

    public static final void onChanged$95(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        ImSearchViewModel imSearchViewModel;
        if (C1857460yKL.LJ && (imSearchViewModel = ((C1857330yK8) aObjectS151S0100000_13.l0).x) != null && imSearchViewModel.a == 4) {
            return;
        }
        ((C1857330yK8) aObjectS151S0100000_13.l0).notifyDataSetChanged();
    }

    public static final void onChanged$0(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List list = (List) obj;
        if (list != null) {
            ShelfManagementCardListAdapter shelfManagementCardListAdapterW3 = ((ShelfManagementActivity) aObjectS151S0100000_13.l0).W3();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            shelfManagementCardListAdapterW3.getClass();
            shelfManagementCardListAdapterW3.h = arrayList;
            int size = arrayList.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i = 0; i < size; i++) {
                boolArr[i] = Boolean.FALSE;
            }
            shelfManagementCardListAdapterW3.i = boolArr;
            ((ShelfManagementActivity) aObjectS151S0100000_13.l0).W3().notifyDataSetChanged();
        }
    }

    public static final void onChanged$101(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        int i = 0;
        if ((cleanModeCommand.LJII & 32) == 32 && ((RelativeLayout) aObjectS151S0100000_13.l0).getWidth() > 0 && ((RelativeLayout) aObjectS151S0100000_13.l0).getHeight() > 0 && !PadAutoPlayCloseIconExperiment.LIZ()) {
            if (cleanModeCommand.LIZ) {
                C1BTL.LIZIZ.LIZJ(false);
                i = 8;
            } else {
                C1BTL.LIZIZ.LIZJ(true);
            }
            ((RelativeLayout) aObjectS151S0100000_13.l0).setVisibility(i);
        }
    }

    public static final void onChanged$104(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        DmtStatusView dmtStatusView;
        int i = ((C0LR9) obj).LIZ;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 && (dmtStatusView = (DmtStatusView) aObjectS151S0100000_13.l0) != null) {
                        dmtStatusView.showEmpty();
                        return;
                    }
                    return;
                }
                DmtStatusView dmtStatusView2 = (DmtStatusView) aObjectS151S0100000_13.l0;
                if (dmtStatusView2 == null) {
                    return;
                }
                dmtStatusView2.showError();
                return;
            }
            DmtStatusView dmtStatusView3 = (DmtStatusView) aObjectS151S0100000_13.l0;
            if (dmtStatusView3 == null) {
                return;
            }
            dmtStatusView3.showLoading();
            return;
        }
        DmtStatusView dmtStatusView4 = (DmtStatusView) aObjectS151S0100000_13.l0;
        if (dmtStatusView4 == null) {
            return;
        }
        dmtStatusView4.reset();
    }

    public static final void onChanged$119(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C0LMC c0lmc = (C0LMC) aObjectS151S0100000_13.l0;
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        c0lmc.getClass();
        if (cleanModeCommand.LJII()) {
            c0lmc.LLLLJ().LJJIIJZLJL(cleanModeCommand.LIZ);
        }
        if (cleanModeCommand.LJFF()) {
            c0lmc.LLLLJ().LJIIZILJ(cleanModeCommand.LIZ);
        }
    }

    public static final void onChanged$2(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (obj != null) {
            OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.title_bar);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("展示页(");
            sb.append(obj);
            sb.append(')');
            openPlatformTitleBar.setTitle(StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$20(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        String str;
        DmtStatusView dmtStatusView;
        Boolean bool = (Boolean) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bool.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("result_empty", str);
        C1697090u9g.LJIILJJIL("playlet", "playlet_native_episode_panel_result", linkedHashMap, null, null);
        if (bool.booleanValue() && (dmtStatusView = ((AbsPocketComponent) aObjectS151S0100000_13.l0).e) != null) {
            dmtStatusView.showEmpty();
        }
    }

    public static final void onChanged$23(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            DmtStatusView dmtStatusView = ((AbsPocketComponent) aObjectS151S0100000_13.l0).e;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("request_error", str);
            C1697090u9g.LJIILJJIL("playlet", "playlet_native_episode_panel_request_result", linkedHashMap, null, null);
        }
    }

    public static final void onChanged$33(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        int i;
        ShareToDiaryBottomView shareToDiaryBottomView = (ShareToDiaryBottomView) aObjectS151S0100000_13.l0;
        if (shareToDiaryBottomView.q && shareToDiaryBottomView.LJIILL().getVisibility() == 0) {
            i = 218;
        } else if (((ShareToDiaryBottomView) aObjectS151S0100000_13.l0).LJIILL().getVisibility() == 0) {
            i = 137;
        } else {
            i = 0;
        }
        ((ShareToDiaryBottomView) aObjectS151S0100000_13.l0).i.W6(i);
    }

    public static final void onChanged$34(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0 && ((AbstractC900130ZCu) aObjectS151S0100000_13.l0).getUserVisibleHint() && ((AbstractC900130ZCu) aObjectS151S0100000_13.l0).isAdded()) {
            BtmSDK.INSTANCE.onPageShow((Fragment) aObjectS151S0100000_13.l0, Boolean.TRUE);
        }
    }

    public static final void onChanged$35(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0 && ((TabSearchModuleFeedFragment) aObjectS151S0100000_13.l0).getUserVisibleHint() && ((TabSearchModuleFeedFragment) aObjectS151S0100000_13.l0).isAdded()) {
            BtmSDK.INSTANCE.onPageShow((Fragment) aObjectS151S0100000_13.l0, (Boolean) null);
        }
    }

    public static final void onChanged$4(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.wtx).setVisibility(0);
            ((LiveShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.hfb).setVisibility(8);
        } else {
            ((LiveShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.wtx).setVisibility(8);
            ((LiveShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.hfb).setVisibility(0);
        }
    }

    public static final void onChanged$47(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        LifecycleCoroutineScope lifecycleCoroutineScopeLLI;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0 && (lifecycleCoroutineScopeLLI = ((MFMsgReachComponent) aObjectS151S0100000_13.l0).LLI()) != null) {
            lifecycleCoroutineScopeLLI.launchWhenCreated(new MFMsgReachComponent$followTabSwitchOff$1$1((MFMsgReachComponent) aObjectS151S0100000_13.l0, null));
        }
    }

    public static final void onChanged$54(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Long lValueOf;
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        Message messageZ2 = ((BasicViewHolder) aObjectS151S0100000_13.l0).Z2();
        if (messageZ2 != null) {
            lValueOf = Long.valueOf(messageZ2.getMsgId());
        } else {
            lValueOf = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(list, lValueOf);
        BasicViewHolder basicViewHolder = (BasicViewHolder) aObjectS151S0100000_13.l0;
        if (zContains != basicViewHolder.P1) {
            basicViewHolder.P1 = zContains;
            basicViewHolder.T3();
        }
    }

    public static final void onChanged$55(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        GroupAIQuickAtCellLogic groupAIQuickAtCellLogic = (GroupAIQuickAtCellLogic) aObjectS151S0100000_13.l0;
        boolean zShouldShow = groupAIQuickAtCellLogic.shouldShow(Long.valueOf(groupAIQuickAtCellLogic.getCurrentMessage().getIndex()), (Long) obj, "msgBtnIndexObserver");
        if (((GroupAIAtState) ((GroupAIQuickAtCellLogic) aObjectS151S0100000_13.l0).getStateReference().LIZ).getShow() != zShouldShow) {
            ((GroupAIQuickAtCellLogic) aObjectS151S0100000_13.l0).setState(new ALambdaS23S0010000_13(zShouldShow, 1));
        }
    }

    public static final void onChanged$58(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        PetAIQuickAtCellLogic petAIQuickAtCellLogic = (PetAIQuickAtCellLogic) aObjectS151S0100000_13.l0;
        boolean zShouldShow = petAIQuickAtCellLogic.shouldShow(Long.valueOf(petAIQuickAtCellLogic.getCurrentMessage().getIndex()), (Long) obj);
        if (((PetAIAtState) ((PetAIQuickAtCellLogic) aObjectS151S0100000_13.l0).getStateReference().LIZ).getShow() != zShouldShow) {
            ((PetAIQuickAtCellLogic) aObjectS151S0100000_13.l0).setState(new ALambdaS23S0010000_13(zShouldShow, 3));
        }
    }

    public static final void onChanged$63(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ServiceIdentityInfoCellUI) aObjectS151S0100000_13.l0).getFollowIv().setVisibility(0);
            ((ServiceIdentityInfoCellUI) aObjectS151S0100000_13.l0).getFollowIv().setAlpha(1.0f);
        } else {
            ((ServiceIdentityInfoCellUI) aObjectS151S0100000_13.l0).getFollowIv().setVisibility(8);
        }
    }

    public static final void onChanged$67(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean z;
        Long l = (Long) obj;
        Message message = ((CollectCellUI) aObjectS151S0100000_13.l0).currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        long index = message.getIndex();
        if (l != null && l.longValue() == index) {
            z = true;
        } else {
            z = false;
        }
        if (z != ((CollectCellUI) aObjectS151S0100000_13.l0).getCanShowEmojiCollectBtn()) {
            ((CollectCellUI) aObjectS151S0100000_13.l0).setCanShowEmojiCollectBtn(z);
            ((CollectCellUI) aObjectS151S0100000_13.l0).requestsShowCollectBtn();
        }
    }

    public static final void onChanged$71(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Object obj2;
        Map map = (Map) obj;
        Message messageZ2 = ((RecallViewHolder) aObjectS151S0100000_13.l0).Z2();
        if (map != null) {
            obj2 = map.get(messageZ2.getUuid());
        } else {
            obj2 = null;
        }
        if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
            ((RecallViewHolder) aObjectS151S0100000_13.l0).P4.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472b));
        }
    }

    public static final void onChanged$80(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Cursor cursor = (Cursor) obj;
        C566920M5f.LIZ("albumMediaDataChangeLiveData start, swapCursor");
        MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = (MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0;
        if (!mediaChooseOptProxy.LJII()) {
            Iterator<T> it = mediaChooseOptProxy.LIZJ().getSecond().iterator();
            while (it.hasNext()) {
                ((MixMediaChooseFragment2) it.next()).xV(cursor);
            }
        } else {
            MixMediaChooseFragment2 mixMediaChooseFragment2 = mediaChooseOptProxy.g;
            if (mixMediaChooseFragment2 != null) {
                mixMediaChooseFragment2.xV(cursor);
            }
        }
    }

    public static final void onChanged$99(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        String str;
        MixStruct mixStruct = (MixStruct) obj;
        if (mixStruct == null) {
            ((MixListDialog) aObjectS151S0100000_13.l0).dismissAllowingStateLoss();
            return;
        }
        String str2 = mixStruct.mixId;
        MixStruct mixInfo = ((MixListDialog) aObjectS151S0100000_13.l0).getMixInfo();
        if (mixInfo != null) {
            str = mixInfo.mixId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return;
        }
        ((MixListDialog) aObjectS151S0100000_13.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$103(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        LiveData<Integer> selectedFakePosition;
        LiveData<Integer> selectedFakePosition2;
        AbstractC547750LTm abstractC547750LTm = (AbstractC547750LTm) aObjectS151S0100000_13.l0;
        InterfaceC547740LTl interfaceC547740LTl = abstractC547750LTm.b;
        if (interfaceC547740LTl != null && (selectedFakePosition2 = interfaceC547740LTl.getSelectedFakePosition()) != null) {
            Integer value = selectedFakePosition2.getValue();
            int i = abstractC547750LTm.c;
            if (value != null && value.intValue() == i && !abstractC547750LTm.a) {
                abstractC547750LTm.onSelect();
            }
        }
        InterfaceC547740LTl interfaceC547740LTl2 = abstractC547750LTm.b;
        if (interfaceC547740LTl2 != null && (selectedFakePosition = interfaceC547740LTl2.getSelectedFakePosition()) != null) {
            Integer value2 = selectedFakePosition.getValue();
            int i2 = abstractC547750LTm.c;
            if (value2 != null && value2.intValue() == i2) {
                return;
            }
        }
        if (!abstractC547750LTm.a) {
            return;
        }
        abstractC547750LTm.onUnSelect();
    }

    public static final void onChanged$105(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        TeenAlbumStatus status;
        Integer currentEpisode;
        int iIntValue;
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TeenAlbumInfo teenAlbumInfo = ((Aweme) it.next()).teenAlbumInfo;
            if (teenAlbumInfo != null && (status = teenAlbumInfo.getStatus()) != null && (currentEpisode = status.getCurrentEpisode()) != null && (iIntValue = currentEpisode.intValue()) > 0) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        C1279704sq c1279704sq = (C1279704sq) aObjectS151S0100000_13.l0;
        c1279704sq.getClass();
        c1279704sq.a.clear();
        c1279704sq.a.addAll(arrayList);
        c1279704sq.notifyDataSetChanged();
    }

    public static final void onChanged$110(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        int i;
        NextLiveData<Integer> nextLiveData;
        C564810Lym c564810Lym = (C564810Lym) obj;
        ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).NV();
        WatchLaterDataFlow watchLaterDataFlow = ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        C564870Lys shareVM = ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).getShareVM();
        if (shareVM != null && (nextLiveData = shareVM.b) != null) {
            nextLiveData.setValue(Integer.valueOf(i));
        }
        List<C565010Lz6> listLIZ = C565000Lz5.LIZ(c564810Lym.LIZIZ);
        ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).uV(listLIZ);
        WatchLaterFinishedFragment watchLaterFinishedFragment = (WatchLaterFinishedFragment) aObjectS151S0100000_13.l0;
        C2Feed c2Feed = watchLaterFinishedFragment.d;
        if (c2Feed != null) {
            C2Feed.feed$default(c2Feed, listLIZ, watchLaterFinishedFragment.l, false, false, 0, 28, null);
        }
        ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).IV(listLIZ.isEmpty());
        ((WatchLaterFinishedFragment) aObjectS151S0100000_13.l0).g.LIZ();
    }

    public static final void onChanged$115(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Aweme aweme;
        Pair pair = (Pair) obj;
        IFeedViewHolder currentViewHolderP = ((WatchLaterBottomPresenter) aObjectS151S0100000_13.l0).getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null && aweme.getAwemeType() == 134) {
            return;
        }
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (iIntValue == 0) {
            if (((WatchLaterBottomPresenter) aObjectS151S0100000_13.l0).getView().getVisibility() != 0) {
                return;
            }
            ((WatchLaterBottomPresenter) aObjectS151S0100000_13.l0).getView().setVisibility(4);
        } else {
            if (iIntValue != 3 || ((WatchLaterBottomPresenter) aObjectS151S0100000_13.l0).getView().getVisibility() != 4) {
                return;
            }
            ((WatchLaterBottomPresenter) aObjectS151S0100000_13.l0).getView().setVisibility(0);
        }
    }

    public static final void onChanged$121(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        RelativeLayout relativeLayout;
        CleanModeCommand command = (CleanModeCommand) obj;
        Intrinsics.checkNotNullParameter(command, "command");
        if ((command.LJII & 32) == 32 && !PadAutoPlayCloseIconExperiment.LIZ()) {
            if (command.LIZ) {
                C1BTL.LIZIZ.LIZJ(false);
                RelativeLayout relativeLayout2 = ((PadMFAutoPlayComponent) aObjectS151S0100000_13.l0).e;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            C1BTL.LIZIZ.LIZJ(true);
            RelativeLayout relativeLayout3 = ((PadMFAutoPlayComponent) aObjectS151S0100000_13.l0).e;
            if ((relativeLayout3 != null && relativeLayout3.getVisibility() == 4) || (relativeLayout = ((PadMFAutoPlayComponent) aObjectS151S0100000_13.l0).e) == null) {
                return;
            }
            relativeLayout.setVisibility(0);
        }
    }

    public static final void onChanged$14(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num;
        FeedItemList feedItemList;
        List<Aweme> items;
        Integer num2;
        C0MEF c0mef = (C0MEF) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try storing cache size from awemeListUpdateObserver... ");
        List<Aweme> items2 = null;
        if (c0mef != null) {
            num = c0mef.LIZ;
        } else {
            num = null;
        }
        sb.append(num);
        StringBuilderCache.release(sb);
        if (c0mef != null && (feedItemList = c0mef.LIZIZ) != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
            Integer num3 = c0mef.LIZ;
            if ((num3 != null && num3.intValue() == 1) || ((num2 = c0mef.LIZ) != null && num2.intValue() == 17)) {
                CommonDiskCacheComponent commonDiskCacheComponent = (CommonDiskCacheComponent) aObjectS151S0100000_13.l0;
                FeedItemList feedItemList2 = c0mef.LIZIZ;
                if (feedItemList2 != null) {
                    items2 = feedItemList2.getItems();
                }
                commonDiskCacheComponent.LJJIJIL(items2);
            }
        }
    }

    public static final void onChanged$15(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer totalEpisode;
        TeenAlbumInfo teenAlbumInfo = (TeenAlbumInfo) obj;
        if (teenAlbumInfo != null) {
            String title = teenAlbumInfo.getTitle();
            if (title != null) {
                ((TeenEpisodeBarPresenter) aObjectS151S0100000_13.l0).getQuery().find(R.id.ahv).text(title);
            }
            TeenAlbumStatus status = teenAlbumInfo.getStatus();
            if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
                TeenEpisodeBarPresenter teenEpisodeBarPresenter = (TeenEpisodeBarPresenter) aObjectS151S0100000_13.l0;
                int iIntValue = totalEpisode.intValue();
                Query queryFind = teenEpisodeBarPresenter.getQuery().find(R.id.ahl);
                String str = String.format("共%s集", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                queryFind.text(str);
            }
            ((TeenEpisodeBarPresenter) aObjectS151S0100000_13.l0).getQuery().find(R.id.ahv).view().requestLayout();
        }
    }

    public static final void onChanged$16(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer totalEpisode;
        TextView textView;
        View view;
        TextView textView2;
        TeenAlbumInfo teenAlbumInfo = (TeenAlbumInfo) obj;
        if (teenAlbumInfo != null) {
            String title = teenAlbumInfo.getTitle();
            if (title != null && (view = ((TeenEpisodeBottomDialogFragment) aObjectS151S0100000_13.l0).getView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ah0)) != null) {
                textView2.setText(title);
            }
            TeenAlbumStatus status = teenAlbumInfo.getStatus();
            if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
                TeenEpisodeBottomDialogFragment teenEpisodeBottomDialogFragment = (TeenEpisodeBottomDialogFragment) aObjectS151S0100000_13.l0;
                int iIntValue = totalEpisode.intValue();
                View view2 = teenEpisodeBottomDialogFragment.getView();
                if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ah1)) != null) {
                    String str = String.format("共%s集", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            }
        }
    }

    public static final void onChanged$26(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        User author;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        AwemeStatusComponent awemeStatusComponent = (AwemeStatusComponent) aObjectS151S0100000_13.l0;
        Intrinsics.checkNotNull(c1050920dLT);
        awemeStatusComponent.getClass();
        C546670LPi.LIZIZ("AwemeStatusComponent", "markAwemeAuthorBlocked");
        if (!TextUtils.isEmpty(c1050920dLT.LIZ)) {
            List<Aweme> listLJIJJLI = awemeStatusComponent.LJIILL().Fu0().LJIJJLI();
            if (!CollectionUtils.isEmpty(listLJIJJLI)) {
                for (Aweme aweme : listLJIJJLI) {
                    if (TextUtils.equals(c1050920dLT.LIZ, aweme.getAuthorUid()) && aweme.getAuthor() != null && (author = aweme.getAuthor()) != null) {
                        boolean z = true;
                        if (c1050920dLT.LIZJ != 1) {
                            z = false;
                        }
                        author.isBlock = z;
                    }
                }
            }
        }
        ((AwemeStatusComponent) aObjectS151S0100000_13.l0).onBlockUserEvent(c1050920dLT);
    }

    public static final void onChanged$3(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNull(map);
        if (!map.isEmpty()) {
            ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.ctr).setVisibility(0);
            ((C1472450oJM) ((ShelfManagementActivity) aObjectS151S0100000_13.l0).d.getValue()).LLLLIL(CollectionsKt___CollectionsKt.toList(map.values()));
        } else {
            ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.ctr).setVisibility(8);
        }
    }

    public static final void onChanged$38(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        String str;
        Fragment followVideoUpdateSettingPanelFragment;
        String str2;
        FragmentTransaction fragmentTransactionBeginTransaction;
        C556320Ll5 c556320Ll5 = (C556320Ll5) obj;
        User user = c556320Ll5.LIZ;
        if (user != null) {
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = ((C553630Lgk) aObjectS151S0100000_13.l0).e;
            if (followSetUpdateReminderViewModel != null) {
                followSetUpdateReminderViewModel.setUser(user);
            }
            C553630Lgk c553630Lgk = (C553630Lgk) aObjectS151S0100000_13.l0;
            User user2 = c556320Ll5.LIZ;
            if (c556320Ll5.LIZJ) {
                str = ProfileManager.VERSION;
            } else {
                str = "3";
            }
            boolean z = c556320Ll5.LJFF;
            FragmentManager fragmentManager = c553630Lgk.getFragmentManager();
            if (fragmentManager == null || (followVideoUpdateSettingPanelFragment = fragmentManager.findFragmentByTag(c553630Lgk.g)) == null) {
                followVideoUpdateSettingPanelFragment = new FollowVideoUpdateSettingPanelFragment();
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable("user", user2);
            bundle.putString("status", str);
            bundle.putBoolean("isLive", z);
            bundle.putString("enterFrom", "notification_setting");
            if (z) {
                str2 = "live_notification";
            } else {
                str2 = "video_notification";
            }
            bundle.putString("enterMethod", str2);
            followVideoUpdateSettingPanelFragment.setArguments(bundle);
            FragmentManager fragmentManager2 = c553630Lgk.getFragmentManager();
            if (fragmentManager2 != null && (fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(followVideoUpdateSettingPanelFragment, c553630Lgk.g);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    public static final void onChanged$41(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) throws NumberFormatException {
        String uid;
        int i;
        Integer num = (Integer) obj;
        FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment = (FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0;
        C558670Los c558670Los = followVideoUpdateSettingPanelFragment.updateSettingVideoAndLiveViewModel;
        if (c558670Los != null) {
            User user = followVideoUpdateSettingPanelFragment.mUser;
            String str = followVideoUpdateSettingPanelFragment.currentStatus;
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                i = 2;
            }
            Intrinsics.checkNotNull(num);
            c558670Los.Zk1(i, true, num.intValue(), user);
        }
        User user2 = ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).mUser;
        if (user2 == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        C556340Ll7.LJ(0, uid, ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).enterFrom, num.toString(), ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).enterMethod);
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).currentStatus = num.toString();
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).setStatusCheck();
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$5(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((C1640820sgv) aObjectS151S0100000_13.l0).d.setValue(Boolean.TRUE);
                return;
            }
            if (num.intValue() == 2) {
                ((C1640820sgv) aObjectS151S0100000_13.l0).d.setValue(Boolean.TRUE);
            } else if (num.intValue() == 11) {
                ((C1640820sgv) aObjectS151S0100000_13.l0).d.setValue(Boolean.TRUE);
            } else {
                if (num.intValue() != 0) {
                    return;
                }
                ((C1640820sgv) aObjectS151S0100000_13.l0).d.setValue(Boolean.FALSE);
            }
        }
    }

    public static final void onChanged$50(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        IMUser iMUserFromUser;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            final SingleRoleNoticeServiceLogic singleRoleNoticeServiceLogic = (SingleRoleNoticeServiceLogic) aObjectS151S0100000_13.l0;
            singleRoleNoticeServiceLogic.getClass();
            if (SettingsManager.getInstance().getIntValue("service_container_notice_bug_fix", 1) == 1) {
                C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                if (C1750140vXF.LIZJ(iMUser.getRoleIds())) {
                    return;
                }
            }
            User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
            if (curUser == null || (iMUserFromUser = IMUser.Companion.fromUser(curUser)) == null) {
                return;
            }
            if (iMUserFromUser.isEnterpriseIMMonitorPermission() && !iMUser.isEnterpriseIMMonitorPermission()) {
                return;
            }
            if ((!iMUserFromUser.isEnterpriseIMMonitorPermission() && iMUser.isEnterpriseIMMonitorPermission()) || iMUserFromUser.isEnterpriseIMMonitorEmployeePermission() || iMUser.isEnterpriseIMMonitorEmployeePermission() || !PrivateConfigManager.LJIIJJI(singleRoleNoticeServiceLogic.c, iMUser)) {
                return;
            }
            C1GP6.LIZ(new C1GP7() { // from class: X.0LrY
                @Override // X.C1GP7
                public final void LIZLLL() {
                }

                @Override // X.C1GP7
                public final void LJ() {
                }

                @Override // X.C1GP7
                public final void onFail() {
                }

                @Override // X.C1GP7
                public final TimeUnit LIZJ() {
                    return TimeUnit.HOURS;
                }

                @Override // X.C1GP7
                public final Long LIZ() {
                    return 24L;
                }

                @Override // X.C1GP7
                public final Long LIZIZ() {
                    return Long.MAX_VALUE;
                }

                @Override // X.C1GP7
                public final String getKey() {
                    String conversationId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KEY_OPERATOR_SCENE_NOTICE");
                    SessionInfo sessionInfo = singleRoleNoticeServiceLogic.c;
                    if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                        conversationId = "";
                    }
                    sb.append(conversationId);
                    return StringBuilderCache.release(sb);
                }

                @Override // X.C1GP7
                public final boolean show() {
                    String conversationId;
                    SingleRoleNoticeServiceLogic singleRoleNoticeServiceLogic2 = singleRoleNoticeServiceLogic;
                    singleRoleNoticeServiceLogic2.getClass();
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    SessionInfo sessionInfo = singleRoleNoticeServiceLogic2.c;
                    if (sessionInfo != null) {
                        conversationId = sessionInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    if (conversationLJII != null) {
                        String string = ((Context) singleRoleNoticeServiceLogic2.getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f1145f1);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        SystemContent systemContent = new SystemContent();
                        systemContent.setTips(string);
                        systemContent.setType(9980);
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                        builderLIZ.conversation(conversationLJII);
                        builderLIZ.msgType(1);
                        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
                        Message messageBuild = builderLIZ.build();
                        messageBuild.setMsgStatus(2);
                        C1736770vBg.LIZ(messageBuild, null, null, null);
                    }
                    return true;
                }

                @Override // X.C1GP7
                public final void LJFF(C1GPA storageModel) {
                    Intrinsics.checkNotNullParameter(storageModel, "storageModel");
                }
            });
        }
    }

    public static final void onChanged$52(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        String value;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C580780MjR.LIZ[chatRoomState.ordinal()] == 1) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = ((MultiChooseFuncLogic) aObjectS151S0100000_13.l0).getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                value = chatRoomStateServiceLogic.e.getValue();
            } else {
                value = null;
            }
            if (!"msg_publish".equals(value)) {
                MultiChooseFuncLogic multiChooseFuncLogic = (MultiChooseFuncLogic) aObjectS151S0100000_13.l0;
                multiChooseFuncLogic.setState(new ALambdaS897S0100000_13(multiChooseFuncLogic, 192));
                return;
            } else {
                ((MultiChooseFuncLogic) aObjectS151S0100000_13.l0).setState(AFLambdaS367S0000000_13.get$arr$(85));
                return;
            }
        }
        ((MultiChooseFuncLogic) aObjectS151S0100000_13.l0).setState(AFLambdaS367S0000000_13.get$arr$(86));
    }

    public static final void onChanged$68(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        DuxImageView duxImageView = null;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DuxImageView duxImageView2 = ((C0MOH) aObjectS151S0100000_13.l0).P4;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followIv");
                duxImageView2 = null;
            }
            duxImageView2.setVisibility(0);
            DuxImageView duxImageView3 = ((C0MOH) aObjectS151S0100000_13.l0).P4;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followIv");
            } else {
                duxImageView = duxImageView3;
            }
            duxImageView.setAlpha(1.0f);
            return;
        }
        DuxImageView duxImageView4 = ((C0MOH) aObjectS151S0100000_13.l0).P4;
        if (duxImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followIv");
        } else {
            duxImageView = duxImageView4;
        }
        duxImageView.setVisibility(8);
    }

    public static final void onChanged$8(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            BaseMediaSelectListView baseMediaSelectListView = (BaseMediaSelectListView) aObjectS151S0100000_13.l0;
            MultiSelectStrategy multiSelectStrategy = (MultiSelectStrategy) pair.getFirst();
            MultiSelectStrategy multiSelectStrategy2 = (MultiSelectStrategy) pair.getSecond();
            if (multiSelectStrategy2 != null && multiSelectStrategy != null) {
                baseMediaSelectListView.getClass();
                MultiSelectStrategy multiSelectStrategyFindChange = multiSelectStrategy.findChange(multiSelectStrategy2);
                InterfaceC546960LQl interfaceC546960LQl = baseMediaSelectListView.LJIIJ;
                if (interfaceC546960LQl == BuiltInMaterialType.ALL) {
                    if (multiSelectStrategyFindChange != MultiSelectStrategy.NON) {
                        baseMediaSelectListView.LJFF().notifyDataSetChanged();
                    }
                } else if (interfaceC546960LQl == BuiltInMaterialType.IMAGE) {
                    if (!multiSelectStrategyFindChange.contains(MultiSelectStrategy.IMAGE)) {
                        return;
                    }
                    baseMediaSelectListView.LJFF().notifyDataSetChanged();
                } else if (interfaceC546960LQl == BuiltInMaterialType.VIDEO) {
                    if (!multiSelectStrategyFindChange.contains(MultiSelectStrategy.VIDEO)) {
                        return;
                    }
                    baseMediaSelectListView.LJFF().notifyDataSetChanged();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An operation is not implemented: ");
                    sb.append("XXY");
                    throw new NotImplementedError(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static final void onChanged$81(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = (MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0;
        if (mediaChooseOptProxy.f == null) {
            mediaChooseOptProxy.f = new C567100M5x(mediaChooseOptProxy.s, mediaChooseOptProxy.LJ(), mediaChooseOptProxy.LIZLLL());
        }
        C567100M5x c567100M5x = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).f;
        if (c567100M5x != null) {
            c567100M5x.LIZJ();
        }
        if (((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).LJ().tl1().getValue() != null) {
            MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy2 = (MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0;
            C566920M5f.LIZ("albumMediaListLiveData observe start");
            mediaChooseOptProxy2.LJIIJ();
        }
    }

    public static final void onChanged$82(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        boolean zBooleanValue;
        C0M5U c0m5u;
        C0M5U c0m5u2;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("albumPartPermissionEvent start isPartPermission ");
        sb.append(zBooleanValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C0M5T c0m5t = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).c;
        if (c0m5t != null && (c0m5u2 = c0m5t.LIZ) != null) {
            c0m5u2.LIZ();
        }
        NextLiveData<MediaAlbum2> nextLiveDataTl1 = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).LJ().tl1();
        String str = MediaAlbum2.h;
        nextLiveDataTl1.setValue(C439630H5q.LIZIZ());
        ViewPager2 viewPager2 = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).o;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(0);
        }
        MediaAlbum2 value = ((MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0).LJ().tl1().getValue();
        if (value != null) {
            MediaChooseActivity.MediaChooseOptProxy mediaChooseOptProxy = (MediaChooseActivity.MediaChooseOptProxy) aObjectS151S0100000_13.l0;
            C0M5T c0m5t2 = mediaChooseOptProxy.c;
            if (c0m5t2 != null && (c0m5u = c0m5t2.LIZ) != null) {
                c0m5u.LIZLLL();
            }
            C0M5T c0m5t3 = mediaChooseOptProxy.c;
            if (c0m5t3 != null) {
                C0M5T.LIZ(c0m5t3, value);
            }
        }
    }

    public static final void onChanged$9(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List<C0M99> list = (List) obj;
        C1370320led c1370320led = ((MaterialSelectView) aObjectS151S0100000_13.l0).LJI;
        if (c1370320led == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPager");
            c1370320led = null;
        }
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C0M99 c0m99 : list) {
            arrayList.add(new C568500MBh(c0m99.LIZIZ(), c0m99));
        }
        c1370320led.LJ(((MaterialSelectView) aObjectS151S0100000_13.l0).LIZLLL.LIZ, arrayList);
    }

    public static final void onChanged$90(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        MediaModel mediaModel = (MediaModel) obj;
        ((IMEditPreviewFragment) aObjectS151S0100000_13.l0).TV(mediaModel);
        IMEditPreviewFragment iMEditPreviewFragment = (IMEditPreviewFragment) aObjectS151S0100000_13.l0;
        iMEditPreviewFragment.RV(mediaModel, iMEditPreviewFragment.MV().ul1().getValue());
        IMMediaEditThumbAdapter iMMediaEditThumbAdapterKV = ((IMEditPreviewFragment) aObjectS151S0100000_13.l0).KV();
        if (iMMediaEditThumbAdapterKV.d != mediaModel) {
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends MediaModel>) iMMediaEditThumbAdapterKV.getData(), iMMediaEditThumbAdapterKV.d);
            if (iIndexOf >= 0) {
                iMMediaEditThumbAdapterKV.notifyItemChanged(iIndexOf, "");
            }
            int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends MediaModel>) iMMediaEditThumbAdapterKV.getData(), mediaModel);
            if (iIndexOf2 >= 0) {
                iMMediaEditThumbAdapterKV.notifyItemChanged(iIndexOf2, "");
                RecyclerView recyclerView = iMMediaEditThumbAdapterKV.f;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(iIndexOf2);
                }
            }
            iMMediaEditThumbAdapterKV.d = mediaModel;
        }
        ((IMEditPreviewFragment) aObjectS151S0100000_13.l0).JV().LLLLIL(mediaModel);
        if (ImTakeSameStyleAddBtnSetting.LIZ() && mediaModel.getEffectId() == null) {
            ImTask.callInBackground("IMEditPreviewFragment_initViewModel", new ACallableS400S0100000_13(mediaModel, 12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$96(Y.AObjectS151S0100000_13 r4, java.lang.Object r5) {
        /*
            X.0Lhw r5 = (X.C554370Lhw) r5
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            com.ss.android.ugc.aweme.mix.profile.CompilationTabCardAdapter r2 = r0.n
            java.util.List<E> r0 = r5.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            X.0Liw r0 = r0.h2()
            int r0 = r0.g
            int r0 = r0 + (-2)
            r3 = 0
            if (r1 <= r0) goto L32
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            com.ss.android.ugc.aweme.mix.api.CompilationFlow r0 = r0.k
            r1 = 1
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K>$a r0 = r0.f10126t
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K extends X.0Lhw<T>> r0 = com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.this
            boolean r0 = r0.q
            if (r0 != r1) goto L33
        L32:
            r1 = 0
        L33:
            r2.d = r1
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            com.ss.android.ugc.aweme.mix.profile.CompilationTabCardAdapter r1 = r0.n
            java.util.List<E> r0 = r5.LIZIZ
            r1.LLLLL(r0)
            java.lang.Object r2 = r4.l0
            X.0Lit r2 = (X.C554960Lit) r2
            boolean r0 = r2.g
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.mix.profile.CompilationTabCardAdapter r0 = r2.n
            java.util.List<? extends java.lang.Object> r1 = r0.b
            if (r1 == 0) goto L6c
            X.0Liw r0 = r2.h2()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
            if (r0 != 0) goto L57
            r0 = 0
        L57:
            int r1 = kotlin.collections.CollectionsKt.indexOf(r1, r0)
            if (r1 <= 0) goto L6c
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.c
            r0.scrollToPosition(r1)
            java.lang.Object r0 = r4.l0
            X.0Lit r0 = (X.C554960Lit) r0
            r0.g = r3
        L6c:
            java.lang.Object r2 = r4.l0
            X.0Lit r2 = (X.C554960Lit) r2
            android.view.View r1 = r2.itemView
            X.0Liu r0 = new X.0Liu
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS151S0100000_13.onChanged$96(Y.AObjectS151S0100000_13, java.lang.Object):void");
    }

    public static final void onChanged$97(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        MixStruct mixStruct;
        String str;
        User user;
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && (mixStruct = ((C554960Lit) aObjectS151S0100000_13.l0).j) != null && (str = mixStruct.mixId) != null) {
            String uid = null;
            if (StringUtilsKt.isNonNullOrEmpty(str) && !((C554960Lit) aObjectS151S0100000_13.l0).h2().e.contains(str)) {
                ((C554960Lit) aObjectS151S0100000_13.l0).h2().e.add(str);
                String eventType = ((C554960Lit) aObjectS151S0100000_13.l0).h2().getEventType();
                MixStruct mixStruct2 = ((C554960Lit) aObjectS151S0100000_13.l0).j;
                if (mixStruct2 != null && (user = mixStruct2.author) != null) {
                    uid = user.getUid();
                }
                MixEventExportExtensionKt.LJ(eventType, str, uid, null, "profile_compilation_tab", null, ((C554960Lit) aObjectS151S0100000_13.l0).j, 23, null, null, null, null, null, 7976);
            }
        }
    }

    public static final void onChanged$98(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        C554180Lhd c554180Lhd;
        C1351240l9r c1351240l9r;
        C0LMC c0lmc;
        Fragment fragment;
        AbstractC554310Lhq<K> abstractC554310Lhq = (AbstractC554310Lhq) obj;
        if (abstractC554310Lhq != 0 && (c554180Lhd = ((CompilationInnerPageFragment) aObjectS151S0100000_13.l0).V0) != null && !Intrinsics.areEqual(abstractC554310Lhq, c554180Lhd.a)) {
            MutableLiveData mutableLiveDataOl1 = c554180Lhd.a.ol1();
            AObjectS70S0200000_13 aObjectS70S0200000_13 = c554180Lhd.d;
            Fragment fragment2 = null;
            if (aObjectS70S0200000_13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataObserver");
                aObjectS70S0200000_13 = null;
            }
            mutableLiveDataOl1.removeObserver(aObjectS70S0200000_13);
            c554180Lhd.a = abstractC554310Lhq;
            c554180Lhd.g = true;
            InterfaceC2264641Ddj interfaceC2264641Ddj = c554180Lhd.e;
            if (interfaceC2264641Ddj != null && (fragment = interfaceC2264641Ddj.getFragment()) != null) {
                MutableLiveData mutableLiveDataOl12 = abstractC554310Lhq.ol1();
                AObjectS70S0200000_13 aObjectS70S0200000_132 = c554180Lhd.d;
                if (aObjectS70S0200000_132 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataObserver");
                    aObjectS70S0200000_132 = null;
                }
                mutableLiveDataOl12.observe(fragment, aObjectS70S0200000_132);
            }
            InterfaceC2264641Ddj interfaceC2264641Ddj2 = c554180Lhd.e;
            if (interfaceC2264641Ddj2 != null) {
                fragment2 = interfaceC2264641Ddj2.getFragment();
            }
            if ((fragment2 instanceof C1351240l9r) && (c1351240l9r = (C1351240l9r) fragment2) != null && (c0lmc = c1351240l9r.u) != null) {
                c0lmc.setViewModel(abstractC554310Lhq);
            }
            c554180Lhd.g = false;
        }
    }

    public static final void onChanged$1(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.b52).setVisibility(8);
            ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.b5w).setVisibility(0);
            ShelfManagementCardListAdapter shelfManagementCardListAdapterW3 = ((ShelfManagementActivity) aObjectS151S0100000_13.l0).W3();
            shelfManagementCardListAdapterW3.f = true;
            ArraysKt___ArraysJvmKt.fill$default(shelfManagementCardListAdapterW3.i, Boolean.FALSE, 0, 0, 6, (Object) null);
            shelfManagementCardListAdapterW3.notifyDataSetChanged();
            ((OpenPlatformTitleBar) ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.title_bar)).setLeftIconVisibility(false);
            return;
        }
        ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.b52).setVisibility(0);
        ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.b5w).setVisibility(8);
        ShelfManagementCardListAdapter shelfManagementCardListAdapterW32 = ((ShelfManagementActivity) aObjectS151S0100000_13.l0).W3();
        shelfManagementCardListAdapterW32.f = false;
        ArraysKt___ArraysJvmKt.fill$default(shelfManagementCardListAdapterW32.i, Boolean.FALSE, 0, 0, 6, (Object) null);
        shelfManagementCardListAdapterW32.notifyDataSetChanged();
        ((OpenPlatformTitleBar) ((ShelfManagementActivity) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id.title_bar)).setLeftIconVisibility(true);
    }

    public static final void onChanged$100(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        DetailDataEvent detailDataEvent = (DetailDataEvent) obj;
        if (detailDataEvent.LIZIZ == DetailRequestType.LOAD_MORE) {
            List<Aweme> data = detailDataEvent.getData();
            List<C0M0F> data2 = ((MVideoRelatedListFragment) aObjectS151S0100000_13.l0).uV().getData().getData();
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data2, 10));
            Iterator<T> it = data2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0M0F) it.next()).LIZ);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : data) {
                if (!arrayList.contains(obj2)) {
                    arrayList2.add(obj2);
                }
            }
            MVideoRelatedListFragment mVideoRelatedListFragment = (MVideoRelatedListFragment) aObjectS151S0100000_13.l0;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new C0M0F((Aweme) it2.next(), mVideoRelatedListFragment.d, i));
            }
            ((MVideoRelatedListFragment) aObjectS151S0100000_13.l0).uV().getData().LJI(arrayList.size() - 1, arrayList3);
        }
    }

    public static final void onChanged$109(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Aweme aweme = (Aweme) obj;
        ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).a = aweme;
        String uid = null;
        if (aweme != null && aweme.getStatistics() != null) {
            AwemeStatistics statistics = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).a.getStatistics();
            Intrinsics.checkNotNull(statistics);
            if (!TextUtils.isEmpty(statistics.getVideoDetailAnalyzeData())) {
                DmtTextView dmtTextView = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).q;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPlayData");
                    dmtTextView = null;
                }
                AwemeStatistics statistics2 = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).a.getStatistics();
                Intrinsics.checkNotNull(statistics2);
                dmtTextView.setText(statistics2.getVideoDetailAnalyzeData());
                View view = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).r;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoAnalyzeMore");
                    view = null;
                }
                view.setVisibility(0);
                DmtTextView dmtTextView2 = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).q;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoPlayData");
                    dmtTextView2 = null;
                }
                final ViewOnClickListenerC549640LaJ viewOnClickListenerC549640LaJ = (ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0;
                TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0LYo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtTextView dmtTextView3 = viewOnClickListenerC549640LaJ.q;
                        DmtTextView dmtTextView4 = null;
                        if (dmtTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoPlayData");
                            dmtTextView3 = null;
                        }
                        dmtTextView3.requestLayout();
                        DmtTextView dmtTextView5 = viewOnClickListenerC549640LaJ.q;
                        if (dmtTextView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mVideoPlayData");
                        } else {
                            dmtTextView4 = dmtTextView5;
                        }
                        dmtTextView4.invalidate();
                    }
                });
            }
        }
        View viewLJIILJJIL = ((ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0).LJIILJJIL();
        if (viewLJIILJJIL != null && viewLJIILJJIL.getVisibility() == 0) {
            ViewOnClickListenerC549640LaJ viewOnClickListenerC549640LaJ2 = (ViewOnClickListenerC549640LaJ) aObjectS151S0100000_13.l0;
            viewOnClickListenerC549640LaJ2.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("tab_name", "output");
            eventMapBuilderNewBuilder.appendParam("group_id", viewOnClickListenerC549640LaJ2.a.getAid());
            User author = viewOnClickListenerC549640LaJ2.a.getAuthor();
            if (author != null) {
                uid = author.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("data_dashboard_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeView", "com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeView", "mobDataDashboardEntranceShow", "()V", "0");
        }
    }

    public static final void onChanged$112(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        int i;
        NextLiveData<DiversionInfo> nextLiveData;
        DiversionInfo diversionInfo;
        NextLiveData<Integer> nextLiveData2;
        C564810Lym c564810Lym = (C564810Lym) obj;
        ((WatchLaterListFragment) aObjectS151S0100000_13.l0).NV();
        WatchLaterDataFlow watchLaterDataFlow = ((WatchLaterListFragment) aObjectS151S0100000_13.l0).getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        C564870Lys shareVM = ((WatchLaterListFragment) aObjectS151S0100000_13.l0).getShareVM();
        if (shareVM != null && (nextLiveData2 = shareVM.b) != null) {
            nextLiveData2.setValue(Integer.valueOf(i));
        }
        C1499105n8 c1499105n8GV = ((WatchLaterListFragment) aObjectS151S0100000_13.l0).GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.f1190t) != null) {
            WatchLaterDataFlow watchLaterDataFlow2 = ((WatchLaterListFragment) aObjectS151S0100000_13.l0).getWatchLaterDataFlow();
            if (watchLaterDataFlow2 != null) {
                diversionInfo = watchLaterDataFlow2.z;
            } else {
                diversionInfo = null;
            }
            nextLiveData.setValue(diversionInfo);
        }
        if (C1987907jm.LIZ) {
            ((WatchLaterListFragment) aObjectS151S0100000_13.l0).UV(c564810Lym.LIZIZ);
            return;
        }
        List<C565010Lz6> listLIZ = C565000Lz5.LIZ(c564810Lym.LIZIZ);
        ((WatchLaterListFragment) aObjectS151S0100000_13.l0).uV(listLIZ);
        WatchLaterListFragment watchLaterListFragment = (WatchLaterListFragment) aObjectS151S0100000_13.l0;
        C2Feed c2Feed = watchLaterListFragment.d;
        if (c2Feed != null) {
            C2Feed.feed$default(c2Feed, listLIZ, watchLaterListFragment.l, false, false, 0, 28, null);
        }
        ((WatchLaterListFragment) aObjectS151S0100000_13.l0).IV(listLIZ.isEmpty());
        ((WatchLaterListFragment) aObjectS151S0100000_13.l0).g.LIZ();
    }

    public static final void onChanged$122(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Triple triple = (Triple) obj;
        C1659030tAI c1659030tAI = (C1659030tAI) aObjectS151S0100000_13.l0;
        ((Boolean) triple.getSecond()).booleanValue();
        c1659030tAI.getClass();
        if (!((Boolean) triple.getSecond()).booleanValue()) {
            View recommendLiveRootView = null;
            if (((C1659030tAI) aObjectS151S0100000_13.l0).getCurViewHolder() instanceof VideoViewHolder) {
                IFeedViewHolder curViewHolder = ((C1659030tAI) aObjectS151S0100000_13.l0).getCurViewHolder();
                Intrinsics.checkNotNull(curViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
                recommendLiveRootView = ((VideoViewHolder) curViewHolder).C;
            }
            IFeedViewHolder curViewHolder2 = ((C1659030tAI) aObjectS151S0100000_13.l0).getCurViewHolder();
            if (curViewHolder2 != null && curViewHolder2.getViewHolderType() == 2) {
                IFeedViewHolder curViewHolder3 = ((C1659030tAI) aObjectS151S0100000_13.l0).getCurViewHolder();
                if (curViewHolder3 != null) {
                    recommendLiveRootView = curViewHolder3.getRecommendLiveRootView();
                } else {
                    return;
                }
            }
            if (recommendLiveRootView != null && ((C1659030tAI) aObjectS151S0100000_13.l0).getViewPager() != null) {
                int childCount = ((C1659030tAI) aObjectS151S0100000_13.l0).getViewPager().getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((C1659030tAI) aObjectS151S0100000_13.l0).getViewPager(), i);
                    if (!Intrinsics.areEqual(recommendLiveRootView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && !Intrinsics.areEqual(recommendLiveRootView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id._4ql_res_0x7f0ac745))) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setAlpha(1.0f);
                    }
                }
            }
        }
    }

    public static final void onChanged$17(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer numValueOf;
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        PagerAdapter adapter;
        C0M1X c0m1x;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            if (((C2InternalFlowOpt2Component) aObjectS151S0100000_13.l0).LJJZ().f.getValue().booleanValue() && (c0m1x = (C0M1X) ((C2InternalFlowOpt2Component) aObjectS151S0100000_13.l0).j.getValue()) != null && c0m1x.R == 1 && C0G0D.LJI(Integer.valueOf(((ArrayList) c0m1x.nl1()).size())) > 1) {
                try {
                    BaseDataFlowViewModel.El1(c0m1x, new C554340Lht(1));
                    c0m1x.tl1();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.flo.c2r5", "wit2cad", "java/lang/Exception", ProfileManager.VERSION);
                    Ensure.ensureNotReachHere(new Throwable(), "c2RecommendFlowException");
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("撤回以后，");
            VerticalViewPager verticalViewPagerLJL = ((C2InternalFlowOpt2Component) aObjectS151S0100000_13.l0).LJL();
            if (verticalViewPagerLJL != null && (adapter = verticalViewPagerLJL.getAdapter()) != null) {
                numValueOf = Integer.valueOf(adapter.getCount());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            BaseDataFlowViewModel baseDataFlowViewModel = (BaseDataFlowViewModel) ((C2InternalFlowOpt2Component) aObjectS151S0100000_13.l0).j.getValue();
            if (baseDataFlowViewModel != null && (aVar = baseDataFlowViewModel.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.n) != null) {
                nextLiveData.removeObserver(aObjectS151S0100000_13);
            }
        }
    }

    public static final void onChanged$25(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Fragment fragment;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        CleanModeCommand command = (CleanModeCommand) obj;
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeCleanModeCommand  ");
        sb.append(command);
        C546670LPi.LIZ("ViewContextComponent", StringBuilderCache.release(sb));
        boolean z = command.LIZ;
        if (command.LJII()) {
            if (z) {
                ((ViewContextComponent) aObjectS151S0100000_13.l0).LJIILL().kV().LJJIII().hide();
            } else {
                ((ViewContextComponent) aObjectS151S0100000_13.l0).LJIILL().kV().LJJIII().show();
            }
        }
        if (command.LJFF()) {
            if (z) {
                ((ViewContextComponent) aObjectS151S0100000_13.l0).LJIILL().kV().LJIJJLI().hide();
            } else {
                ((ViewContextComponent) aObjectS151S0100000_13.l0).LJIILL().kV().LJIJJLI().show();
            }
        }
        if (command.LJI() && (fragment = ((ViewContextComponent) aObjectS151S0100000_13.l0).LJIILL().getFragment()) != null && (view = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fyr)) != null) {
            if (!z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public static final void onChanged$39(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                DmtStatusView dmtStatusView = (DmtStatusView) ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                View view_$_findCachedViewById = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                View view_$_findCachedViewById2 = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xf_res_0x7f0ac20f);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(8);
                    return;
                }
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 1) {
                View view_$_findCachedViewById3 = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
                if (view_$_findCachedViewById3 != null) {
                    view_$_findCachedViewById3.setVisibility(0);
                }
                DmtStatusView dmtStatusView2 = (DmtStatusView) ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showLoading();
                }
                View view_$_findCachedViewById4 = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xf_res_0x7f0ac20f);
                if (view_$_findCachedViewById4 == null) {
                    return;
                }
                view_$_findCachedViewById4.setVisibility(8);
                return;
            }
            if (num.intValue() != 2) {
                return;
            }
            DmtStatusView dmtStatusView3 = (DmtStatusView) ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
            if (dmtStatusView3 != null) {
                dmtStatusView3.reset();
            }
            View view_$_findCachedViewById5 = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setVisibility(8);
            }
            View view_$_findCachedViewById6 = ((C553630Lgk) aObjectS151S0100000_13.l0)._$_findCachedViewById(R.id._3xf_res_0x7f0ac20f);
            if (view_$_findCachedViewById6 == null) {
                return;
            }
            view_$_findCachedViewById6.setVisibility(0);
        }
    }

    public static final void onChanged$40(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) throws NumberFormatException {
        String uid;
        int i;
        List<User> list;
        List<User> list2;
        Integer num = (Integer) obj;
        FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment = (FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0;
        C558690Lou c558690Lou = followVideoUpdateSettingPanelFragment.updateSettingViewModel;
        int i2 = 2;
        if (c558690Lou != null) {
            User user = followVideoUpdateSettingPanelFragment.mUser;
            String str = followVideoUpdateSettingPanelFragment.currentStatus;
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                i = 2;
            }
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (i != iIntValue && user != null) {
                if (i == 1) {
                    list = c558690Lou.f;
                } else {
                    list = c558690Lou.g;
                }
                Iterator<User> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.areEqual(it.next().getUid(), user.getUid())) {
                        it.remove();
                        break;
                    }
                }
                if (iIntValue != 1) {
                    if (iIntValue == 3) {
                        list2 = c558690Lou.g;
                    }
                    c558690Lou.Yk1();
                } else {
                    list2 = c558690Lou.f;
                }
                if (list2 != null) {
                    list2.add(0, user);
                }
                c558690Lou.Yk1();
            }
        }
        FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment2 = (FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0;
        C558670Los c558670Los = followVideoUpdateSettingPanelFragment2.updateSettingVideoAndLiveViewModel;
        if (c558670Los != null) {
            User user2 = followVideoUpdateSettingPanelFragment2.mUser;
            String str2 = followVideoUpdateSettingPanelFragment2.currentStatus;
            if (str2 != null) {
                i2 = Integer.parseInt(str2);
            }
            Intrinsics.checkNotNull(num);
            c558670Los.Zk1(i2, false, num.intValue(), user2);
        }
        User user3 = ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).mUser;
        if (user3 == null || (uid = user3.getUid()) == null) {
            uid = "";
        }
        FollowVideoUpdateSettingPanelFragment followVideoUpdateSettingPanelFragment3 = (FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0;
        String str3 = followVideoUpdateSettingPanelFragment3.enterFrom;
        String str4 = followVideoUpdateSettingPanelFragment3.enterMethod;
        String str5 = followVideoUpdateSettingPanelFragment3.currentStatus;
        if (str5 == null) {
            str5 = "2";
        }
        C556340Ll7.LJI(0, uid, str3, str4, str5, num.toString());
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).currentStatus = num.toString();
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).setStatusCheck();
        ((FollowVideoUpdateSettingPanelFragment) aObjectS151S0100000_13.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$45(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel;
        String str;
        NextLiveData<Boolean> nextLiveData;
        String strYk1;
        NextLiveData<Boolean> nextLiveData2;
        final C556320Ll5 c556320Ll5 = (C556320Ll5) obj;
        User user = c556320Ll5.LIZ;
        if (user != null) {
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel2 = ((C558700Lov) aObjectS151S0100000_13.l0).e;
            if (followSetUpdateReminderViewModel2 != null) {
                followSetUpdateReminderViewModel2.setUser(user);
            }
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel3 = ((C558700Lov) aObjectS151S0100000_13.l0).e;
            if ((followSetUpdateReminderViewModel3 != null && (nextLiveData2 = followSetUpdateReminderViewModel3.a) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.FALSE)) || ((followSetUpdateReminderViewModel = ((C558700Lov) aObjectS151S0100000_13.l0).e) != null && (nextLiveData = followSetUpdateReminderViewModel.c) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE))) {
                Context context = ((C558700Lov) aObjectS151S0100000_13.l0).getContext();
                if (context != null) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                    FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel4 = ((C558700Lov) aObjectS151S0100000_13.l0).e;
                    if (followSetUpdateReminderViewModel4 != null) {
                        strYk1 = followSetUpdateReminderViewModel4.Yk1(context, false);
                    } else {
                        strYk1 = null;
                    }
                    builder.setTitle(strYk1);
                    builder.setMessage(R.string.__res_0x7f11327e);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0Loz
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    final C558700Lov c558700Lov = (C558700Lov) aObjectS151S0100000_13.l0;
                    builder.setPositiveButton(R.string.__res_0x7f1164b7, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingFragment$initViewModel$4$2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            C558700Lov c558700Lov2 = c558700Lov;
                            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel5 = c558700Lov2.e;
                            if (followSetUpdateReminderViewModel5 != null) {
                                Context context2 = c558700Lov2.getContext();
                                Intrinsics.checkNotNull(context2);
                                followSetUpdateReminderViewModel5.el1(context2, new ALambdaS538S0200000_13(c558700Lov, c556320Ll5, 18), false);
                            }
                        }
                    });
                    builder.create().showDmtDialog();
                    return;
                }
                return;
            }
            C558700Lov c558700Lov2 = (C558700Lov) aObjectS151S0100000_13.l0;
            User user2 = c556320Ll5.LIZ;
            if (c556320Ll5.LIZJ) {
                str = ProfileManager.VERSION;
            } else {
                str = "3";
            }
            c558700Lov2.uV(user2, str);
        }
    }

    public static final void onChanged$78(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List<C552500Lev> list;
        Object next;
        C550860LcH c550860LcH = (C550860LcH) obj;
        C552320Led c552320Led = (C552320Led) aObjectS151S0100000_13.l0;
        if (Intrinsics.areEqual(c552320Led.k, "streak_pet_elf_widget_22")) {
            if (c550860LcH != null) {
                WidgetEditListViewModel widgetEditListViewModel = c552320Led.l;
                if (widgetEditListViewModel != null && (list = widgetEditListViewModel.e) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C552500Lev) next).LJIIZILJ(), c550860LcH.LIZIZ())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C552500Lev c552500Lev = (C552500Lev) next;
                    if (c552500Lev != null) {
                        Context context = c552320Led.getContext();
                        if (context == null) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(c552320Led.r, null, null, new IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1(c552500Lev, context, c552320Led, null), 3, null);
                        return;
                    }
                }
                IMLog.LIZJ("updatePetWidgetPreviewView, widgetData is null");
                return;
            }
            return;
        }
        if (c550860LcH == null) {
            return;
        }
        ImFrescoHelper.LIZIZ((SimpleDraweeView) c552320Led._$_findCachedViewById(R.id.iv_avatar), c550860LcH.LIZJ(), "IMWidgetEditFragment");
        TextView textView = (TextView) c552320Led._$_findCachedViewById(R.id.tv_name);
        if (textView == null) {
            return;
        }
        textView.setText(c550860LcH.LIZ());
    }

    public static final void onChanged$88(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        List<MediaModel> list = (List) obj;
        IMEditPreviewFragment iMEditPreviewFragment = (IMEditPreviewFragment) aObjectS151S0100000_13.l0;
        if (iMEditPreviewFragment.isViewValid() && iMEditPreviewFragment.f10538t != null) {
            List<MediaModel> value = iMEditPreviewFragment.MV().ul1().getValue();
            if (value != null && !value.isEmpty()) {
                TextView textView = iMEditPreviewFragment.f10538t;
                Intrinsics.checkNotNull(textView);
                textView.setText(iMEditPreviewFragment.getResources().getString(R.string.__res_0x7f114955, Integer.valueOf(value.size())));
            } else {
                TextView textView2 = iMEditPreviewFragment.f10538t;
                Intrinsics.checkNotNull(textView2);
                textView2.setText(iMEditPreviewFragment.getResources().getString(R.string.__res_0x7f114952));
            }
        }
        IMEditPreviewFragment iMEditPreviewFragment2 = (IMEditPreviewFragment) aObjectS151S0100000_13.l0;
        IMMediaEditThumbAdapter iMMediaEditThumbAdapterKV = iMEditPreviewFragment2.KV();
        iMMediaEditThumbAdapterKV.getData().clear();
        if (list != null) {
            iMMediaEditThumbAdapterKV.getData().addAll(list);
        }
        iMMediaEditThumbAdapterKV.notifyDataSetChanged();
        iMEditPreviewFragment2.VV(list);
        IMEditPreviewFragment iMEditPreviewFragment3 = (IMEditPreviewFragment) aObjectS151S0100000_13.l0;
        iMEditPreviewFragment3.TV(iMEditPreviewFragment3.MV().El1().getValue());
        IMEditPreviewFragment iMEditPreviewFragment4 = (IMEditPreviewFragment) aObjectS151S0100000_13.l0;
        iMEditPreviewFragment4.RV(iMEditPreviewFragment4.MV().El1().getValue(), list);
        ((IMEditPreviewFragment) aObjectS151S0100000_13.l0).UV();
    }

    public static final void onChanged$113(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        int i;
        Integer value;
        Aweme aweme;
        int awemePosition;
        NextLiveData<Aweme> nextLiveData;
        InterfaceC1659530tB6 feedContextNullable;
        FeedViewPagerContext feedViewPagerContext;
        InterfaceC1659530tB6 feedContextNullable2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        IDetailDataContext iDetailDataContextDataContext;
        InterfaceC1659530tB6 feedContextNullable3;
        IFeedViewHolder currentViewHolderP;
        IDetailFeedContext<FeedParam> iDetailFeedContext;
        IDetailDataContext iDetailDataContextDataContext2;
        DetailDataEvent detailDataEventCurrentData;
        List<Aweme> data;
        IDetailDataContext iDetailDataContextDataContext3;
        InterfaceC1659530tB6 feedContextNullable4;
        FeedViewPagerContext feedViewPagerContext2;
        String aid;
        String aid2;
        InterfaceC1659530tB6 feedContextNullable5;
        FeedViewPagerContext feedViewPagerContext3;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<Integer> nextLiveData3;
        FragmentActivity activity;
        C564810Lym c564810Lym = (C564810Lym) obj;
        if (c564810Lym.LIZIZ.isEmpty()) {
            IDetailFeedContext<FeedParam> iDetailFeedContext2 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c;
            if (iDetailFeedContext2 != null && (activity = iDetailFeedContext2.getActivity()) != null) {
                activity.finish();
                return;
            }
            return;
        }
        ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).NV();
        List<C565010Lz6> listLIZ = C565000Lz5.LIZ(c564810Lym.LIZIZ);
        WatchLaterDataFlow watchLaterDataFlow = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).getWatchLaterDataFlow();
        int iLJIIIIZZ = 0;
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        C564870Lys shareVM = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).getShareVM();
        if (shareVM != null && (nextLiveData3 = shareVM.b) != null) {
            nextLiveData3.setValue(Integer.valueOf(i));
        }
        ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).uV(listLIZ);
        WatchLaterPlayPanelFragment watchLaterPlayPanelFragment = (WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0;
        C2Feed c2Feed = watchLaterPlayPanelFragment.d;
        if (c2Feed != null) {
            C2Feed.feed$default(c2Feed, listLIZ, watchLaterPlayPanelFragment.l, false, false, 0, 28, null);
        }
        ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).g.LIZ();
        if (((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).isResumed()) {
            return;
        }
        C564870Lys shareVM2 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).getShareVM();
        String aid3 = null;
        if (shareVM2 != null && (nextLiveData2 = shareVM2.d) != null) {
            value = nextLiveData2.getValue();
        } else {
            value = null;
        }
        if (value == null) {
            return;
        }
        if (value.intValue() == 1 || value.intValue() == 2) {
            IDetailFeedContext<FeedParam> iDetailFeedContext3 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c;
            if (iDetailFeedContext3 != null && (feedContextNullable3 = iDetailFeedContext3.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable3.getCurrentViewHolderP()) != null) {
                aweme = currentViewHolderP.getAweme();
                if (aweme != null) {
                    aid3 = aweme.getAid();
                }
            } else {
                aweme = null;
            }
            IDetailFeedContext<FeedParam> iDetailFeedContext4 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c;
            if (iDetailFeedContext4 != null && (iDetailDataContextDataContext = iDetailFeedContext4.dataContext()) != null) {
                CopyOnWriteArrayList<E> copyOnWriteArrayList = c564810Lym.LIZIZ;
                iDetailDataContextDataContext.z0(copyOnWriteArrayList.size(), "default", copyOnWriteArrayList);
            }
            IDetailFeedContext<FeedParam> iDetailFeedContext5 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c;
            if (iDetailFeedContext5 != null && (feedContextNullable2 = iDetailFeedContext5.getFeedContextNullable()) != null && (iFeedDataContextFeedDataContext = feedContextNullable2.feedDataContext()) != null) {
                awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid3);
            } else {
                awemePosition = 0;
            }
            IDetailFeedContext<FeedParam> iDetailFeedContext6 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c;
            if (iDetailFeedContext6 != null && (feedContextNullable = iDetailFeedContext6.getFeedContextNullable()) != null && (feedViewPagerContext = feedContextNullable.feedViewPagerContext()) != null) {
                feedViewPagerContext.LJIILJJIL(awemePosition);
            }
            C564870Lys shareVM3 = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).getShareVM();
            if (shareVM3 != null && (nextLiveData = shareVM3.c) != null) {
                nextLiveData.setValue(aweme);
            }
        }
        if (value.intValue() != 0 || (iDetailFeedContext = ((WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0).c) == null || (iDetailDataContextDataContext2 = iDetailFeedContext.dataContext()) == null || (detailDataEventCurrentData = iDetailDataContextDataContext2.currentData()) == null || (data = detailDataEventCurrentData.getData()) == null) {
            return;
        }
        WatchLaterPlayPanelFragment watchLaterPlayPanelFragment2 = (WatchLaterPlayPanelFragment) aObjectS151S0100000_13.l0;
        IDetailFeedContext<FeedParam> iDetailFeedContext7 = watchLaterPlayPanelFragment2.c;
        if (iDetailFeedContext7 != null && (feedContextNullable5 = iDetailFeedContext7.getFeedContextNullable()) != null && (feedViewPagerContext3 = feedContextNullable5.feedViewPagerContext()) != null) {
            iLJIIIIZZ = feedViewPagerContext3.LJIIIIZZ();
        }
        ArrayList arrayList = new ArrayList();
        int size = data.size();
        int i2 = -1;
        for (int i3 = iLJIIIIZZ; i3 < size; i3++) {
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(data, i3);
            if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
                if (c564810Lym.LIZIZ.contains(aweme2)) {
                    if (i2 == -1) {
                        i2 = i3;
                    }
                } else {
                    arrayList.add(aid2);
                }
            }
        }
        for (int i4 = iLJIIIIZZ - 1; -1 < i4; i4--) {
            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(data, i4);
            if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                if (c564810Lym.LIZIZ.contains(aweme3)) {
                    if (i2 == -1) {
                        i2 = i4;
                    }
                } else {
                    arrayList.add(aid);
                }
            }
        }
        if (i2 == -1) {
            return;
        }
        IDetailFeedContext<FeedParam> iDetailFeedContext8 = watchLaterPlayPanelFragment2.c;
        if (iDetailFeedContext8 != null && (feedContextNullable4 = iDetailFeedContext8.getFeedContextNullable()) != null && (feedViewPagerContext2 = feedContextNullable4.feedViewPagerContext()) != null) {
            feedViewPagerContext2.LJIILJJIL(i2);
        }
        IDetailFeedContext<FeedParam> iDetailFeedContext9 = watchLaterPlayPanelFragment2.c;
        if (iDetailFeedContext9 == null || (iDetailDataContextDataContext3 = iDetailFeedContext9.dataContext()) == null) {
            return;
        }
        iDetailDataContextDataContext3.B0(C0LO8.LIZ(arrayList), "default");
    }

    public static final void onChanged$75(AObjectS151S0100000_13 aObjectS151S0100000_13, Object obj) {
        EncryptUrlModel encryptUrlModel;
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        ChatWallpaperServiceLogic chatWallpaperServiceLogic = (ChatWallpaperServiceLogic) aObjectS151S0100000_13.l0;
        ChatWallpaperHelper chatWallpaperHelper = chatWallpaperServiceLogic.c;
        if (chatWallpaperHelper != null) {
            Conversation conversation = c1710510uVK.LIZ;
            MessageCardRequestManager messageCardRequestManager = (MessageCardRequestManager) chatWallpaperServiceLogic.getInjectionAware().get(MessageCardRequestManager.class, null);
            Intrinsics.checkNotNullParameter(messageCardRequestManager, "messageCardRequestManager");
            if (((Boolean) IMBgCardRefreshBugfixExp.LIZ.getValue()).booleanValue()) {
                chatWallpaperHelper.LJIILIIL(conversation, messageCardRequestManager);
            }
            if (!IMChatThemeEntranceSettings.LIZ() && conversation != null) {
                chatWallpaperHelper.LJIILIIL(conversation, messageCardRequestManager);
                String strLJFF = C553540Lgb.LJFF(conversation);
                if (chatWallpaperHelper.LJI && !TextUtils.equals(strLJFF, chatWallpaperHelper.LJIIJ) && !ConversationExtKt.LLLIIIL(conversation)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onConversationUpdate, uri= ");
                    sb.append(strLJFF);
                    sb.append(",displayUri=");
                    sb.append(chatWallpaperHelper.LJIIJ);
                    IMLog.i("ChatWallpaperHelper", StringBuilderCache.release(sb));
                } else if (TextUtils.equals(strLJFF, chatWallpaperHelper.LJIIJ)) {
                    if (chatWallpaperHelper.LJI) {
                        chatWallpaperHelper.LJI = false;
                        chatWallpaperHelper.LJIIIIZZ.postValue(new C558270LoE(chatWallpaperHelper.LIZIZ, false, false, true));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onConversationUpdate, uri= ");
                    sb2.append(strLJFF);
                    sb2.append(",conId=");
                    sb2.append(chatWallpaperHelper.LIZIZ);
                    IMLog.i("ChatWallpaperHelper", StringBuilderCache.release(sb2));
                    C558160Lo3 c558160Lo3LJ = C553540Lgb.LJ(conversation);
                    if (c558160Lo3LJ != null && IMExtensionsKt.isNonNullOrEmpty(c558160Lo3LJ.LIZIZ())) {
                        encryptUrlModel = new EncryptUrlModel();
                        encryptUrlModel.setOid(c558160Lo3LJ.LIZIZ());
                        encryptUrlModel.setSkey(c558160Lo3LJ.LIZJ());
                        encryptUrlModel.setMd5(c558160Lo3LJ.LIZ());
                    } else {
                        encryptUrlModel = null;
                    }
                    chatWallpaperHelper.LJIIJ = strLJFF;
                    chatWallpaperHelper.LIZIZ(encryptUrlModel, strLJFF, null);
                }
            }
        }
        IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "conv ext update fetch url model", null);
        Object objYk1 = ((C1727080uw3) ViewModelProviders.of((Fragment) ((ChatWallpaperServiceLogic) aObjectS151S0100000_13.l0).getInjectionAware().get(Fragment.class, null)).get(C1727080uw3.class)).Yk1(ConvChatThemeViewModel.class);
        if (objYk1 != null) {
            ConvChatThemeViewModel.cl1((ConvChatThemeViewModel) objYk1, c1710510uVK.LIZ, null, 6);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146 A[PHI: r5
      0x0146: PHI (r5v2 int) = (r5v1 int), (r5v5 int), (r5v5 int) binds: [B:79:0x0142, B:34:0x006a, B:36:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e A[PHI: r4
      0x014e: PHI (r4v1 int) = (r4v0 int), (r4v6 int), (r4v6 int) binds: [B:83:0x014a, B:24:0x0052, B:26:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$94(Y.AObjectS151S0100000_13 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS151S0100000_13.onChanged$94(Y.AObjectS151S0100000_13, java.lang.Object):void");
    }
}
