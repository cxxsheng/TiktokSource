package Y;

import X.AbstractC1707130uPs;
import X.AbstractC1721230umc;
import X.C0MPA;
import X.C1705200uMl;
import X.C1705480uND;
import X.C1706320uOZ;
import X.C1706350uOc;
import X.C1706680uP9;
import X.C1706800uPL;
import X.C1707680uQl;
import X.C1708980uSr;
import X.C1710510uVK;
import X.C1712990uZK;
import X.C1713430ua2;
import X.C1714770ucC;
import X.C1716100ueL;
import X.C1716290uee;
import X.C1716580uf7;
import X.C1717310ugI;
import X.C1717340ugL;
import X.C1718600uiN;
import X.C1719030uj4;
import X.C1719280ujT;
import X.C1719330ujY;
import X.C1719360ujb;
import X.C1719490ujo;
import X.C1719570ujw;
import X.C1719860ukP;
import X.C1721220umb;
import X.C1721240umd;
import X.C1722370uoS;
import X.C1723240upr;
import X.C1723470uqE;
import X.C1724850usS;
import X.C1726890uvk;
import X.C1727890uxM;
import X.C1729700v0H;
import X.C1732540v4r;
import X.C1742510vKw;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1750220vXN;
import X.C1753330vcO;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1853550yE2;
import X.C1855830yHi;
import X.C1866710yZG;
import X.C198300io;
import X.C20437114rG;
import X.C20548015Lv;
import X.C2166608Ub;
import X.C522410KUa;
import X.C559630LqQ;
import X.C579210Mgu;
import X.C779090UaW;
import X.C779100UaX;
import X.C779170Uae;
import X.C779180Uaf;
import X.C779220Uaj;
import X.C960210azA;
import X.InterfaceC1722600uop;
import X.InterfaceC557060LmH;
import android.app.Activity;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiState;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.abtest.ABTestShowGroupGreetingMessageOnBottomBar;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.SingleActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.ai.GroupAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar.PigeonGuideTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.SingleChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.BirthdayWishesBottomCard2Logic;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.SingleLocalMessageLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleOfflineNotificationServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.onlinestatus.SingleUserActiveServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.BottomMsgPublishLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.loading.PushLoadAnimUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleRefreshStrangerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.SingleStrangerApiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleChatHintLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.SingleTypingLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup.JoinFansGroupCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BulletCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.BaseGroupChainsJoinCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.IMVHBackgroundManager$changeColor$1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeMergedViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.ConsultChatRoomRootLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.components.commodityshare.CommodityShareComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.common.notice.GroupFirstInNoticeComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.coupon.CouponComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.DiggInfoTransComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.DiggListBottomDialog;
import com.ss.android.ugc.aweme.im.business.chat.root.components.likeinfotans.MyContentFeedbackAction;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleSendUserActionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleWidgetGuideDialogServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupEnterChatRequestServiceLogic$onCreate$1$1;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupOldComponentServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSetManagerServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.groupactivity.GroupActivityServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.UrgeInfoViewModel;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeFragment;
import com.ss.android.ugc.aweme.im.format.chatroom.single.FormatSingleChatListNewLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.rips.actionbar.FormatActionBarLogic;
import com.ss.android.ugc.aweme.im.format.rips.publish.FormatBottomMsgPublishLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateReceiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.FansGroupBadMembersManageFragmentOld;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GeneralFloatingBarType;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupNoticeIntensifyRequest;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.WebcastAnnouncementRequest;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatBanTipsUI;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class AObjectS171S0100000_34 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$118(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$122(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$124(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$16(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$17(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$3(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$32(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$35(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$38(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$43(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$5(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$55(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$56(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$57(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$60(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$67(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$76(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$86(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$96(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((Function1) aObjectS171S0100000_34.l0).invoke(obj);
    }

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
        }
    }

    public static final void onChanged$30(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((BirthdayWishesBottomCard2Logic) aObjectS171S0100000_34.l0).hide();
    }

    public static final void onChanged$49(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleRefreshStrangerServiceLogic) aObjectS171S0100000_34.l0).i = true;
    }

    public static final void onChanged$68(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((BulletCardCellLogic) aObjectS171S0100000_34.l0).onChatRoomStateChange();
    }

    public static final void onChanged$80(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((GifViewHolder) aObjectS171S0100000_34.l0).y4();
    }

    public AObjectS171S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$10(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).handleEnterChatResponse((EnterChatResponse) obj);
    }

    public static final void onChanged$11(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Message message = (Message) obj;
        SingleChatListLogic singleChatListLogic = (SingleChatListLogic) aObjectS171S0100000_34.l0;
        Intrinsics.checkNotNull(message);
        singleChatListLogic.setFirstHookMessage(message);
    }

    public static final void onChanged$115(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).handleEnterChatResponse((EnterChatResponse) obj);
    }

    public static final void onChanged$117(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).handleEnterChatResponse((EnterChatResponse) obj);
    }

    public static final void onChanged$12(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).handleEnterChatResponse((EnterChatResponse) obj);
    }

    public static final void onChanged$126(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((IncentiveChatPrivateReceiveViewHolder) aObjectS171S0100000_34.l0).F4((C1855830yHi) obj);
    }

    public static final void onChanged$134(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1726890uvk.LIZ.onFollowEvent(((GroupActivityServiceLogic) aObjectS171S0100000_34.l0).c, (FollowStatus) obj);
    }

    public static final void onChanged$15(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Message message = (Message) obj;
        SingleChatListLogic singleChatListLogic = (SingleChatListLogic) aObjectS171S0100000_34.l0;
        Intrinsics.checkNotNull(message);
        singleChatListLogic.setFirstHookMessage(message);
    }

    public static final void onChanged$34(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        InputDrawerUI inputDrawerUI = (InputDrawerUI) aObjectS171S0100000_34.l0;
        Intrinsics.checkNotNull(chatRoomState);
        inputDrawerUI.onRoomStateChanged(chatRoomState);
    }

    public static final void onChanged$63(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((BasicViewHolder) aObjectS171S0100000_34.l0).R3();
        }
    }

    public static final void onChanged$69(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        AudioEmojiCellUI audioEmojiCellUI = (AudioEmojiCellUI) aObjectS171S0100000_34.l0;
        audioEmojiCellUI.currentRoomState = chatRoomState;
        Intrinsics.checkNotNull(chatRoomState);
        audioEmojiCellUI.updateFuncLayoutVisible(chatRoomState, true);
    }

    public static final void onChanged$7(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).addCreatorFansGroupCard((CardEntryResponse) obj);
    }

    public static final void onChanged$72(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        BaseGroupChainsJoinCellLogic baseGroupChainsJoinCellLogic = (BaseGroupChainsJoinCellLogic) aObjectS171S0100000_34.l0;
        baseGroupChainsJoinCellLogic.setState(new ALambdaS918S0100000_34(baseGroupChainsJoinCellLogic, 594));
    }

    public static final void onChanged$73(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (obj != null) {
            CoverCellUI coverCellUI = (CoverCellUI) aObjectS171S0100000_34.l0;
            if (!coverCellUI.hasReportShow) {
                coverCellUI.logChatShareVideoShow();
            }
        }
    }

    public static final void onChanged$83(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        GifViewHolder gifViewHolder = (GifViewHolder) aObjectS171S0100000_34.l0;
        gifViewHolder.e5 = chatRoomState;
        Intrinsics.checkNotNull(chatRoomState);
        gifViewHolder.E4(chatRoomState, true);
    }

    public static final void onChanged$91(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((ConsultChatRoomRootLogic) aObjectS171S0100000_34.l0).onGetConversation((Conversation) obj);
    }

    public static final void onChanged$97(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleSendUserActionServiceLogic) aObjectS171S0100000_34.l0).LJIJ(UserActionType.ENTER_CONVERSATION);
    }

    public AObjectS171S0100000_34(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void onChanged$1(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        int i;
        C1742510vKw c1742510vKw = (C1742510vKw) aObjectS171S0100000_34.l0;
        Intrinsics.checkNotNull(obj);
        c1742510vKw.getClass();
        if (obj == MineEmojiState.NORMAL) {
            i = 1;
        } else {
            i = 2;
        }
        c1742510vKw.A = i;
    }

    public static final void onChanged$101(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1724850usS c1724850usS = (C1724850usS) obj;
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJIJ(((GroupMemberServiceLogic) aObjectS171S0100000_34.l0).LJIILLIIL(), c1724850usS.LIZ, c1724850usS.LIZIZ, c1724850usS.LIZJ, AFLambdaS360S0000000_8.get$arr$(197));
    }

    public static final void onChanged$105(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        SessionInfo sessionInfo = ((GroupActivityServiceLogic) aObjectS171S0100000_34.l0).c;
        IMLog.i("onGroupMemberChange");
        if (!C1726890uvk.LIZIZ()) {
            IMLog.i("onGroupMemberChange !isActivityOpen()");
        } else {
            C1726890uvk.LIZ(sessionInfo);
        }
    }

    public static final void onChanged$110(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        AbstractC1707130uPs abstractC1707130uPs = (AbstractC1707130uPs) aObjectS171S0100000_34.l0;
        Message message = abstractC1707130uPs.LIZIZ;
        if (message != null) {
            abstractC1707130uPs.LJI(message, null, message.isSelf());
        }
    }

    public static final void onChanged$119(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (obj != ChatRoomState.NORMAL) {
            ((FormatInterruptChatServiceLogic) aObjectS171S0100000_34.l0).LJIILLIIL(new C1707680uQl(InterruptSource.MultiChoose));
        }
    }

    public static final void onChanged$120(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ImTask.callInBackground("FormatActionBarLogic_observeLoadedUser", new ACallableS127S0200000_34((FormatActionBarLogic) aObjectS171S0100000_34.l0, (IMUser) obj, 28));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$132(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((ChatBanTipsUI) aObjectS171S0100000_34.l0).getRipsContext().LIZLLL(((ChatBanTipsUI) aObjectS171S0100000_34.l0).getClass());
    }

    public static final void onChanged$2(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ImTask.callInBackground("SingleActionBarLogic_observeLoadedUser", new ACallableS127S0200000_34((SingleActionBarLogic) aObjectS171S0100000_34.l0, (IMUser) obj, 7));
    }

    public static final void onChanged$23(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        MessageEditManager messageEditManagerLJIILLIIL;
        if (obj != ChatRoomState.NORMAL && (messageEditManagerLJIILLIIL = ((MsgEditServiceLogic) aObjectS171S0100000_34.l0).LJIILLIIL()) != null) {
            messageEditManagerLJIILLIIL.LIZ();
        }
    }

    public static final void onChanged$24(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = ((BirthdayBarUI) aObjectS171S0100000_34.l0).rootLayout;
        if (interceptTouchLinearLayout != null) {
            if (obj != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    public static final void onChanged$25(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Conversation conversation = (Conversation) obj;
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJIIZ(conversation)) {
            ((GreetingEmojiBarLogic) aObjectS171S0100000_34.l0).conversation = conversation;
        }
    }

    public static final void onChanged$26(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Conversation conversation = (Conversation) obj;
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJIIZ(conversation)) {
            ((GreetingEmojiBarLogic) aObjectS171S0100000_34.l0).conversation = conversation;
        }
    }

    public static final void onChanged$27(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        InterceptTouchLinearLayout interceptTouchLinearLayout = ((GreetingEmojiBarUI.GreetingEmojiBarViewHolder) aObjectS171S0100000_34.l0).LJIIIIZZ;
        if (interceptTouchLinearLayout != null) {
            if (obj != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$28(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((InteractiveUI) aObjectS171S0100000_34.l0).getRipsContext().LIZLLL(((InteractiveUI) aObjectS171S0100000_34.l0).getClass());
    }

    public static final void onChanged$29(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes.BirthdayWishMovie>");
        ((BirthdayWishesBottomCard2Logic) aObjectS171S0100000_34.l0).setState(new ALambdaS903S0100000_19(list, (List<String>) 487));
    }

    public static final void onChanged$31(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (obj != null && Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((SingleLocalMessageLogic) aObjectS171S0100000_34.l0).fetchUserLabelInfoDone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$36(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            InputUI inputUI = (InputUI) aObjectS171S0100000_34.l0;
            ((InputLogic) inputUI.getLogic()).onChannelClick(num.intValue());
        }
    }

    public static final void onChanged$39(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        InputPanelUI inputPanelUI;
        int i;
        boolean z;
        if (((Boolean) obj).booleanValue() && (i = (inputPanelUI = (InputPanelUI) aObjectS171S0100000_34.l0).curPanelType) != 2) {
            if (i != 2) {
                z = true;
            } else {
                z = false;
            }
            inputPanelUI.resetPanel(0, "redPacketViewModel", z, false);
        }
    }

    public static final void onChanged$41(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String strLJJ;
        SingleOfflineNotificationServiceLogic singleOfflineNotificationServiceLogic = (SingleOfflineNotificationServiceLogic) aObjectS171S0100000_34.l0;
        BaseOfflineNotificationManager baseOfflineNotificationManager = singleOfflineNotificationServiceLogic.c;
        if (baseOfflineNotificationManager != null) {
            IMUser fromUser = singleOfflineNotificationServiceLogic.d.getFromUser();
            if (fromUser != null) {
                strLJJ = C1729700v0H.LJJ(fromUser);
            } else {
                strLJJ = null;
            }
            baseOfflineNotificationManager.LIZLLL = strLJJ;
        }
    }

    public static final void onChanged$42(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String strLJJ;
        SingleOfflineNotificationServiceLogic singleOfflineNotificationServiceLogic = (SingleOfflineNotificationServiceLogic) aObjectS171S0100000_34.l0;
        BaseOfflineNotificationManager baseOfflineNotificationManager = singleOfflineNotificationServiceLogic.c;
        if (baseOfflineNotificationManager != null) {
            IMUser fromUser = singleOfflineNotificationServiceLogic.d.getFromUser();
            if (fromUser != null) {
                strLJJ = C1729700v0H.LJJ(fromUser);
            } else {
                strLJJ = null;
            }
            baseOfflineNotificationManager.LIZLLL = strLJJ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$47(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((PushLoadAnimUI) aObjectS171S0100000_34.l0).getRipsContext().LIZLLL(((PushLoadAnimUI) aObjectS171S0100000_34.l0).getClass());
    }

    public static final void onChanged$58(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        SingleChatHintLogical.updateTitleHintIfNeed$default((SingleChatHintLogical) aObjectS171S0100000_34.l0, (String) obj, true, 3, false, null, 24, null);
    }

    public static final void onChanged$59(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        SingleChatHintLogical.updateTitleHintIfNeed$default((SingleChatHintLogical) aObjectS171S0100000_34.l0, (String) obj, true, 3, false, null, 24, null);
    }

    public static final void onChanged$61(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((SingleTitleLogical) aObjectS171S0100000_34.l0).getRefreshSignal().tryEmit(new Object());
    }

    public static final void onChanged$75(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1722370uoS c1722370uoS = (C1722370uoS) aObjectS171S0100000_34.l0;
        c1722370uoS.getClass();
        if (IMChatThemeEntranceSettings.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new IMVHBackgroundManager$changeColor$1(c1722370uoS, null), 2, null);
    }

    public static final void onChanged$85(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1732540v4r c1732540v4r = (C1732540v4r) aObjectS171S0100000_34.l0;
        if (obj != null) {
            if (!c1732540v4r.j5) {
                c1732540v4r.v4();
                return;
            }
            return;
        }
        c1732540v4r.getClass();
    }

    public static final void onChanged$92(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Long l = (Long) obj;
        GroupSessionInfo groupSessionInfo = ((CommodityShareComponent) aObjectS171S0100000_34.l0).g;
        Intrinsics.checkNotNull(l);
        groupSessionInfo.setInfoOtherReturnTime(l.longValue());
    }

    public static final void onChanged$94(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String messageId = ((MyContentFeedbackAction) obj).getMessageId();
        if (messageId != null) {
            DiggInfoTransComponent diggInfoTransComponent = (DiggInfoTransComponent) aObjectS171S0100000_34.l0;
            diggInfoTransComponent.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DiggListBottomDialog(diggInfoTransComponent.getActivity(), diggInfoTransComponent, messageId));
        }
    }

    public static final void onChanged$98(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        GroupAVCallServiceLogic groupAVCallServiceLogic;
        InterfaceC1722600uop interfaceC1722600uop;
        if (((GroupAVCallServiceLogic) aObjectS171S0100000_34.l0).d.isGroupShowVideoCallViewOnTitleBar() && (interfaceC1722600uop = (groupAVCallServiceLogic = (GroupAVCallServiceLogic) aObjectS171S0100000_34.l0).g) != null) {
            interfaceC1722600uop.LIZ(groupAVCallServiceLogic.d.getConversationId());
        }
    }

    public static final void onChanged$0(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Animatable animatable;
        DraweeController controller;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            RemoteImageView remoteImageViewR2 = ((BigEmoticonHolder) aObjectS171S0100000_34.l0).r2();
            if (remoteImageViewR2 != null && (controller = remoteImageViewR2.getController()) != null) {
                animatable = controller.getAnimatable();
            } else {
                animatable = null;
            }
            if (animatable instanceof AnimatedDrawable2) {
                if (bool.booleanValue()) {
                    ((AnimatedDrawable2) animatable).pause();
                } else {
                    ((AnimatedDrawable2) animatable).start();
                }
            }
        }
    }

    public static final void onChanged$100(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Conversation conversation = (Conversation) obj;
        if (conversation != null) {
            GroupEnterChatRequestServiceLogic groupEnterChatRequestServiceLogic = (GroupEnterChatRequestServiceLogic) aObjectS171S0100000_34.l0;
            if (groupEnterChatRequestServiceLogic.d == null) {
                groupEnterChatRequestServiceLogic.d = BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(groupEnterChatRequestServiceLogic), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupEnterChatRequestServiceLogic$onCreate$1$1(conversation, (GroupEnterChatRequestServiceLogic) aObjectS171S0100000_34.l0, null), 2, null);
            }
        }
    }

    public static final void onChanged$104(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String str;
        Boolean boolLJLIIL = ((InfoOtherResponse) obj).LJLIIL();
        if (boolLJLIIL != null) {
            GroupChatBusinessServiceLogic groupChatBusinessServiceLogic = (GroupChatBusinessServiceLogic) aObjectS171S0100000_34.l0;
            boolean zBooleanValue = boolLJLIIL.booleanValue();
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(groupChatBusinessServiceLogic.f.getConversationId());
            if (zBooleanValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            conversationModelImplLIZ.LJIJI("im_group_flame_ability", str);
        }
    }

    public static final void onChanged$106(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            SingleWidgetGuideDialogServiceLogic singleWidgetGuideDialogServiceLogic = (SingleWidgetGuideDialogServiceLogic) aObjectS171S0100000_34.l0;
            C20548015Lv c20548015Lv = singleWidgetGuideDialogServiceLogic.d;
            Activity activity = (Activity) singleWidgetGuideDialogServiceLogic.getInjectionAware().get(Activity.class, null);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ((SingleWidgetGuideDialogServiceLogic) aObjectS171S0100000_34.l0).getInjectionAware().get(LifecycleOwner.class, null);
            SingleSessionInfo singleSessionInfo = ((SingleWidgetGuideDialogServiceLogic) aObjectS171S0100000_34.l0).c;
            c20548015Lv.getClass();
            C20548015Lv.LIZLLL(activity, lifecycleOwner, singleSessionInfo);
        }
    }

    public static final void onChanged$107(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1724850usS c1724850usS = (C1724850usS) obj;
        IMUser fromUser = ((SingleUserInfoServiceLogic) aObjectS171S0100000_34.l0).d.getFromUser();
        if (fromUser != null) {
            if (Intrinsics.areEqual(c1724850usS.LIZIZ, fromUser.getSecUid()) || Intrinsics.areEqual(c1724850usS.LIZ, fromUser.getUid())) {
                fromUser.setRemarkName(c1724850usS.LIZJ);
            }
        }
    }

    public static final void onChanged$108(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        IMUser fromUser = ((SingleUserInfoServiceLogic) aObjectS171S0100000_34.l0).d.getFromUser();
        if (fromUser != null) {
            if (Intrinsics.areEqual(followStatus.getSecUserId(), fromUser.getSecUid()) || Intrinsics.areEqual(followStatus.getUserId(), fromUser.getUid())) {
                fromUser.setFollowStatus(followStatus.getFollowStatus());
            }
        }
    }

    public static final void onChanged$114(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ;
        BaseChatBusinessServiceLogic businessServiceLogic = ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.removeObserver(aObjectS171S0100000_34);
        }
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).isConversationReady = true;
        IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation ready", null);
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).tryRequestEnterChatWhenUserAndMsgReady();
    }

    public static final void onChanged$116(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ;
        BaseChatBusinessServiceLogic businessServiceLogic = ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.removeObserver(aObjectS171S0100000_34);
        }
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).isConversationReady = true;
        IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation ready", null);
        ((FormatSingleChatListNewLogic) aObjectS171S0100000_34.l0).tryRequestEnterChatWhenUserAndMsgReady();
    }

    public static final void onChanged$125(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (((IncentiveChatPrivateInviteViewHolder) aObjectS171S0100000_34.l0).J4((C1855830yHi) obj)) {
            IncentiveChatPrivateInviteViewHolder incentiveChatPrivateInviteViewHolder = (IncentiveChatPrivateInviteViewHolder) aObjectS171S0100000_34.l0;
            C1705200uMl c1705200uMl = (C1705200uMl) incentiveChatPrivateInviteViewHolder.v2;
            if (c1705200uMl == null) {
                return;
            }
            super/*X.1IlU*/.r2(c1705200uMl, incentiveChatPrivateInviteViewHolder.getAdapterPosition(), new ArrayList());
        }
    }

    public static final void onChanged$13(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                SingleChatListLogic singleChatListLogic = (SingleChatListLogic) aObjectS171S0100000_34.l0;
                singleChatListLogic.isMessageEmptyOrOpen = true;
                singleChatListLogic.checkAndRealShowStrangeGreetEmoji();
            } else {
                SingleChatListLogic singleChatListLogic2 = (SingleChatListLogic) aObjectS171S0100000_34.l0;
                singleChatListLogic2.isMessageEmptyOrOpen = false;
                singleChatListLogic2.checkAndHideStrangeGreetEmoji();
            }
        }
    }

    public static final void onChanged$131(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DmtStatusView dmtStatusView = (DmtStatusView) ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.y0f);
            if (dmtStatusView != null) {
                dmtStatusView.showError(true);
            }
            View view_$_findCachedViewById = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vq4);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
        }
    }

    public static final void onChanged$14(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) throws JSONException {
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ;
        BaseChatBusinessServiceLogic businessServiceLogic = ((SingleChatListLogic) aObjectS171S0100000_34.l0).getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.removeObserver(aObjectS171S0100000_34);
        }
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).isConversationReady = true;
        IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation ready", null);
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).tryQueryInfoOtherSecond();
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).tryRequestEnterChatWhenUserAndMsgReady();
    }

    public static final void onChanged$18(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Message message = (Message) obj;
        RecyclerView mRecyclerView = ((ChatListLogic) aObjectS171S0100000_34.l0).getMRecyclerView();
        if (mRecyclerView != null && mRecyclerView.getScrollState() == 0) {
            ((ChatListLogic) aObjectS171S0100000_34.l0).onMessageAwemeUpdate(message);
        } else {
            ((ChatListLogic) aObjectS171S0100000_34.l0).mPendingUpdateMessageList.add(message);
        }
    }

    public static final void onChanged$19(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Message message = (Message) obj;
        RecyclerView mRecyclerView = ((ChatListLogic) aObjectS171S0100000_34.l0).getMRecyclerView();
        if (mRecyclerView != null && mRecyclerView.getScrollState() == 0) {
            ((ChatListLogic) aObjectS171S0100000_34.l0).onMessageAwemeUpdate(message);
        } else {
            ((ChatListLogic) aObjectS171S0100000_34.l0).mPendingUpdateMessageList.add(message);
        }
    }

    public static final void onChanged$22(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1718600uiN c1718600uiNLJJLJ;
        List<Integer> listLIZJ;
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        if (enterChatResponse != null && (c1718600uiNLJJLJ = enterChatResponse.LJJLJ()) != null && (listLIZJ = c1718600uiNLJJLJ.LIZJ()) != null && listLIZJ.contains(14)) {
            SingleTypingServiceLogic singleTypingServiceLogic = (SingleTypingServiceLogic) aObjectS171S0100000_34.l0;
            singleTypingServiceLogic.l = true;
            singleTypingServiceLogic.LJIILLIIL().LIZ();
        }
    }

    public static final void onChanged$37(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        int i;
        int i2;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null) {
            i = -1;
        } else {
            i = C779220Uaj.LIZ[chatRoomState.ordinal()];
        }
        if (i == 1) {
            i2 = 0;
        } else {
            ((InputUI) aObjectS171S0100000_34.l0).abortEditMsg(true);
            SubDraftTitleComponent subDraftTitleComponent = ((InputUI) aObjectS171S0100000_34.l0).getSubDraftTitleComponent();
            if (subDraftTitleComponent != null) {
                subDraftTitleComponent.clear();
            }
            i2 = 8;
        }
        LinearLayout inputLayout = ((InputUI) aObjectS171S0100000_34.l0).getInputLayout();
        if (inputLayout != null) {
            inputLayout.setVisibility(i2);
        }
    }

    public static final void onChanged$4(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        GroupAIServiceLogic groupAIServiceLogic = (GroupAIServiceLogic) aObjectS171S0100000_34.l0;
        if (chatRoomState != groupAIServiceLogic.i) {
            groupAIServiceLogic.i = chatRoomState;
            if (chatRoomState != ChatRoomState.NORMAL) {
                groupAIServiceLogic.d.setValue(null);
            } else {
                groupAIServiceLogic.LJIIZILJ(groupAIServiceLogic.LJIILLIIL().getMessageList(), "roomStateChange");
            }
        }
    }

    public static final void onChanged$45(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        PetAIServiceLogic petAIServiceLogic = (PetAIServiceLogic) aObjectS171S0100000_34.l0;
        if (chatRoomState != petAIServiceLogic.v) {
            petAIServiceLogic.v = chatRoomState;
            if (chatRoomState != ChatRoomState.NORMAL) {
                petAIServiceLogic.f.setValue(null);
            } else {
                petAIServiceLogic.LJIJI(petAIServiceLogic.LJIILLIIL().getMessageList(), "roomStateChange");
            }
        }
    }

    public static final void onChanged$50(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String conversationId;
        Conversation conversation = ((C1710510uVK) obj).LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, ((SingleStrangerApiServiceLogic) aObjectS171S0100000_34.l0).d.getConversationId())) {
            ((SingleStrangerApiServiceLogic) aObjectS171S0100000_34.l0).LJIILLIIL();
            SingleStrangerApiServiceLogic singleStrangerApiServiceLogic = (SingleStrangerApiServiceLogic) aObjectS171S0100000_34.l0;
            AObjectS171S0100000_34 aObjectS171S0100000_342 = singleStrangerApiServiceLogic.f;
            if (aObjectS171S0100000_342 != null) {
                ((ConversationInfoServiceLogic) singleStrangerApiServiceLogic.e.getValue(singleStrangerApiServiceLogic, SingleStrangerApiServiceLogic.i[0])).h.removeObserver(aObjectS171S0100000_342);
            }
        }
    }

    public static final void onChanged$51(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        FollowStatus followStatus = (FollowStatus) obj;
        SessionInfo sessionInfo = ((SingleStrangerApiServiceLogic) aObjectS171S0100000_34.l0).d;
        String uid = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        }
        if (Intrinsics.areEqual(uid, followStatus.getUserId())) {
            ((SingleStrangerApiServiceLogic) aObjectS171S0100000_34.l0).LJIILLIIL();
        }
    }

    public static final void onChanged$62(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1718600uiN c1718600uiNLJJLJ;
        List<Integer> listLIZJ;
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        if (enterChatResponse != null && (c1718600uiNLJJLJ = enterChatResponse.LJJLJ()) != null && (listLIZJ = c1718600uiNLJJLJ.LIZJ()) != null && listLIZJ.contains(13)) {
            ((SingleTypingLogic) aObjectS171S0100000_34.l0).tryObserveInputStatus();
        }
    }

    public static final void onChanged$70(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        Long l = (Long) obj;
        Message message = ((EmojiReplyCellUI) aObjectS171S0100000_34.l0).currentMessage;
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
        if (z != ((EmojiReplyCellUI) aObjectS171S0100000_34.l0).getCanShowEmojiReplyBtn()) {
            ((EmojiReplyCellUI) aObjectS171S0100000_34.l0).setCanShowEmojiReplyBtn(z);
            ((EmojiReplyCellUI) aObjectS171S0100000_34.l0).updateGifReplyBtn();
        }
    }

    public static final void onChanged$74(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Long lValueOf;
        List list = (List) obj;
        Intrinsics.checkNotNull(list);
        Message currentMessage = ((AiMsgReplyCellLogic) aObjectS171S0100000_34.l0).getCurrentMessage();
        if (currentMessage != null) {
            lValueOf = Long.valueOf(currentMessage.getMsgId());
        } else {
            lValueOf = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(list, lValueOf);
        AiMsgReplyCellLogic aiMsgReplyCellLogic = (AiMsgReplyCellLogic) aObjectS171S0100000_34.l0;
        if (zContains != aiMsgReplyCellLogic.canShowReplyBtn) {
            aiMsgReplyCellLogic.canShowReplyBtn = zContains;
            aiMsgReplyCellLogic.requestShowReplyBtn();
        }
    }

    public static final void onChanged$79(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        RemoteImageView remoteImageView;
        DraweeController controller;
        Animatable animatable;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            AnimatedDrawable2 animatedDrawable2 = ((GifViewHolder) aObjectS171S0100000_34.l0).m5.b;
            if ((animatedDrawable2 != null && animatedDrawable2.isRunning()) || (remoteImageView = ((GifViewHolder) aObjectS171S0100000_34.l0).M4) == null || (controller = remoteImageView.getController()) == null || (animatable = controller.getAnimatable()) == null || !(animatable instanceof AnimatedDrawable2)) {
                return;
            }
            if (bool.booleanValue()) {
                ((AnimatedDrawable2) animatable).pause();
            } else {
                ((AnimatedDrawable2) animatable).start();
            }
        }
    }

    public static final void onChanged$8(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                SingleChatListLogic singleChatListLogic = (SingleChatListLogic) aObjectS171S0100000_34.l0;
                singleChatListLogic.isMessageEmptyOrOpen = true;
                singleChatListLogic.checkAndRealShowStrangeGreetEmoji();
            } else {
                SingleChatListLogic singleChatListLogic2 = (SingleChatListLogic) aObjectS171S0100000_34.l0;
                singleChatListLogic2.isMessageEmptyOrOpen = false;
                singleChatListLogic2.checkAndHideStrangeGreetEmoji();
            }
        }
    }

    public static final void onChanged$81(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        Long l = (Long) obj;
        long index = ((GifViewHolder) aObjectS171S0100000_34.l0).Z2().getIndex();
        if (l != null && l.longValue() == index) {
            z = true;
        } else {
            z = false;
        }
        GifViewHolder gifViewHolder = (GifViewHolder) aObjectS171S0100000_34.l0;
        if (z != gifViewHolder.Z4) {
            gifViewHolder.Z4 = z;
            gifViewHolder.F4();
        }
    }

    public static final void onChanged$82(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        Long l = (Long) obj;
        long index = ((GifViewHolder) aObjectS171S0100000_34.l0).Z2().getIndex();
        if (l != null && l.longValue() == index) {
            z = true;
        } else {
            z = false;
        }
        GifViewHolder gifViewHolder = (GifViewHolder) aObjectS171S0100000_34.l0;
        if (z != gifViewHolder.a5) {
            gifViewHolder.a5 = z;
            gifViewHolder.y4();
        }
    }

    public static final void onChanged$88(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Boolean bool = (Boolean) obj;
        T t2 = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).v2;
        if (t2 != 0 && t2.LIZIZ()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
        } else if (bool.booleanValue()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
        } else {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).p4();
        }
    }

    public static final void onChanged$9(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) throws JSONException {
        MutableLiveData<Conversation> mutableLiveDataLJIIZILJ;
        BaseChatBusinessServiceLogic businessServiceLogic = ((SingleChatListLogic) aObjectS171S0100000_34.l0).getBusinessServiceLogic();
        if (businessServiceLogic != null && (mutableLiveDataLJIIZILJ = businessServiceLogic.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.removeObserver(aObjectS171S0100000_34);
        }
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).isConversationReady = true;
        IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation ready", null);
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).tryQueryInfoOtherSecond();
        ((SingleChatListLogic) aObjectS171S0100000_34.l0).tryRequestEnterChatWhenUserAndMsgReady();
    }

    public static final void onChanged$90(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        UrgeLeaveContent urgeLeaveContent;
        T t2 = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).v2;
        if (t2 != 0 && t2.LIZIZ()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
            return;
        }
        BaseContent baseContent = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).C1;
        String urgeCycleId = null;
        if ((baseContent instanceof UrgeLeaveContent) && (urgeLeaveContent = (UrgeLeaveContent) baseContent) != null) {
            urgeCycleId = urgeLeaveContent.getUrgeCycleId();
        }
        if (Intrinsics.areEqual(urgeCycleId, obj)) {
            return;
        }
        ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
    }

    public static final void onChanged$95(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        int i = baseResponse.status_code;
        if (i != 0) {
            if (i != 7605) {
                ((DiggListBottomDialog) aObjectS171S0100000_34.l0).onError(null);
                return;
            } else {
                ((DiggListBottomDialog) aObjectS171S0100000_34.l0).onError(baseResponse.status_msg);
                return;
            }
        }
        ((DiggListBottomDialog) aObjectS171S0100000_34.l0).refresh();
    }

    public static final void onChanged$103(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (GroupConfigsManager.LJLLL((Conversation) obj)) {
            GroupSetManagerServiceLogic groupSetManagerServiceLogic = (GroupSetManagerServiceLogic) aObjectS171S0100000_34.l0;
            ReadOnlyProperty readOnlyProperty = groupSetManagerServiceLogic.d;
            KProperty<?>[] kPropertyArr = GroupSetManagerServiceLogic.g;
            ((LocalMessageApi) readOnlyProperty.getValue(groupSetManagerServiceLogic, kPropertyArr[1])).regInsertCard2MsgListReq((C1716580uf7) ((GroupSetManagerServiceLogic) aObjectS171S0100000_34.l0).e.getValue());
            GroupSetManagerServiceLogic groupSetManagerServiceLogic2 = (GroupSetManagerServiceLogic) aObjectS171S0100000_34.l0;
            ((LocalMessageApi) groupSetManagerServiceLogic2.d.getValue(groupSetManagerServiceLogic2, kPropertyArr[1])).regInsertCard2MsgListReq((C1723470uqE) ((GroupSetManagerServiceLogic) aObjectS171S0100000_34.l0).f.getValue());
        }
    }

    public static final void onChanged$121(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String value;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C779100UaX.LIZ[chatRoomState.ordinal()] == 1) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = ((FormatBottomMsgPublishLogic) aObjectS171S0100000_34.l0).getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                value = chatRoomStateServiceLogic.e.getValue();
            } else {
                value = null;
            }
            if ("msg_publish".equals(value)) {
                ((FormatBottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(214));
                return;
            } else {
                ((FormatBottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(215));
                return;
            }
        }
        ((FormatBottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(216));
    }

    public static final void onChanged$123(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((C1706350uOc) aObjectS171S0100000_34.l0).getClass();
        if (obj != ChatRoomState.MULTI_CHOOSE && obj != ChatRoomState.REPORT) {
            C1706350uOc c1706350uOc = (C1706350uOc) aObjectS171S0100000_34.l0;
            if (c1706350uOc.f != null) {
                View view = c1706350uOc.k;
                if (view != null) {
                    view.setVisibility(0);
                }
                LottieAnimationView lottieAnimationView = ((C1706350uOc) aObjectS171S0100000_34.l0).l;
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                    return;
                }
                return;
            }
            return;
        }
        View view2 = ((C1706350uOc) aObjectS171S0100000_34.l0).k;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = ((C1706350uOc) aObjectS171S0100000_34.l0).l;
        if (lottieAnimationView2 == null) {
            return;
        }
        lottieAnimationView2.pauseAnimation();
    }

    public static final void onChanged$127(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1712990uZK c1712990uZK = (C1712990uZK) obj;
        if (C1748690vUu.LIZIZ(c1712990uZK.LIZIZ())) {
            ConsultTrayLogic consultTrayLogic = (ConsultTrayLogic) aObjectS171S0100000_34.l0;
            List<C2166608Ub> listLIZIZ = c1712990uZK.LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = new ArrayList<>();
            }
            consultTrayLogic.phraseList = listLIZIZ;
            boolean zCanShow = ((ConsultTrayLogic) aObjectS171S0100000_34.l0).canShow();
            if (zCanShow) {
                ConsultTrayLogic consultTrayLogic2 = (ConsultTrayLogic) aObjectS171S0100000_34.l0;
                if (!consultTrayLogic2.hasShown) {
                    consultTrayLogic2.hasShown = true;
                    C1713430ua2.LIZIZ("short_terms", consultTrayLogic2.sessionInfo);
                }
            }
            ConsultTrayLogic consultTrayLogic3 = (ConsultTrayLogic) aObjectS171S0100000_34.l0;
            consultTrayLogic3.setState(new ALambdaS102S0110000_34(consultTrayLogic3, zCanShow, 11));
        }
    }

    public static final void onChanged$129(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DmtStatusView dmtStatusView = (DmtStatusView) ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.y0f);
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
            }
            View view_$_findCachedViewById = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vq4);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.y0f);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view_$_findCachedViewById3 = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vq4);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(0);
    }

    public static final void onChanged$130(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DmtStatusView dmtStatusView = (DmtStatusView) ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.y0f);
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            View view_$_findCachedViewById = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vq4);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.y0f);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view_$_findCachedViewById3 = ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vq4);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(0);
    }

    public static final void onChanged$133(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null) {
            int i = C779170Uae.LIZ[chatRoomState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                        String conversationId = ((SinglePetElfLogic) aObjectS171S0100000_34.l0).c.getConversationId();
                        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((SinglePetElfLogic) aObjectS171S0100000_34.l0, 888);
                        streakDataFinder.getClass();
                        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
                        return;
                    }
                } else {
                    ((SinglePetElfLogic) aObjectS171S0100000_34.l0).b.LJFF(FloatingViewState.State.HIDE, null, "进入举报模式");
                    return;
                }
            } else {
                ((SinglePetElfLogic) aObjectS171S0100000_34.l0).b.LJFF(FloatingViewState.State.HIDE, null, "进入多选模式");
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$33(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Integer num;
        String string;
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        if (enterChatResponse != null && (num = enterChatResponse.f) != null && num.intValue() == 1) {
            String conversationId = ((InputDrawerUI) aObjectS171S0100000_34.l0).mSessionInfo.getConversationId();
            if (conversationId != null) {
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
                C1718600uiN c1718600uiNLJJLJ = enterChatResponse.LJJLJ();
                if (c1718600uiNLJJLJ == null || (string = Integer.valueOf(c1718600uiNLJJLJ.LIZ()).toString()) == null) {
                    string = "";
                }
                conversationModelImplLIZ.LJIJI("input_style", string);
            }
            C1718600uiN c1718600uiNLJJLJ2 = enterChatResponse.LJJLJ();
            if (c1718600uiNLJJLJ2 != null && c1718600uiNLJJLJ2.LIZ() == InputMenuStyle.SHOW_INPUT_NOT_EMOJI_VOICE.getStyle()) {
                ((InputDrawerUI) aObjectS171S0100000_34.l0).prioritySetLineCheck();
            }
        }
    }

    public static final void onChanged$46(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String value;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C779090UaW.LIZ[chatRoomState.ordinal()] == 1) {
            ChatRoomStateServiceLogic chatRoomStateServiceLogic = ((BottomMsgPublishLogic) aObjectS171S0100000_34.l0).getChatRoomStateServiceLogic();
            if (chatRoomStateServiceLogic != null) {
                value = chatRoomStateServiceLogic.e.getValue();
            } else {
                value = null;
            }
            if ("msg_publish".equals(value)) {
                ((BottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(92));
                return;
            } else {
                ((BottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(93));
                return;
            }
        }
        ((BottomMsgPublishLogic) aObjectS171S0100000_34.l0).setState(AFLambdaS392S0000000_34.get$arr$(94));
    }

    public static final void onChanged$48(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        List<MediaModel> list = (List) obj;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(((AlbumQuickSendLogic) aObjectS171S0100000_34.l0).params.LIZ.getChatType()))) {
            ((AlbumQuickSendLogic) aObjectS171S0100000_34.l0).liveDataSelectedImage.setValue(list);
        } else {
            ((AlbumQuickSendLogic) aObjectS171S0100000_34.l0).getInputApi().setSelectedImage(list);
        }
        AlbumQuickSendLogic albumQuickSendLogic = (AlbumQuickSendLogic) aObjectS171S0100000_34.l0;
        if (!albumQuickSendLogic.closing) {
            albumQuickSendLogic.lastSelectImageList.clear();
            List<String> list2 = ((AlbumQuickSendLogic) aObjectS171S0100000_34.l0).lastSelectImageList;
            Intrinsics.checkNotNull(list);
            AlbumQuickSendLogic albumQuickSendLogic2 = (AlbumQuickSendLogic) aObjectS171S0100000_34.l0;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String mediaFilePath = albumQuickSendLogic2.getMediaFilePath((MediaModel) it.next());
                if (mediaFilePath != null) {
                    arrayList.add(mediaFilePath);
                }
            }
            list2.addAll(arrayList);
        }
    }

    public static final void onChanged$52(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String conversationId;
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        Conversation conversation = c1710510uVK.LIZ;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, ((StrangerBarLogic) aObjectS171S0100000_34.l0).mSessionInfo.getConversationId())) {
            if (!Intrinsics.areEqual(Boolean.valueOf(C1719030uj4.LIZJ(c1710510uVK.LIZ, ((StrangerBarLogic) aObjectS171S0100000_34.l0).mSessionInfo)), ((StrangerBarLogic) aObjectS171S0100000_34.l0).getStrangerBarData().getValue())) {
                if (!C198300io.LIZ) {
                    ((StrangerBarLogic) aObjectS171S0100000_34.l0).getStrangerBarData().setValue(Boolean.valueOf(C1719030uj4.LIZJ(c1710510uVK.LIZ, ((StrangerBarLogic) aObjectS171S0100000_34.l0).mSessionInfo)));
                }
                ((StrangerBarLogic) aObjectS171S0100000_34.l0).show();
            }
            StrangerBarLogic strangerBarLogic = (StrangerBarLogic) aObjectS171S0100000_34.l0;
            Observer<C1710510uVK> observer = strangerBarLogic.conversationUpdateLiveData;
            if (observer != null) {
                strangerBarLogic.getConversationInfoServiceLogic().h.removeObserver(observer);
            }
        }
    }

    public static final void onChanged$53(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String uid;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        FollowStatus followStatus = (FollowStatus) obj;
        SessionInfo sessionInfo = ((StrangerBarLogic) aObjectS171S0100000_34.l0).mSessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, followStatus.getUserId())) {
            StrangerBarLogic strangerBarLogic = (StrangerBarLogic) aObjectS171S0100000_34.l0;
            Intrinsics.checkNotNull(followStatus);
            if (strangerBarLogic.checkFollowStatus(followStatus) && Intrinsics.areEqual(((StrangerBarLogic) aObjectS171S0100000_34.l0).getStrangerBarData().getValue(), Boolean.TRUE)) {
                ((StrangerBarLogic) aObjectS171S0100000_34.l0).setUIShowOrHide(false);
                Conversation conversation = ((StrangerBarLogic) aObjectS171S0100000_34.l0).mConversation;
                if (conversation != null) {
                    ConversationExtKt.LLLIIII(conversation, "has_accepted_opposite_message", ProfileManager.VERSION, null);
                }
            }
        }
    }

    public static final void onChanged$54(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1721220umb c1721220umb;
        C1721220umb c1721220umb2;
        C1721220umb c1721220umb3;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        AbstractC1721230umc value = ((TitleLogical) aObjectS171S0100000_34.l0).getTitleScene().getValue();
        MutableStateFlow<AbstractC1721230umc> titleScene = ((TitleLogical) aObjectS171S0100000_34.l0).getTitleScene();
        if (chatRoomState != null) {
            int i = C779180Uaf.LIZ[chatRoomState.ordinal()];
            boolean z = false;
            boolean z2 = true;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        value = C1721240umd.LIZ;
                    }
                } else {
                    if ((value instanceof C1721220umb) && (c1721220umb3 = (C1721220umb) value) != null && c1721220umb3.LIZ) {
                        z = true;
                    }
                    c1721220umb = new C1721220umb(z, true);
                }
            } else {
                if (!(value instanceof C1721220umb) || (c1721220umb2 = (C1721220umb) value) == null || !c1721220umb2.LIZ) {
                    z2 = false;
                }
                c1721220umb = new C1721220umb(z2, false);
            }
            value = c1721220umb;
        }
        titleScene.setValue(value);
    }

    public static final void onChanged$6(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        List<C1750220vXN> listLJJLIIJ;
        Object next;
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        if (enterChatResponse != null && (listLJJLIIJ = enterChatResponse.LJJLIIJ()) != null) {
            Iterator<T> it = listLJJLIIJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1750220vXN) next).LJ() == GeneralFloatingBarType.IM_TO_PIGEON.getType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1750220vXN c1750220vXN = (C1750220vXN) next;
            if (c1750220vXN != null) {
                PigeonGuideTopBarLogic pigeonGuideTopBarLogic = (PigeonGuideTopBarLogic) aObjectS171S0100000_34.l0;
                if (pigeonGuideTopBarLogic.canShow()) {
                    pigeonGuideTopBarLogic.setState(new ALambdaS918S0100000_34(c1750220vXN, 133)).LIZ(new ALambdaS971S0100000_34(pigeonGuideTopBarLogic, 11));
                }
            }
        }
    }

    public static final void onChanged$64(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        GroupMemberTagComponent groupMemberTagComponent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsCell/FindBug, onChanged, currentMessage = ");
        sb.append(((TagsCellLogic) aObjectS171S0100000_34.l0).getCurrentMessage().getMsgId());
        IMLog.i(StringBuilderCache.release(sb));
        ((TagsCellLogic) aObjectS171S0100000_34.l0).getMemberThenSetState("onChanged");
        GroupConversationQueryServiceLogic conversationQuery = ((TagsCellLogic) aObjectS171S0100000_34.l0).getConversationQuery();
        if (conversationQuery != null) {
            conversationQuery.c.removeObserver(aObjectS171S0100000_34);
        }
        C1719280ujT c1719280ujT = ((TagsCellLogic) aObjectS171S0100000_34.l0).groupMemberTagComponent;
        if (c1719280ujT != null && (groupMemberTagComponent = (GroupMemberTagComponent) c1719280ujT.LJIILJJIL(GroupMemberTagComponent.class)) != null) {
            TagsCellLogic listener = (TagsCellLogic) aObjectS171S0100000_34.l0;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) groupMemberTagComponent.x).add(listener);
        }
    }

    public static final void onChanged$65(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String uuid;
        boolean z;
        Message curMessage;
        List<Message> messageList;
        Message message;
        ListLogicApi chatListLogicApi = ((AITextStreamCellUI) aObjectS171S0100000_34.l0).getChatListLogicApi();
        String uuid2 = null;
        if (chatListLogicApi != null && (messageList = chatListLogicApi.getMessageList()) != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messageList)) != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        Message curMessage2 = ((AITextStreamCellUI) aObjectS171S0100000_34.l0).getCurMessage();
        if (curMessage2 != null) {
            uuid2 = curMessage2.getUuid();
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, uuid2);
        AITextStreamCellUI aITextStreamCellUI = (AITextStreamCellUI) aObjectS171S0100000_34.l0;
        ChatRoomState chatRoomState = ChatRoomState.NORMAL;
        if (obj == chatRoomState) {
            z = true;
        } else {
            z = false;
        }
        aITextStreamCellUI.isChatRoomStateNormal = z;
        if (obj != chatRoomState && (curMessage = aITextStreamCellUI.getCurMessage()) != null && !C1708980uSr.LJIIJ(curMessage) && zAreEqual) {
            ((AITextStreamCellUI) aObjectS171S0100000_34.l0).tryInterruptStream();
        }
    }

    public static final void onChanged$66(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String conversationId;
        View contentView;
        C960210azA c960210azALJLLJ = ((InfoOtherResponse) obj).LJLLJ();
        if (c960210azALJLLJ != null && Intrinsics.areEqual(c960210azALJLLJ.LIZ(), Boolean.TRUE) && C1754050vdY.LJ().LIZ.getInt("key_prompt_create_group_times", 0) < 5) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            SessionInfo mSessionInfo = ((JoinFansGroupCellUI) aObjectS171S0100000_34.l0).getMSessionInfo();
            if (mSessionInfo != null) {
                conversationId = mSessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            if (!c1754050vdYLJ.LJJIL(conversationId) && (contentView = ((JoinFansGroupCellUI) aObjectS171S0100000_34.l0).getMHolderContext().getContentView()) != null) {
                contentView.setVisibility(8);
            }
        }
    }

    public static final void onChanged$71(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Animatable animatable;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            AnimatedDrawable2 animatedDrawable2 = ((GifCellUI) aObjectS171S0100000_34.l0).randomAnimateCallback.b;
            if (animatedDrawable2 != null && animatedDrawable2.isRunning()) {
                return;
            }
            RemoteImageView remoteImageView = ((GifCellUI) aObjectS171S0100000_34.l0).pictureIv;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
                remoteImageView = null;
            }
            DraweeController controller = remoteImageView.getController();
            if (controller == null || (animatable = controller.getAnimatable()) == null || !(animatable instanceof AnimatedDrawable2)) {
                return;
            }
            if (bool.booleanValue()) {
                ((AnimatedDrawable2) animatable).pause();
            } else {
                ((AnimatedDrawable2) animatable).start();
            }
        }
    }

    public static final void onChanged$77(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ((C1706320uOZ) aObjectS171S0100000_34.l0).getClass();
        if (obj != ChatRoomState.MULTI_CHOOSE && obj != ChatRoomState.REPORT) {
            C1706320uOZ c1706320uOZ = (C1706320uOZ) aObjectS171S0100000_34.l0;
            if (c1706320uOZ.f != null) {
                View view = c1706320uOZ.k;
                if (view != null) {
                    view.setVisibility(0);
                }
                LottieAnimationView lottieAnimationView = ((C1706320uOZ) aObjectS171S0100000_34.l0).l;
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                    return;
                }
                return;
            }
            return;
        }
        View view2 = ((C1706320uOZ) aObjectS171S0100000_34.l0).k;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = ((C1706320uOZ) aObjectS171S0100000_34.l0).l;
        if (lottieAnimationView2 == null) {
            return;
        }
        lottieAnimationView2.pauseAnimation();
    }

    public static final void onChanged$78(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String uuid;
        boolean z;
        Message message;
        List<Message> messageList;
        Message message2;
        ListLogicApi listLogicApi = ((AITextStreamViewHolder) aObjectS171S0100000_34.l0).L0;
        String uuid2 = null;
        if (listLogicApi != null && (messageList = listLogicApi.getMessageList()) != null && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messageList)) != null) {
            uuid = message2.getUuid();
        } else {
            uuid = null;
        }
        Message message3 = ((AITextStreamViewHolder) aObjectS171S0100000_34.l0).Y4;
        if (message3 != null) {
            uuid2 = message3.getUuid();
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, uuid2);
        AITextStreamViewHolder aITextStreamViewHolder = (AITextStreamViewHolder) aObjectS171S0100000_34.l0;
        ChatRoomState chatRoomState = ChatRoomState.NORMAL;
        if (obj == chatRoomState) {
            z = true;
        } else {
            z = false;
        }
        aITextStreamViewHolder.b5 = z;
        if (obj != chatRoomState && (message = aITextStreamViewHolder.Y4) != null && !C1708980uSr.LJIIJ(message) && zAreEqual) {
            ((AITextStreamViewHolder) aObjectS171S0100000_34.l0).w4();
        }
    }

    public static final void onChanged$84(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String conversationId;
        ContentViewContainer contentViewContainer;
        View view;
        C960210azA c960210azALJLLJ = ((InfoOtherResponse) obj).LJLLJ();
        if (c960210azALJLLJ != null && Intrinsics.areEqual(c960210azALJLLJ.LIZ(), Boolean.TRUE) && C1754050vdY.LJ().LIZ.getInt("key_prompt_create_group_times", 0) < 5) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            SessionInfo sessionInfo = ((C1723240upr) aObjectS171S0100000_34.l0).n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            if (!c1754050vdYLJ.LJJIL(conversationId) && (contentViewContainer = ((C1723240upr) aObjectS171S0100000_34.l0).x) != null && (view = contentViewContainer.LIZ) != null) {
                view.setVisibility(8);
            }
        }
    }

    public static final void onChanged$89(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        UrgeLeaveContent urgeLeaveContent;
        T t2 = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).v2;
        if (t2 != 0 && t2.LIZIZ()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
            return;
        }
        UrgeMergedViewHolder urgeMergedViewHolder = (UrgeMergedViewHolder) aObjectS171S0100000_34.l0;
        UrgeInfoViewModel urgeInfoViewModel = urgeMergedViewHolder.Q4;
        if (urgeInfoViewModel != null) {
            BaseContent baseContent = urgeMergedViewHolder.C1;
            String urgeCycleId = null;
            if ((baseContent instanceof UrgeLeaveContent) && (urgeLeaveContent = (UrgeLeaveContent) baseContent) != null) {
                urgeCycleId = urgeLeaveContent.getUrgeCycleId();
            }
            if (urgeInfoViewModel.cl1(urgeCycleId)) {
                ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).p4();
                return;
            }
        }
        ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
    }

    public static final void onChanged$93(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Long l = (Long) obj;
        GroupChatPanelApiAdapter groupChatPanelApiAdapter = ((CouponComponent) aObjectS171S0100000_34.l0).h;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        GroupSessionInfo groupSessionInfo = ((CouponComponent) aObjectS171S0100000_34.l0).g;
        groupChatPanelApiAdapter.getClass();
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        if (jLongValue > 0) {
            String conversationId = groupSessionInfo.getConversationId();
            String groupType = groupSessionInfo.getGroupType();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJIJJLI(jLongValue, "coupon_cnt");
            c1849320y7D.LJJIFFI("group_type", groupType);
            C1866710yZG.LJFF("chat_coupon_bar_show", c1849320y7D.builder());
        }
    }

    public static final void onChanged$109(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UrgeInfoViewModel urgeInfoViewModel = (UrgeInfoViewModel) aObjectS171S0100000_34.l0;
        urgeInfoViewModel.getClass();
        C1716290uee configNew = ConversationExtKt.LJLJJI(it);
        String value = urgeInfoViewModel.bl1().getValue();
        if (value == null) {
            value = "";
        }
        C1716290uee c1716290uee = urgeInfoViewModel.q;
        if (c1716290uee == null) {
            urgeInfoViewModel.q = configNew;
        } else {
            Intrinsics.checkNotNullParameter(configNew, "configNew");
            int i = configNew.LIZ;
            if (i != -1) {
                c1716290uee.LIZ = i;
            }
            c1716290uee.LIZIZ = configNew.LIZIZ;
        }
        String str = configNew.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUrgeIdIfNeed idNewest ");
        sb.append(str);
        sb.append(" currentUrgeId ");
        sb.append(value);
        sb.append("  groupId ");
        sb.append(urgeInfoViewModel.p);
        sb.append(" config is ");
        sb.append(configNew);
        IMLog.i("UrgeInfoViewModel", StringBuilderCache.release(sb));
        if (str.length() == 0 && value.length() == 0) {
            return;
        }
        if (str.length() == 0 && value.length() > 0) {
            urgeInfoViewModel.bl1().postValue("");
        } else if (str.length() > 0 && value.length() == 0) {
            urgeInfoViewModel.bl1().postValue(str);
            String conversationId = urgeInfoViewModel.p;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1754620veT.LIZ(conversationId).LJIJ("a:s_last_show_hint_urge_id", str, null, true);
        } else {
            if (Intrinsics.areEqual(str, value)) {
                return;
            }
            IMLog.e("UrgeInfoViewModel", "idNewest and currentUrgeId both not empty");
            urgeInfoViewModel.bl1().postValue(str);
        }
        C1719490ujo c1719490ujo = urgeInfoViewModel.b;
        if (c1719490ujo == null) {
            return;
        }
        c1719490ujo.LJII = true;
        c1719490ujo.LIZIZ();
    }

    public static final void onChanged$111(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        C1714770ucC c1714770ucC;
        List list = (List) obj;
        AwemePreloadHandler awemePreloadHandler = (AwemePreloadHandler) ((ShareMergeFragment) aObjectS171S0100000_34.l0).g.getValue();
        if (awemePreloadHandler != null && (c1714770ucC = awemePreloadHandler.LIZ) != null) {
            Intrinsics.checkNotNull(list);
            c1714770ucC.onQueryMessage(CollectionsKt___CollectionsKt.toMutableList((Collection) list), 0, "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe add msg ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        if (((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().isEmpty()) {
            InterfaceC557060LmH.LIZ.getClass();
            C0MPA.LIZ();
            Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
            messageBuild.setMsgType(-3);
            messageBuild.setContent(FormatExtensionKtKt.toJSONString(new BaseContent()));
            messageBuild.setUuid(UUID.randomUUID().toString());
            messageBuild.setConversationId("");
            ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().LJIIJ(0, CollectionsKt__CollectionsJVMKt.listOf(messageBuild));
        }
        AdapterController<Message> adapterControllerUV = ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV();
        List<? extends Message> listReversed = CollectionsKt___CollectionsKt.reversed(list);
        if (listReversed == null) {
            listReversed = CollectionsKt__CollectionsKt.emptyList();
        }
        adapterControllerUV.LJIIJ(1, listReversed);
        ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().LIZ("share_merge", -1, null);
    }

    public static final void onChanged$112(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        ReferenceInfo referenceInfo;
        Message message = (Message) obj;
        AdapterController<Message> adapterControllerUV = ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV();
        Intrinsics.checkNotNull(message);
        int iLJIJJ = adapterControllerUV.LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY);
        if (iLJIJJ < 0) {
            Iterator<T> it = ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i2 = i + 1;
                Message message2 = (Message) it.next();
                if (message2 != null && (referenceInfo = message2.getReferenceInfo()) != null) {
                    Long l = referenceInfo.referenced_message_id;
                    long msgId = message.getMsgId();
                    if (l != null && l.longValue() == msgId) {
                        Map<String, String> localExt = message2.getLocalExt();
                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                        localExt.put("l:aweme_state", message.getLocalExt().get("l:aweme_state"));
                        iLJIJJ = i;
                        break;
                    }
                }
                i = i2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe updateMsg ");
        sb.append(iLJIJJ);
        IMLog.i(StringBuilderCache.release(sb));
        if (iLJIJJ >= 0) {
            try {
                ((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().LJIIJJI(((ShareMergeFragment) aObjectS171S0100000_34.l0).uV().LIZJ(iLJIJJ), "update");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeFragment$observe$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    public static final void onChanged$113(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe statue ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -794817290) {
                if (iHashCode != 96784904) {
                    if (iHashCode == 336650556 && str.equals("loading")) {
                        ShareMergeFragment shareMergeFragment = (ShareMergeFragment) aObjectS171S0100000_34.l0;
                        if (shareMergeFragment.wV().e) {
                            DmtStatusView dmtStatusView = shareMergeFragment.d;
                            if (dmtStatusView != null) {
                                dmtStatusView.showLoading();
                                return;
                            }
                            return;
                        }
                        shareMergeFragment.h.setValue(0);
                        return;
                    }
                    return;
                }
                if (!str.equals("error")) {
                    return;
                }
                ShareMergeFragment shareMergeFragment2 = (ShareMergeFragment) aObjectS171S0100000_34.l0;
                if (shareMergeFragment2.wV().e) {
                    DmtStatusView dmtStatusView2 = shareMergeFragment2.d;
                    if (dmtStatusView2 == null) {
                        return;
                    }
                    dmtStatusView2.showError();
                    return;
                }
                shareMergeFragment2.h.setValue(2);
                return;
            }
            if (!str.equals("loading_finish")) {
                return;
            }
            DmtStatusView dmtStatusView3 = ((ShareMergeFragment) aObjectS171S0100000_34.l0).d;
            if (dmtStatusView3 != null) {
                dmtStatusView3.reset();
            }
            ((ShareMergeFragment) aObjectS171S0100000_34.l0).h.setValue(-1);
            if (((ShareMergeFragment) aObjectS171S0100000_34.l0).wV().d) {
                return;
            }
            ShareMergeFragment shareMergeFragment3 = (ShareMergeFragment) aObjectS171S0100000_34.l0;
            if (shareMergeFragment3.wV().e) {
                DmtStatusView dmtStatusView4 = shareMergeFragment3.d;
                if (dmtStatusView4 == null) {
                    return;
                }
                dmtStatusView4.showEmpty();
                return;
            }
            shareMergeFragment3.h.setValue(1);
        }
    }

    public static final void onChanged$128(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        DmtTextView titleTextView;
        DmtTextView titleTextView2;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().e.setValue(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().j);
            ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().f.setValue(Integer.valueOf(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().l));
            ImTextTitleBar imTextTitleBar = (ImTextTitleBar) ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vv7);
            if (imTextTitleBar != null && (titleTextView2 = imTextTitleBar.getTitleTextView()) != null) {
                titleTextView2.setText(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).getString(R.string.__res_0x7f114b22));
                return;
            }
            return;
        }
        ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().e.setValue(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().i);
        ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().f.setValue(Integer.valueOf(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).zV().k));
        ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) ((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0)._$_findCachedViewById(R.id.vv7);
        if (imTextTitleBar2 == null || (titleTextView = imTextTitleBar2.getTitleTextView()) == null) {
            return;
        }
        titleTextView.setText(((FansGroupBadMembersManageFragmentOld) aObjectS171S0100000_34.l0).getString(R.string.__res_0x7f114297));
    }

    public static final void onChanged$20(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (obj != ChatRoomState.NORMAL) {
            if (!((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().canScrollVertically(1)) {
                ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setClipToPadding(false);
                int paddingLeft = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingLeft();
                int paddingRight = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingRight();
                ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setPadding(paddingLeft, ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingTop(), paddingRight, (int) UExKt.dp(44));
                return;
            }
            return;
        }
        ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setClipToPadding(true);
        int paddingLeft2 = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingLeft();
        int paddingRight2 = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingRight();
        ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setPadding(paddingLeft2, ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingTop(), paddingRight2, 0);
    }

    public static final void onChanged$21(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        if (obj != ChatRoomState.NORMAL) {
            if (!((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().canScrollVertically(1)) {
                ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setClipToPadding(false);
                int paddingLeft = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingLeft();
                int paddingRight = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingRight();
                ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setPadding(paddingLeft, ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingTop(), paddingRight, (int) UExKt.dp(44));
                return;
            }
            return;
        }
        ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setClipToPadding(true);
        int paddingLeft2 = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingLeft();
        int paddingRight2 = ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingRight();
        ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().setPadding(paddingLeft2, ((ChatListUI) aObjectS171S0100000_34.l0).getMRecyclerView().getPaddingTop(), paddingRight2, 0);
    }

    public static final void onChanged$40(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Integer num;
        C1718600uiN c1718600uiNLJJLJ;
        Integer numValueOf;
        C1718600uiN c1718600uiNLJJLJ2;
        int iLIZ;
        int iLIZ2;
        C1718600uiN c1718600uiNLJJLJ3;
        C1718600uiN c1718600uiNLJJLJ4;
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        if (enterChatResponse != null && (num = enterChatResponse.f) != null && num.intValue() == 1 && (c1718600uiNLJJLJ = enterChatResponse.LJJLJ()) != null && c1718600uiNLJJLJ.LIZ() >= 2) {
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().hasRecordedConvMenuStatus(((InputMenuUI) aObjectS171S0100000_34.l0).sessionInfo.getConversationId())) {
                if (enterChatResponse != null && (c1718600uiNLJJLJ4 = enterChatResponse.LJJLJ()) != null) {
                    iLIZ = c1718600uiNLJJLJ4.LIZ();
                } else {
                    iLIZ = 0;
                }
                if (iLIZ != InputMenuStyle.SHOW_INPUT_NOT_USE_MENU.getStyle()) {
                    if (enterChatResponse != null && (c1718600uiNLJJLJ3 = enterChatResponse.LJJLJ()) != null) {
                        iLIZ2 = c1718600uiNLJJLJ3.LIZ();
                    } else {
                        iLIZ2 = 0;
                    }
                    if (iLIZ2 != InputMenuStyle.SHOW_INPUT_NOT_EMOJI_VOICE.getStyle()) {
                        return;
                    }
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MENU;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inputStyle=");
            List<ServiceComponentSingleConf> listLIZLLL = null;
            if (enterChatResponse != null && (c1718600uiNLJJLJ2 = enterChatResponse.LJJLJ()) != null) {
                numValueOf = Integer.valueOf(c1718600uiNLJJLJ2.LIZ());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" refresh menuView");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InputMenuUI inputMenuUI = (InputMenuUI) aObjectS171S0100000_34.l0;
            ServiceComponentConf value = inputMenuUI.menuNewData.getValue();
            if (value != null) {
                listLIZLLL = value.LIZLLL();
            }
            inputMenuUI.updateMenuPanel(listLIZLLL);
        }
    }

    public static final void onChanged$44(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        Long lValueOf;
        String secUid;
        String secUid2;
        IMUser fromUser = ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).g.getFromUser();
        boolean z2 = true;
        if (fromUser != null && fromUser.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            IMUser fromUser2 = ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).g.getFromUser();
            if (fromUser2 != null && (secUid2 = fromUser2.getSecUid()) != null) {
                str = secUid2;
            }
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(str);
            if (lLJIIJ != null) {
                long jLongValue = lLJIIJ.longValue();
                if (jLongValue >= 0) {
                    ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).LJIJ().updateTitleActiveStatus(Long.valueOf(jLongValue), false);
                    return;
                }
                return;
            }
            return;
        }
        IMUser fromUser3 = ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).g.getFromUser();
        if (fromUser3 == null || !fromUser3.isBlocked()) {
            z2 = false;
        }
        if (z2) {
            ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).LJIJ().updateTitleActiveStatus(null, false);
            return;
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        IMUser fromUser4 = ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).g.getFromUser();
        if (fromUser4 != null && (secUid = fromUser4.getSecUid()) != null) {
            str = secUid;
        }
        if (!UserActiveStatusManager.LJIILIIL().LIZIZ()) {
            return;
        }
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = UserActiveStatusManager.LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        C1853550yE2 c1853550yE2 = (C1853550yE2) ((ConcurrentHashMap) userActiveStatusRepositoryLJIIZILJ.LIZLLL.getValue()).get(str);
        if (c1853550yE2 == null || (lValueOf = Long.valueOf(c1853550yE2.LIZ)) == null) {
            return;
        }
        long jLongValue2 = lValueOf.longValue();
        if (jLongValue2 < 0) {
            return;
        }
        ((SingleUserActiveServiceLogic) aObjectS171S0100000_34.l0).LJIJ().updateTitleActiveStatus(Long.valueOf(jLongValue2), false);
    }

    public static final void onChanged$87(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        Long l = (Long) obj;
        T t2 = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).v2;
        if (t2 != 0 && t2.LIZIZ()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
            return;
        }
        if (((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).Z2().getCreatedAt() < l.longValue()) {
            ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).o4();
            return;
        }
        if (((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).Z2().getCreatedAt() <= l.longValue() && l.longValue() != 0) {
            return;
        }
        String str = ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).M4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the currentTime is ");
        sb.append(((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).Z2().getCreatedAt());
        sb.append("  it ");
        sb.append(l);
        sb.append(' ');
        IMLog.i(str, StringBuilderCache.release(sb));
        ((UrgeMergedViewHolder) aObjectS171S0100000_34.l0).p4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$102(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        GroupChatComponent.GroupChatLiveDatas groupChatLiveDatas;
        LiveData liveData;
        Conversation conversation = (Conversation) obj;
        if (!((GroupOldComponentServiceLogic) aObjectS171S0100000_34.l0).l) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJIIZ(conversation)) {
                GroupOldComponentServiceLogic groupOldComponentServiceLogic = (GroupOldComponentServiceLogic) aObjectS171S0100000_34.l0;
                groupOldComponentServiceLogic.l = true;
                GroupChatComponent groupChatComponent = groupOldComponentServiceLogic.j;
                if (groupChatComponent != null) {
                    LocalMessageApi localMessageApi = (LocalMessageApi) groupOldComponentServiceLogic.k.getValue(groupOldComponentServiceLogic, GroupOldComponentServiceLogic.f10522m[4]);
                    C1719360ujb c1719360ujb = new C1719360ujb(localMessageApi);
                    if (conversation != null) {
                        GroupSessionInfo groupSessionInfo = null;
                        if (GroupConfigsManager.LJLIIIL(conversation)) {
                            GroupSessionInfo groupSessionInfo2 = groupChatComponent.i;
                            if (groupSessionInfo2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo2 = null;
                            }
                            if (groupSessionInfo2.getGroupRole() == GroupRole.OWNER.getValue()) {
                                GroupSessionInfo groupSessionInfo3 = groupChatComponent.i;
                                if (groupSessionInfo3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                    groupSessionInfo3 = null;
                                }
                                groupChatComponent.LJIIL(new C1717340ugL(groupSessionInfo3));
                            }
                        }
                        if (GroupConfigsManager.LJJLIIIJ(conversation)) {
                            GroupSessionInfo groupSessionInfo4 = groupChatComponent.i;
                            if (groupSessionInfo4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo4 = null;
                            }
                            groupChatComponent.LJIIL(new CouponComponent(groupSessionInfo4, groupChatComponent.h));
                        }
                        if (GroupConfigsManager.LJLJL(conversation)) {
                            GroupSessionInfo groupSessionInfo5 = groupChatComponent.i;
                            if (groupSessionInfo5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo5 = null;
                            }
                            groupChatComponent.LJIIL(new C1717310ugI(groupSessionInfo5));
                        }
                        if (GroupConfigsManager.LJJLI(conversation)) {
                            GroupSessionInfo groupSessionInfo6 = groupChatComponent.i;
                            if (groupSessionInfo6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo6 = null;
                            }
                            groupChatComponent.LJIIL(new CommodityShareComponent(groupSessionInfo6, groupChatComponent.h));
                        }
                        if (GroupConfigsManager.LJLJLLL(conversation)) {
                            GroupSessionInfo groupSessionInfo7 = groupChatComponent.i;
                            if (groupSessionInfo7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo7 = null;
                            }
                            groupChatComponent.LJIIL(new C1706800uPL(groupSessionInfo7));
                        }
                        GroupSessionInfo groupSessionInfo8 = groupChatComponent.i;
                        if (groupSessionInfo8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                            groupSessionInfo8 = null;
                        }
                        groupChatComponent.LJIIL(new GroupFirstInNoticeComponent(c1719360ujb, groupSessionInfo8.getConversationId()));
                        if (GroupConfigsManager.LJJLIIIJJIZ(conversation)) {
                            GroupSessionInfo groupSessionInfo9 = groupChatComponent.i;
                            if (groupSessionInfo9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                                groupSessionInfo9 = null;
                            }
                            groupChatComponent.LJIIL(new DiggInfoTransComponent(groupSessionInfo9));
                        }
                        if (!ConversationExtKt.LLJLLIL(conversation) && GroupConfigsManager.LLIILII(conversation)) {
                            String conversationId = conversation.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            groupChatComponent.LJIIL(new GroupMemberTagComponent(conversationId, groupChatComponent.h));
                        }
                        if (GroupConfigsManager.LJIILIIL(conversation)) {
                            String conversationId2 = conversation.getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                            groupChatComponent.LJIIL(new C1719860ukP(conversationId2));
                        }
                        if (GroupConfigsManager.LJLILLLLZI(conversation)) {
                            groupChatComponent.LJIIL(new C1719570ujw(conversation));
                        }
                        if (!ABTestShowGroupGreetingMessageOnBottomBar.LIZ()) {
                            GroupSessionInfo groupSessionInfo10 = groupChatComponent.i;
                            if (groupSessionInfo10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("groupSessionInfo");
                            } else {
                                groupSessionInfo = groupSessionInfo10;
                            }
                            C1716100ueL c1716100ueL = new C1716100ueL(groupSessionInfo, groupChatComponent.h, conversation);
                            if (localMessageApi != null) {
                                localMessageApi.regInsertCard2MsgListReq(c1716100ueL);
                            }
                            groupChatComponent.LJIIL(c1716100ueL);
                        }
                        groupChatComponent.LJIIL(new C1719330ujY());
                    }
                }
                GroupChatComponent groupChatComponent2 = ((GroupOldComponentServiceLogic) aObjectS171S0100000_34.l0).j;
                if (groupChatComponent2 != null && (groupChatLiveDatas = (GroupChatComponent.GroupChatLiveDatas) groupChatComponent2.LJIJ()) != null && (liveData = (LiveData) groupChatLiveDatas.LIZ.getValue()) != null) {
                    liveData.postValue(conversation);
                }
            }
        }
    }

    public static final void onChanged$99(AObjectS171S0100000_34 aObjectS171S0100000_34, Object obj) {
        boolean z;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        Map<String, String> localExt;
        String str5;
        boolean z2;
        String str6;
        Conversation conversation = (Conversation) obj;
        GroupChatBusinessServiceLogic groupChatBusinessServiceLogic = (GroupChatBusinessServiceLogic) aObjectS171S0100000_34.l0;
        if (!groupChatBusinessServiceLogic.j) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJIIZ(conversation)) {
                groupChatBusinessServiceLogic.j = true;
                groupChatBusinessServiceLogic.i.update(conversation);
                if (GroupConfigsManager.LLIIZ(conversation)) {
                    FragmentActivity fragmentActivity = groupChatBusinessServiceLogic.g;
                    Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    UrgeInfoViewModel urgeInfoViewModelLIZ = C1705480uND.LIZ(fragmentActivity);
                    C1719490ujo info = groupChatBusinessServiceLogic.LJIIZILJ();
                    urgeInfoViewModelLIZ.getClass();
                    Intrinsics.checkNotNullParameter(info, "info");
                    urgeInfoViewModelLIZ.b = info;
                    groupChatBusinessServiceLogic.LJIIZILJ().LJII = true;
                }
                String str7 = "";
                if (GroupConfigsManager.LJLJI(conversation)) {
                    List<Pair<Integer, String>> list = MileStoneViewModel.l;
                    FragmentActivity fragmentActivity2 = groupChatBusinessServiceLogic.g;
                    Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    MileStoneViewModel mileStoneViewModelLIZ = C1706680uP9.LIZ(fragmentActivity2);
                    if (groupChatBusinessServiceLogic.i.getGroupRole() == GroupRole.OWNER.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = -1;
                    if (conversation == null) {
                        mileStoneViewModelLIZ.getClass();
                    } else {
                        mileStoneViewModelLIZ.d = z;
                        int i3 = 4;
                        if (z) {
                            Iterator<T> it = MileStoneViewModel.l.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                if (mileStoneViewModelLIZ.b != i2) {
                                    break;
                                }
                                String str8 = (String) pair.getSecond();
                                int iIntValue = ((Number) pair.getFirst()).intValue();
                                if (str8.length() != 0 && (localExt = conversation.getLocalExt()) != null && (str5 = localExt.get(str8)) != null && str5.length() > 0) {
                                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                                    if (listSplit$default.size() >= i3) {
                                        int iLIZIZ = C522410KUa.LIZIZ(i2, (String) listSplit$default.get(1));
                                        long jLJ = C522410KUa.LJ((String) listSplit$default.get(3));
                                        if (C579210Mgu.LIZ(conversation, iLIZIZ, jLJ, "for_card")) {
                                            mileStoneViewModelLIZ.g = jLJ;
                                            mileStoneViewModelLIZ.b = iIntValue;
                                            String str9 = (String) listSplit$default.get(3);
                                            Map<String, String> localKV = conversation.getLocalKV();
                                            if (localKV != null && (str6 = localKV.get(str8)) != null) {
                                                long jLJ2 = C522410KUa.LJ(str6);
                                                if (jLJ2 == -1 || jLJ2 != C522410KUa.LJ(str9)) {
                                                    mileStoneViewModelLIZ.e = new Pair<>(str8, str9);
                                                    z2 = true;
                                                    mileStoneViewModelLIZ.c = z2;
                                                } else {
                                                    z2 = false;
                                                    mileStoneViewModelLIZ.c = z2;
                                                }
                                            } else {
                                                mileStoneViewModelLIZ.e = new Pair<>(str8, str9);
                                                z2 = true;
                                                mileStoneViewModelLIZ.c = z2;
                                            }
                                        }
                                        ConversationExtKt.LLLFZ(conversation, str8, "", null);
                                    }
                                }
                                i2 = -1;
                                i3 = 4;
                            }
                        } else {
                            Map<String, String> localExt2 = conversation.getLocalExt();
                            if (localExt2 != null) {
                                str = localExt2.get("a:s_milestone_hint_4_fans");
                            } else {
                                str = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("value is ");
                            sb.append(str);
                            IMLog.i(StringBuilderCache.release(sb));
                            if (str != null && str.length() > 0) {
                                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                                if (listSplit$default2.size() >= 3) {
                                    long jLJ3 = C522410KUa.LJ((String) listSplit$default2.get(2));
                                    if (Intrinsics.areEqual(listSplit$default2.get(0), "5")) {
                                        i = 1;
                                    } else if (Intrinsics.areEqual(listSplit$default2.get(0), "6")) {
                                        i = 2;
                                    } else if (Intrinsics.areEqual(listSplit$default2.get(0), "7")) {
                                        i = 3;
                                    } else if (Intrinsics.areEqual(listSplit$default2.get(0), "8")) {
                                        i = 4;
                                    } else if (Intrinsics.areEqual(listSplit$default2.get(0), GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                                        i = 5;
                                    } else {
                                        i = -1;
                                    }
                                    if (System.currentTimeMillis() < jLJ3 && i != -1) {
                                        mileStoneViewModelLIZ.g = jLJ3;
                                        mileStoneViewModelLIZ.b = i;
                                        Map<String, String> localKV2 = conversation.getLocalKV();
                                        if (localKV2 == null || (str2 = localKV2.get("a:s_milestone_hint_4_fans")) == null) {
                                            str2 = "";
                                        }
                                        boolean z3 = !Intrinsics.areEqual(str2, str);
                                        mileStoneViewModelLIZ.c = z3;
                                        if (z3) {
                                            mileStoneViewModelLIZ.e = new Pair<>("a:s_milestone_hint_4_fans", str);
                                        }
                                    }
                                }
                            }
                        }
                        int i4 = mileStoneViewModelLIZ.b;
                        if (i4 == 1) {
                            mileStoneViewModelLIZ.j = "host_birthday";
                        } else if (i4 == 2) {
                            mileStoneViewModelLIZ.j = "fans_cnt";
                        } else if (i4 == 3) {
                            mileStoneViewModelLIZ.j = "anchor_day";
                        } else if (i4 == 4) {
                            mileStoneViewModelLIZ.j = "excellent_author_indiv";
                        } else if (i4 == 5) {
                            mileStoneViewModelLIZ.j = "ecom_star_busi";
                        } else {
                            if (i4 != -1) {
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("the init info isGroupOwner ");
                            sb2.append(z);
                            sb2.append(" mileStoneType ");
                            sb2.append(mileStoneViewModelLIZ.b);
                            sb2.append(" isFirstEnter ");
                            sb2.append(mileStoneViewModelLIZ.c);
                            IMLog.i(StringBuilderCache.release(sb2));
                        }
                        Iterator<T> it2 = MileStoneViewModel.l.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Pair pair2 = (Pair) it2.next();
                                if (!mileStoneViewModelLIZ.i || !mileStoneViewModelLIZ.d) {
                                    str3 = "";
                                } else {
                                    str3 = (String) pair2.getSecond();
                                }
                                if (TextUtils.isEmpty(str3)) {
                                    break;
                                }
                                Map<String, String> localExt3 = conversation.getLocalExt();
                                if (localExt3 != null && (str4 = localExt3.get(str3)) != null && str4.length() > 0) {
                                    ConversationExtKt.LLLFZ(conversation, str3, "", null);
                                }
                                if (mileStoneViewModelLIZ.b == ((Number) pair2.getFirst()).intValue()) {
                                    mileStoneViewModelLIZ.i = true;
                                }
                            } else {
                                mileStoneViewModelLIZ.i = false;
                                break;
                            }
                        }
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("the init info isGroupOwner ");
                        sb22.append(z);
                        sb22.append(" mileStoneType ");
                        sb22.append(mileStoneViewModelLIZ.b);
                        sb22.append(" isFirstEnter ");
                        sb22.append(mileStoneViewModelLIZ.c);
                        IMLog.i(StringBuilderCache.release(sb22));
                    }
                    boolean z4 = mileStoneViewModelLIZ.c;
                    int i5 = mileStoneViewModelLIZ.b;
                    if (i5 != -1 && i5 != 1) {
                        if (z) {
                            groupChatBusinessServiceLogic.LJIIZILJ().LIZ(i5, groupChatBusinessServiceLogic.LJIILLIIL().e, groupChatBusinessServiceLogic.LJIILLIIL().f, z4);
                        } else if (z4) {
                            groupChatBusinessServiceLogic.LJIIZILJ().LIZ(i5, groupChatBusinessServiceLogic.LJIILLIIL().e, groupChatBusinessServiceLogic.LJIILLIIL().f, true);
                        }
                    }
                }
                if (GroupConfigsManager.LJJLIIJ(conversation)) {
                    FragmentActivity activity = groupChatBusinessServiceLogic.g;
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1753330vcO c1753330vcO = (C1753330vcO) C1727890uxM.LIZ(activity).get(C1753330vcO.class);
                    c1753330vcO.Yk1((LifecycleOwner) groupChatBusinessServiceLogic.getInjectionAware().get(LifecycleOwner.class, null), groupChatBusinessServiceLogic.i.getConversationId(), String.valueOf(groupChatBusinessServiceLogic.i.getGroupOwnerId()));
                    C1719490ujo c1719490ujoLJIIZILJ = groupChatBusinessServiceLogic.LJIIZILJ();
                    GroupNoticeIntensifyRequest groupNoticeIntensifyRequest = new GroupNoticeIntensifyRequest();
                    WebcastAnnouncementRequest webcastAnnouncementRequest = new WebcastAnnouncementRequest();
                    webcastAnnouncementRequest.setAnnouncementId(c1753330vcO.h.getAnnouncementId());
                    String content = c1753330vcO.h.getContent();
                    if (content != null) {
                        str7 = content;
                    }
                    webcastAnnouncementRequest.setContent(str7);
                    groupNoticeIntensifyRequest.setWebcastAnnouncementReq(webcastAnnouncementRequest);
                    c1719490ujoLJIIZILJ.getClass();
                    c1719490ujoLJIIZILJ.LJIIIZ = true;
                    c1719490ujoLJIIZILJ.LJIIJJI = groupNoticeIntensifyRequest;
                }
                C1719490ujo c1719490ujoLJIIZILJ2 = groupChatBusinessServiceLogic.LJIIZILJ();
                LifecycleOwner lifecycleOwner = (LifecycleOwner) groupChatBusinessServiceLogic.getInjectionAware().get(LifecycleOwner.class, null);
                AObjectS171S0100000_34 aObjectS171S0100000_342 = new AObjectS171S0100000_34(groupChatBusinessServiceLogic, 104);
                c1719490ujoLJIIZILJ2.getClass();
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                ((LiveData) c1719490ujoLJIIZILJ2.LJIIL.getValue()).observe(lifecycleOwner, aObjectS171S0100000_342);
                NoticeSessionUtilsKt.runOnMain(groupChatBusinessServiceLogic, new ALambdaS865S0100000_34(groupChatBusinessServiceLogic, 681));
            }
        }
    }
}
