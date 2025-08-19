package Y;

import X.AbstractC1344790kzS;
import X.AbstractC21633419ej;
import X.AbstractC2241501ChV;
import X.AbstractC2256321DCx;
import X.C0MCT;
import X.C0XYV;
import X.C0XZ2;
import X.C1016980cSj;
import X.C1050920dLT;
import X.C1068980dob;
import X.C1075890dzk;
import X.C10W7;
import X.C114G;
import X.C1364990lW2;
import X.C159Q;
import X.C159U;
import X.C159X;
import X.C15AV;
import X.C15AX;
import X.C15AZ;
import X.C1671020tTd;
import X.C1741630vJW;
import X.C1759360vm7;
import X.C19918912ps;
import X.C1BTG;
import X.C1CUU;
import X.C1D0W;
import X.C1D3O;
import X.C1D5G;
import X.C1D71;
import X.C1DC4;
import X.C1DCB;
import X.C1DD0;
import X.C1DD1;
import X.C1DD2;
import X.C1DD3;
import X.C1DD4;
import X.C1DD5;
import X.C1DD6;
import X.C1DD7;
import X.C1DD8;
import X.C1DDB;
import X.C1DDC;
import X.C1DDK;
import X.C1DDL;
import X.C1DDM;
import X.C1DDN;
import X.C1DDO;
import X.C1DDP;
import X.C1DDQ;
import X.C1DDS;
import X.C20277214Fr;
import X.C2031707qq;
import X.C205133158m;
import X.C205139158s;
import X.C205160159n;
import X.C21293318Em;
import X.C21629519e6;
import X.C2236401CYh;
import X.C2239391Ce6;
import X.C2239551CeM;
import X.C2239571CeO;
import X.C2239581CeP;
import X.C2240521Cfv;
import X.C2240631Cg6;
import X.C2240691CgC;
import X.C2241231Ch4;
import X.C2241241Ch5;
import X.C2241271Ch8;
import X.C2241431ChO;
import X.C2241491ChU;
import X.C2241541ChZ;
import X.C2241561Chb;
import X.C2241671Chm;
import X.C2241691Cho;
import X.C2241701Chp;
import X.C2241711Chq;
import X.C2241721Chr;
import X.C2241761Chv;
import X.C2241771Chw;
import X.C2241781Chx;
import X.C2241861Ci5;
import X.C2242041CiN;
import X.C2242061CiP;
import X.C2244581CmT;
import X.C2244611CmW;
import X.C2245741CoL;
import X.C2251871CyE;
import X.C2251911CyI;
import X.C2251921CyJ;
import X.C2253121D0p;
import X.C2253271D1e;
import X.C2253641D2p;
import X.C2254761D6x;
import X.C2256331DCy;
import X.C2256341DCz;
import X.C2262271DZu;
import X.C2263841DcR;
import X.C2266051Dg0;
import X.C2266561Dgp;
import X.C280560AsN;
import X.C412740G0f;
import X.C547110LRa;
import X.C556340Ll7;
import X.C807250Veq;
import X.C827630WRy;
import X.C964150b5W;
import X.InterfaceC1149710fuo;
import X.InterfaceC1364930lVw;
import X.InterfaceC1402090mTs;
import X.InterfaceC2240611Cg4;
import X.InterfaceC2265831Dfe;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity.CountDownTimer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListDataModel;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListFragmentV2;
import com.ss.android.ugc.aweme.choosemusic.scene.ChooseMusicScene;
import com.ss.android.ugc.aweme.choosemusic.scene.ChooseMusicSceneViewModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XmojiGenerateFaceMaskView;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.recommend.component.FamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.recommend.postscript.FRPostscriptUtils;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew;
import com.ss.android.ugc.aweme.following.reminder.limit.FollowSetUpdateReminderLimitDialog;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderPanelFragment;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountIMInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountSocialInnerPushHandler;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.pineapple.RPFeedBtnPresenter;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectAdapter;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectCombineViewModel;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectFragment;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectSearchFragment;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.view.NewPermissionSettingItem;
import com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import com.ss.android.ugc.aweme.profile.ui.AvatarBtnItemType;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeContentPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeFloaterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticePageMultiContentPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeTagFilterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeUnreadBubblePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.filter.NoticePageTagFilterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.synccontact.NoticePageSyncContactPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeUnreadBubbleVM;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.DefaultPositionViewPager;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.InteractiveTabLayout;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.TagScrollGroup;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.UnreadMsgBubbleView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.videoanalyzeentrance.PostReachModuleManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class AObjectS183S0100000_48 implements Observer {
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
        }
    }

    public static final void onChanged$59(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((C2266051Dg0) aObjectS183S0100000_48.l0).LJFF = null;
    }

    public static final void onChanged$63(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((UserSelectDialog) aObjectS183S0100000_48.l0).resetEditText();
    }

    public static final void onChanged$83(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((NoticeContentPresenter) aObjectS183S0100000_48.l0).e0();
    }

    public AObjectS183S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$10(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((SearchMusicFragment) aObjectS183S0100000_48.l0).uV().LLLLLIL((LinkedList) obj);
    }

    public static final void onChanged$103(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((C2263841DcR) aObjectS183S0100000_48.l0).oi0(new C547110LRa(TriggerType.SHOW_OR_HIDE, obj));
    }

    public static final void onChanged$13(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((MusicListFragmentV2) aObjectS183S0100000_48.l0).uV().setData((LinkedList) obj);
    }

    public static final void onChanged$24(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        FollowStatus p0 = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onFollowStateChanged(p0);
    }

    public static final void onChanged$25(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onBlockUser(p0);
    }

    public static final void onChanged$26(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C964150b5W p0 = (C964150b5W) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onMarkFriendChanged(p0);
    }

    public static final void onChanged$27(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C10W7 p0 = (C10W7) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onReMarkNameChanged(p0);
    }

    public static final void onChanged$28(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        FollowStatus p0 = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onFollowStateChanged(p0);
    }

    public static final void onChanged$29(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1050920dLT p0 = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onBlockUser(p0);
    }

    public static final void onChanged$3(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        if (linkedList != null) {
            ((ChooseMusicFragment) aObjectS183S0100000_48.l0).wV().LLLLLIL(linkedList);
        }
    }

    public static final void onChanged$30(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C964150b5W p0 = (C964150b5W) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onMarkFriendChanged(p0);
    }

    public static final void onChanged$31(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C10W7 p0 = (C10W7) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FamiliarRecommendUsersDialog) aObjectS183S0100000_48.l0).onReMarkNameChanged(p0);
    }

    public static final void onChanged$58(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C807250Veq c807250Veq = (C807250Veq) obj;
        InterfaceC2265831Dfe interfaceC2265831Dfe = (InterfaceC2265831Dfe) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(c807250Veq);
        interfaceC2265831Dfe.LIZ(c807250Veq);
    }

    public static final void onChanged$64(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((UserSelectFragment) aObjectS183S0100000_48.l0).vV().notifyDataSetChanged();
    }

    public static final void onChanged$7(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).uV().setData((LinkedList) obj);
    }

    public static final void onChanged$71(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment = (PrivacySettingDialogHolderFragment) aObjectS183S0100000_48.l0;
        privacySettingDialogHolderFragment.n = (List) obj;
        privacySettingDialogHolderFragment.c = 3;
        privacySettingDialogHolderFragment.showDialog();
    }

    public static final void onChanged$73(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveViewHolder) aObjectS183S0100000_48.l0).j2();
        }
    }

    public static final void onChanged$76(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C0XZ2 c0xz2 = (C0XZ2) obj;
        if (c0xz2 != null) {
            ((C2262271DZu) aObjectS183S0100000_48.l0).IV(c0xz2.LIZ, true);
        }
    }

    public static final void onChanged$81(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((NoticeContentPresenter) aObjectS183S0100000_48.l0).Y().clearData();
    }

    public static final void onChanged$85(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C2241541ChZ c2241541ChZ = (C2241541ChZ) obj;
        ((NoticeContentPresenter) aObjectS183S0100000_48.l0).X(c2241541ChZ.LIZ, c2241541ChZ.LIZIZ, "tag_filter");
    }

    public static final void onChanged$89(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((NoticeFloaterPresenter) aObjectS183S0100000_48.l0).T().getClass();
    }

    public static final void onChanged$90(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C2241761Chv c2241761Chv = ((NoticeFloaterPresenter) aObjectS183S0100000_48.l0).d;
        if (c2241761Chv != null) {
            c2241761Chv.LIZIZ.LIZIZ(c2241761Chv);
        }
    }

    public static final void onChanged$19(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        if (c1050920dLT.LIZJ == 1) {
            ((C1D3O) aObjectS183S0100000_48.l0).LIZ(c1050920dLT.LIZ);
        }
    }

    public static final void onChanged$20(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus != null && followStatus.isFollowSuccess() && followStatus.getFollowStatus() == 0) {
            ((C1D3O) aObjectS183S0100000_48.l0).LIZ(followStatus.getUserId());
        }
    }

    public static final void onChanged$21(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C964150b5W c964150b5W = (C964150b5W) obj;
        String str = c964150b5W.LIZ;
        if (str != null && c964150b5W.LIZIZ == 2) {
            ((C1D3O) aObjectS183S0100000_48.l0).LIZ(str);
        }
    }

    public static final void onChanged$22(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String uid;
        User user = (User) obj;
        if (user.userNotSee == 1 && (uid = user.getUid()) != null) {
            ((C1D3O) aObjectS183S0100000_48.l0).LIZ(uid);
        }
    }

    public static final void onChanged$44(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        Boolean bool = (Boolean) obj;
        C0XYV c0xyvLLFZ = ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLFZ();
        Intrinsics.checkNotNull(bool);
        c0xyvLLFZ.al1("pure_mode_change", bool.booleanValue());
    }

    public static final void onChanged$46(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLI("HomeTabsDisappeared");
        }
    }

    public static final void onChanged$47(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLI("ShowingAwesomeSplash");
        }
    }

    public static final void onChanged$51(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((BootLandingServiceImpl) aObjectS183S0100000_48.l0).LJIIL("page_feed", 2, new C1759360vm7(((C1016980cSj) obj).LIZIZ, false));
    }

    public static final void onChanged$52(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((BootLandingServiceImpl) aObjectS183S0100000_48.l0).LJIIL("page_root", 1, new C1759360vm7(((C1016980cSj) obj).LIZIZ, false));
    }

    public static final void onChanged$53(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((BootLandingServiceImpl) aObjectS183S0100000_48.l0).LJIIL("FAMILIAR", 3, new C1759360vm7(((C1016980cSj) obj).LIZIZ, false));
    }

    public static final void onChanged$54(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((BootLandingServiceImpl) aObjectS183S0100000_48.l0).LJIIL("HOME", 3, new C1759360vm7(((C1016980cSj) obj).LIZIZ, false));
    }

    public static final void onChanged$66(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int size;
        List<User> listDl1;
        UserSelectFragment userSelectFragment = (UserSelectFragment) aObjectS183S0100000_48.l0;
        C1DC4 c1dc4 = userSelectFragment.e;
        if (c1dc4 != null && (listDl1 = c1dc4.dl1()) != null) {
            size = listDl1.size();
        } else {
            size = 0;
        }
        userSelectFragment.wV(size);
    }

    public static final void onChanged$69(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        List<String> list = (List) obj;
        C1DCB c1dcb = ((UserSelectSearchFragment) aObjectS183S0100000_48.l0).d;
        if (c1dcb != null) {
            Intrinsics.checkNotNull(list);
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c1dcb.g = list;
        }
    }

    public static final void onChanged$70(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int size;
        List<User> listDl1;
        UserSelectSearchFragment userSelectSearchFragment = (UserSelectSearchFragment) aObjectS183S0100000_48.l0;
        C1DC4 c1dc4 = userSelectSearchFragment.e;
        if (c1dc4 != null && (listDl1 = c1dc4.dl1()) != null) {
            size = listDl1.size();
        } else {
            size = 0;
        }
        userSelectSearchFragment.vV(size);
    }

    public static final void onChanged$94(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C2241271Ch8 c2241271Ch8 = (C2241271Ch8) obj;
        if (c2241271Ch8.LIZIZ) {
            ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).T().hl1(c2241271Ch8.LIZ);
        }
    }

    public static final void onChanged$95(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).T().hl1(((C2241231Ch4) obj).LIZ);
    }

    public static final void onChanged$0(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CountDownTimer) aObjectS183S0100000_48.l0).LIZIZ();
            return;
        }
        CountDownTimer countDownTimer = (CountDownTimer) aObjectS183S0100000_48.l0;
        countDownTimer.LIZLLL = false;
        Disposable disposable = countDownTimer.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        countDownTimer.LIZJ = null;
    }

    public static final void onChanged$15(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            ChooseMusicScene chooseMusicScene = (ChooseMusicScene) aObjectS183S0100000_48.l0;
            ChooseMusicSceneViewModel chooseMusicSceneViewModel = chooseMusicScene.j;
            if (chooseMusicSceneViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                chooseMusicSceneViewModel = null;
            }
            chooseMusicSceneViewModel.a = (ChooseMusicDResult) pair.first;
            if (((Boolean) pair.second).booleanValue()) {
                chooseMusicScene.a.remove(chooseMusicScene);
            }
        }
    }

    public static final void onChanged$16(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String str = (String) obj;
        boolean zAreEqual = Intrinsics.areEqual(str, "NOTIFICATION");
        C2244611CmW c2244611CmW = (C2244611CmW) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(str);
        c2244611CmW.f = str;
        if (zAreEqual) {
            C2244581CmT c2244581CmT = ((C2244611CmW) aObjectS183S0100000_48.l0).b;
            if (c2244581CmT != null) {
                c2244581CmT.LIZIZ();
            }
            C2244581CmT c2244581CmT2 = ((C2244611CmW) aObjectS183S0100000_48.l0).b;
            if (c2244581CmT2 != null) {
                c2244581CmT2.LJIIL = true;
                return;
            }
            return;
        }
        C2244581CmT c2244581CmT3 = ((C2244611CmW) aObjectS183S0100000_48.l0).b;
        if (c2244581CmT3 == null) {
            return;
        }
        c2244581CmT3.LJIIL = false;
    }

    public static final void onChanged$2(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ChooseMusicDataModel.LoadingState loadingState = (ChooseMusicDataModel.LoadingState) obj;
        if (loadingState != null) {
            ChooseMusicFragment chooseMusicFragment = (ChooseMusicFragment) aObjectS183S0100000_48.l0;
            int i = C2239551CeM.LIZ[loadingState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        chooseMusicFragment.CV().reset();
                        return;
                    } else {
                        chooseMusicFragment.CV().showLoading();
                        return;
                    }
                }
                chooseMusicFragment.CV().showError();
                return;
            }
            chooseMusicFragment.CV().reset();
        }
    }

    public static final void onChanged$33(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        Integer num = (Integer) obj;
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) ((FollowRedPointComponentNew) aObjectS183S0100000_48.l0).e.getValue();
        Intrinsics.checkNotNull(num);
        if (abstractC21633419ej.il1(num.intValue()) == 1) {
            ((FollowRedPointComponentNew) aObjectS183S0100000_48.l0).LLII();
        }
    }

    public static final void onChanged$38(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String uid;
        Context context = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getContext();
        if (context != null) {
            FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
            String enterFrom = followSetUpdateReminderPanelFragment.getEnterFrom();
            User user = followSetUpdateReminderPanelFragment.user;
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FollowSetUpdateReminderLimitDialog(context, enterFrom, uid));
        }
    }

    public static final void onChanged$4(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ChooseMusicDataModel.LoadMoreState loadMoreState = (ChooseMusicDataModel.LoadMoreState) obj;
        if (loadMoreState != null) {
            ChooseMusicFragment chooseMusicFragment = (ChooseMusicFragment) aObjectS183S0100000_48.l0;
            int i = C2251911CyI.LIZ[loadMoreState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        chooseMusicFragment.wV().resetLoadMoreState();
                        return;
                    } else {
                        chooseMusicFragment.wV().showLoadMoreLoading();
                        return;
                    }
                }
                chooseMusicFragment.wV().LLLLL();
                return;
            }
            chooseMusicFragment.wV().resetLoadMoreState();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$43(Y.AObjectS183S0100000_48 r3, java.lang.Object r4) {
        /*
            X.18Vl r4 = (X.C21337418Vl) r4
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent r0 = (com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent) r0
            X.0XYV r3 = r0.LLFZ()
            if (r4 == 0) goto L2b
            boolean r0 = r4.LIZ
            r2 = 1
            if (r0 != r2) goto L2b
        L11:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.e
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2a
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r3.e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1.setValue(r0)
        L2a:
            return
        L2b:
            r2 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS183S0100000_48.onChanged$43(Y.AObjectS183S0100000_48, java.lang.Object):void");
    }

    public static final void onChanged$45(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MPFHomeBubbleComponent mPFHomeBubbleComponent = (MPFHomeBubbleComponent) aObjectS183S0100000_48.l0;
            mPFHomeBubbleComponent.getClass();
            C2266561Dgp.LIZ.getClass();
            C2266561Dgp.LJII();
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.V01();
            }
            HomeCaptionAbility homeCaptionAbility = (HomeCaptionAbility) mPFHomeBubbleComponent.b.getValue();
            homeCaptionAbility.getClass();
            if (homeCaptionAbility.g) {
                homeCaptionAbility.R00("HomeTopTabsDisappeared");
            }
        }
    }

    public static final void onChanged$49(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        if (c1671020tTd != null && !c1671020tTd.LIZIZ) {
            if (((MultiAccountIMInnerPushHandler) aObjectS183S0100000_48.l0).isBackGround) {
                AccountProxyService.loginService().LJJI("MultiAccountIM : AntiAddiction  change in background");
            } else {
                AccountProxyService.loginService().LJJI("MultiAccountIM : AntiAddiction  change in foreground");
                ((MultiAccountIMInnerPushHandler) aObjectS183S0100000_48.l0).showLastUnDisplayedMessage();
            }
        }
    }

    public static final void onChanged$50(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        if (c1671020tTd != null && !c1671020tTd.LIZIZ) {
            if (((MultiAccountSocialInnerPushHandler) aObjectS183S0100000_48.l0).isBackGround) {
                AccountProxyService.loginService().LJJI("MultiAccountSocial : AntiAddiction  change in background");
            } else {
                AccountProxyService.loginService().LJJI("MultiAccountSocial : AntiAddiction  change in foreground");
                ((MultiAccountSocialInnerPushHandler) aObjectS183S0100000_48.l0).showLastUnDisplayedMessage();
            }
        }
    }

    public static final void onChanged$55(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        boolean zBooleanValue;
        CleanModeCommand value = (CleanModeCommand) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        FeedBrandExposeVM feedBrandExposeVM = (FeedBrandExposeVM) aObjectS183S0100000_48.l0;
        if (feedBrandExposeVM.e) {
            Boolean bool = (Boolean) ((LinkedHashMap) feedBrandExposeVM.b).get("STATE_CLEAN_MODE");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            boolean z = !value.LIZ;
            if (zBooleanValue != z) {
                ((FeedBrandExposeVM) aObjectS183S0100000_48.l0).b.put("STATE_CLEAN_MODE", Boolean.valueOf(z));
                ((FeedBrandExposeVM) aObjectS183S0100000_48.l0).al1();
            }
        }
    }

    public static final void onChanged$56(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedBrandExposeVM feedBrandExposeVM = (FeedBrandExposeVM) aObjectS183S0100000_48.l0;
        if (feedBrandExposeVM.e) {
            boolean zBooleanValue2 = true;
            boolean z = !zBooleanValue;
            Boolean bool = (Boolean) ((LinkedHashMap) feedBrandExposeVM.b).get("STATE_DIALOG_SHOW");
            if (bool != null) {
                zBooleanValue2 = bool.booleanValue();
            }
            if (zBooleanValue2 != z) {
                ((FeedBrandExposeVM) aObjectS183S0100000_48.l0).b.put("STATE_DIALOG_SHOW", Boolean.valueOf(z));
                ((FeedBrandExposeVM) aObjectS183S0100000_48.l0).al1();
            }
        }
    }

    public static final void onChanged$57(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livedata is ");
        sb.append(str);
        sb.append(" and remind style is ");
        sb.append(((FeedMuteCoverBasePresenter) aObjectS183S0100000_48.l0).v);
        sb.append(" and presenter is ");
        sb.append(((FeedMuteCoverBasePresenter) aObjectS183S0100000_48.l0).hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        FeedMuteCoverBasePresenter feedMuteCoverBasePresenter = (FeedMuteCoverBasePresenter) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(str);
        feedMuteCoverBasePresenter.LJJJJJL(str);
    }

    public static final void onChanged$60(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String str = ((C1075890dzk) obj).LIZ;
        if (Intrinsics.areEqual(str, "on_page_selected")) {
            RPFeedBtnPresenter rPFeedBtnPresenter = (RPFeedBtnPresenter) aObjectS183S0100000_48.l0;
            if (rPFeedBtnPresenter.o) {
                rPFeedBtnPresenter.Y(true);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "on_page_unselected")) {
            return;
        }
        ((RPFeedBtnPresenter) aObjectS183S0100000_48.l0).Y(false);
    }

    public static final void onChanged$62(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ((UserSelectDialog) aObjectS183S0100000_48.l0).showListFragment();
        ((UserSelectDialog) aObjectS183S0100000_48.l0).resetEditText();
        ((TextView) ((UserSelectDialog) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id.w8m)).setText("");
    }

    public static final void onChanged$82(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        NotificationAdapterV2 notificationAdapterV2Y = ((NoticeContentPresenter) aObjectS183S0100000_48.l0).Y();
        C2240691CgC status = ((C2240631Cg6) obj).LIZ;
        notificationAdapterV2Y.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        if (notificationAdapterV2Y.mItems == null) {
            notificationAdapterV2Y.mItems = new ArrayList();
        }
        notificationAdapterV2Y.mItems.clear();
        notificationAdapterV2Y.mItems.add(status);
        notificationAdapterV2Y.setData(notificationAdapterV2Y.mItems);
    }

    public static final void onChanged$84(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        NoticeResponse noticeResponse = ((C2241271Ch8) obj).LIZ;
        NotificationAdapterV2 notificationAdapterV2Y = ((NoticeContentPresenter) aObjectS183S0100000_48.l0).Y();
        int i = noticeResponse.vcdMergeTotal;
        String strLIZ = C412740G0f.LIZ(noticeResponse.vcdToastText);
        notificationAdapterV2Y.A = Math.max(0, notificationAdapterV2Y.A - i);
        notificationAdapterV2Y.K = strLIZ;
    }

    public static final void onChanged$92(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C15AV c15av = (C15AV) obj;
        List<C159X> list = c15av.LIZ;
        if (list != null && !list.isEmpty()) {
            TagScrollGroup tagScrollGroup = ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).c;
            if (tagScrollGroup != null) {
                ViewExtensionsKt.LJIIIIZZ(tagScrollGroup);
                final List<C159X> list2 = c15av.LIZ;
                tagScrollGroup.setAdapter(new AbstractC2241501ChV<C159X>(list2) { // from class: X.1ChT
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(list2);
                        Intrinsics.checkNotNullParameter(list2, "noticeSubTabList");
                    }

                    @Override // X.AbstractC2241501ChV
                    public final View LIZ(TagScrollGroup parent, Object obj2) {
                        C159X data = (C159X) obj2;
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(data, "data");
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        boolean z = false;
                        C10755042k c10755042k = new C10755042k(context, null, 0);
                        c10755042k.c = data;
                        DuxTextView duxTextView = c10755042k.a;
                        if (duxTextView != null) {
                            duxTextView.setText(data.LIZIZ);
                        }
                        int i = data.LJFF;
                        DuxBadgeView duxBadgeView = c10755042k.b;
                        if (duxBadgeView != null) {
                            if (i > 0) {
                                z = true;
                            }
                            ViewExtensionsKt.LJIIJJI(duxBadgeView, z);
                        }
                        return c10755042k;
                    }
                });
                tagScrollGroup.LIZIZ(c15av.LIZIZ, false);
                return;
            }
            return;
        }
        TagScrollGroup tagScrollGroup2 = ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).c;
        if (tagScrollGroup2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(tagScrollGroup2);
    }

    public static final void onChanged$100(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        InterfaceC1149710fuo interfaceC1149710fuo;
        Observable<?> observableLIZ;
        Observable<?> observableSubscribeOn;
        if (((C2241271Ch8) obj).LIZIZ) {
            NoticePageSyncContactPresenter noticePageSyncContactPresenter = (NoticePageSyncContactPresenter) aObjectS183S0100000_48.l0;
            noticePageSyncContactPresenter.getClass();
            if (C205139158s.LIZIZ.LIZIZ().LIZIZ() && !((C2241671Chm) noticePageSyncContactPresenter.d.getValue()).fl1() && (interfaceC1149710fuo = (InterfaceC1149710fuo) noticePageSyncContactPresenter.e.getValue()) != null && (observableLIZ = interfaceC1149710fuo.LIZ()) != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS385S0000000_27.get$arr$(99), 95), new AConsumerS135S0100000_48((Function1) AFLambdaS385S0000000_27.get$arr$(100), 95));
            }
        }
    }

    public static final void onChanged$101(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String uid;
        User userLIZIZ;
        User userLIZIZ2;
        FollowStatus followStatus = (FollowStatus) obj;
        String userId = followStatus.getUserId();
        C2253121D0p c2253121D0p = ((C1D0W) aObjectS183S0100000_48.l0).a;
        if (c2253121D0p != null && (userLIZIZ2 = c2253121D0p.LIZIZ()) != null) {
            uid = userLIZIZ2.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(userId, uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("other profile, followStatus -> ");
            sb.append(followStatus.getFollowStatus());
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            C2253121D0p c2253121D0p2 = ((C1D0W) aObjectS183S0100000_48.l0).a;
            if (c2253121D0p2 != null && (userLIZIZ = c2253121D0p2.LIZIZ()) != null) {
                userLIZIZ.setFollowStatus(followStatus.getFollowStatus());
            }
            ((C1D0W) aObjectS183S0100000_48.l0).b.postValue(new C21293318Em("follow", false));
        }
    }

    public static final void onChanged$102(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String uid;
        User userLIZIZ;
        User userLIZIZ2;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        String str = c1050920dLT.LIZ;
        C2253121D0p c2253121D0p = ((C1D0W) aObjectS183S0100000_48.l0).a;
        if (c2253121D0p != null && (userLIZIZ2 = c2253121D0p.LIZIZ()) != null) {
            uid = userLIZIZ2.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(str, uid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("other profile, blockStatus -> ");
            sb.append(c1050920dLT.LIZJ);
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            C2253121D0p c2253121D0p2 = ((C1D0W) aObjectS183S0100000_48.l0).a;
            if (c2253121D0p2 != null && (userLIZIZ = c2253121D0p2.LIZIZ()) != null) {
                boolean z = true;
                if (c1050920dLT.LIZJ != 1) {
                    z = false;
                }
                userLIZIZ.isBlock = z;
            }
            ((C1D0W) aObjectS183S0100000_48.l0).b.postValue(new C21293318Em("block", false));
        }
    }

    public static final void onChanged$11(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int i;
        SearchMusicDataModel.LoadMoreState loadMoreState = (SearchMusicDataModel.LoadMoreState) obj;
        if (loadMoreState == null) {
            i = -1;
        } else {
            i = C2251921CyJ.LIZ[loadMoreState.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    AbstractC1344790kzS abstractC1344790kzS = ((SearchMusicFragment) aObjectS183S0100000_48.l0).r;
                    if (abstractC1344790kzS != null) {
                        abstractC1344790kzS.LIZIZ(true);
                    }
                    ((SearchMusicFragment) aObjectS183S0100000_48.l0).uV().resetLoadMoreState();
                    return;
                }
                ((SearchMusicFragment) aObjectS183S0100000_48.l0).uV().showLoadMoreLoading();
                return;
            }
            AbstractC1344790kzS abstractC1344790kzS2 = ((SearchMusicFragment) aObjectS183S0100000_48.l0).r;
            if (abstractC1344790kzS2 != null) {
                abstractC1344790kzS2.LIZIZ(false);
            }
            ((SearchMusicFragment) aObjectS183S0100000_48.l0).uV().LLLLL();
            return;
        }
        AbstractC1344790kzS abstractC1344790kzS3 = ((SearchMusicFragment) aObjectS183S0100000_48.l0).r;
        if (abstractC1344790kzS3 != null) {
            abstractC1344790kzS3.LIZIZ(true);
        }
        ((SearchMusicFragment) aObjectS183S0100000_48.l0).uV().resetLoadMoreState();
    }

    public static final void onChanged$12(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        MusicListDataModel.LoadingState loadingState = (MusicListDataModel.LoadingState) obj;
        if (loadingState != null) {
            int i = C2239581CeP.LIZ[loadingState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((MusicListFragmentV2) aObjectS183S0100000_48.l0).vV().showLoading();
                        return;
                    }
                } else {
                    ((MusicListFragmentV2) aObjectS183S0100000_48.l0).vV().showError();
                    return;
                }
            } else {
                ((MusicListFragmentV2) aObjectS183S0100000_48.l0).vV().reset();
                return;
            }
        }
        ((MusicListFragmentV2) aObjectS183S0100000_48.l0).vV().reset();
    }

    public static final void onChanged$14(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        MusicListDataModel.LoadMoreState loadMoreState = (MusicListDataModel.LoadMoreState) obj;
        if (loadMoreState != null) {
            int i = C2251871CyE.LIZ[loadMoreState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((MusicListFragmentV2) aObjectS183S0100000_48.l0).uV().showLoadMoreLoading();
                        return;
                    }
                } else {
                    ((MusicListFragmentV2) aObjectS183S0100000_48.l0).uV().LLLLL();
                    return;
                }
            } else {
                ((MusicListFragmentV2) aObjectS183S0100000_48.l0).uV().resetLoadMoreState();
                return;
            }
        }
        ((MusicListFragmentV2) aObjectS183S0100000_48.l0).uV().resetLoadMoreState();
    }

    public static final void onChanged$34(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = Boolean.TRUE;
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(bool, bool2)) {
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3ww_res_0x7f0ac1f8).setVisibility(8);
        } else {
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).mViewModel;
            if (followSetUpdateReminderViewModel != null && (nextLiveData = followSetUpdateReminderViewModel.c) != null && Intrinsics.areEqual(nextLiveData.getValue(), bool2)) {
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3ww_res_0x7f0ac1f8).setVisibility(0);
            }
        }
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
        View view_$_findCachedViewById = followSetUpdateReminderPanelFragment._$_findCachedViewById(R.id._3wx_res_0x7f0ac1f9);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        followSetUpdateReminderPanelFragment.setViewEnable(view_$_findCachedViewById, zBooleanValue);
    }

    public static final void onChanged$35(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        NextLiveData<Boolean> nextLiveData;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = Boolean.TRUE;
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(bool, bool2)) {
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wj_res_0x7f0ac1eb).setVisibility(8);
        } else {
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).mViewModel;
            if (followSetUpdateReminderViewModel != null && (nextLiveData = followSetUpdateReminderViewModel.c) != null && Intrinsics.areEqual(nextLiveData.getValue(), bool2)) {
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wj_res_0x7f0ac1eb).setVisibility(0);
            }
        }
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
        View view_$_findCachedViewById = followSetUpdateReminderPanelFragment._$_findCachedViewById(R.id._3wk_res_0x7f0ac1ec);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        followSetUpdateReminderPanelFragment.setViewEnable(view_$_findCachedViewById, zBooleanValue);
    }

    public static final void onChanged$41(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int iIY;
        Integer num = (Integer) obj;
        MFHomeActivityComponent mFHomeActivityComponent = (MFHomeActivityComponent) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        mFHomeActivityComponent.getClass();
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            iIY = iMFPageAbility.iY(iIntValue);
        } else {
            iIY = -1;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((MFHomeActivityComponent) aObjectS183S0100000_48.l0).a);
        sb.append("]mTabChangeManager: pageType: ");
        sb.append(iIY);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("ActivityTab", strRelease);
        }
        MFHomeActivityComponent mFHomeActivityComponent2 = (MFHomeActivityComponent) aObjectS183S0100000_48.l0;
        if (mFHomeActivityComponent2.e) {
            Task.call(new ACallableS139S0200000_48(mFHomeActivityComponent2, mFHomeActivityComponent2.f, 4), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onChanged$42(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        if (!cleanModeCommand.LIZ) {
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLFZ().bl1(cleanModeCommand.LIZIZ, false);
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLFZ().al1(cleanModeCommand.LIZIZ, false);
        } else if (cleanModeCommand.LJII() && cleanModeCommand.LJFF()) {
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLFZ().al1(cleanModeCommand.LIZIZ, true);
        } else {
            if (!cleanModeCommand.LJII()) {
                return;
            }
            ((MPFHomeBubbleComponent) aObjectS183S0100000_48.l0).LLFZ().bl1(cleanModeCommand.LIZIZ, true);
        }
    }

    public static final void onChanged$6(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        LyricChooseMusicDataModel.LoadingState loadingState = (LyricChooseMusicDataModel.LoadingState) obj;
        if (loadingState != null) {
            int i = C2239571CeO.LIZ[loadingState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).CV().showLoading();
                        return;
                    }
                } else {
                    ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).CV().showError();
                    return;
                }
            } else {
                ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).CV().reset();
                return;
            }
        }
        ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).CV().reset();
    }

    public static final void onChanged$61(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        NewPermissionSettingItem newPermissionSettingItem;
        List list = (List) obj;
        if (list != null) {
            PublishPermissionDialog publishPermissionDialog = (PublishPermissionDialog) aObjectS183S0100000_48.l0;
            publishPermissionDialog.mInitUserList.addAll(list);
            publishPermissionDialog.mSelectedUserList.addAll(publishPermissionDialog.mInitUserList);
            String first = C1068980dob.LIZ(publishPermissionDialog.mInitUserList.size(), publishPermissionDialog.mInitUserList).getFirst();
            String second = C1068980dob.LIZ(publishPermissionDialog.mInitUserList.size(), publishPermissionDialog.mInitUserList).getSecond();
            NewPermissionSettingItem newPermissionSettingItem2 = publishPermissionDialog.permissionItemExclude;
            if (newPermissionSettingItem2 != null) {
                NewPermissionSettingItem.L1(newPermissionSettingItem2, 3, first, second, null, Integer.valueOf(publishPermissionDialog.mInitUserList.size()), 8);
            }
            if (publishPermissionDialog.mSelectedPermission == 3 && (newPermissionSettingItem = publishPermissionDialog.permissionItemExclude) != null) {
                newPermissionSettingItem.setSelect(true);
            }
        }
    }

    public static final void onChanged$65(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int size;
        List<User> listDl1;
        C1DC4 c1dc4;
        List list = (List) obj;
        UserSelectFragment userSelectFragment = (UserSelectFragment) aObjectS183S0100000_48.l0;
        CommonPanelParams commonPanelParams = userSelectFragment.f;
        if (commonPanelParams != null && commonPanelParams.getAutoSelectLastUser() && (c1dc4 = userSelectFragment.e) != null) {
            ((ArrayList) c1dc4.f).clear();
            ((ArrayList) c1dc4.g).clear();
            if (list != null && !list.isEmpty()) {
                ((ArrayList) c1dc4.f).addAll(list);
                ((ArrayList) c1dc4.g).addAll(CollectionsKt___CollectionsKt.filterNotNull(list));
            }
        }
        C1DC4 c1dc42 = userSelectFragment.e;
        if (c1dc42 != null && (listDl1 = c1dc42.dl1()) != null) {
            size = listDl1.size();
        } else {
            size = 0;
        }
        userSelectFragment.wV(size);
        Collection collection = userSelectFragment.vV().mItems;
        if (collection != null && !collection.isEmpty()) {
            userSelectFragment.vV().notifyDataSetChanged();
        }
    }

    public static final void onChanged$68(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        UserSelectSearchFragment userSelectSearchFragment = (UserSelectSearchFragment) aObjectS183S0100000_48.l0;
        userSelectSearchFragment.h = (String) obj;
        userSelectSearchFragment.uV().resetLoadMoreState();
        ((RecyclerView) ((UserSelectSearchFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id.tc9)).scrollToPosition(0);
        if (QmiHandler.hasMessages2(((UserSelectSearchFragment) aObjectS183S0100000_48.l0).g, 0)) {
            QmiHandler.removeMessages2(((UserSelectSearchFragment) aObjectS183S0100000_48.l0).g, 0);
        }
        ((UserSelectSearchFragment) aObjectS183S0100000_48.l0).g.sendEmptyMessageDelayed(0, 300L);
    }

    public static final void onChanged$72(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) aObjectS183S0100000_48.l0;
            LiveViewHolder.l2(new View[]{liveViewHolder.b, liveViewHolder.d, liveViewHolder.e}, AFLambdaS407S0000000_48.get$arr$(130));
            LiveViewHolder liveViewHolder2 = (LiveViewHolder) aObjectS183S0100000_48.l0;
            LiveViewHolder.l2(new View[]{liveViewHolder2.c, liveViewHolder2.f}, AFLambdaS407S0000000_48.get$arr$(131));
        }
    }

    public static final void onChanged$74(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ImageModel cover;
        LiveViewHolder liveViewHolder = (LiveViewHolder) aObjectS183S0100000_48.l0;
        LiveViewHolder.l2(new View[]{liveViewHolder.b, liveViewHolder.d, liveViewHolder.e, liveViewHolder.f}, AFLambdaS407S0000000_48.get$arr$(132));
        ((LiveViewHolder) aObjectS183S0100000_48.l0).c.setVisibility(0);
        Room room = ((LiveViewHolder) aObjectS183S0100000_48.l0).g;
        if (room != null && (cover = room.getCover()) != null) {
            LiveViewHolder liveViewHolder2 = (LiveViewHolder) aObjectS183S0100000_48.l0;
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(cover.getUri());
            urlModel.setUrlList(cover.getUrls());
            RemoteImageView remoteImageView = liveViewHolder2.c;
            FrescoHelper.LIZLLL(remoteImageView, urlModel, remoteImageView.getWidth(), liveViewHolder2.c.getHeight(), null);
        }
    }

    public static final void onChanged$75(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        List<String> listLIZ;
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus.isFollowSuccess() && followStatus.getFollowStatus() != 0) {
            C2031707qq c2031707qqLIZIZ = C1D71.LIZ().LIZIZ();
            int i = 0;
            if (c2031707qqLIZIZ != null && (listLIZ = c2031707qqLIZIZ.LIZ()) != null && !listLIZ.contains(AvatarBtnItemType.FOLLOW_BUTTON.getType())) {
                int i2 = -1;
                for (View view : ViewGroupKt.getChildren(((C2254761D6x) aObjectS183S0100000_48.l0).getContainer())) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(view.getTag(), "follow")) {
                        i2 = i;
                    }
                    i = i3;
                }
                if (i2 != -1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(((C2254761D6x) aObjectS183S0100000_48.l0).getContainer(), i2);
                }
            }
        }
    }

    public static final void onChanged$77(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        if (c1671020tTd != null && !c1671020tTd.LIZIZ) {
            SocialInteractionInnerPushHandler socialInteractionInnerPushHandler = (SocialInteractionInnerPushHandler) aObjectS183S0100000_48.l0;
            if (socialInteractionInnerPushHandler.e) {
                ArrayList<SocialInnerPushMessage> arrayList = socialInteractionInnerPushHandler.a;
                C2245741CoL c2245741CoL = SocialInnerPushMessage.Companion;
                ArrayList<InnerPushMessage> arrayList2 = socialInteractionInnerPushHandler.b;
                c2245741CoL.getClass();
                List listLIZIZ = C2245741CoL.LIZIZ(arrayList2);
                Intrinsics.checkNotNull(listLIZIZ, "null cannot be cast to non-null type java.util.ArrayList<com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage>");
                arrayList.addAll(listLIZIZ);
                ((SocialInteractionInnerPushHandler) aObjectS183S0100000_48.l0).b.clear();
                return;
            }
            if (!socialInteractionInnerPushHandler.shouldShowAssembleInnerPush(socialInteractionInnerPushHandler.b).getPass()) {
                return;
            }
            socialInteractionInnerPushHandler.showAssembleInnerPush(socialInteractionInnerPushHandler.b);
            socialInteractionInnerPushHandler.b.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$78(Y.AObjectS183S0100000_48 r6, java.lang.Object r7) {
        /*
            X.0lW2 r7 = (X.C1364990lW2) r7
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager r0 = (com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager) r0
            X.1Chg r5 = r0.LIZIZ
            r2 = 0
            if (r5 == 0) goto L38
            int r4 = r7.LIZIZ
            java.util.List<X.1Ci5> r0 = r5.g
            if (r0 == 0) goto L2c
            java.util.Iterator r3 = r0.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r1 = r3.next()
            r0 = r1
            X.1Ci5 r0 = (X.C2241861Ci5) r0
            int r0 = r0.LIZ
            if (r0 != r4) goto L15
        L26:
            X.1Ci5 r1 = (X.C2241861Ci5) r1
            if (r1 == 0) goto L2c
            java.lang.String r2 = r1.LIZJ
        L2c:
            int r1 = r5.e
            r0 = 3
            if (r1 == r0) goto L39
            r0 = 6
            if (r1 == r0) goto L45
            r0 = 64
            if (r1 == r0) goto L42
        L38:
            return
        L39:
            int r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LJFF()
            if (r4 != r0) goto L42
            java.lang.String r2 = "评论"
            goto L4d
        L42:
            if (r2 == 0) goto L38
            goto L4d
        L45:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LIZ
            r0 = 520(0x208, float:7.29E-43)
            if (r4 != r0) goto L42
            java.lang.String r2 = "弹幕"
        L4d:
            int r0 = r2.length()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager r0 = (com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager) r0
            X.1CiE r0 = r0.LIZJ
            if (r0 == 0) goto L38
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            r0.LIZIZ(r2, r7)
            return
        L62:
            r1 = r2
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS183S0100000_48.onChanged$78(Y.AObjectS183S0100000_48, java.lang.Object):void");
    }

    public static final void onChanged$79(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        BaseNotice baseNotice;
        Object next;
        C2236401CYh c2236401CYh = (C2236401CYh) obj;
        if (c2236401CYh != null && !((NoticeContentPresenter) aObjectS183S0100000_48.l0).a0() && (baseNotice = c2236401CYh.LIZIZ) != null) {
            NotificationAdapterV2 notificationAdapterV2Y = ((NoticeContentPresenter) aObjectS183S0100000_48.l0).Y();
            boolean z = c2236401CYh.LIZ;
            List<String> list = c2236401CYh.LIZJ;
            notificationAdapterV2Y.getClass();
            C2240521Cfv c2240521Cfv = (C2240521Cfv) notificationAdapterV2Y.f12725O.getValue();
            if (c2240521Cfv.LIZ == null) {
                Iterator<T> it = c2240521Cfv.LIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((InterfaceC2240611Cg4) next).LIZJ(), C2240521Cfv.LIZ(baseNotice))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c2240521Cfv.LIZ = (InterfaceC2240611Cg4) next;
            }
            InterfaceC2240611Cg4 interfaceC2240611Cg4 = c2240521Cfv.LIZ;
            if (interfaceC2240611Cg4 != null) {
                interfaceC2240611Cg4.LIZIZ(baseNotice, list, z);
            }
        }
    }

    public static final void onChanged$8(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        ChooseMusicDResult chooseMusicDResult = (ChooseMusicDResult) obj;
        Intent intent = new Intent();
        ChooseMusicDResult chooseMusicDResult2 = new ChooseMusicDResult();
        chooseMusicDResult2.setSelectMusic(chooseMusicDResult.getSelectMusic());
        chooseMusicDResult2.setStartTime(chooseMusicDResult.getStartTime());
        chooseMusicDResult2.setMusicPlayDuration(chooseMusicDResult.getMusicPlayDuration());
        chooseMusicDResult2.setLoopSwitchOn(chooseMusicDResult.isLoopSwitchOn());
        chooseMusicDResult2.setMusicOrigin(chooseMusicDResult.getMusicOrigin());
        chooseMusicDResult2.setSearchParams(chooseMusicDResult.getSearchParams());
        intent.putExtra(ChooseMusicDResult.class.getName(), chooseMusicDResult2);
        FragmentActivity activity = ((LyricChooseMusicFragment) aObjectS183S0100000_48.l0).getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
    }

    public static final void onChanged$86(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) throws Throwable {
        String strLIZIZ;
        ViewGroup viewGroup;
        NoticeFloaterPresenter noticeFloaterPresenter = (NoticeFloaterPresenter) aObjectS183S0100000_48.l0;
        if (noticeFloaterPresenter.d == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(noticeFloaterPresenter.getQContext().context());
            C2241781Chx c2241781Chx = noticeFloaterPresenter.c;
            C2241761Chv c2241761Chv = null;
            if (c2241781Chx != null) {
                viewGroup = c2241781Chx.LIZ;
            } else {
                viewGroup = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d053a, viewGroup, false);
            C2241781Chx c2241781Chx2 = noticeFloaterPresenter.c;
            if (c2241781Chx2 != null) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                c2241761Chv = new C2241761Chv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2241781Chx2);
            }
            noticeFloaterPresenter.d = c2241761Chv;
        }
        C2241761Chv c2241761Chv2 = ((NoticeFloaterPresenter) aObjectS183S0100000_48.l0).d;
        if (c2241761Chv2 != null) {
            DuxTextView duxTextView = c2241761Chv2.LIZLLL;
            C2241701Chp.LIZ.getClass();
            C2241691Cho c2241691Cho = C2241701Chp.LIZIZ;
            if (c2241691Cho == null || (strLIZIZ = c2241691Cho.LIZIZ()) == null) {
                strLIZIZ = "如果你不想继续收到某个作品的通知，可以长按消息设为不再通知";
            }
            duxTextView.setText(strLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2241761Chv2.LIZJ, new ACListenerS43S0100000_6(c2241761Chv2, 647));
            c2241761Chv2.LIZIZ.LIZ(c2241761Chv2);
        }
    }

    public static final void onChanged$87(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) throws Throwable {
        ViewGroup viewGroup;
        NoticeFloaterPresenter noticeFloaterPresenter = (NoticeFloaterPresenter) aObjectS183S0100000_48.l0;
        if (noticeFloaterPresenter.e == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(noticeFloaterPresenter.getQContext().context());
            C2241781Chx c2241781Chx = noticeFloaterPresenter.c;
            C2241771Chw c2241771Chw = null;
            if (c2241781Chx != null) {
                viewGroup = c2241781Chx.LIZ;
            } else {
                viewGroup = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d04e5, viewGroup, false);
            C2241781Chx c2241781Chx2 = noticeFloaterPresenter.c;
            if (c2241781Chx2 != null) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                c2241771Chw = new C2241771Chw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2241781Chx2);
            }
            noticeFloaterPresenter.e = c2241771Chw;
        }
        C2241771Chw c2241771Chw2 = ((NoticeFloaterPresenter) aObjectS183S0100000_48.l0).e;
        if (c2241771Chw2 != null) {
            c2241771Chw2.LIZLLL.setText(c2241771Chw2.LIZ.getContext().getString(R.string.__res_0x7f110b53));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2241771Chw2.LIZJ, new ACListenerS43S0100000_6(c2241771Chw2, 646));
            c2241771Chw2.LIZIZ.LIZ(c2241771Chw2);
        }
    }

    public static final void onChanged$93(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        Boolean boolValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        C2241561Chb c2241561Chb = (C2241561Chb) obj;
        TagScrollGroup tagScrollGroup = ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).c;
        if (tagScrollGroup != null) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagScrollGroup.d, c2241561Chb.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tag10", "gchi1v", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                boolValueOf = Boolean.FALSE;
            } else {
                boolValueOf = Boolean.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.isSelected());
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
        }
        TagScrollGroup tagScrollGroup2 = ((NoticeTagFilterPresenter) aObjectS183S0100000_48.l0).c;
        if (tagScrollGroup2 != null) {
            tagScrollGroup2.LIZIZ(c2241561Chb.LIZ, true);
        }
    }

    public static final void onChanged$96(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C0MCT c0mct = (C0MCT) obj;
        NoticeUnreadBubblePresenter noticeUnreadBubblePresenter = (NoticeUnreadBubblePresenter) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(c0mct);
        InterfaceC1364930lVw interfaceC1364930lVw = (InterfaceC1364930lVw) noticeUnreadBubblePresenter.d.getValue(noticeUnreadBubblePresenter, NoticeUnreadBubblePresenter.h[0]);
        if (interfaceC1364930lVw != null) {
            if (interfaceC1364930lVw.isRefreshing()) {
                C20277214Fr.LIZ("bubble fail: isRefreshing = true");
                return;
            }
            if (c0mct.LIZIZ) {
                UnreadMsgBubbleView unreadMsgBubbleView = noticeUnreadBubblePresenter.c;
                if (unreadMsgBubbleView != null && ViewExtensionsKt.LJI(unreadMsgBubbleView)) {
                    UnreadMsgBubbleView unreadMsgBubbleView2 = noticeUnreadBubblePresenter.c;
                    if (unreadMsgBubbleView2 != null) {
                        unreadMsgBubbleView2.H1(c0mct.LIZ);
                    }
                    UnreadMsgBubbleView unreadMsgBubbleView3 = noticeUnreadBubblePresenter.c;
                    if (unreadMsgBubbleView3 != null) {
                        unreadMsgBubbleView3.E1(NewNoticePopupEventManager.ActionType.SHOW);
                    }
                    NoticeUnreadBubbleVM noticeUnreadBubbleVMT = noticeUnreadBubblePresenter.T();
                    noticeUnreadBubbleVMT.getClass();
                    if (C205160159n.LIZJ()) {
                        noticeUnreadBubbleVMT.g++;
                    }
                    noticeUnreadBubblePresenter.T().fl1();
                    return;
                }
                UnreadMsgBubbleView unreadMsgBubbleView4 = noticeUnreadBubblePresenter.c;
                if (unreadMsgBubbleView4 == null) {
                    return;
                }
                unreadMsgBubbleView4.H1(c0mct.LIZ);
                return;
            }
            UnreadMsgBubbleView unreadMsgBubbleView5 = noticeUnreadBubblePresenter.c;
            if (unreadMsgBubbleView5 == null) {
                return;
            }
            unreadMsgBubbleView5.D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_AUTO);
        }
    }

    public static final void onChanged$97(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int iLJI = 0;
        if (((C2241241Ch5) obj).LIZ == 1) {
            UnreadMsgBubbleView unreadMsgBubbleView = ((NoticeUnreadBubblePresenter) aObjectS183S0100000_48.l0).c;
            if (unreadMsgBubbleView != null) {
                unreadMsgBubbleView.D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_REFRESH);
            }
            NoticeUnreadBubbleVM noticeUnreadBubbleVMT = ((NoticeUnreadBubblePresenter) aObjectS183S0100000_48.l0).T();
            if (noticeUnreadBubbleVMT.e) {
                if (C2241431ChO.LJ(noticeUnreadBubbleVMT.c) != NoticeConstantsHelper.LJII() && ((!C205133158m.LIZ() || C2241431ChO.LIZ(noticeUnreadBubbleVMT.c) != 7) && C2241431ChO.LIZ(noticeUnreadBubbleVMT.c) != 65)) {
                    int[] iArr = {C2241431ChO.LJ(noticeUnreadBubbleVMT.c)};
                    Lazy lazy = NoticeManager.LIZ;
                    iLJI = NoticeManager.LJI(new int[]{NoticeConstantsHelper.LJII()}) - RangesKt___RangesKt.coerceAtLeast(NoticeManager.LJI(iArr), 0);
                }
                noticeUnreadBubbleVMT.h = iLJI;
                return;
            }
            Lazy lazy2 = NoticeConstantsHelper.LIZ;
            if (NoticeConstantsHelper.LJIIL(C2241431ChO.LJ(noticeUnreadBubbleVMT.c))) {
                return;
            }
            noticeUnreadBubbleVMT.h = 0;
        }
    }

    public static final void onChanged$98(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C15AX c15ax = (C15AX) obj;
        C2242041CiN c2242041CiN = (C2242041CiN) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(c15ax);
        c2242041CiN.getClass();
        boolean z = true;
        if (c15ax.LIZ.length() > 0) {
            ViewGroup viewGroup = c2242041CiN.c;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroup);
            }
            DuxTextView duxTextView = c2242041CiN.d;
            if (duxTextView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                duxTextView.setText(c15ax.LIZ);
            }
            if (c15ax.LIZIZ) {
                DuxImageView duxImageView = c2242041CiN.e;
                if (duxImageView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxImageView);
                }
                ViewGroup viewGroup2 = c2242041CiN.c;
                if (viewGroup2 != null) {
                    ViewExtensionFunctionsKt.onDebounceClick(500L, viewGroup2, new ALambdaS520S0200000_48(c2242041CiN, c15ax, 120));
                }
            } else {
                DuxImageView duxImageView2 = c2242041CiN.e;
                if (duxImageView2 != null) {
                    ViewExtensionsKt.makeGone(duxImageView2);
                }
            }
            View view = c2242041CiN.f;
            if (view != null) {
                if (c15ax.LIZJ == -1) {
                    z = false;
                }
                ViewExtentionKt.LIZIZ(view, z);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = c2242041CiN.c;
        if (viewGroup3 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(viewGroup3);
    }

    public static final void onChanged$99(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        C2241491ChU c2241491ChU;
        int size;
        C2241861Ci5 c2241861Ci5;
        C1364990lW2 c1364990lW2 = (C1364990lW2) obj;
        NoticePageTagFilterPresenter noticePageTagFilterPresenter = (NoticePageTagFilterPresenter) aObjectS183S0100000_48.l0;
        if (noticePageTagFilterPresenter.c != c1364990lW2.LIZIZ && (c2241491ChU = noticePageTagFilterPresenter.d) != null) {
            List<T> list = c2241491ChU.LIZ;
            if (list == 0) {
                size = 0;
            } else {
                size = list.size();
            }
            TagScrollGroup tagScrollGroup = (TagScrollGroup) ((NoticePageTagFilterPresenter) aObjectS183S0100000_48.l0).getQuery().find(R.id.zwx).viewNullable();
            for (int i = 0; i < size; i++) {
                C2241491ChU c2241491ChU2 = ((NoticePageTagFilterPresenter) aObjectS183S0100000_48.l0).d;
                if (c2241491ChU2 != null && (c2241861Ci5 = (C2241861Ci5) c2241491ChU2.LIZ.get(i)) != null && c2241861Ci5.LIZ == c1364990lW2.LIZIZ) {
                    if (tagScrollGroup != null) {
                        tagScrollGroup.LIZIZ(i, false);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void onChanged$36(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String strYk1;
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wm_res_0x7f0ac1ee).setVisibility(8);
        } else {
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wm_res_0x7f0ac1ee).setVisibility(0);
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3ww_res_0x7f0ac1f8).setVisibility(8);
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wj_res_0x7f0ac1eb).setVisibility(8);
            TextView textView = (TextView) ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wo_res_0x7f0ac1f0);
            FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
            FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = followSetUpdateReminderPanelFragment.mViewModel;
            if (followSetUpdateReminderViewModel != null) {
                strYk1 = followSetUpdateReminderViewModel.Yk1(followSetUpdateReminderPanelFragment.getContext(), true);
            } else {
                strYk1 = null;
            }
            textView.setText(strYk1);
            ((DmtSettingSwitch) ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wn_res_0x7f0ac1ef)).setChecked(false);
        }
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment2 = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
        View view_$_findCachedViewById = followSetUpdateReminderPanelFragment2._$_findCachedViewById(R.id._3wl_res_0x7f0ac1ed);
        Intrinsics.checkNotNull(bool);
        followSetUpdateReminderPanelFragment2.setViewEnable(view_$_findCachedViewById, bool.booleanValue());
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment3 = (FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0;
        followSetUpdateReminderPanelFragment3.setViewEnable(followSetUpdateReminderPanelFragment3._$_findCachedViewById(R.id._3wy_res_0x7f0ac1fa), bool.booleanValue());
    }

    public static final void onChanged$39(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String uid;
        Integer num = (Integer) obj;
        String str = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).currentLiveStatus;
        if (str != null && !Intrinsics.areEqual(str, num.toString())) {
            User user = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).user;
            if (user == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            C556340Ll7.LJ(((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).isGuide, uid, ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterFrom(), num.toString(), ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterMethod());
        }
        ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).currentLiveStatus = num.toString();
        int length = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).liveCheckIconIds.length;
        for (int i = 0; i < length; i++) {
            if (i == num.intValue() - 1) {
                View view = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).liveCheckIconIds[i].intValue())) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
            } else {
                View view2 = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).liveCheckIconIds[i].intValue())) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$40(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String uid;
        Integer num = (Integer) obj;
        String str = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).currentVideoStatus;
        if (str != null && !Intrinsics.areEqual(str, num.toString())) {
            User user = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).user;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            String str2 = "";
            if (uid == null) {
                uid = "";
            }
            String enterFrom = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterFrom();
            String enterMethod = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterMethod();
            String str3 = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).currentVideoStatus;
            if (str3 != null) {
                str2 = str3;
            }
            C556340Ll7.LJI(((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).isGuide, uid, enterFrom, enterMethod, str2, num.toString());
        }
        ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).currentVideoStatus = num.toString();
        int length = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).videoCheckIconIds.length;
        for (int i = 0; i < length; i++) {
            if (i == num.intValue() - 1) {
                View view = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).videoCheckIconIds[i].intValue())) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
            } else {
                View view2 = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getView();
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).videoCheckIconIds[i].intValue())) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$48(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        Video video;
        Music music;
        kotlin.Pair pair = (kotlin.Pair) obj;
        if (!((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LIZ(PlayEvent.PLAYXS)) {
            ((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LJII();
            return;
        }
        Aweme aweme = ((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LIZIZ.getAweme();
        int duration = 0;
        if (C21629519e6.LJJJJI(aweme)) {
            if (aweme != null && (music = aweme.getMusic()) != null) {
                duration = music.getDuration();
            }
            duration *= 1000;
        } else if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        }
        if (Intrinsics.areEqual(pair.getSecond(), aweme.getAid()) && duration > 16000) {
            if ((((Number) pair.getFirst()).floatValue() / 100.0f) * duration <= 16000) {
                return;
            }
            ((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LIZJ.invoke("playXSecond", MobTriggerMode.PLAYXS);
            ((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LJII();
            return;
        }
        ((FeedImShareGuideObserver) aObjectS183S0100000_48.l0).LJII();
    }

    public static final void onChanged$67(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        List<Object> listEmptyList;
        User user;
        String uid;
        kotlin.Pair pair = (kotlin.Pair) obj;
        UserSelectFragment userSelectFragment = (UserSelectFragment) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(pair);
        userSelectFragment.getClass();
        if (((Boolean) pair.getFirst()).booleanValue()) {
            UserSelectCombineViewModel userSelectCombineViewModel = userSelectFragment.d;
            if (userSelectCombineViewModel != null) {
                Object second = pair.getSecond();
                if ((second instanceof User) && (user = (User) second) != null) {
                    List<User> list = userSelectCombineViewModel.e;
                    if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                        ((ArrayList) userSelectCombineViewModel.e).add(0, user);
                    } else {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            User user2 = (User) it.next();
                            if (user2 != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            if (Intrinsics.areEqual(uid, user.getUid())) {
                                break;
                            }
                        }
                        ((ArrayList) userSelectCombineViewModel.e).add(0, user);
                    }
                }
            }
            UserSelectAdapter userSelectAdapterVV = userSelectFragment.vV();
            UserSelectCombineViewModel userSelectCombineViewModel2 = userSelectFragment.d;
            if (userSelectCombineViewModel2 != null) {
                listEmptyList = userSelectCombineViewModel2.gl1();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            userSelectAdapterVV.setData(listEmptyList);
            userSelectFragment.vV().notifyDataSetChanged();
            userSelectFragment._$_findCachedViewById(R.id._320_res_0x7f0ac2ed).setVisibility(8);
        }
    }

    public static final void onChanged$88(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        MutableLiveData<?> mutableLiveData;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        MutableLiveData<?> mutableLiveData2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        C2241271Ch8 c2241271Ch8 = (C2241271Ch8) obj;
        if (c2241271Ch8.LIZIZ) {
            C2241671Chm c2241671ChmT = ((NoticeFloaterPresenter) aObjectS183S0100000_48.l0).T();
            List<BaseNotice> list = c2241271Ch8.LIZ.items;
            if (list == null) {
                list = CollectionsKt__CollectionsKt.emptyList();
            }
            c2241671ChmT.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            if (c2241671ChmT.fl1()) {
                Object obj2 = new Object() { // from class: X.1Chr
                };
                String qualifiedName = Reflection.getOrCreateKotlinClass(C2241721Chr.class).getQualifiedName();
                if (qualifiedName != null) {
                    ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = c2241671ChmT.Zk1();
                    MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk1.get(qualifiedName);
                    if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                        mutableLiveData3 = mutableLiveDataPutIfAbsent2;
                    }
                    if ((mutableLiveData3 instanceof MutableLiveData) && (mutableLiveData2 = mutableLiveData3) != null) {
                        C280560AsN.LIZIZ(mutableLiveData2, obj2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (C2241431ChO.LIZ(c2241671ChmT.c) != 662) {
                return;
            }
            Keva keva = C19918912ps.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva2 = C19918912ps.LIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("comment_delete_floater");
            sb.append(curUserId);
            if (jCurrentTimeMillis - keva2.getLong(StringBuilderCache.release(sb), 0L) <= 86400000) {
                return;
            }
            Object obj3 = new Object() { // from class: X.1Chq
            };
            String qualifiedName2 = Reflection.getOrCreateKotlinClass(C2241711Chq.class).getQualifiedName();
            if (qualifiedName2 == null) {
                return;
            }
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = c2241671ChmT.Zk1();
            MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk12.get(qualifiedName2);
            if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk12.putIfAbsent(qualifiedName2, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                mutableLiveData4 = mutableLiveDataPutIfAbsent;
            }
            if (!(mutableLiveData4 instanceof MutableLiveData) || (mutableLiveData = mutableLiveData4) == null) {
                return;
            }
            C280560AsN.LIZIZ(mutableLiveData, obj3);
        }
    }

    public static final void onChanged$9(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        SearchMusicDataModel.LoadingState loadingState = (SearchMusicDataModel.LoadingState) obj;
        if (loadingState != null) {
            int i = C2239391Ce6.LIZ[loadingState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ((SearchMusicFragment) aObjectS183S0100000_48.l0).wV().showEmpty();
                            ((SearchMusicFragment) aObjectS183S0100000_48.l0).vV().setVisibility(8);
                            return;
                        }
                    } else {
                        ((SearchMusicFragment) aObjectS183S0100000_48.l0).wV().showLoading();
                        ((SearchMusicFragment) aObjectS183S0100000_48.l0).vV().setVisibility(8);
                        return;
                    }
                } else {
                    ((SearchMusicFragment) aObjectS183S0100000_48.l0).wV().showError();
                    ((SearchMusicFragment) aObjectS183S0100000_48.l0).vV().setVisibility(8);
                    return;
                }
            } else {
                ((SearchMusicFragment) aObjectS183S0100000_48.l0).wV().reset();
                ((SearchMusicFragment) aObjectS183S0100000_48.l0).vV().setVisibility(0);
                return;
            }
        }
        ((SearchMusicFragment) aObjectS183S0100000_48.l0).wV().reset();
    }

    public static final void onChanged$18(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        int i;
        XEmojiComposeActivity xEmojiComposeActivity = (XEmojiComposeActivity) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(obj);
        xEmojiComposeActivity.getClass();
        if (Intrinsics.areEqual(obj, new C1DDK() { // from class: X.1DDR
        })) {
            ((ImageView) xEmojiComposeActivity.n.getValue()).setImageBitmap(null);
            xEmojiComposeActivity.c4().setText("");
        } else if (Intrinsics.areEqual(obj, C1DDM.LIZ)) {
            xEmojiComposeActivity.d4().setVisibility(0);
            xEmojiComposeActivity.d4().setText(R.string.__res_0x7f11b993);
            xEmojiComposeActivity.d4().setBackgroundResource(R.drawable.__res_0x7f081c59);
            xEmojiComposeActivity.c4().setText(R.string.__res_0x7f11b988);
            xEmojiComposeActivity.c4().setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f0874ec, 0, 0, 0);
            xEmojiComposeActivity.getProgressBar().setVisibility(8);
        } else if (!Intrinsics.areEqual(obj, C1DDQ.LIZ) && !Intrinsics.areEqual(obj, C1DDN.LIZ)) {
            if (!Intrinsics.areEqual(obj, C1DDO.LIZ) && !Intrinsics.areEqual(obj, C1DDL.LIZ)) {
                Intrinsics.areEqual(obj, C1DDS.LIZ);
            } else {
                QmiHandler.removeMessages2(xEmojiComposeActivity.a4(), 3);
                xEmojiComposeActivity.f9705t = 0;
                xEmojiComposeActivity.d4().setVisibility(0);
                xEmojiComposeActivity.getProgressBar().setVisibility(8);
                xEmojiComposeActivity.d4().setText(R.string.__res_0x7f11b98c);
                XmojiGenerateFaceMaskView xmojiGenerateFaceMaskView = (XmojiGenerateFaceMaskView) xEmojiComposeActivity.r.getValue();
                xmojiGenerateFaceMaskView.f = true;
                xmojiGenerateFaceMaskView.invalidate();
                xEmojiComposeActivity.d4().setBackgroundResource(R.drawable.__res_0x7f081c5a);
                TextView textViewC4 = xEmojiComposeActivity.c4();
                if (Intrinsics.areEqual(obj, C1DDL.LIZ)) {
                    i = R.string.__res_0x7f11b98d;
                } else {
                    i = R.string.__res_0x7f11b98b;
                }
                textViewC4.setText(i);
                xEmojiComposeActivity.c4().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        } else {
            xEmojiComposeActivity.d4().setVisibility(8);
            xEmojiComposeActivity.getProgressBar().setVisibility(0);
            if (xEmojiComposeActivity.f9705t == 0) {
                xEmojiComposeActivity.k4();
            }
            xEmojiComposeActivity.c4().setText(R.string.__res_0x7f11b98e);
            xEmojiComposeActivity.c4().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        if (!Intrinsics.areEqual(obj, C1DDQ.LIZ)) {
            if (Intrinsics.areEqual(obj, C1DDN.LIZ)) {
                XEmojiComposeActivity xEmojiComposeActivity2 = (XEmojiComposeActivity) aObjectS183S0100000_48.l0;
                xEmojiComposeActivity2.a4().sendEmptyMessage(1);
                xEmojiComposeActivity2.a4().sendEmptyMessageDelayed(2, xEmojiComposeActivity2.a);
            } else if (!Intrinsics.areEqual(obj, C1DDS.LIZ) && Intrinsics.areEqual(obj, C1DDP.LIZ)) {
                QmiHandler.removeMessages2(((XEmojiComposeActivity) aObjectS183S0100000_48.l0).a4(), 2);
                QmiHandler.removeMessages2(((XEmojiComposeActivity) aObjectS183S0100000_48.l0).a4(), 1);
                UIUtils.displayToast((XEmojiComposeActivity) aObjectS183S0100000_48.l0, R.string.__res_0x7f11b992);
                ((XEmojiComposeActivity) aObjectS183S0100000_48.l0).finish();
            }
        }
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        C1741630vJW.LJ(Intrinsics.areEqual(obj, C1DDN.LIZ));
    }

    public static final void onChanged$23(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Long lValueOf;
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        List<FriendRecommendLabelUserStruct> list;
        Long lValueOf2;
        RelationLabelUser relationLabelUser;
        RelationLabelUser relationLabelUser2;
        C10W7 model = (C10W7) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = ((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI;
        if (aweme != null && RelationLabelHelper.LIZLLL(aweme)) {
            Set<String> set = FRPostscriptUtils.LIZ;
            int i = 0;
            String aid = null;
            if (FRPostscriptUtils.LJI(((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI)) {
                Aweme aweme2 = ((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI;
                if (aweme2 != null && (friendRecommendInfoStruct = aweme2.friendRecommendInfo) != null && (list = friendRecommendInfoStruct.labelUserList) != null && !list.isEmpty() && !TextUtils.isEmpty(model.LIZ)) {
                    int size = list.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        if (list.get(i) != null) {
                            String str = model.LIZ;
                            FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = list.get(i);
                            if (friendRecommendLabelUserStruct != null && (relationLabelUser2 = friendRecommendLabelUserStruct.user) != null) {
                                lValueOf2 = Long.valueOf(relationLabelUser2.getUid());
                            } else {
                                lValueOf2 = null;
                            }
                            if (Intrinsics.areEqual(str, String.valueOf(lValueOf2))) {
                                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = list.get(i);
                                if (friendRecommendLabelUserStruct2 != null && (relationLabelUser = friendRecommendLabelUserStruct2.user) != null) {
                                    relationLabelUser.setRemarkName(model.LIZJ);
                                }
                                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                                String str2 = model.LIZ;
                                Aweme aweme3 = ((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI;
                                if (aweme3 != null) {
                                    aid = aweme3.getAid();
                                }
                                c2253641D2p.LJJIJLIJ(str2, aid, model.LIZJ);
                            }
                        }
                        i++;
                    }
                } else {
                    return;
                }
            } else {
                Aweme aweme4 = ((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI;
                if (aweme4 == null || (relationLabel = aweme4.getRelationLabel()) == null || (userList = relationLabel.getUserList()) == null || userList.isEmpty() || TextUtils.isEmpty(model.LIZ)) {
                    return;
                }
                int size2 = userList.size();
                while (true) {
                    if (i >= size2) {
                        break;
                    }
                    if (userList.get(i) != null) {
                        String str3 = model.LIZ;
                        RelationLabelUser relationLabelUser3 = userList.get(i);
                        if (relationLabelUser3 != null) {
                            lValueOf = Long.valueOf(relationLabelUser3.getUid());
                        } else {
                            lValueOf = null;
                        }
                        if (Intrinsics.areEqual(str3, String.valueOf(lValueOf))) {
                            RelationLabelUser relationLabelUser4 = userList.get(i);
                            if (relationLabelUser4 != null) {
                                relationLabelUser4.setRemarkName(model.LIZJ);
                            }
                            C2253641D2p c2253641D2p2 = C2253641D2p.LIZIZ;
                            String str4 = model.LIZ;
                            Aweme aweme5 = ((FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0).LJI;
                            if (aweme5 != null) {
                                aid = aweme5.getAid();
                            }
                            c2253641D2p2.LJJIJLIJ(str4, aid, model.LIZJ);
                        }
                    }
                    i++;
                }
            }
            FamiliarRecommendTagHandler familiarRecommendTagHandler = (FamiliarRecommendTagHandler) aObjectS183S0100000_48.l0;
            C827630WRy c827630WRy = familiarRecommendTagHandler.LIZLLL;
            if (c827630WRy != null) {
                Aweme aweme6 = familiarRecommendTagHandler.LJI;
                String str5 = familiarRecommendTagHandler.LJII;
                if (str5 == null) {
                    str5 = "";
                }
                c827630WRy.LIZIZ(aweme6, str5, familiarRecommendTagHandler.LJIIIIZZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$32(Y.AObjectS183S0100000_48 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS183S0100000_48.onChanged$32(Y.AObjectS183S0100000_48, java.lang.Object):void");
    }

    public static final void onChanged$37(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        String uid;
        String string;
        NextLiveData<Integer> nextLiveData;
        Integer value;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                ((DmtStatusView) ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3)).reset();
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3).setVisibility(8);
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3v__res_0x7f0ac1e0).setVisibility(0);
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3v__res_0x7f0ac1e1).setVisibility(0);
                User user = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).user;
                if (user == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                String enterFrom = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterFrom();
                String enterMethod = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).getEnterMethod();
                FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).mViewModel;
                if (followSetUpdateReminderViewModel == null || (nextLiveData = followSetUpdateReminderViewModel.d) == null || (value = nextLiveData.getValue()) == null || (string = value.toString()) == null) {
                    string = "2";
                }
                C556340Ll7.LJFF(((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).isGuide, uid, enterFrom, enterMethod, string);
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0).fixHeight();
                return;
            }
            if (num == null) {
                return;
            }
            if (num.intValue() == 1) {
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wa_res_0x7f0ac1e2).setVisibility(8);
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3).setVisibility(0);
                ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3v__res_0x7f0ac1e1).setVisibility(4);
                ((DmtStatusView) ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3)).showLoading();
                return;
            }
            if (num.intValue() != 2) {
                return;
            }
            ((DmtStatusView) ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3)).reset();
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wb_res_0x7f0ac1e3).setVisibility(8);
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3wa_res_0x7f0ac1e2).setVisibility(0);
            ((FollowSetUpdateReminderPanelFragment) aObjectS183S0100000_48.l0)._$_findCachedViewById(R.id._3v__res_0x7f0ac1e1).setVisibility(4);
        }
    }

    public static final void onChanged$91(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) throws Resources.NotFoundException {
        boolean z;
        C15AZ c15az = (C15AZ) obj;
        NoticePageMultiContentPresenter noticePageMultiContentPresenter = (NoticePageMultiContentPresenter) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(c15az);
        DefaultPositionViewPager defaultPositionViewPager = noticePageMultiContentPresenter.c;
        if (defaultPositionViewPager != null) {
            List<C159Q> list = c15az.LIZ;
            defaultPositionViewPager.setOffscreenPageLimit(list.size() - 1);
            C159U c159u = (C159U) noticePageMultiContentPresenter.e.getValue();
            INoticeMobParams iNoticeMobParamsLIZJ = C2241431ChO.LIZJ(noticePageMultiContentPresenter.b);
            c159u.getClass();
            ((ArrayList) c159u.c).clear();
            ((ArrayList) c159u.c).addAll(list);
            c159u.d = iNoticeMobParamsLIZJ;
            PagerAdapter pagerAdapter = (PagerAdapter) noticePageMultiContentPresenter.e.getValue();
            int i = c15az.LIZIZ;
            try {
                Field declaredField = ViewPager.class.getDeclaredField("mCurItem");
                declaredField.setAccessible(true);
                declaredField.setInt(defaultPositionViewPager, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.v.diy.def39", "seadawdefpos", "java/lang/Throwable", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(th, "NoScrollViewPager#setDefaultItem");
            }
            defaultPositionViewPager.setAdapter(pagerAdapter);
            defaultPositionViewPager.setCurrentItem(i, false);
            defaultPositionViewPager.addOnPageChangeListener(noticePageMultiContentPresenter.g);
        }
        NoticePageMultiContentPresenter noticePageMultiContentPresenter2 = (NoticePageMultiContentPresenter) aObjectS183S0100000_48.l0;
        noticePageMultiContentPresenter2.getClass();
        if (c15az.LIZJ) {
            InteractiveTabLayout interactiveTabLayout = noticePageMultiContentPresenter2.d;
            if (interactiveTabLayout != null) {
                ViewExtensionsKt.LJIIIIZZ(interactiveTabLayout);
                C2242061CiP listener = noticePageMultiContentPresenter2.h;
                Intrinsics.checkNotNullParameter(listener, "listener");
                DuxTabLayout duxTabLayout = interactiveTabLayout.a;
                if (duxTabLayout != null) {
                    duxTabLayout.LIZIZ(listener);
                }
                interactiveTabLayout.setOnTabClickListener(new ALambdaS932S0100000_48(noticePageMultiContentPresenter2, 436));
                List<C159Q> data = c15az.LIZ;
                Intrinsics.checkNotNullParameter(data, "data");
                ((ArrayList) interactiveTabLayout.b).clear();
                ((ArrayList) interactiveTabLayout.b).addAll(data);
                ((ArrayList) interactiveTabLayout.c).clear();
                Iterator it = ((ArrayList) interactiveTabLayout.b).iterator();
                while (it.hasNext()) {
                    C159Q c159q = (C159Q) it.next();
                    List<C1CUU> list2 = interactiveTabLayout.c;
                    Context context = interactiveTabLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DuxBadgeView duxBadgeView = new DuxBadgeView(context, null, 30);
                    duxBadgeView.setIncludeFontPadding(false);
                    duxBadgeView.setUseDefaultDraw(false);
                    duxBadgeView.setMode(2);
                    duxBadgeView.LJJ(10.0f, 14);
                    ViewExtensionsKt.makeGone(duxBadgeView);
                    C1CUU c1cuu = new C1CUU(duxBadgeView, c159q);
                    int unreadCount = c1cuu.LIZIZ.getUnreadCount();
                    DuxBadgeView duxBadgeView2 = c1cuu.LIZ;
                    if (unreadCount > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ViewExtensionsKt.LJIIJJI(duxBadgeView2, z);
                    duxBadgeView2.setText(String.valueOf(unreadCount));
                    ((ArrayList) list2).add(c1cuu);
                }
                interactiveTabLayout.setUpWithViewPager(noticePageMultiContentPresenter2.c);
                return;
            }
            return;
        }
        InteractiveTabLayout interactiveTabLayout2 = noticePageMultiContentPresenter2.d;
        if (interactiveTabLayout2 != null) {
            ViewExtensionsKt.makeGone(interactiveTabLayout2);
        }
    }

    public static final void onChanged$1(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        long playCount;
        String aid;
        AwemeStatistics statistics;
        String strReplace$default;
        long playCount2;
        List<String> browseUserList;
        String string;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            BrowseRecordView browseRecordView = (BrowseRecordView) aObjectS183S0100000_48.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChanged VIDEO_PARAMS_DATA aid: ");
            sb.append(aweme.getAid());
            browseRecordView.LJJJIL(StringBuilderCache.release(sb));
            Aweme awemeLJJJJI = videoItemParams.LJJJJI();
            browseRecordView.v1 = false;
            String aid2 = null;
            browseRecordView.W = null;
            PostReachModuleManager postReachModuleManager = browseRecordView.R;
            if (postReachModuleManager != null) {
                postReachModuleManager.LIZJ = false;
                postReachModuleManager.LIZLLL = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme.aid: ");
            sb2.append(aweme.getAid());
            sb2.append(" isBrowseRecordEnabled: ");
            C114G c114g = C114G.LIZIZ;
            sb2.append(c114g.LJII());
            sb2.append(" isSelfAweme: ");
            sb2.append(C21629519e6.LJJJJLL(aweme));
            browseRecordView.LJJJIL(StringBuilderCache.release(sb2));
            if (browseRecordView.LJJJI(aweme.getAid()) && c114g.LJII() && C21629519e6.LJJJJLL(aweme)) {
                MomentService momentService = MomentService.INSTANCE;
                if (!momentService.LJJJI().LJI(aweme)) {
                    if (!Intrinsics.areEqual(browseRecordView.i.getViewModel().h.getValue(), Boolean.TRUE)) {
                        browseRecordView.LJIILJJIL().setVisibility(0);
                    }
                    View view = browseRecordView.B;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mMore");
                        view = null;
                    }
                    view.setVisibility(8);
                    if (browseRecordView.LJJJI(aweme.getAid())) {
                        Aweme aweme2 = browseRecordView.a;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        }
                        if (!Intrinsics.areEqual(aid2, aweme.getAid()) || !browseRecordView.LJJIJIIJIL().isLoading()) {
                            browseRecordView.a = aweme;
                            browseRecordView.g = awemeLJJJJI;
                            browseRecordView.LJJIJIIJIL().Gx0();
                            browseRecordView.Z = false;
                            FeedParam feedParam = browseRecordView.o;
                            String str = "";
                            if (feedParam == null || (browseUserList = feedParam.getBrowseUserList()) == null || (string = browseUserList.toString()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(string, " ", "", false, 4, (Object) null)) == null) {
                                strReplace$default = "";
                            }
                            browseRecordView.LJJIJIIJIL().jp0(strReplace$default);
                            if (BrowseRecordView.LJJIZ(aweme)) {
                                browseRecordView.LJJIJIIJIL().Jv(4);
                                browseRecordView.LJJIJIIJIL().NS0(momentService.LJIIL());
                            } else if (BrowseRecordView.LJJIL(aweme)) {
                                browseRecordView.LJJIJIIJIL().Jv(2);
                                browseRecordView.LJJIJIIJIL().NS0(true);
                            } else {
                                browseRecordView.LJJIJIIJIL().Jv(0);
                                browseRecordView.LJJIJIIJIL().NS0(false);
                            }
                            InterfaceC1402090mTs interfaceC1402090mTsLJJIJIIJIL = browseRecordView.LJJIJIIJIL();
                            String aid3 = aweme.getAid();
                            if (aid3 != null) {
                                str = aid3;
                            }
                            AwemeStatistics statistics2 = aweme.getStatistics();
                            if (statistics2 != null) {
                                playCount2 = statistics2.getPlayCount();
                            } else {
                                playCount2 = 0;
                            }
                            interfaceC1402090mTsLJJIJIIJIL.DS(str, playCount2, Integer.valueOf(aweme.cfItemType), 1, Boolean.FALSE, 0L, null);
                            if (browseRecordView.a.hashCode() != aweme.hashCode()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("mAweme.hashCode() = ");
                                sb3.append(browseRecordView.a.hashCode());
                                sb3.append(", aweme.hashCode() = ");
                                sb3.append(aweme.hashCode());
                                ALog.e("BrowseRecordView", StringBuilderCache.release(sb3));
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("bind() mViewModel.refresh(");
                            sb4.append(aweme.getAid());
                            sb4.append(") called ");
                            browseRecordView.LJJJIL(StringBuilderCache.release(sb4));
                            return;
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("bind() not refresh mAweme: ");
                    sb5.append(browseRecordView.a.getAid());
                    sb5.append(" aweme: ");
                    sb5.append(aweme.getAid());
                    sb5.append(" mViewModel.isLoading(): ");
                    sb5.append(browseRecordView.LJJIJIIJIL().isLoading());
                    browseRecordView.LJJJIL(StringBuilderCache.release(sb5));
                    browseRecordView.a = aweme;
                    browseRecordView.g = awemeLJJJJI;
                    Aweme aweme3 = browseRecordView.a;
                    if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                        playCount = statistics.getPlayCount();
                    } else {
                        playCount = 0;
                    }
                    Aweme aweme4 = browseRecordView.a;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    browseRecordView.LJJJJZI(playCount, browseRecordView.LJJIIZ(aid));
                    if (browseRecordView.LJIILL().getAlpha() != 0.0f || !browseRecordView.LJJIJIIJIL().isLoading()) {
                        return;
                    }
                    browseRecordView.LJIILL().setAlpha(1.0f);
                    browseRecordView.LJJIJIIJIL().ZQ0();
                    return;
                }
            }
            browseRecordView.LJIILJJIL().setVisibility(8);
            browseRecordView.a = aweme;
            browseRecordView.g = awemeLJJJJI;
        }
    }

    public static final void onChanged$17(AObjectS183S0100000_48 aObjectS183S0100000_48, Object obj) {
        AbstractC2256321DCx aiEmojiGenerateState = (AbstractC2256321DCx) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb observeGenerateState ");
        sb.append(aiEmojiGenerateState);
        IMLog.i(StringBuilderCache.release(sb));
        AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aObjectS183S0100000_48.l0;
        Intrinsics.checkNotNull(aiEmojiGenerateState);
        AIEmojiViewModel aIEmojiViewModelX3 = aIEmojiComposeActivity.X3();
        aIEmojiViewModelX3.getClass();
        Intrinsics.checkNotNullParameter(aiEmojiGenerateState, "aiEmojiGenerateState");
        C1DD4 c1dd4 = C1DD4.LIZ;
        if (!Intrinsics.areEqual(aiEmojiGenerateState, c1dd4)) {
            if (Intrinsics.areEqual(aiEmojiGenerateState, C1DD3.LIZ)) {
                aIEmojiViewModelX3.o.LIZLLL = Long.valueOf(System.currentTimeMillis());
            } else if (aiEmojiGenerateState instanceof C1DD7) {
                if (((C1DD7) aiEmojiGenerateState).LIZ != null && (!r0.isEmpty())) {
                    C2256331DCy c2256331DCy = aIEmojiViewModelX3.o;
                    if (c2256331DCy.LJIIIZ == null) {
                        c2256331DCy.LJIIIZ = Long.valueOf(System.currentTimeMillis());
                    }
                }
            } else if (aiEmojiGenerateState instanceof C1DD0) {
                C2256331DCy c2256331DCy2 = aIEmojiViewModelX3.o;
                if (c2256331DCy2.LJIIJ == null) {
                    c2256331DCy2.LJIIJ = Long.valueOf(System.currentTimeMillis());
                }
            } else if (!(aiEmojiGenerateState instanceof C2256341DCz)) {
                if (aiEmojiGenerateState instanceof C1DD1) {
                    if (aIEmojiViewModelX3.s && ((C1DD1) aiEmojiGenerateState).LIZ >= 1.0d) {
                        aIEmojiViewModelX3.hl1();
                    }
                } else if (aiEmojiGenerateState instanceof C1DD2) {
                    C1DD2 c1dd2 = (C1DD2) aiEmojiGenerateState;
                    if (c1dd2.LIZ) {
                        C2256331DCy c2256331DCy3 = aIEmojiViewModelX3.o;
                        if (c2256331DCy3.LJII == null) {
                            c2256331DCy3.LJII = Long.valueOf(System.currentTimeMillis());
                        }
                    }
                    if (!c1dd2.LIZ && aIEmojiViewModelX3.cl1().size() == aIEmojiViewModelX3.l.size()) {
                        aIEmojiViewModelX3.o.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
                    }
                } else if (aiEmojiGenerateState instanceof C1DD3) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2256331DCy c2256331DCy4 = aIEmojiViewModelX3.o;
                    if (c2256331DCy4.LIZLLL == null) {
                        c2256331DCy4.LIZLLL = Long.valueOf(jCurrentTimeMillis);
                    }
                    C2256331DCy c2256331DCy5 = aIEmojiViewModelX3.o;
                    if (c2256331DCy5.LJFF == null) {
                        c2256331DCy5.LJFF = Long.valueOf(jCurrentTimeMillis);
                    }
                } else if (aiEmojiGenerateState instanceof C1DD5) {
                    aIEmojiViewModelX3.o.LJ = Long.valueOf(System.currentTimeMillis());
                } else {
                    if (!(aiEmojiGenerateState instanceof C1DD6) && !(aiEmojiGenerateState instanceof C1DDC) && !(aiEmojiGenerateState instanceof C1DD8) && !(aiEmojiGenerateState instanceof C1DDB)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aIEmojiViewModelX3.hl1();
                }
            }
        }
        if (!Intrinsics.areEqual(aiEmojiGenerateState, c1dd4) && !Intrinsics.areEqual(aiEmojiGenerateState, C1DD3.LIZ)) {
            if (!(aiEmojiGenerateState instanceof C1DDB) && !(aiEmojiGenerateState instanceof C1DDC) && !(aiEmojiGenerateState instanceof C1DD8)) {
                Integer numValueOf = null;
                if (aiEmojiGenerateState instanceof C1DD7) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ch.kb ComposePollReturn ");
                    C1DD7 c1dd7 = (C1DD7) aiEmojiGenerateState;
                    Map<String, Emoji> map = c1dd7.LIZ;
                    if (map != null) {
                        numValueOf = Integer.valueOf(map.size());
                    }
                    sb2.append(numValueOf);
                    IMLog.i(StringBuilderCache.release(sb2));
                    Map<String, Emoji> map2 = c1dd7.LIZ;
                    if (map2 != null) {
                        ((AIEmojiComposeActivity) aObjectS183S0100000_48.l0).X3().il1(map2);
                        return;
                    }
                    return;
                }
                if (aiEmojiGenerateState instanceof C1DD5) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ch.kb Success ");
                    C1DD5 c1dd5 = (C1DD5) aiEmojiGenerateState;
                    Map<String, Emoji> map3 = c1dd5.LIZ;
                    if (map3 != null) {
                        numValueOf = Integer.valueOf(map3.size());
                    }
                    sb3.append(numValueOf);
                    IMLog.i(StringBuilderCache.release(sb3));
                    Map<String, Emoji> map4 = c1dd5.LIZ;
                    if (map4 == null) {
                        return;
                    }
                    ((AIEmojiComposeActivity) aObjectS183S0100000_48.l0).X3().il1(map4);
                    return;
                }
                if (aiEmojiGenerateState instanceof C1DD1) {
                    ((AIEmojiComposeActivity) aObjectS183S0100000_48.l0).c4(((C1DD1) aiEmojiGenerateState).LIZ);
                    return;
                }
                if (aiEmojiGenerateState instanceof C2256341DCz) {
                    List<AiEmoji> list = ((C2256341DCz) aiEmojiGenerateState).LIZ;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((AiEmoji) obj2).LJII) {
                            arrayList.add(obj2);
                        }
                    }
                    final AIEmojiComposeActivity aIEmojiComposeActivity2 = (AIEmojiComposeActivity) aObjectS183S0100000_48.l0;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final AiEmoji aiEmoji = (AiEmoji) it.next();
                        aIEmojiComposeActivity2.getClass();
                        TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity2, new Runnable() { // from class: X.1DCs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AIEmojiComposeActivity aIEmojiComposeActivity3 = aIEmojiComposeActivity2;
                                C08T8 c08t8 = aIEmojiComposeActivity3.c;
                                if (c08t8 != null) {
                                    List<AiEmoji> aiEmojiList = aIEmojiComposeActivity3.X3().gl1();
                                    Intrinsics.checkNotNullParameter(aiEmojiList, "aiEmojiList");
                                    ((ArrayList) c08t8.b).clear();
                                    ((ArrayList) c08t8.b).addAll(aiEmojiList);
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("ch.kb AiEmojiCompile addData ");
                                sb4.append(aiEmoji.LIZLLL);
                                sb4.append(" aiEmoji ");
                                sb4.append(aiEmoji.LIZ.getDisplayName());
                                IMLog.i(StringBuilderCache.release(sb4));
                                List<AiEmoji> listGl1 = aIEmojiComposeActivity2.X3().gl1();
                                int iIndexOf = listGl1.indexOf(aiEmoji);
                                if (iIndexOf == aiEmoji.LIZLLL) {
                                    C08T8 c08t82 = aIEmojiComposeActivity2.c;
                                    if (c08t82 != null) {
                                        c08t82.notifyItemChanged(iIndexOf);
                                    }
                                } else {
                                    C08T8 c08t83 = aIEmojiComposeActivity2.c;
                                    if (c08t83 != null) {
                                        c08t83.notifyDataSetChanged();
                                    }
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("ch.kb AiEmojiCompile position ");
                                sb5.append(aiEmoji.LIZLLL);
                                sb5.append(" indexOf ");
                                sb5.append(iIndexOf);
                                sb5.append(" size ");
                                sb5.append(listGl1.size());
                                IMLog.i(StringBuilderCache.release(sb5));
                                if (!aIEmojiComposeActivity2.X3().bl1().isEmpty()) {
                                    View view = aIEmojiComposeActivity2.f;
                                    if (view != null) {
                                        UtilityKotlinExtentionsKt.setVisibilityVisible(view);
                                    }
                                    aIEmojiComposeActivity2.d4();
                                }
                            }
                        });
                    }
                    return;
                }
                if (aiEmojiGenerateState instanceof C1DD0) {
                    final AIEmojiComposeActivity aIEmojiComposeActivity3 = (AIEmojiComposeActivity) aObjectS183S0100000_48.l0;
                    final AiEmoji aiEmoji2 = ((C1DD0) aiEmojiGenerateState).LIZ;
                    aIEmojiComposeActivity3.getClass();
                    TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity3, new Runnable() { // from class: X.1DCs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AIEmojiComposeActivity aIEmojiComposeActivity32 = aIEmojiComposeActivity3;
                            C08T8 c08t8 = aIEmojiComposeActivity32.c;
                            if (c08t8 != null) {
                                List<AiEmoji> aiEmojiList = aIEmojiComposeActivity32.X3().gl1();
                                Intrinsics.checkNotNullParameter(aiEmojiList, "aiEmojiList");
                                ((ArrayList) c08t8.b).clear();
                                ((ArrayList) c08t8.b).addAll(aiEmojiList);
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ch.kb AiEmojiCompile addData ");
                            sb4.append(aiEmoji2.LIZLLL);
                            sb4.append(" aiEmoji ");
                            sb4.append(aiEmoji2.LIZ.getDisplayName());
                            IMLog.i(StringBuilderCache.release(sb4));
                            List<AiEmoji> listGl1 = aIEmojiComposeActivity3.X3().gl1();
                            int iIndexOf = listGl1.indexOf(aiEmoji2);
                            if (iIndexOf == aiEmoji2.LIZLLL) {
                                C08T8 c08t82 = aIEmojiComposeActivity3.c;
                                if (c08t82 != null) {
                                    c08t82.notifyItemChanged(iIndexOf);
                                }
                            } else {
                                C08T8 c08t83 = aIEmojiComposeActivity3.c;
                                if (c08t83 != null) {
                                    c08t83.notifyDataSetChanged();
                                }
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ch.kb AiEmojiCompile position ");
                            sb5.append(aiEmoji2.LIZLLL);
                            sb5.append(" indexOf ");
                            sb5.append(iIndexOf);
                            sb5.append(" size ");
                            sb5.append(listGl1.size());
                            IMLog.i(StringBuilderCache.release(sb5));
                            if (!aIEmojiComposeActivity3.X3().bl1().isEmpty()) {
                                View view = aIEmojiComposeActivity3.f;
                                if (view != null) {
                                    UtilityKotlinExtentionsKt.setVisibilityVisible(view);
                                }
                                aIEmojiComposeActivity3.d4();
                            }
                        }
                    });
                    return;
                }
                if (!(aiEmojiGenerateState instanceof C1DD6)) {
                    return;
                }
                final AIEmojiComposeActivity aIEmojiComposeActivity4 = (AIEmojiComposeActivity) aObjectS183S0100000_48.l0;
                TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity4, new Runnable() { // from class: X.1DCu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aIEmojiComposeActivity4.a4();
                        LinearLayout linearLayout = aIEmojiComposeActivity4.d;
                        if (linearLayout != null) {
                            UtilityKotlinExtentionsKt.setVisibilityGone(linearLayout);
                        }
                        if (aIEmojiComposeActivity4.X3().bl1().isEmpty()) {
                            String string = aIEmojiComposeActivity4.getString(R.string.__res_0x7f110466);
                            AIEmojiComposeActivity aIEmojiComposeActivity5 = aIEmojiComposeActivity4;
                            aIEmojiComposeActivity5.showToast(string);
                            aIEmojiComposeActivity5.Y3(string);
                        }
                    }
                });
                return;
            }
            final AIEmojiComposeActivity aIEmojiComposeActivity5 = (AIEmojiComposeActivity) aObjectS183S0100000_48.l0;
            aIEmojiComposeActivity5.getClass();
            TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity5, new Runnable() { // from class: X.1DCt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aIEmojiComposeActivity5.a4();
                    LinearLayout linearLayout = aIEmojiComposeActivity5.d;
                    if (linearLayout != null) {
                        UtilityKotlinExtentionsKt.setVisibilityGone(linearLayout);
                    }
                    if (aIEmojiComposeActivity5.X3().bl1().isEmpty()) {
                        String string = aIEmojiComposeActivity5.getString(R.string.__res_0x7f110466);
                        AIEmojiComposeActivity aIEmojiComposeActivity6 = aIEmojiComposeActivity5;
                        aIEmojiComposeActivity6.showToast(string);
                        aIEmojiComposeActivity6.Y3(string);
                        aIEmojiComposeActivity5.finish();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObjectS183S0100000_48 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS183S0100000_48.onChanged$5(Y.AObjectS183S0100000_48, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$80(Y.AObjectS183S0100000_48 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS183S0100000_48.onChanged$80(Y.AObjectS183S0100000_48, java.lang.Object):void");
    }
}
