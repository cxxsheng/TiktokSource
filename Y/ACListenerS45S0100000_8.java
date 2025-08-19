package Y;

import X.AbstractC1834280xix;
import X.C098S;
import X.C0FEA;
import X.C0FGW;
import X.C0FGX;
import X.C0FQC;
import X.C0FQE;
import X.C0FS4;
import X.C0FTY;
import X.C0FUG;
import X.C0FWZ;
import X.C0FX1;
import X.C0FXW;
import X.C0LKR;
import X.C0XNL;
import X.C1366290lY8;
import X.C1366310lYA;
import X.C1373505Ja;
import X.C1689430txK;
import X.C16ET;
import X.C1707580uQb;
import X.C1716960ufj;
import X.C1722940upN;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1754620veT;
import X.C1834580xjR;
import X.C1834680xjb;
import X.C1838840xqJ;
import X.C1839130xqm;
import X.C1839270xr0;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1858640yMF;
import X.C1866710yZG;
import X.C19391710n2;
import X.C20433414qf;
import X.C20456814uR;
import X.C20553215Nv;
import X.C290370BJo;
import X.C382390EsE;
import X.C390130FBg;
import X.C390150FBi;
import X.C390820FDx;
import X.C393710FPa;
import X.C394640FSp;
import X.C395720FWt;
import X.C396200FYp;
import X.C398070FcQ;
import X.C398680FdP;
import X.C576790Md0;
import X.C844120WxD;
import X.C855400XaJ;
import X.InterfaceC1754380ve5;
import X.InterfaceC1833140xh7;
import X.InterfaceC1838920xqR;
import X.InterfaceC1850430y90;
import X.InterfaceC2201231Ayk;
import X.InterfaceC2249731Cum;
import X.InterfaceC375700EhR;
import X.InterfaceC390170FBk;
import X.InterfaceC390660FDh;
import X.InterfaceC393770FPg;
import X.InterfaceC692890Qzs;
import X.ViewOnClickListenerC397130Fau;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import androidx.core.view.MotionEventCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.feed.foldfeed.FamiliarFoldFeedUIExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friend_video_share.feed.FriendVideoShareDetailFeedUIExtension;
import com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.NoticePopPanelPresenter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.NoticeXPopPanelPresenter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.OnlyCardPopPanelPresenter;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupShareUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleClearMsgBlock;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.view.GroupAnnouncementDialog;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerTitleBlock;
import com.ss.android.ugc.aweme.im.ecom.setting.AbHelpDeskJumpUrlSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting.ImGroupDissolveSettings;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupAgreementBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatMemberListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupClearMsgBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupEnterReviewBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupNumAndQrBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupQrBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupQrV2Block;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.PublicGroupInfoBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlockVM;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarDetailActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupChatProfileActivity2;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDesEditDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDetailSilentNewActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInviteAIDoubleListActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.SetGroupQuestionDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagCustomizedItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagSettingSelectItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagPickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.common.util.GroupDialogUtils;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishJumpInfoModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewActivity;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupDangerMemberFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.xr.CallingInviteFiendPureFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveSelectBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.VipSearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.search.SpecificMsgView;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsNew;
import com.ss.android.ugc.aweme.im.streak.chatsetting.ConsecutiveChatStreakIntroduceBlock;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakEntryNotAchieveSchemaSetting;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedUIExtension;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.PadMLFullScreenComponent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.HelpDeskInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteFragment;
import com.ss.android.ugc.aweme.tools.external.recentdelete.RecentDeleteMobUtils;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel.RecentDeleteViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xemoji.record.ui.XmojiFaceMainScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public class ACListenerS45S0100000_8 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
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
        }
    }

    public ACListenerS45S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$0(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$1(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$1(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$10(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$10(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$11(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$11(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$12(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$12(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$13(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$13(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$14(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$14(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$15(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$15(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$16(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$16(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$17(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$17(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$18(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$18(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$19(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$19(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$2(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$2(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$20(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$20(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$21(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$21(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$22(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$22(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$23(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$23(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$24(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$24(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$25(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$25(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$26(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$26(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$27(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$27(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$28(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$28(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$29(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$29(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$3(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$3(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$30(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$30(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$31(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$31(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$32(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$32(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$33(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$33(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$34(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$34(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$35(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$35(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$36(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$36(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$37(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$37(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$38(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$38(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$39(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$39(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$4(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$4(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$40(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$40(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$41(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$41(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$42(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$42(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$43(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$43(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$44(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$44(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$45(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$45(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$46(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$46(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$47(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$47(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$48(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$48(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$49(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$49(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$5(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$5(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$50(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$50(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$51(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$51(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$52(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$52(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$53(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$53(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$54(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$54(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$55(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$55(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$56(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$56(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$57(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$57(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$58(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$58(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$59(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$59(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$6(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$6(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$60(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$60(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$61(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$61(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$62(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$62(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$63(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$63(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$64(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$64(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$65(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$65(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$66(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$66(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$67(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$67(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$68(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$68(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$69(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$69(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$7(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$7(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$70(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$70(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$71(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$71(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$72(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$72(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$73(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$73(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$74(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$74(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$75(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$75(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$75(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$76(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$76(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$76(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$77(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$77(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$77(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$78(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$78(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$78(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$79(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$79(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$79(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$8(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$8(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$80(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$80(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$80(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$81(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$81(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$81(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$82(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$82(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$82(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$83(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$83(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$83(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$84(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$84(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$84(aCListenerS45S0100000_8, view);
        }
    }

    public static final void onClick$9(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS45S0100000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS45S0100000_8.class.getName());
            LIZ$9(aCListenerS45S0100000_8, view);
        }
    }

    public static void LIZ$1(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        boolean zIsSelected;
        NoteEditActionsPresenter noteEditActionsPresenter = (NoteEditActionsPresenter) aCListenerS45S0100000_8.l0;
        if (noteEditActionsPresenter.f7632t) {
            View view2 = noteEditActionsPresenter.s;
            if (view2 != null) {
                zIsSelected = view2.isSelected();
            } else {
                zIsSelected = true;
            }
            ((NoteEditActionsPresenter) aCListenerS45S0100000_8.l0).x0().kl1(!zIsSelected);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditActionsPresenter$initComponent$4", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditActionsPresenter$initComponent$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        ((NoticePopPanelPresenter) aCListenerS45S0100000_8.l0).LIZ.LIZJ().Zk1().setValue("click_negative_btn");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.NoticePopPanelPresenter$initSecondaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_NoticePopPanelPresenter$initSecondaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        ((NoticeXPopPanelPresenter) aCListenerS45S0100000_8.l0).LIZ.LIZJ().Zk1().setValue("click_negative_btn");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.NoticeXPopPanelPresenter$initSecondaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_NoticeXPopPanelPresenter$initSecondaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        OnlyCardPopPanelPresenter onlyCardPopPanelPresenter = (OnlyCardPopPanelPresenter) aCListenerS45S0100000_8.l0;
        if (onlyCardPopPanelPresenter.LIZJ) {
            ((OnlyCardPopPanelPresenter) aCListenerS45S0100000_8.l0).LIZJ(SubscribeStatus.SUB, "click_positive_btn");
        } else {
            onlyCardPopPanelPresenter.LIZ.LIZJ().Zk1().setValue("click_positive_btn");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.OnlyCardPopPanelPresenter$initPrimaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_OnlyCardPopPanelPresenter$initPrimaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        OnlyCardPopPanelPresenter onlyCardPopPanelPresenter = (OnlyCardPopPanelPresenter) aCListenerS45S0100000_8.l0;
        if (onlyCardPopPanelPresenter.LIZJ) {
            onlyCardPopPanelPresenter.LIZ.LIZJ().Zk1().setValue("click_negative_btn");
        } else {
            ((OnlyCardPopPanelPresenter) aCListenerS45S0100000_8.l0).LIZJ(SubscribeStatus.UN_SUB, "click_negative_btn");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.OnlyCardPopPanelPresenter$initSecondaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_OnlyCardPopPanelPresenter$initSecondaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        ((C0FUG) aCListenerS45S0100000_8.l0).LIZ.LIZJ().Zk1().setValue("click_negative_btn");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.log1.OnlyCardPopPanelLogic$initSecondaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_logic_OnlyCardPopPanelLogic$initSecondaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        new C396200FYp(((SingleClearMsgBlock) aCListenerS45S0100000_8.l0).f3733t, "click_cancel_clear").report();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.it.SingleClearMsgBlock$onBlockClick$dialog$2", "com_ss_android_ugc_aweme_im_business_chatprofilepage_item_SingleClearMsgBlock$onBlockClick$dialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        ((ViewContextComponent) aCListenerS45S0100000_8.l0).LJIILL().Fu0().LJIILIIL(RequestType.REFRESH, MapsKt__MapsKt.emptyMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.com3.arc.con5.ViewContextComponent$initDmtEmptyErrorView$1$4", "com_ss_android_ugc_aweme_detail_ultra_component_arch_context_ViewContextComponent$initDmtEmptyErrorView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        InterfaceC375700EhR interfaceC375700EhRLIZJ = ((C382390EsE) aCListenerS45S0100000_8.l0).a.LIZIZ.LIZJ();
        if (interfaceC375700EhRLIZJ != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC375700EhRLIZJ.LIZLLL(context);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.contactpicker.ContactPickerCheckAllViewHolder$1", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerCheckAllViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        new C396200FYp(((GroupClearMsgBlock) aCListenerS45S0100000_8.l0).f3733t, "click_cancel_clear").report();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupClearMsgBlock$onBlockClick$dialog$3", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupClearMsgBlock$onBlockClick$dialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        IDetailDataContext iDetailDataContextDataContext;
        IDetailFeedContext<PARAM> detailFeedContext = ((FamiliarFoldFeedUIExtension) aCListenerS45S0100000_8.l0).getDetailFeedContext();
        if (detailFeedContext != 0 && (iDetailDataContextDataContext = detailFeedContext.dataContext()) != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.foldfeed.FamiliarFoldFeedUIExtension$createErrorView$view$1$1", "com_ss_android_ugc_aweme_feed_foldfeed_FamiliarFoldFeedUIExtension$createErrorView$view$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        IDetailDataContext iDetailDataContextDataContext;
        IDetailFeedContext<PARAM> detailFeedContext = ((FriendVideoShareDetailFeedUIExtension) aCListenerS45S0100000_8.l0).getDetailFeedContext();
        if (detailFeedContext != 0 && (iDetailDataContextDataContext = detailFeedContext.dataContext()) != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.friend_video_share.f.FriendVideoShareDetailFeedUIExtension$createEmptyView$view$1$1", "com_ss_android_ugc_aweme_friend_video_share_feed_FriendVideoShareDetailFeedUIExtension$createEmptyView$view$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        C0FS4 c0fs4;
        CallingInviteFiendPureFragment callingInviteFiendPureFragment = (CallingInviteFiendPureFragment) aCListenerS45S0100000_8.l0;
        EnterRelationParams enterRelationParams = callingInviteFiendPureFragment.k;
        String simpleName = null;
        if (enterRelationParams != null && (c0fs4 = enterRelationParams.L1) != null) {
            c0fs4.LIZIZ(callingInviteFiendPureFragment.UV().f1555m.getValue());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.x.CallingInviteFiendPureFragment$onViewCreated$1", "com_ss_android_ugc_aweme_im_sdk_group_xr_CallingInviteFiendPureFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String secUid;
        IMContact iMContact = ((C855400XaJ) aCListenerS45S0100000_8.l0).e;
        if (iMContact != null && (secUid = iMContact.getSecUid()) != null) {
            FriendActiveActionHelper.Companion.LIZ(secUid, "click_online_push", 0, false, 12);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.FriendOnlinePanelViewHolder$1$2", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlinePanelViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        IDetailDataContext iDetailDataContextDataContext;
        IDetailFeedContext<PARAM> detailFeedContext = ((FriendVideoShareDetailFeedUIExtension) aCListenerS45S0100000_8.l0).getDetailFeedContext();
        if (detailFeedContext != 0 && (iDetailDataContextDataContext = detailFeedContext.dataContext()) != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.friend_video_share.f.FriendVideoShareDetailFeedUIExtension$createErrorView$view$1$1", "com_ss_android_ugc_aweme_friend_video_share_feed_FriendVideoShareDetailFeedUIExtension$createErrorView$view$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        IDetailDataContext iDetailDataContextDataContext = ((MentionFeedUIExtension) aCListenerS45S0100000_8.l0).getDetailFeedContext().dataContext();
        if (iDetailDataContextDataContext != null) {
            iDetailDataContextDataContext.LLILZLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.ui.MentionFeedUIExtension$createErrorView$view$1$1", "com_ss_android_ugc_aweme_interaction_mention_feed_ui_MentionFeedUIExtension$createErrorView$view$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$75(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        DrawerLayout drawerLayout = ((PadMLFullScreenComponent) aCListenerS45S0100000_8.l0).j;
        if (drawerLayout != null) {
            drawerLayout.closeDrawer(3);
        }
        C1689430txK.LIZ = "click";
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v2.PadMLFullScreenComponent$initDrawerView$1$1$4$1", "com_ss_android_ugc_aweme_ml_video_channel_pad_v2_PadMLFullScreenComponent$initDrawerView$1$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$79(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName = null;
        ((InterfaceC692890Qzs) ((XmojiFaceMainScene) aCListenerS45S0100000_8.l0).a.LJII(null, InterfaceC692890Qzs.class)).closeRecording();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xem.rec.ui.XmojiFaceMainScene$onActivityCreated$1$1", "com_ss_android_ugc_aweme_xemoji_record_ui_XmojiFaceMainScene$onActivityCreated$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String str = ((FeedbackPresenter) aCListenerS45S0100000_8.l0).x0().hl1().LIZ;
        FeedbackPresenter feedbackPresenter = (FeedbackPresenter) aCListenerS45S0100000_8.l0;
        C844120WxD.LIZLLL("click", feedbackPresenter.o0().Zk1(), feedbackPresenter.x0().hl1().LIZJ);
        SmartRouter.buildRoute(QPresenterKt.getContext(feedbackPresenter), str).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.top2.fee2.FeedbackPresenter$initComponent$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_topbar_feedback_FeedbackPresenter$initComponent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName = null;
        ((GroupShareUI) aCListenerS45S0100000_8.l0).shareGroupDialog = C1754270vdu.LIZLLL().LJJ((FragmentActivity) ((GroupShareUI) aCListenerS45S0100000_8.l0).getInjectionAware().get(FragmentActivity.class, null), ((GroupShareUI) aCListenerS45S0100000_8.l0).sessionInfo.getConversationId(), new MobParams("chat", null, null));
        BaseBottomShareDialog baseBottomShareDialog = ((GroupShareUI) aCListenerS45S0100000_8.l0).shareGroupDialog;
        if (baseBottomShareDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        }
        C1854550yFe.LJJZ("im_group_invite_click", ((GroupShareUI) aCListenerS45S0100000_8.l0).sessionInfo.getConversationId(), "click_top_corner", "chat", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.compoent.GroupShareUI$onViewCreated$3", "com_ss_android_ugc_aweme_im_business_chat_feature_title_compoent_GroupShareUI$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1000L)) {
            Intrinsics.checkNotNull(view);
            C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
            if (c1838840xqJ.LIZJ().LJIIJ(((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).conversation)) {
                Conversation conversation = ((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).conversation;
                Intrinsics.checkNotNull(conversation);
                if (!conversation.isMember()) {
                    C1745020vOz.LJII(((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).getItemView().getContext(), R.string.__res_0x7f11488a, 0, 12);
                } else if (c1838840xqJ.LIZJ().LJII(((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).conversation)) {
                    C1745020vOz.LJII(((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).getItemView().getContext(), R.string.__res_0x7f1140b0, 0, 12);
                } else {
                    Conversation conversation2 = ((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).conversation;
                    Intrinsics.checkNotNull(conversation2);
                    if (conversation2.isDissolved()) {
                        C1745020vOz.LJII(((LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0).getItemView().getContext(), R.string.__res_0x7f114133, 0, 12);
                    }
                }
            } else {
                LiveAdvancedAnnounceCellUI liveAdvancedAnnounceCellUI = (LiveAdvancedAnnounceCellUI) aCListenerS45S0100000_8.l0;
                DmtTextView dmtTextView = liveAdvancedAnnounceCellUI.subscribeBtnTv;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
                    dmtTextView = null;
                }
                liveAdvancedAnnounceCellUI.requestSubscribeLiving(dmtTextView.isSelected());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.liveadvancedannounce.LiveAdvancedAnnounceCellUI$setOnClickListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_liveadvancedannounce_LiveAdvancedAnnounceCellUI$setOnClickListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Integer numValueOf;
        BaseContent baseContent;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("msg_type", String.valueOf(((BulletViewHolder) aCListenerS45S0100000_8.l0).Z2().getMsgType()));
        Object contentObj = ((BulletViewHolder) aCListenerS45S0100000_8.l0).Z2().getContentObj();
        String simpleName = null;
        if ((contentObj instanceof ImBulletViewContent) && (baseContent = (BaseContent) contentObj) != null) {
            numValueOf = Integer.valueOf(baseContent.getType());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("awe_type", String.valueOf(numValueOf));
        pairArr[2] = TuplesKt.to("action", "click");
        C1866710yZG.LJFF("bullet_msg_event", MapsKt__MapsKt.mapOf(pairArr));
        Context context = ((BulletViewHolder) aCListenerS45S0100000_8.l0).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C576790Md0.LJIIIZ(((BulletViewHolder) aCListenerS45S0100000_8.l0).Z2(), context);
        EventBusWrapper.post(new C1707580uQb(((BulletViewHolder) aCListenerS45S0100000_8.l0).Z2(), "chat", null));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.bul.BulletViewHolder$initView$2$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_bullet_BulletViewHolder$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) throws NumberFormatException {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1000L)) {
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).getConversationId());
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
                    Intrinsics.checkNotNull(conversationLJII);
                    if (!conversationLJII.isMember()) {
                        C1745020vOz.LJII(((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).getContext(), R.string.__res_0x7f11488a, 0, 12);
                    } else if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                        C1745020vOz.LJII(((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).getContext(), R.string.__res_0x7f1140b0, 0, 12);
                    } else if (conversationLJII.isDissolved()) {
                        C1745020vOz.LJII(((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).getContext(), R.string.__res_0x7f114133, 0, 12);
                    }
                } else {
                    ((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).requestSubscribeLiving(view.isSelected());
                }
                ((GroupAnnouncementDialog) aCListenerS45S0100000_8.l0).mobLiveAnnounceCardEvent("livesdk_live_announce_card_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.fan.v.GroupAnnouncementDialog$initLiveAnnouncementView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_group_fansgroup_view_GroupAnnouncementDialog$initLiveAnnouncementView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        C1716960ufj c1716960ufj = (C1716960ufj) aCListenerS45S0100000_8.l0;
        Function1<? super C1716960ufj, Unit> function1 = c1716960ufj.g;
        if (function1 != null) {
            Intrinsics.checkNotNull(function1);
            function1.invoke((C1716960ufj) aCListenerS45S0100000_8.l0);
        } else {
            Message message = c1716960ufj.j;
            if (message != null) {
                Boolean boolValueOf = Boolean.valueOf(C20456814uR.LIZIZ(message));
                HashMap map = new HashMap();
                if (boolValueOf.booleanValue()) {
                    map.put("chat_type", "group");
                } else {
                    map.put("chat_type", "private");
                }
                C1866710yZG.LJFF("quote_message_close", map);
            }
            ((C1716960ufj) aCListenerS45S0100000_8.l0).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.refmsgpage.RefMsgPanel4InputView$1", "com_ss_android_ugc_aweme_im_business_refmsgpage_RefMsgPanel4InputView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String helpDeskJumpUrl;
        HelpDeskInfo helpDeskInfo;
        HelpDeskInfo helpDeskInfo2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS45S0100000_8.l0)) {
            String str = (String) AbHelpDeskJumpUrlSetting.LIZ.getValue();
            if (str.length() > 0) {
                C16ET c16etLIZ = C1726060uuP.LIZ(str, "ecom_session_list");
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZIZ();
            } else {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                User curUser = platformAbility.getAccount().getCurUser();
                if (curUser != null && (helpDeskInfo2 = curUser.getHelpDeskInfo()) != null) {
                    helpDeskJumpUrl = helpDeskInfo2.getHelpDeskJumpUrl();
                } else {
                    helpDeskJumpUrl = null;
                }
                if (TextUtils.isEmpty(helpDeskJumpUrl)) {
                    platformAbility.getSettings().getHasHelpDeskEntranceSettingsUrl();
                } else if (curUser != null && (helpDeskInfo = curUser.getHelpDeskInfo()) != null) {
                    helpDeskInfo.getHelpDeskJumpUrl();
                }
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
            C1866710yZG.LJFF("my_service_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.eco.ui.lis.EcomSessionListUI$onViewCreated$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_ecom_ui_list_EcomSessionListUI$onViewCreated$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String str;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Map<String, String> map = ((GroupAgreementBlock) aCListenerS45S0100000_8.l0).s.LJFF;
            if (map == null || (str = map.get("schema")) == null) {
                str = "https://fe.amemv.com/social/page/social_stable/pages/im/index.html";
            }
            C1726060uuP.LIZIZ(str, "group_agreement_dialog");
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJJL(((GroupAgreementBlock) aCListenerS45S0100000_8.l0).f3733t, "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupAgreementBlock$bindItemView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupAgreementBlock$bindItemView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
            Context context = ((GroupNumAndQrBlock) aCListenerS45S0100000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC1838920xqRLJI.LIZJ(context, new C1839130xqm(((GroupNumAndQrBlock) aCListenerS45S0100000_8.l0).f3733t, "chat_setting", "click"));
            String str = C1848800y6N.LIZ;
            String conversationId = ((GroupNumAndQrBlock) aCListenerS45S0100000_8.l0).f3733t;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1866710yZG.LJFF("click_group_number_and_qrcode", ((C1849320y7D) C1848800y6N.LIZLLL(C1723450uqC.LIZ().LJII(conversationId))).builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupNumAndQrBlock$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupNumAndQrBlock$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String conversationId;
        int role;
        Member member;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupChatMemberListBlock groupChatMemberListBlock = (GroupChatMemberListBlock) aCListenerS45S0100000_8.l0;
            groupChatMemberListBlock.LJJIJ();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupChatMemberListBlock.f3733t);
            C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
            Context context = groupChatMemberListBlock.LJIILJJIL().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Activity activity = (Activity) context;
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(14, null);
            if (conversationLJII != null) {
                conversationId = conversationLJII.getConversationId();
            } else {
                conversationId = null;
            }
            builderLIZ.LIZ.A = conversationId;
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                role = member.getRole();
            } else {
                role = -1;
            }
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.C = role;
            enterRelationParams.D = 229;
            c1839270xr0.LIZLLL(activity, enterRelationParams);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupChatMemberListBlock$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupChatMemberListBlock$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Boolean boolValueOf;
        C2PreviewViewModel c2PreviewViewModelLLIIII;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        C2PreviewViewModel c2PreviewViewModelLLIIII2 = ((MFPreviewObserveComponent) aCListenerS45S0100000_8.l0).LLIIII();
        String simpleName = null;
        if (c2PreviewViewModelLLIIII2 != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII2.dl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (c2PreviewViewModelLLIIII = ((MFPreviewObserveComponent) aCListenerS45S0100000_8.l0).LLIIII()) != null && (mutableLiveData = c2PreviewViewModelLLIIII.n) != null) {
            mutableLiveData.setValue(PreviewModeGesture.CLICK_REFRESH_BUTTON.INSTANCE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.MFPreviewObserveComponent$horizontalLayoutRefreshButtonLayout$2$1$1", "com_ss_android_ugc_aweme_feed_component_MFPreviewObserveComponent$horizontalLayoutRefreshButtonLayout$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        boolean z;
        String strLJJJI;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            PublicGroupInfoBlock publicGroupInfoBlock = (PublicGroupInfoBlock) aCListenerS45S0100000_8.l0;
            Conversation conversationLJJIJIIJI = publicGroupInfoBlock.LJJIJIIJI();
            Context context = publicGroupInfoBlock.LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = publicGroupInfoBlock.f3733t;
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJLIIIJL(conversationLJJIJIIJI) && GroupConfigsManager.LIZ(conversationLJJIJIIJI)) {
                z = true;
            } else {
                z = false;
            }
            C395720FWt.LIZ(context, str, z);
            if (conversationLJJIJIIJI != null) {
                strLJJJI = ConversationExtKt.LJJJI(conversationLJJIJIIJI);
            } else {
                strLJJJI = null;
            }
            C1848800y6N.LJJIFFI(strLJJJI, ConversationExtKt.LJJJJ(conversationLJJIJIIJI), publicGroupInfoBlock.f3733t);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            PublicGroupInfoBlock publicGroupInfoBlock = (PublicGroupInfoBlock) aCListenerS45S0100000_8.l0;
            Conversation conversationLJJIJIIJI = publicGroupInfoBlock.LJJIJIIJI();
            if (conversationLJJIJIIJI != null) {
                InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                Context context = publicGroupInfoBlock.LJIILJJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC1838920xqRLJI.LIZJ(context, new C1839130xqm(publicGroupInfoBlock.f3733t, "chat_setting", "click"));
            }
            ChatProfileLogger.LIZIZ(conversationLJJIJIIJI, "chat_setting");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$3", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((GroupQrBlock) aCListenerS45S0100000_8.l0).f3733t);
            if (conversationLJII != null) {
                InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                Context context = ((GroupQrBlock) aCListenerS45S0100000_8.l0).LJIILJJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC1838920xqRLJI.LIZJ(context, new C1839130xqm(((GroupQrBlock) aCListenerS45S0100000_8.l0).f3733t, "chat_setting", "click"));
            }
            ChatProfileLogger.LIZIZ(conversationLJII, "chat_setting");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupQrBlock$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupQrBlock$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            PublicGroupInfoBlock publicGroupInfoBlock = (PublicGroupInfoBlock) aCListenerS45S0100000_8.l0;
            Conversation conversationLJJIJIIJI = publicGroupInfoBlock.LJJIJIIJI();
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            Context context = publicGroupInfoBlock.LJIILJJIL().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity = (FragmentActivity) context;
            MobParams mobParams = new MobParams("chat_setting", null, null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversationLJJIJIIJI));
            if (interfaceC2249731Cum != null) {
                interfaceC2249731Cum.LJJLIL(activity, conversationLJJIJIIJI, mobParams, null);
            }
            ChatProfileLogger.LJII(conversationLJJIJIIJI, "chat_setting");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$4", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_PublicGroupInfoBlock$initListener$$inlined$setNoDoubleClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupChatSharedAlbumBlockVM groupChatSharedAlbumBlockVM = (GroupChatSharedAlbumBlockVM) ((GroupChatSharedAlbumBlock) aCListenerS45S0100000_8.l0).A.getValue();
            if (groupChatSharedAlbumBlockVM != null) {
                C16ET c16etLIZ = C1726060uuP.LIZ("//im/friend_album_list", "shared_album_detail_page");
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZJ.putExtra("conversation_id", groupChatSharedAlbumBlockVM.a);
                c16etLIZ.LIZJ.putExtra("enter_from", "chat_setting");
                c16etLIZ.LIZJ.putExtra("enter_method", "click_photo_album_entrance");
                c16etLIZ.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.sha84.GroupChatSharedAlbumBlock$bindView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_sharedalbum_GroupChatSharedAlbumBlock$bindView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            GroupQrV2Block groupQrV2Block = (GroupQrV2Block) aCListenerS45S0100000_8.l0;
            groupQrV2Block.getClass();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupQrV2Block.f3733t);
            if (conversationLJII != null) {
                InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
                Context context = groupQrV2Block.LJIILJJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                interfaceC1838920xqRLJI.LIZJ(context, new C1839130xqm(conversationId, "chat_setting", "click"));
            }
            ChatProfileLogger.LIZIZ(conversationLJII, "chat_setting");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupQrV2Block$bindItemView$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupQrV2Block$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupDissolveBlock groupDissolveBlock = (GroupDissolveBlock) aCListenerS45S0100000_8.l0;
            groupDissolveBlock.getClass();
            Context context = groupDissolveBlock.LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            groupDissolveBlock.x = true;
            Lazy lazy = ImGroupDissolveSettings.LIZIZ;
            String strLIZIZ = ((C393710FPa) lazy.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = C0FEA.LIZ(R.string.__res_0x7f113caf);
            }
            duxAlertDialogBuilder.title(strLIZIZ);
            String strLIZ = ((C393710FPa) lazy.getValue()).LIZ();
            if (strLIZ == null) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f113e6c);
            }
            duxAlertDialogBuilder.message(strLIZ);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f113e6b, new ALambdaS945S0100000_8(groupDissolveBlock, 45));
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
            C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(C1723450uqC.LIZ().LJII(groupDissolveBlock.f3733t));
            c1849320y7D.LJJIFFI("enter_from", "chat_setting");
            C1866710yZG.LJFF("chat_disband_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupDissolveBlock$bindItemView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupDissolveBlock$bindItemView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        FragmentManager fragmentManagerLIZIZ;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupEnterReviewBlock groupEnterReviewBlock = (GroupEnterReviewBlock) aCListenerS45S0100000_8.l0;
            groupEnterReviewBlock.getClass();
            HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(groupEnterReviewBlock.f3733t));
            mapLJJJJLI.put("item_name", "set_group_entry_question");
            C1866710yZG.LJFF("group_setting_item_click", mapLJJJJLI);
            C394640FSp c394640FSp = ((GroupEnterReviewBlock) aCListenerS45S0100000_8.l0).d;
            if (c394640FSp != null && (fragmentManagerLIZIZ = c394640FSp.LIZIZ()) != null) {
                C0FQC c0fqc = SetGroupQuestionDialog.Companion;
                String conversationId = ((GroupEnterReviewBlock) aCListenerS45S0100000_8.l0).f3733t;
                c0fqc.getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                SetGroupQuestionDialog setGroupQuestionDialog = new SetGroupQuestionDialog();
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "");
                bundle.putString("conversation_id", conversationId);
                setGroupQuestionDialog.setArguments(bundle);
                setGroupQuestionDialog.show(fragmentManagerLIZIZ, "setGroupQuestion");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupEnterReviewBlock$updateGroupQuestionUi$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupEnterReviewBlock$updateGroupQuestionUi$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String conversationId;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
            FragmentActivity activity = ((GroupAvatarEditBottomDialog) aCListenerS45S0100000_8.l0).getActivity();
            final GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = (GroupAvatarEditBottomDialog) aCListenerS45S0100000_8.l0;
            profile.LJJIJIIJI(activity, groupAvatarEditBottomDialog, view, new InterfaceC2201231Ayk() { // from class: X.0xjT
                @Override // X.InterfaceC2201231Ayk
                public final void LIZ() {
                }

                @Override // X.InterfaceC2201231Ayk
                public final void onAvatarUploadFailed(Exception exc) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAvatarUploadFailed e: ");
                    sb.append(exc);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
                    c205096157b.LJJIIZ("type", "upload_fail");
                    c205096157b.LJJIIZ("errorMsg", String.valueOf(exc));
                    ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b.LJJIIZI(), null, null);
                }

                @Override // X.InterfaceC2201231Ayk
                public final void onChooseAvatarSuccess(String str) {
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onChooseAvatarSuccess, filePath: ");
                    sb.append(str);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    InterfaceC1833140xh7 interfaceC1833140xh7 = groupAvatarEditBottomDialog.avatarHelper;
                    String conversationId2 = null;
                    if (interfaceC1833140xh7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarHelper");
                        interfaceC1833140xh7 = null;
                    }
                    interfaceC1833140xh7.LJJIII(str);
                    String strLJJJJ = ConversationExtKt.LJJJJ(groupAvatarEditBottomDialog.conversation);
                    Conversation conversation = groupAvatarEditBottomDialog.conversation;
                    if (conversation != null) {
                        conversationId2 = conversation.getConversationId();
                    }
                    C1848800y6N.LJLILLLLZI("2", strLJJJJ, conversationId2);
                }
            });
            String strLJJJJ = ConversationExtKt.LJJJJ(((GroupAvatarEditBottomDialog) aCListenerS45S0100000_8.l0).conversation);
            Conversation conversation = ((GroupAvatarEditBottomDialog) aCListenerS45S0100000_8.l0).conversation;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            String str = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("group_category", "2");
            c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            C1866710yZG.LJFF("click_group_profile_pic_album", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarEditBottomDialog$initEvent$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarEditBottomDialog$initEvent$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupDialogUtils groupDialogUtils = GroupDialogUtils.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = ((GroupChatProfileActivity2) aCListenerS45S0100000_8.l0).g;
            groupDialogUtils.getClass();
            GroupDialogUtils.LIZ(context, str, "chat_setting");
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJJLI("chat_setting", ((GroupChatProfileActivity2) aCListenerS45S0100000_8.l0).g, "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupChatProfileActivity2$setTitle$lambda$2$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupChatProfileActivity2$setTitle$lambda$2$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Boolean boolValueOf;
        C2PreviewViewModel c2PreviewViewModelLLIIII;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        C2PreviewViewModel c2PreviewViewModelLLIIII2 = ((MFPreviewObserveComponent) aCListenerS45S0100000_8.l0).LLIIII();
        String simpleName = null;
        if (c2PreviewViewModelLLIIII2 != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII2.dl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (c2PreviewViewModelLLIIII = ((MFPreviewObserveComponent) aCListenerS45S0100000_8.l0).LLIIII()) != null && (mutableLiveData = c2PreviewViewModelLLIIII.n) != null) {
            mutableLiveData.setValue(PreviewModeGesture.CLICK_REFRESH_BUTTON.INSTANCE);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.MFPreviewObserveComponent$verticalLayoutRefreshButtonLayout$2$1$1", "com_ss_android_ugc_aweme_feed_component_MFPreviewObserveComponent$verticalLayoutRefreshButtonLayout$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        GroupAvatarDetailActivity groupAvatarDetailActivity = (GroupAvatarDetailActivity) aCListenerS45S0100000_8.l0;
        String simpleName = null;
        if (ConversationExtKt.LLILZ(groupAvatarDetailActivity.e)) {
            C0FWZ c0fwz = GroupAvatarEditBottomDialog.Companion;
            FragmentManager supportFragmentManager = groupAvatarDetailActivity.getSupportFragmentManager();
            String str = groupAvatarDetailActivity.d;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("conversationId");
                str = null;
            }
            c0fwz.getClass();
            C0FWZ.LIZ(supportFragmentManager, str);
        } else {
            InterfaceC1833140xh7 interfaceC1833140xh7 = groupAvatarDetailActivity.g;
            if (interfaceC1833140xh7 != null) {
                PlatformAbility.LIZIZ.getProfile().LJ();
                interfaceC1833140xh7.LJIIJ(16);
            }
        }
        String strLJJJI = ConversationExtKt.LJJJI(groupAvatarDetailActivity.e);
        String strLJJJJ = ConversationExtKt.LJJJJ(groupAvatarDetailActivity.e);
        String str2 = groupAvatarDetailActivity.d;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        C1848800y6N.LJIILIIL(strLJJJI, strLJJJJ, str2, ConversationExtKt.LJJJLZIJ(groupAvatarDetailActivity.e));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarDetailActivity$initBottomListContainer$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarDetailActivity$initBottomListContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJJZ(((C1834580xjR) aCListenerS45S0100000_8.l0).getConversation()) && GroupConfigsManager.LIZ(((C1834580xjR) aCListenerS45S0100000_8.l0).getConversation())) {
                C0FGX c0fgx = GroupNameEditBottomDialog.Companion;
                String conversationId = ((C1834580xjR) aCListenerS45S0100000_8.l0).getConversationId();
                c0fgx.getClass();
                C0FGX.LIZ(conversationId, "chat_setting").show(((C1834580xjR) aCListenerS45S0100000_8.l0).getParentFragmentManager(), "editGroupName");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJLJ(((C1834580xjR) aCListenerS45S0100000_8.l0).getConversation())) {
                C0FGW c0fgw = GroupDesEditDialog.Companion;
                String conversationId = ((C1834580xjR) aCListenerS45S0100000_8.l0).getConversationId();
                c0fgw.getClass();
                C0FGW.LIZ(conversationId, "chat_setting").show(((C1834580xjR) aCListenerS45S0100000_8.l0).getParentFragmentManager(), "editGroupDesc");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        boolean z;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
            if (C1858640yMF.LJFF) {
                Conversation conversation = ((C1834580xjR) aCListenerS45S0100000_8.l0).getConversation();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String conversationId = ((C1834580xjR) aCListenerS45S0100000_8.l0).getConversationId();
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJJLIIIJL(conversation) && GroupConfigsManager.LIZ(conversation)) {
                    z = true;
                } else {
                    z = false;
                }
                C395720FWt.LIZ(context, conversationId, z);
                C1848800y6N.LJJIFFI(ConversationExtKt.LJJJI(conversation), ConversationExtKt.LJJJJ(conversation), ((C1834580xjR) aCListenerS45S0100000_8.l0).getConversationId());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$3", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1834580xjR c1834580xjR = (C1834580xjR) aCListenerS45S0100000_8.l0;
            if (ConversationExtKt.LLILZ(c1834580xjR.getConversation())) {
                C0FWZ c0fwz = GroupAvatarEditBottomDialog.Companion;
                FragmentManager parentFragmentManager = c1834580xjR.getParentFragmentManager();
                String conversationId = c1834580xjR.getConversationId();
                c0fwz.getClass();
                C0FWZ.LIZ(parentFragmentManager, conversationId);
            } else {
                InterfaceC1833140xh7 interfaceC1833140xh7 = c1834580xjR.s;
                if (interfaceC1833140xh7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("avatarHelper");
                    interfaceC1833140xh7 = null;
                }
                PlatformAbility.LIZIZ.getProfile().LJ();
                interfaceC1833140xh7.LJIIJ(16);
            }
            C1848800y6N.LJIILIIL(ConversationExtKt.LJJJI(c1834580xjR.getConversation()), ConversationExtKt.LJJJJ(c1834580xjR.getConversation()), c1834580xjR.getConversationId(), ConversationExtKt.LJJJLZIJ(c1834580xjR.getConversation()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$4", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInformationFragment$initListener$$inlined$setNoDoubleClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String str;
        String conversationId;
        HashMap<String, String> ext;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((GroupInviteAIDoubleListActivity) aCListenerS45S0100000_8.l0).initData();
            GroupInviteAIDoubleListActivity groupInviteAIDoubleListActivity = (GroupInviteAIDoubleListActivity) aCListenerS45S0100000_8.l0;
            groupInviteAIDoubleListActivity.getClass();
            HashMap map = new HashMap();
            EnterAiDoubleListPageParams enterAiDoubleListPageParams = groupInviteAIDoubleListActivity.d;
            if (enterAiDoubleListPageParams == null || (ext = enterAiDoubleListPageParams.getExt()) == null || (str = ext.get("enter_from")) == null) {
                str = "chat_setting";
            }
            map.put("enter_from", str);
            map.put("click_type", "refresh");
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            EnterAiDoubleListPageParams enterAiDoubleListPageParams2 = groupInviteAIDoubleListActivity.d;
            if (enterAiDoubleListPageParams2 != null) {
                conversationId = enterAiDoubleListPageParams2.getConversationId();
            } else {
                conversationId = null;
            }
            C1722940upN.LIZIZ(c20433414qfLIZ.LJII(conversationId), "group_ai_role_list_click", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInviteAIDoubleListActivity$showNetworkEmptyView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInviteAIDoubleListActivity$showNetworkEmptyView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0FeU] */
    public static void LIZ$46(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        final String conversationId;
        aCListenerS45S0100000_8.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        GroupDetailSilentNewActivity groupDetailSilentNewActivity = (GroupDetailSilentNewActivity) aCListenerS45S0100000_8.l0;
        ConversationModelImpl conversationModelImpl = groupDetailSilentNewActivity.n;
        String simpleName = null;
        if (conversationModelImpl != null) {
            boolean z = !groupDetailSilentNewActivity.Y3().isChecked();
            Conversation conversation = ((GroupDetailSilentNewActivity) aCListenerS45S0100000_8.l0).f10617m;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            final GroupDetailSilentNewActivity groupDetailSilentNewActivity2 = (GroupDetailSilentNewActivity) aCListenerS45S0100000_8.l0;
            conversationModelImpl.LJIJJ().g(z, new AbstractC1834280xix<Boolean>(conversationId) { // from class: X.0FeU
                @Override // X.AbstractC1834280xix
                public final C1834290xiy LIZ() {
                    String str;
                    if (groupDetailSilentNewActivity2.Y3().isChecked()) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    return new C1834290xiy("v1/conversation/block_conversation", jCurrentTimeMillis, "block_the_conversation", "GroupSilentActivity", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str)));
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    super.onFailure(iMError);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set conversation silent failed, isChecked: ");
                    sb.append(groupDetailSilentNewActivity2.Y3().isChecked());
                    IMLog.i(StringBuilderCache.release(sb));
                    C398470Fd4.LIZJ(groupDetailSilentNewActivity2, iMError, true);
                }

                @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    String conversationId2;
                    String str;
                    super.onSuccess(obj);
                    groupDetailSilentNewActivity2.Y3().setChecked(!groupDetailSilentNewActivity2.Y3().isChecked());
                    C1435805cv.LIZLLL((View) groupDetailSilentNewActivity2.i.getValue(), ((DmtTextView) groupDetailSilentNewActivity2.j.getValue()).getText().toString(), groupDetailSilentNewActivity2.Y3().isChecked());
                    Conversation conversation2 = groupDetailSilentNewActivity2.f10617m;
                    Intrinsics.checkNotNull(conversation2);
                    ConversationExtKt.LLIIJI(conversation2);
                    boolean zIsChecked = groupDetailSilentNewActivity2.Y3().isChecked();
                    String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(groupDetailSilentNewActivity2.f10617m);
                    Conversation conversation3 = groupDetailSilentNewActivity2.f10617m;
                    if (conversation3 != null) {
                        conversationId2 = conversation3.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    HashMap map = new HashMap();
                    map.put("group_type", strLJJJLZIJ);
                    if (zIsChecked) {
                        str = "open";
                    } else {
                        str = "close";
                    }
                    map.put("event_type", str);
                    map.put("conversation_id", conversationId2);
                    map.put("group_type", strLJJJLZIJ);
                    C1866710yZG.LJFF("group_member_mute_click", map);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupDetailSilentNewActivity$initConversationSilent$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupDetailSilentNewActivity$initConversationSilent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupMemberTagCustomizedItemBlock groupMemberTagCustomizedItemBlock = (GroupMemberTagCustomizedItemBlock) aCListenerS45S0100000_8.l0;
            groupMemberTagCustomizedItemBlock.getClass();
            GroupMemberCustomizedTagPickerLauncher groupMemberCustomizedTagPickerLauncher = new GroupMemberCustomizedTagPickerLauncher(groupMemberTagCustomizedItemBlock.f3733t, groupMemberTagCustomizedItemBlock.v);
            Context context = groupMemberTagCustomizedItemBlock.LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            groupMemberCustomizedTagPickerLauncher.LJIIIIZZ(context);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.GroupMemberTagCustomizedItemBlock$updateView$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_GroupMemberTagCustomizedItemBlock$updateView$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (!Intrinsics.areEqual(((GroupMemberTagSettingSelectItemBlock) aCListenerS45S0100000_8.l0).LJIILLIIL().LJ("tag_choose"), ((GroupMemberTagSettingSelectItemBlock) aCListenerS45S0100000_8.l0).v.getTagKey())) {
                ((GroupMemberTagSettingSelectItemBlock) aCListenerS45S0100000_8.l0).LJIILLIIL().LJI("user_action_tag_choose", ((GroupMemberTagSettingSelectItemBlock) aCListenerS45S0100000_8.l0).v.getTagKey());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.GroupMemberTagSettingSelectItemBlock$updateClick$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_GroupMemberTagSettingSelectItemBlock$updateClick$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$49(Y.ACListenerS45S0100000_8 r7, android.view.View r8) {
        /*
            r7.getClass()
            r0 = 1200(0x4b0, float:1.682E-42)
            long r0 = (long) r0
            boolean r0 = X.C1373505Ja.LIZIZ(r8, r0)
            r6 = 0
            if (r0 != 0) goto L8c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            java.lang.Object r2 = r7.l0
            com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog r2 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog) r2
            int r1 = r2.upgradeType
            r0 = 2
            if (r1 != r0) goto L6e
            com.bytedance.im.core.model.Conversation r0 = r2.conversation
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJLLLLLLLZ(r0)
            if (r1 != 0) goto L23
            java.lang.String r1 = ""
        L23:
            java.lang.String r0 = "65"
            java.util.Map r1 = X.C1833720xi3.LIZLLL(r1, r0)
            if (r1 == 0) goto L66
            java.lang.String r0 = "click_url"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L66
            java.lang.String r2 = "$CONVERSATION_ID"
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog r0 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog) r0
            com.bytedance.im.core.model.Conversation r0 = r0.conversation
            java.lang.String r3 = r0.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r4 = 0
            r5 = 4
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            if (r2 == 0) goto L66
            java.lang.String r1 = "group_manager_setting_page"
            java.lang.String r0 = "smart_router"
            X.C1726060uuP.LIZJ(r2, r1, r0)
        L55:
            java.lang.String r1 = "click_group_member_limit_popup"
            java.util.Map r0 = java.util.Collections.emptyMap()
            X.C1866710yZG.LJFF(r1, r0)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog r0 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog) r0
            r0.dismiss()
            goto L8c
        L66:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
            java.lang.String r0 = "upgrade schema is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r1, r0, r6)
            goto L55
        L6e:
            androidx.fragment.app.FragmentActivity r2 = r2.getActivity()
            if (r2 == 0) goto L84
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0vWe r1 = r0.LJFF()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog r0 = (com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog) r0
            com.bytedance.im.core.model.Conversation r0 = r0.conversation
            r1.LJFF(r2, r0)
            goto L55
        L84:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_SETTING
            java.lang.String r0 = "can't start GroupUpgradeActivity"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r1, r0)
            goto L55
        L8c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld8
            r2.<init>()     // Catch: java.lang.Exception -> Ld8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld8
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> Ld8
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld8
            if (r8 == 0) goto Lc5
            java.lang.Class r0 = r8.getClass()     // Catch: java.lang.Exception -> Ld8
            java.lang.String r6 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld8
        Lc5:
            r2.append(r6)     // Catch: java.lang.Exception -> Ld8
            r2.append(r1)     // Catch: java.lang.Exception -> Ld8
            r2.append(r3)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld8
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld8
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld8
            return
        Ld8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.cha4.groupchat.RemindUpgradeMemberCountLimitDialog$onViewCreated$lambda$5$$inlined$setNoDoubleClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_sdk_chatprofile_groupchat_RemindUpgradeMemberCountLimitDialog$onViewCreated$lambda$5$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0100000_8.LIZ$49(Y.ACListenerS45S0100000_8, android.view.View):void");
    }

    public static void LIZ$50(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        SpecificMsgViewHolder specificMsgViewHolder = (SpecificMsgViewHolder) aCListenerS45S0100000_8.l0;
        Message message = specificMsgViewHolder.d;
        String simpleName = null;
        if (message != null) {
            BaseMediaViewModel baseMediaViewModel = (BaseMediaViewModel) specificMsgViewHolder.b.getValue();
            Intrinsics.checkNotNull(view);
            baseMediaViewModel.al1(view, message, null);
            if (ImAbNewReportV2Experiment.LIZ()) {
                new C398070FcQ(message, "chat_setting").report();
            } else {
                ChatProfileLogger.LJIIIIZZ(message, "setting_page_cell");
            }
            EventBusWrapper.post(new C1707580uQb(message, "history", null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.SpecificMsgViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_SpecificMsgViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ((ImageView) ((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).v.getValue()).setSelected(!((View) ((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).v.getValue()).isSelected());
        String simpleName = null;
        if (((View) ((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).v.getValue()).isSelected()) {
            ((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).UV().f1555m.postValue(((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).UV().g.getValue());
        } else {
            ((GroupDangerMemberFragment) aCListenerS45S0100000_8.l0).UV().f1555m.postValue(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupDangerMemberFragment$initViews$2", "com_ss_android_ugc_aweme_im_sdk_group_GroupDangerMemberFragment$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            AddCreatorFansGroupActivity addCreatorFansGroupActivity = (AddCreatorFansGroupActivity) aCListenerS45S0100000_8.l0;
            AvatarUri avatarUri = addCreatorFansGroupActivity.w;
            if (avatarUri != null) {
                Boolean bool = Boolean.TRUE;
                Float fValueOf = Float.valueOf(1.0f);
                Boolean bool2 = Boolean.FALSE;
                ImAvatarPreviewActivity.e = null;
                Intent intent = new Intent(addCreatorFansGroupActivity, (Class<?>) ImAvatarPreviewActivity.class);
                intent.putExtra("avatar_url", GsonUtil.LJIIJJI(avatarUri));
                intent.putExtra("wh_ratio", fValueOf);
                intent.putExtra("show_menu", bool);
                intent.putExtra("is_half", bool2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(addCreatorFansGroupActivity, intent, 1);
            } else {
                InterfaceC1833140xh7 interfaceC1833140xh7A4 = addCreatorFansGroupActivity.a4();
                PlatformAbility.LIZIZ.getProfile().LJIJJLI();
                interfaceC1833140xh7A4.LJIIJ(10);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.AddCreatorFansGroupActivity$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_AddCreatorFansGroupActivity$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        int i;
        aCListenerS45S0100000_8.getClass();
        HashMap map = new HashMap();
        map.put("enter_method", ((GroupCreateBottomSheetFragment) aCListenerS45S0100000_8.l0).s);
        C1866710yZG.LJFF("my_groups_click", map);
        C1854550yFe.LIZJ = System.currentTimeMillis();
        FragmentActivity activity = ((GroupCreateBottomSheetFragment) aCListenerS45S0100000_8.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            GroupCreateBottomSheetFragment groupCreateBottomSheetFragment = (GroupCreateBottomSheetFragment) aCListenerS45S0100000_8.l0;
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(2, null);
            builderLIZ.setEnterMethod(groupCreateBottomSheetFragment.s);
            EnterRelationParams enterRelationParams = groupCreateBottomSheetFragment.k;
            if (enterRelationParams != null) {
                i = enterRelationParams.f10894Y;
            } else {
                i = -1;
            }
            EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
            enterRelationParams2.f10894Y = i;
            enterRelationParams2.D = 224;
            C1838840xqJ.LIZIZ.create().LJ(activity, enterRelationParams2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupCreateBottomSheetFragment$createHeaderView$1$1", "com_ss_android_ugc_aweme_im_sdk_group_GroupCreateBottomSheetFragment$createHeaderView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        if (((GroupCreateBottomSheetFragment) aCListenerS45S0100000_8.l0).getActivity() != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/MasterState", "group_create");
            c16etLIZ.LIZJ.putExtra("enter_from", "homepage_message");
            c16etLIZ.LIZJ.putExtra("from_user_id", C0FQE.LIZIZ().getUid());
            c16etLIZ.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupCreateBottomSheetFragment$createHeaderView$1$2", "com_ss_android_ugc_aweme_im_sdk_group_GroupCreateBottomSheetFragment$createHeaderView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        aCListenerS45S0100000_8.getClass();
        HashMap map = new HashMap();
        map.put("enter_method", ((GroupCreateFragment) aCListenerS45S0100000_8.l0).f10696t);
        C1866710yZG.LJFF("my_groups_click", map);
        FragmentActivity activity = ((GroupCreateFragment) aCListenerS45S0100000_8.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            GroupCreateFragment groupCreateFragment = (GroupCreateFragment) aCListenerS45S0100000_8.l0;
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(2, null);
            builderLIZ.setEnterMethod(groupCreateFragment.f10696t);
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.D = 224;
            C1838840xqJ.LIZIZ.create().LJ(activity, enterRelationParams);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupCreateFragment$addGroupHeaderView$1", "com_ss_android_ugc_aweme_im_sdk_group_GroupCreateFragment$addGroupHeaderView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        MutableLiveData<List<IMContact>> mutableLiveData;
        List<IMContact> value;
        IMConversation iMConversation;
        GroupSelectViewHolder groupSelectViewHolder = (GroupSelectViewHolder) aCListenerS45S0100000_8.l0;
        groupSelectViewHolder.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        GroupListViewModel groupListViewModelP2 = groupSelectViewHolder.p2();
        if (groupListViewModelP2 != null && (mutableLiveData = groupListViewModelP2.g) != null && (value = mutableLiveData.getValue()) != null) {
            for (IMContact iMContact : value) {
                if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
                    iMConversation.setSelectTime(Long.valueOf(jCurrentTimeMillis));
                }
            }
        }
        ImageView imageView = ((GroupSelectViewHolder) aCListenerS45S0100000_8.l0).o2().a;
        if (imageView != null && !imageView.isSelected()) {
            view.setSelected(true);
            GroupListViewModel groupListViewModelP22 = ((GroupSelectViewHolder) aCListenerS45S0100000_8.l0).p2();
            if (groupListViewModelP22 != null) {
                groupListViewModelP22.f1555m.postValue(groupListViewModelP22.g.getValue());
            }
        } else {
            GroupListViewModel groupListViewModelP23 = ((GroupSelectViewHolder) aCListenerS45S0100000_8.l0).p2();
            if (groupListViewModelP23 != null) {
                groupListViewModelP23.f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
            }
            view.setSelected(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS45S0100000_8.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.vie.GroupSelectViewHolder$showFanGroupTitle$1", "com_ss_android_ugc_aweme_im_sdk_group_viewholder_GroupSelectViewHolder$showFanGroupTitle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String jumpLink;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            AIPublishJumpInfoModel jumpInfo = ((AIPublishModel) aCListenerS45S0100000_8.l0).getJumpInfo();
            if (jumpInfo != null) {
                jumpLink = jumpInfo.getJumpLink();
            } else {
                jumpLink = null;
            }
            C1726060uuP.LIZJ(jumpLink, "shoot_together", "smart_router");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMShootTogetherFeedViewHolder$bindTitleJumpDetail$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_IMShootTogetherFeedViewHolder$bindTitleJumpDetail$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String secUid;
        String strValueOf;
        IMContact iMContact = ((C855400XaJ) aCListenerS45S0100000_8.l0).e;
        if (iMContact != null && (secUid = iMContact.getSecUid()) != null) {
            C855400XaJ c855400XaJ = (C855400XaJ) aCListenerS45S0100000_8.l0;
            C1748700vUv.LIZ.LIZLLL("", secUid, "click_online_push", null, null, "chat");
            IMContact iMContact2 = c855400XaJ.e;
            if (iMContact2 instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact2;
                HashMap map = new HashMap();
                String uid = iMUser.getUid();
                if (uid == null) {
                    uid = "";
                }
                map.put("to_user_id", uid);
                if (TextUtils.equals(iMUser.getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                    strValueOf = "0";
                } else {
                    strValueOf = String.valueOf(iMUser.getFollowStatus());
                }
                map.put("relation_tag", strValueOf);
                map.put("enter_from", "click_online_push");
                map.put("enter_method", "click_online_push");
                map.put("previous_page", "click_online_push");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlinePanelViewHolder", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlinePanelViewHolder", "enterPersonalDetail", "(Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.FriendOnlinePanelViewHolder$1$1", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlinePanelViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        boolean z;
        final ArrayList arrayList;
        final ActiveSelectBottomSheetFragment activeSelectBottomSheetFragment = (ActiveSelectBottomSheetFragment) aCListenerS45S0100000_8.l0;
        FragmentActivity activity = activeSelectBottomSheetFragment.getActivity();
        int i = 1;
        int i2 = 0;
        if (activity != null && activity.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            CrashlyticsWrapper.log(4, "ActiveSelectBottomSheetFragment", "finishing now,just return!");
        } else {
            MutableLiveData<List<IMContact>> mutableLiveData = activeSelectBottomSheetFragment.UV().f1555m;
            if (mutableLiveData != null) {
                List<IMContact> value = mutableLiveData.getValue();
                if (value != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((IMContact) it.next()).getSecUid());
                    }
                } else {
                    arrayList = null;
                }
                if (C1748690vUu.LIZIZ(arrayList)) {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("page_type", "not_show");
                    c1849320y7D.LJJIFFI("enter_method", activeSelectBottomSheetFragment.B);
                    c1849320y7D.LJJIFFI("enter_from", activeSelectBottomSheetFragment.A);
                    C1866710yZG.LJFF("online_status_select_show_confirm", c1849320y7D.builder());
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    if (activeSelectBottomSheetFragment.w != 3) {
                        i = 2;
                    }
                    i2 = i;
                }
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveStatusManager.LJJI(activeSelectBottomSheetFragment.w, arrayList, new InterfaceC1754380ve5() { // from class: X.0Fbh
                    @Override // X.InterfaceC1754380ve5
                    public final void LIZ() {
                        EventBusWrapper.post(new C397630Fbi(activeSelectBottomSheetFragment.w, arrayList, true, false));
                        C1745020vOz.LJIIIIZZ(ActivityStack.getTopActivity(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113adb), 0, 12);
                    }

                    @Override // X.InterfaceC1754380ve5
                    public final void postSuccess() {
                        List<String> list = arrayList;
                        if (list != null && !list.isEmpty()) {
                            if (activeSelectBottomSheetFragment.w == 2) {
                                C1745020vOz.LJIIIIZZ(ActivityStack.getTopActivity(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113adf), 0, 12);
                            } else {
                                C1745020vOz.LJIIIIZZ(ActivityStack.getTopActivity(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ae0), 0, 12);
                            }
                        } else if (activeSelectBottomSheetFragment.w == 3) {
                            DuxToast.showText(ActivityStack.getTopActivity(), R.string.__res_0x7f113ad8);
                        } else {
                            DuxToast.showText(ActivityStack.getTopActivity(), R.string.__res_0x7f113add);
                        }
                        C1754270vdu.LIZIZ().LJIIZILJ(activeSelectBottomSheetFragment.w, arrayList);
                        ActiveSelectBottomSheetFragment activeSelectBottomSheetFragment2 = activeSelectBottomSheetFragment;
                        if (activeSelectBottomSheetFragment2.w == 2) {
                            C1854550yFe.LLIIIJ("online_status_not_show", activeSelectBottomSheetFragment2.B, true);
                        }
                        ActiveSelectBottomSheetFragment activeSelectBottomSheetFragment3 = activeSelectBottomSheetFragment;
                        if (activeSelectBottomSheetFragment3.w == 3) {
                            C1854550yFe.LLIIIJ("online_status_part_show", activeSelectBottomSheetFragment3.B, true);
                        }
                        EventBusWrapper.post(new C397630Fbi(activeSelectBottomSheetFragment.w, arrayList, true, true));
                    }
                }, i2, 16);
                FragmentActivity activity2 = activeSelectBottomSheetFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.ActiveSelectBottomSheetFragment$initViews$1", "com_ss_android_ugc_aweme_im_sdk_relations_core_active_ActiveSelectBottomSheetFragment$initViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Context context = ((View) aCListenerS45S0100000_8.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (IMExtensionsKt.LIZIZ(context) != null) {
                C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/MasterState", "group_create");
                c16etLIZ.LIZJ.putExtra("enter_from", "homepage_message");
                c16etLIZ.LIZJ.putExtra("from_user_id", C0FQE.LIZIZ().getUid());
                c16etLIZ.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.v.ent.MyFansGroupListEntrance$bindContentView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_view_entrance_MyFansGroupListEntrance$bindContentView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        ImageView imageView = ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).r2().a;
        if (imageView != null && !imageView.isSelected()) {
            if (((RelationMemberListViewModel) ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).C).El1()) {
                view.setSelected(true);
            } else {
                C1745020vOz.LJII(((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).itemView.getContext(), R.string.__res_0x7f113f4f, 0, 12);
            }
        } else {
            ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).C.f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
            view.setSelected(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.RelationMemberViewHolder$showRecommendFanHeader$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_RelationMemberViewHolder$showRecommendFanHeader$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (((CreateGroupAndShareSelectV1Fragment) aCListenerS45S0100000_8.l0).getActivity() != null) {
                C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/MasterState", "group_create");
                c16etLIZ.LIZJ.putExtra("enter_from", "homepage_message");
                c16etLIZ.LIZJ.putExtra("from_user_id", C0FQE.LIZIZ().getUid());
                c16etLIZ.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.CreateGroupAndShareSelectV1Fragment$initManageFansGroup$lambda$15$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_searchshare_CreateGroupAndShareSelectV1Fragment$initManageFansGroup$lambda$15$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        Context context = ((VipSearchShareFragment) aCListenerS45S0100000_8.l0).getContext();
        if (context != null) {
            VipSearchShareFragment vipSearchShareFragment = (VipSearchShareFragment) aCListenerS45S0100000_8.l0;
            IMInternalProxy.get().getGroupService().LJJJJJ(19, context, new MobParams(null, "", null), vipSearchShareFragment.conversationId);
            vipSearchShareFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.vie1.VipSearchShareFragment$createHeaderView$2", "com_ss_android_ugc_aweme_im_sdk_searchshare_viewmodel_VipSearchShareFragment$createHeaderView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            GroupShareQrCodeParamsNew groupShareQrCodeParamsNew = GroupShareQrCodeParamsNew.INSTANCE;
            ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aCListenerS45S0100000_8.l0;
            groupShareQrCodeParamsNew.getClass();
            Activity context = shareQrcodeConfig.getContext();
            String str = shareQrcodeConfig.LJIILJJIL;
            String strLJJJJLL = ConversationExtKt.LJJJJLL(GroupShareQrCodeParamsNew.LJJIFFI(shareQrcodeConfig));
            if (strLJJJJLL != null) {
                C1745020vOz.LJII(context, R.string.__res_0x7f113b34, 0, 8);
                Options.copyToClipboard(context, strLJJJJLL, "bpea-im_group_detail_group_number_copy");
                String str2 = C1848800y6N.LIZ;
                String str3 = "";
                if (str == null) {
                    str = "";
                }
                String str4 = shareQrcodeConfig.LJIILL;
                if (str4 != null) {
                    str3 = str4;
                }
                C1848800y6N.LJJJZ(str, str3, strLJJJJLL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.gr.GroupShareQrCodeParamsNew$getShowView$lambda$3$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_share_group_GroupShareQrCodeParamsNew$getShowView$lambda$3$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$72(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Long lValueOf;
        String conversationId;
        ConsecutiveChatStreakIntroduceBlock consecutiveChatStreakIntroduceBlock = (ConsecutiveChatStreakIntroduceBlock) aCListenerS45S0100000_8.l0;
        consecutiveChatStreakIntroduceBlock.getClass();
        C20553215Nv.LIZIZ.LJJI(consecutiveChatStreakIntroduceBlock.f3733t, new ALambdaS996S0100000_8(consecutiveChatStreakIntroduceBlock, 20));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ConsecutiveChatStreakIntroduceBlock) aCListenerS45S0100000_8.l0).f3733t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) IMStreakEntryNotAchieveSchemaSetting.LIZ.getValue());
        sb.append("&conversation_short_id=");
        String simpleName = null;
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("&conversation_id=");
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        C16ET c16etLIZ = C1726060uuP.LIZ(StringBuilderCache.release(sb), "conversation_setting");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS45S0100000_8.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.chatsetting.ConsecutiveChatStreakIntroduceBlock$bindItemView$1", "com_ss_android_ugc_aweme_im_streak_chatsetting_ConsecutiveChatStreakIntroduceBlock$bindItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        LocalizeDebugTableFragment localizeDebugTableFragment = (LocalizeDebugTableFragment) aCListenerS45S0100000_8.l0;
        localizeDebugTableFragment.getClass();
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        duxActionSheetBuilder.LIZ = "选择当前表操作";
        duxActionSheetBuilder.LIZIZ = "";
        String simpleName = null;
        duxActionSheetBuilder.addAction("重置-清空行+所有标志", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 64));
        duxActionSheetBuilder.addAction("重置-清空行", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 65));
        duxActionSheetBuilder.addAction("重置-清除标志位", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 66));
        duxActionSheetBuilder.addAction("重置-容灾删表", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 67));
        duxActionSheetBuilder.addAction("重置-数据迁移标志", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 68));
        duxActionSheetBuilder.addAction("触发report", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 69));
        Lazy lazy = TableConfigHelper.LIZ;
        if (TableConfigHelper.LIZLLL(localizeDebugTableFragment.c).LJI != null) {
            duxActionSheetBuilder.addAction("清理无关注关系数据", null, new ALambdaS945S0100000_8(localizeDebugTableFragment, 70));
        }
        DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        FragmentManager childFragmentManager = localizeDebugTableFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C290370BJo.LIZ(childFragmentManager, duxActionSheetBuild, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.localize.deb.LocalizeDebugTableFragment$initView$3", "com_ss_android_ugc_aweme_localize_debug_LocalizeDebugTableFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$76(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        FragmentActivity activity = ((RecentDeleteFragment) aCListenerS45S0100000_8.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        RecentDeleteViewModel recentDeleteViewModel = ((RecentDeleteFragment) aCListenerS45S0100000_8.l0).f;
        if (recentDeleteViewModel != null) {
            Lazy lazy = RecentDeleteMobUtils.LIZ;
            int i = recentDeleteViewModel.b;
            int i2 = recentDeleteViewModel.c;
            int i3 = recentDeleteViewModel.d;
            IAVMobService iAVMobServiceLIZ = RecentDeleteMobUtils.LIZ();
            if (iAVMobServiceLIZ != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("before_item_cnt", i);
                eventMapBuilderNewBuilder.appendParam("after_item_cnt", (i - i2) - i3);
                eventMapBuilderNewBuilder.appendParam("delete_cnt", i2);
                eventMapBuilderNewBuilder.appendParam("reset_cnt", i3);
                iAVMobServiceLIZ.onEventV3("recycle_bin_action_statistics", eventMapBuilderNewBuilder.builder());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.RecentDeleteFragment$initClickListener$1", "com_ss_android_ugc_aweme_tools_external_recentdelete_RecentDeleteFragment$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$78(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        boolean zIsChecked;
        String string;
        List<Aweme> awemeList;
        CheckBox checkBox = ((RecentDeleteFragment) aCListenerS45S0100000_8.l0).j;
        if (checkBox != null) {
            zIsChecked = checkBox.isChecked();
        } else {
            zIsChecked = 0;
        }
        RecentDeleteViewModel recentDeleteViewModel = ((RecentDeleteFragment) aCListenerS45S0100000_8.l0).f;
        String simpleName = null;
        if (recentDeleteViewModel != null) {
            recentDeleteViewModel.i.setValue(Boolean.valueOf(zIsChecked));
            if (zIsChecked != 0) {
                RecentDeleteAwemeList value = recentDeleteViewModel.e.getValue();
                if (value != null) {
                    awemeList = value.getAwemeList();
                } else {
                    awemeList = null;
                }
                ArrayList arrayList = new ArrayList();
                if (awemeList != null) {
                    Iterator<T> it = awemeList.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid != null) {
                            arrayList.add(aid);
                        }
                    }
                }
                recentDeleteViewModel.h.setValue(arrayList);
            } else {
                recentDeleteViewModel.h.setValue(new ArrayList());
            }
        }
        RecentDeleteFragment recentDeleteFragment = (RecentDeleteFragment) aCListenerS45S0100000_8.l0;
        CheckBox checkBox2 = recentDeleteFragment.j;
        if (checkBox2 != null) {
            if (zIsChecked != 0) {
                string = recentDeleteFragment.getString(R.string.__res_0x7f11738f);
            } else {
                string = recentDeleteFragment.getString(R.string.__res_0x7f1173a7);
            }
            checkBox2.setText(string);
        }
        Lazy lazy = RecentDeleteMobUtils.LIZ;
        int i = !zIsChecked;
        int i2 = ((RecentDeleteFragment) aCListenerS45S0100000_8.l0).o;
        IAVMobService iAVMobServiceLIZ = RecentDeleteMobUtils.LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_cancel", i);
            eventMapBuilderNewBuilder.appendParam("item_cnt", i2);
            iAVMobServiceLIZ.onEventV3("recycle_bin_select_all", eventMapBuilderNewBuilder.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.recentdelete.RecentDeleteFragment$initClickListener$3", "com_ss_android_ugc_aweme_tools_external_recentdelete_RecentDeleteFragment$initClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ((FamiliarRemoveFriendDialogFragment) aCListenerS45S0100000_8.l0).getFamiliarFriendsViewModel().yy();
        ((FamiliarRemoveFriendDialogFragment) aCListenerS45S0100000_8.l0).mobClickEnterFriendListEvent();
        Context context = view.getContext();
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, c19391710n2.LJIIIZ(context2));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "friends_list");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friends_list", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment", "com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment$onViewCreated$4", "com_ss_android_ugc_aweme_friends_remove_FamiliarRemoveFriendDialogFragment$onViewCreated$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS45S0100000_8.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.rem10.FamiliarRemoveFriendDialogFragment$onViewCreated$4", "com_ss_android_ugc_aweme_friends_remove_FamiliarRemoveFriendDialogFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$80(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((SpecificMsgView) aCListenerS45S0100000_8.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iGroupServiceLIZLLL.LJIJJ(context, ((SpecificMsgView) aCListenerS45S0100000_8.l0).b);
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJLIL(((SpecificMsgView) aCListenerS45S0100000_8.l0).b, "group_owner_msg");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$81(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((SpecificMsgView) aCListenerS45S0100000_8.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SpecificMsgView specificMsgView = (SpecificMsgView) aCListenerS45S0100000_8.l0;
            String str = specificMsgView.b;
            String string = specificMsgView.getContext().getString(R.string.__res_0x7f1140df);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, str, string, 3, "search_page_button");
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJLIL(((SpecificMsgView) aCListenerS45S0100000_8.l0).b, "share_video");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_search_SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$82(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((SpecificMsgView) aCListenerS45S0100000_8.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SpecificMsgView specificMsgView = (SpecificMsgView) aCListenerS45S0100000_8.l0;
            String str = specificMsgView.b;
            String string = specificMsgView.getContext().getString(R.string.__res_0x7f113cda);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, str, string, 2, "search_page_button");
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJLIL(((SpecificMsgView) aCListenerS45S0100000_8.l0).b, "pics_and_videos");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$3", "com_ss_android_ugc_aweme_im_search_SpecificMsgView$initListener$$inlined$setNoDoubleClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$83(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String uid;
        String secUid;
        User user;
        User user2;
        aCListenerS45S0100000_8.getClass();
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        C0FTY c0fty = ((C0FX1) aCListenerS45S0100000_8.l0).d;
        String simpleName = null;
        if (c0fty != null && (user2 = c0fty.LIZIZ) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        C0FTY c0fty2 = ((C0FX1) aCListenerS45S0100000_8.l0).d;
        if (c0fty2 != null && (user = c0fty2.LIZIZ) != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        c1748700vUv.LIZIZ(null, uid, secUid);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.RecommendDataViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_module_session_viewholder_RecommendDataViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$84(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String uid;
        String secUid;
        User user;
        User user2;
        aCListenerS45S0100000_8.getClass();
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context context = view.getContext();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        C0FTY c0fty = ((C0FX1) aCListenerS45S0100000_8.l0).d;
        if (c0fty != null && (user2 = c0fty.LIZIZ) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        c0lkr.LIZIZ = uid;
        C0FTY c0fty2 = ((C0FX1) aCListenerS45S0100000_8.l0).d;
        if (c0fty2 != null && (user = c0fty2.LIZIZ) != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        c0lkr.LIZJ = secUid;
        c0lkr.LJI = "recommend_message_module";
        iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("tab_name", "highly_prospective_client");
        c1849320y7D.LJJIFFI("status_version", "企业版");
        c1849320y7D.LJJIFFI("click_type", "chat");
        C1866710yZG.LJFF("click_recommend_message_module", c1849320y7D.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS45S0100000_8.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.vie.RecommendDataViewHolder$2", "com_ss_android_ugc_aweme_im_sdk_module_session_viewholder_RecommendDataViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.dux.toast.PopupToast] */
    public static void LIZ$14(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        List<SubscribeChannel> channelList;
        SubscribeChannel subscribeChannel;
        List<Subcategory> subcategoryList;
        final C0FUG c0fug = (C0FUG) aCListenerS45S0100000_8.l0;
        SubscribePop subscribePop = c0fug.LIZIZ.LIZ;
        String simpleName = null;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            ArrayList arrayList = new ArrayList();
            List<Subcategory> subcategoryList2 = serviceAccount.getSubcategoryList();
            if (subcategoryList2 != null) {
                int i = 0;
                for (Object obj : subcategoryList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Subcategory subcategory2 = (Subcategory) obj;
                    ServiceAccount serviceAccount2 = c0fug.LIZIZ.LIZIZ;
                    if (serviceAccount2 != null && (subcategoryList = serviceAccount2.getSubcategoryList()) != null) {
                        subcategory = (Subcategory) CollectionsKt___CollectionsKt.getOrNull(subcategoryList, i);
                    } else {
                        subcategory = null;
                    }
                    List<SubscribeChannel> channelList2 = subcategory2.getChannelList();
                    if (channelList2 != null) {
                        int i3 = 0;
                        for (Object obj2 : channelList2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SubscribeChannel subscribeChannel2 = (SubscribeChannel) obj2;
                            if (subcategory == null || (channelList = subcategory.getChannelList()) == null || (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList, i3)) == null || subscribeChannel2.getSubStatus() != subscribeChannel.getSubStatus()) {
                                arrayList.add(new C390150FBi(subcategory2.getId(), subcategory2.getName(), subscribeChannel2.getId(), subscribeChannel2.getSubStatus()));
                            }
                            i3 = i4;
                        }
                    }
                    i = i2;
                }
            }
            if (arrayList.isEmpty()) {
                c0fug.LIZIZ(null);
            } else {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = DuxToastV2.LJ(DuxToastV2.INSTANCE, c0fug.LIZ.LIZ(), null, true, true, null, 50);
                CommonSubscribePanelTask commonSubscribePanelTask = c0fug.LIZIZ.LIZJ;
                if (commonSubscribePanelTask != null) {
                    commonSubscribePanelTask.LJ(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 162));
                }
                final C390130FBg c390130FBg = new C390130FBg(null, null, serviceAccount.getId(), arrayList, 6);
                CommonSubscribeApi.LJ(c390130FBg, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FUJ
                    @Override // X.InterfaceC390170FBk
                    public final void onFailure(Throwable th) {
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        c0fug.LIZ();
                    }

                    @Override // X.InterfaceC390170FBk
                    public final void onSuccess(BaseResponse baseResponse) {
                        BaseResponse baseResponse2 = baseResponse;
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                            c0fug.LIZIZ(c390130FBg);
                        } else {
                            c0fug.LIZ();
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.log1.OnlyCardPopPanelLogic$initPrimaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_logic_OnlyCardPopPanelLogic$initPrimaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Context context;
        Activity activity;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ContactPickerTitleBlock contactPickerTitleBlock = (ContactPickerTitleBlock) aCListenerS45S0100000_8.l0;
            ViewPropertyAnimator viewPropertyAnimator = contactPickerTitleBlock.C;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator duration = ((View) contactPickerTitleBlock.z.getValue()).animate().rotation(180.0f).setDuration(300L);
            contactPickerTitleBlock.C = duration;
            if (duration != null) {
                duration.start();
            }
            final ContactPickerTitleBlock contactPickerTitleBlock2 = (ContactPickerTitleBlock) aCListenerS45S0100000_8.l0;
            DuxPopover duxPopover = contactPickerTitleBlock2.D;
            int iIndexOf = 0;
            if (duxPopover == null || !duxPopover.isShowing()) {
                View view2 = (View) contactPickerTitleBlock2.z.getValue();
                DuxPopover duxPopover2 = contactPickerTitleBlock2.D;
                if (duxPopover2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                }
                C394640FSp c394640FSp = contactPickerTitleBlock2.d;
                if (c394640FSp != null) {
                    context = c394640FSp.LIZ;
                } else {
                    context = null;
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(false);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060f8b));
                    builder.LJJIIJZLJL = true;
                    builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                    C1366310lYA c1366310lYA = new C1366310lYA(activity);
                    c1366310lYA.LIZJ = Boolean.TRUE;
                    for (InterfaceC390660FDh interfaceC390660FDh : contactPickerTitleBlock2.s) {
                        C1366310lYA.LIZ(c1366310lYA, interfaceC390660FDh.getPageName(), new ALambdaS481S0200000_8(contactPickerTitleBlock2, interfaceC390660FDh, 61), false, 12);
                    }
                    C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
                    c1366290lY8LIZIZ.setElevation(100.0f);
                    if (contactPickerTitleBlock2.u.getValue() != null) {
                        iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends InterfaceC390660FDh>) contactPickerTitleBlock2.s, contactPickerTitleBlock2.u.getValue());
                    }
                    c1366290lY8LIZIZ.LIZLLL(iIndexOf);
                    builder.setView(c1366290lY8LIZIZ);
                    builder.setOutSideTouchable(true);
                    builder.LIZ(80);
                    builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0Fat
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                        public final void bubbleDismiss() {
                            ContactPickerTitleBlock contactPickerTitleBlock3 = contactPickerTitleBlock2;
                            ViewPropertyAnimator viewPropertyAnimator2 = contactPickerTitleBlock3.C;
                            if (viewPropertyAnimator2 != null) {
                                viewPropertyAnimator2.cancel();
                            }
                            ViewPropertyAnimator duration2 = ((View) contactPickerTitleBlock3.z.getValue()).animate().rotation(0.0f).setDuration(300L);
                            contactPickerTitleBlock3.C = duration2;
                            if (duration2 != null) {
                                duration2.start();
                            }
                        }
                    });
                    DuxPopover duxPopoverBuild = builder.build();
                    contactPickerTitleBlock2.D = duxPopoverBuild;
                    if (duxPopoverBuild != null) {
                        PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view2, 80, true, 0.0f, 0, (int) UExKt.dp(4), false);
                    }
                } else {
                    IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "ContactPickerTitleBlock activity not found when show pageSelectPopover");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.contactpicker.ContactPickerTitleBlock$setupLayoutParamsAndSubtitle$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerTitleBlock$setupLayoutParamsAndSubtitle$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Integer numValueOf;
        String str;
        Member member;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Context context = ((GroupInformationBlock) aCListenerS45S0100000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String title = ((GroupInformationBlock) aCListenerS45S0100000_8.l0).LJJIZ();
            GroupInformationBlock groupInformationBlock = (GroupInformationBlock) aCListenerS45S0100000_8.l0;
            String conversationId = groupInformationBlock.f3733t;
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Bundle bundle = new Bundle();
            bundle.putString(MiPushMessage.KEY_TITLE, title);
            bundle.putString("conversation_id", conversationId);
            bundle.putBoolean("is_group_info_split", groupInformationBlock instanceof C1834680xjb);
            C0FXW.LIZ(context, C1834580xjR.class, bundle);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((GroupInformationBlock) aCListenerS45S0100000_8.l0).f3733t);
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            int value = GroupRole.OWNER.getValue();
            String str2 = "";
            if (numValueOf != null && numValueOf.intValue() == value) {
                str = "owner";
            } else {
                int value2 = GroupRole.MANAGER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    str = "admin";
                } else {
                    int value3 = GroupRole.ORDINARY.getValue();
                    if (numValueOf == null || numValueOf.intValue() != value3) {
                        str = "";
                    } else {
                        str = "user";
                    }
                }
            }
            if (ConversationExtKt.LLILZ(conversationLJII)) {
                str2 = "2";
            } else if (ConversationExtKt.LLJJ(conversationLJII)) {
                str2 = ProfileManager.VERSION;
            }
            String str3 = C1848800y6N.LIZ;
            String conversationId2 = ((GroupInformationBlock) aCListenerS45S0100000_8.l0).f3733t;
            String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
            C1849320y7D c1849320y7D = (C1849320y7D) C1848800y6N.LIZLLL(C1723450uqC.LIZ().LJII(conversationId2));
            c1849320y7D.LJJIFFI("enter_from", "chat_setting");
            c1849320y7D.LJJIFFI("group_category", str2);
            c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
            c1849320y7D.LJJIFFI("user_role", str);
            C1866710yZG.LJFF("group_name_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupInformationBlock$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupInformationBlock$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Fb0] */
    public static void LIZ$51(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String string;
        Map<String, String> mapLJJIII;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            CallingInviteFiendLandScapeFragmentV2 callingInviteFiendLandScapeFragmentV2 = (CallingInviteFiendLandScapeFragmentV2) aCListenerS45S0100000_8.l0;
            callingInviteFiendLandScapeFragmentV2.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((CallingInviteFriendViewModelV2) callingInviteFiendLandScapeFragmentV2.UV()).A);
            arrayList.addAll(callingInviteFiendLandScapeFragmentV2.UV().pl1());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((IMContact) it.next()).getUidS());
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (!mutableList.isEmpty()) {
                String strPW = callingInviteFiendLandScapeFragmentV2.pW();
                if (strPW == null) {
                    strPW = "";
                }
                C1854550yFe.LJJJLIIL(mutableList.size() + 1, strPW, "click");
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "co_play"));
                mapHashMapOf.put("enter_from", "livesdk_co_play_invite_panel");
                IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy != null && (mapLJJIII = xrtcProxy.LJJIII(callingInviteFiendLandScapeFragmentV2.pW())) != null) {
                    if (mapLJJIII.containsKey("co_play_enter_from") && mapLJJIII.get("co_play_enter_from") != null) {
                        String str = mapLJJIII.get("co_play_enter_from");
                        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                        mapHashMapOf.put("co_play_enter_from", str);
                    }
                    if (mapLJJIII.containsKey("chat_type") && mapLJJIII.get("chat_type") != null) {
                        String str2 = mapLJJIII.get("chat_type");
                        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                        mapHashMapOf.put("co_play_chat_type", str2);
                    }
                }
                CreateGroupParams createGroupParams = new CreateGroupParams();
                createGroupParams.setCreateSource("30");
                createGroupParams.setGroupCreateType(16);
                IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy2 == null || (string = Long.valueOf(xrtcProxy2.LJIIJ()).toString()) == null) {
                    string = "0";
                }
                createGroupParams.setCoPlayroomId(string);
                createGroupParams.setMemberList(mutableList);
                createGroupParams.setMobExt(mapHashMapOf);
                createGroupParams.setMobTechnicalExt(mapHashMapOf);
                CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
                ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(callingInviteFiendLandScapeFragmentV2, 241);
                createGroupHelper.getClass();
                CreateGroupHelper.LIZJ(createGroupParams, aLambdaS892S0100000_8);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.CallingInviteFiendLandScapeFragmentV2$initViews$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_CallingInviteFiendLandScapeFragmentV2$initViews$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v52, types: [X.0Fav] */
    public static void LIZ$53(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ImageView hintRightImageView;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final GroupMemberDetailFragment groupMemberDetailFragment = (GroupMemberDetailFragment) aCListenerS45S0100000_8.l0;
            if (jElapsedRealtime - groupMemberDetailFragment.A >= 500) {
                if (groupMemberDetailFragment.y == null) {
                    groupMemberDetailFragment.UV();
                    Context context = groupMemberDetailFragment.getContext();
                    Intrinsics.checkNotNull(context);
                    ViewOnClickListenerC397130Fau viewOnClickListenerC397130Fau = new ViewOnClickListenerC397130Fau(context, new PopupWindow.OnDismissListener() { // from class: X.0Fav
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            groupMemberDetailFragment.kW(true, false);
                            groupMemberDetailFragment.A = SystemClock.elapsedRealtime();
                        }
                    });
                    groupMemberDetailFragment.y = viewOnClickListenerC397130Fau;
                    viewOnClickListenerC397130Fau.e = new ALambdaS945S0100000_8(groupMemberDetailFragment, 51);
                }
                ViewOnClickListenerC397130Fau viewOnClickListenerC397130Fau2 = ((GroupMemberDetailFragment) aCListenerS45S0100000_8.l0).y;
                if (viewOnClickListenerC397130Fau2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupMemberSortTypeMenu");
                    viewOnClickListenerC397130Fau2 = null;
                }
                if (viewOnClickListenerC397130Fau2.LIZIZ().isShowing()) {
                    ViewOnClickListenerC397130Fau viewOnClickListenerC397130Fau3 = ((GroupMemberDetailFragment) aCListenerS45S0100000_8.l0).y;
                    if (viewOnClickListenerC397130Fau3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("groupMemberSortTypeMenu");
                        viewOnClickListenerC397130Fau3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(viewOnClickListenerC397130Fau3.LIZIZ());
                    ((GroupMemberDetailFragment) aCListenerS45S0100000_8.l0).kW(true, false);
                } else {
                    ((GroupMemberDetailFragment) aCListenerS45S0100000_8.l0).kW(true, true);
                    ImTextTitleBar titleBar = ((GroupMemberDetailFragment) aCListenerS45S0100000_8.l0).getTitleBar();
                    if (titleBar != null && (hintRightImageView = titleBar.getHintRightImageView()) != null) {
                        GroupMemberDetailFragment groupMemberDetailFragment2 = (GroupMemberDetailFragment) aCListenerS45S0100000_8.l0;
                        ViewOnClickListenerC397130Fau viewOnClickListenerC397130Fau4 = groupMemberDetailFragment2.y;
                        if (viewOnClickListenerC397130Fau4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("groupMemberSortTypeMenu");
                            viewOnClickListenerC397130Fau4 = null;
                        }
                        int i = groupMemberDetailFragment2.p;
                        viewOnClickListenerC397130Fau4.getClass();
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(hintRightImageView, iArr);
                        IMBubbleLayout iMBubbleLayout = (IMBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnClickListenerC397130Fau4.LIZIZ().getContentView(), R.id.pl5);
                        iMBubbleLayout.measure(0, 0);
                        iMBubbleLayout.isArrowInBottomAndCalculatePadding(false);
                        iMBubbleLayout.setExpectArrowX(iMBubbleLayout.getMeasuredWidth() / 2);
                        iArr[0] = (iArr[0] + (hintRightImageView.getWidth() / 2)) - (iMBubbleLayout.getMeasuredWidth() / 2);
                        iArr[1] = ((iArr[1] + hintRightImageView.getMeasuredHeight()) - viewOnClickListenerC397130Fau4.c) + viewOnClickListenerC397130Fau4.j;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewOnClickListenerC397130Fau4.LIZIZ(), hintRightImageView, 0, iArr[0], iArr[1]);
                        if (i != 14) {
                            if (i == 18) {
                                viewOnClickListenerC397130Fau4.d = 18;
                            }
                        } else {
                            viewOnClickListenerC397130Fau4.d = 14;
                        }
                        viewOnClickListenerC397130Fau4.LIZJ(viewOnClickListenerC397130Fau4.d);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupMemberDetailFragment$updateSubTitleIfNot$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberDetailFragment$updateSubTitleIfNot$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String simpleName;
        String str;
        String str2;
        String conversationId;
        String strValueOf;
        String strLJJJI;
        String string;
        aCListenerS45S0100000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((GroupMemberAddFragment) aCListenerS45S0100000_8.l0).UV().R = true;
            C16ET c16etLIZ = C1726060uuP.LIZ("sslocal://add_friends?enter_from=group_member_invite", "add_friends");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
            List<InterfaceC393770FPg> list = C398680FdP.LIZ;
            GroupMemberAddFragment groupMemberAddFragment = (GroupMemberAddFragment) aCListenerS45S0100000_8.l0;
            EnterRelationParams enterRelationParams = groupMemberAddFragment.k;
            String str3 = "";
            if (enterRelationParams == null || (str = enterRelationParams.F) == null) {
                str = "";
            }
            String str4 = groupMemberAddFragment.s;
            if (str4 != null) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str4);
                HashMap map = new HashMap();
                map.put("enter_from", str);
                map.put("enter_method", "click_chat_detail_setting_add_friend");
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    str2 = "group";
                } else {
                    str2 = "private";
                }
                map.put("chat_type", str2);
                if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
                    conversationId = "";
                }
                map.put("conversation_id", conversationId);
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    strValueOf = "0";
                } else {
                    strValueOf = String.valueOf(C1754620veT.LJ(str4));
                }
                map.put("to_user_id", strValueOf);
                if (conversationLJII == null || (strLJJJI = ConversationExtKt.LJJJI(conversationLJII)) == null) {
                    strLJJJI = "";
                }
                map.put("group_category", strLJJJI);
                if (conversationLJII != null && (string = Integer.valueOf(conversationLJII.getMemberCount()).toString()) != null) {
                    str3 = string;
                }
                map.put("group_user_cnt", str3);
                C1866710yZG.LJFF("group_add_friend_click", map);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupMemberAddFragment$addFriendEntryForSocialGroup$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberAddFragment$addFriendEntryForSocialGroup$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        Iterable arrayList;
        String simpleName;
        aCListenerS45S0100000_8.getClass();
        if (!C1754050vdY.LJ().LIZ.getBoolean("key_show_recommend_fans_item", false)) {
            C1745020vOz.LJIIIIZZ(((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).c.getContext(), ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).c.getContext().getString(R.string.__res_0x7f1141e4), 0, 12);
            C1754050vdY.LJ().LIZ.storeBoolean("key_show_recommend_fans_item", true);
        }
        ImageView imageView = ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).r2().a;
        if (imageView != null && !imageView.isSelected()) {
            if (((RelationMemberListViewModel) ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).C).El1()) {
                view.setSelected(true);
            } else {
                C1745020vOz.LJII(((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).itemView.getContext(), R.string.__res_0x7f1141e5, 0, 12);
            }
        } else {
            RelationMemberListViewModel relationMemberListViewModel = (RelationMemberListViewModel) ((RelationMemberViewHolder) aCListenerS45S0100000_8.l0).C;
            relationMemberListViewModel.zl1().postValue(CollectionsKt__CollectionsKt.emptyList());
            List<IMContact> value = relationMemberListViewModel.Bl1().getValue();
            if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                arrayList = new ArrayList();
            }
            MutableLiveData<List<IMContact>> mutableLiveDataBl1 = relationMemberListViewModel.Bl1();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!C390820FDx.LIZ((IMContact) obj)) {
                    arrayList2.add(obj);
                }
            }
            mutableLiveDataBl1.postValue(arrayList2);
            relationMemberListViewModel.C = false;
            view.setSelected(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.RelationMemberViewHolder$showRecommendFanHeader$2", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_RelationMemberViewHolder$showRecommendFanHeader$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        String conversationId;
        long orderIndex;
        aCListenerS45S0100000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200) && ((OwnerMsgBaseViewHolder) aCListenerS45S0100000_8.l0).d != null) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = view.getContext();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            Message message = ((OwnerMsgBaseViewHolder) aCListenerS45S0100000_8.l0).d;
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            c0lkr.LIZLLL = conversationId;
            c0lkr.LJI = "message";
            c0lkr.LJII = "click_im_search_result";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            Message message2 = ((OwnerMsgBaseViewHolder) aCListenerS45S0100000_8.l0).d;
            if (message2 != null) {
                orderIndex = message2.getOrderIndex();
            } else {
                orderIndex = 0;
            }
            businessExtra.setTargetMsgOrderIndex(orderIndex);
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.groupowner.exp1.vie.OwnerMsgBaseViewHolder$clickListener$2$1", "com_ss_android_ugc_aweme_im_search_groupowner_exp_viewholder_OwnerMsgBaseViewHolder$clickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$77(Y.ACListenerS45S0100000_8 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS45S0100000_8.LIZ$77(Y.ACListenerS45S0100000_8, android.view.View):void");
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.dux.toast.PopupToast] */
    public static void LIZ$9(ACListenerS45S0100000_8 aCListenerS45S0100000_8, View view) {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        List<SubscribeChannel> channelList;
        SubscribeChannel subscribeChannel;
        List<Subcategory> subcategoryList;
        final NoticePopPanelPresenter noticePopPanelPresenter = (NoticePopPanelPresenter) aCListenerS45S0100000_8.l0;
        SubscribePop subscribePop = noticePopPanelPresenter.LIZIZ.LIZ;
        String simpleName = null;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            ArrayList arrayList = new ArrayList();
            List<Subcategory> subcategoryList2 = serviceAccount.getSubcategoryList();
            if (subcategoryList2 != null) {
                int i = 0;
                for (Object obj : subcategoryList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Subcategory subcategory2 = (Subcategory) obj;
                    ServiceAccount serviceAccount2 = noticePopPanelPresenter.LIZIZ.LIZIZ;
                    if (serviceAccount2 != null && (subcategoryList = serviceAccount2.getSubcategoryList()) != null) {
                        subcategory = (Subcategory) CollectionsKt___CollectionsKt.getOrNull(subcategoryList, i);
                    } else {
                        subcategory = null;
                    }
                    List<SubscribeChannel> channelList2 = subcategory2.getChannelList();
                    if (channelList2 != null) {
                        int i3 = 0;
                        for (Object obj2 : channelList2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SubscribeChannel subscribeChannel2 = (SubscribeChannel) obj2;
                            if (subcategory == null || (channelList = subcategory.getChannelList()) == null || (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList, i3)) == null || subscribeChannel2.getSubStatus() != subscribeChannel.getSubStatus()) {
                                arrayList.add(new C390150FBi(subcategory2.getId(), subcategory2.getName(), subscribeChannel2.getId(), subscribeChannel2.getSubStatus()));
                            }
                            i3 = i4;
                        }
                    }
                    i = i2;
                }
            }
            if (arrayList.isEmpty()) {
                noticePopPanelPresenter.LIZLLL(null);
            } else {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = DuxToastV2.LJ(DuxToastV2.INSTANCE, noticePopPanelPresenter.LIZ.LIZ(), null, true, true, null, 50);
                CommonSubscribePanelTask commonSubscribePanelTask = noticePopPanelPresenter.LIZIZ.LIZJ;
                if (commonSubscribePanelTask != null) {
                    commonSubscribePanelTask.LJ(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 156));
                }
                final C390130FBg c390130FBg = new C390130FBg(null, null, serviceAccount.getId(), arrayList, 6);
                CommonSubscribeApi.LJ(c390130FBg, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FUH
                    @Override // X.InterfaceC390170FBk
                    public final void onFailure(Throwable th) {
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        noticePopPanelPresenter.LIZJ();
                    }

                    @Override // X.InterfaceC390170FBk
                    public final void onSuccess(BaseResponse baseResponse) {
                        BaseResponse baseResponse2 = baseResponse;
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                            noticePopPanelPresenter.LIZLLL(c390130FBg);
                        } else {
                            noticePopPanelPresenter.LIZJ();
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS45S0100000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.NoticePopPanelPresenter$initPrimaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_NoticePopPanelPresenter$initPrimaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS45S0100000_8(RemindUpgradeMemberCountLimitDialog remindUpgradeMemberCountLimitDialog, TextView textView, int i) {
        this.$t = i;
        this.l0 = remindUpgradeMemberCountLimitDialog;
    }
}
