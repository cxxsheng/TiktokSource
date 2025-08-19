package Y;

import X.AbstractC1754990vf4;
import X.AbstractC1837100xnV;
import X.AbstractC1844090xym;
import X.AbstractC1857320yK7;
import X.C0B7U;
import X.C0FQE;
import X.C0G0D;
import X.C0KHD;
import X.C0LKL;
import X.C0MF3;
import X.C0XNL;
import X.C1032410crc;
import X.C1034450cuu;
import X.C1056600dUd;
import X.C1366290lY8;
import X.C1366310lYA;
import X.C1373505Ja;
import X.C1434605cj;
import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1730510v1a;
import X.C1736770vBg;
import X.C1736950vBy;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748700vUv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1810960x7L;
import X.C1811430x86;
import X.C1812460x9l;
import X.C1814770xDU;
import X.C1816950xH0;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1817880xIV;
import X.C1821610xOW;
import X.C1825320xUV;
import X.C1825410xUe;
import X.C1827900xYf;
import X.C1827920xYh;
import X.C1830590xd0;
import X.C1831300xe9;
import X.C1831510xeU;
import X.C1833180xhB;
import X.C1833540xhl;
import X.C1835340xkf;
import X.C1835510xkw;
import X.C1835520xkx;
import X.C1836440xmR;
import X.C1836450xmS;
import X.C1836550xmc;
import X.C1836680xmp;
import X.C1837960xot;
import X.C1838090xp6;
import X.C1838120xp9;
import X.C1838240xpL;
import X.C1838280xpP;
import X.C1838840xqJ;
import X.C1839000xqZ;
import X.C1839010xqa;
import X.C1839270xr0;
import X.C1840300xsf;
import X.C1841940xvJ;
import X.C1842280xvr;
import X.C1844280xz5;
import X.C1846430y2Y;
import X.C1847980y53;
import X.C1848060y5B;
import X.C1848230y5S;
import X.C1848240y5T;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1849790y7y;
import X.C1849880y87;
import X.C1850840y9f;
import X.C1851580yAr;
import X.C1853530yE0;
import X.C1853990yEk;
import X.C1854110yEw;
import X.C1854550yFe;
import X.C1857220yJx;
import X.C1857240yJz;
import X.C1857290yK4;
import X.C1857350yKA;
import X.C1857360yKB;
import X.C1859020yMr;
import X.C1865580yXR;
import X.C1865590yXS;
import X.C1865620yXV;
import X.C1866710yZG;
import X.C1866920yZb;
import X.C19405810pJ;
import X.C19912912ou;
import X.C20433414qf;
import X.C398470Fd4;
import X.C438850H2q;
import X.C559670LqU;
import X.C559680LqV;
import X.C579310Mh4;
import X.C817760Vvn;
import X.C970390bFa;
import X.InterfaceC1732920v5T;
import X.InterfaceC1740150vH8;
import X.InterfaceC1827910xYg;
import X.InterfaceC1828630xZq;
import X.InterfaceC1833140xh7;
import X.InterfaceC1835920xlb;
import X.InterfaceC1836480xmV;
import X.InterfaceC1838920xqR;
import X.InterfaceC1838940xqT;
import X.InterfaceC1847080y3b;
import X.InterfaceC1848130y5I;
import X.InterfaceC1854150yF0;
import X.InterfaceC581420MkT;
import X.RunnableC1893070zFm;
import Y.ACListenerS558S0100000_36;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.ui.RoundedLabelTitle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2;
import com.bytedance.android.xr.fusion.FeedShareInterPanelContainer;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.view.XrSafeNotifyBannerView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.jsb.XrtcJsbServiceImpl;
import com.bytedance.android.xr.impl.sdk.XrRingToneServiceImpl;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.ringtone.ui.XrRingToneDetailToneDlgFragment;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneDetailViewModel;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.android.xr.widget.dialog.FeedShareMoreFunctionDialog;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xrsdk.api.jsb.IXrtcJsbService;
import com.bytedance.android.xrsdk.api.jsb.JsbRoomState;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.common.utils.UExKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.ImSearchEnterChatMob;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDialog;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileViewModel;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordBottomSheetV2Opt;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupOwnerInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ImGroupSettingApi;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupUpdateResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarDetailActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.groupupgrade.GroupUpgradeConfirmBlock;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShareFeedTypeExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponSetStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.GroupInfoStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.BatchOperationType;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.FilteredChatListComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.SessionManagerTagSelectComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.SessionsManageComponent;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgPartRemindNewStyleSecondPageDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.viewmodel.UserActivePrivacyViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.safe.UnderAgeSafeTipsDialog;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment;
import com.ss.android.ugc.aweme.im.sdk.setting.JumpToLiveMemberShipSchemaSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.LiveVipFeatureIterationSetting;
import com.ss.android.ugc.aweme.im.sdk.share.CreateGroupShareUtil;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.ss.android.ugc.aweme.im.search.ui.SearchHistoryListVH;
import com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneEnterFrom;
import com.ss.android.ugc.aweme.im.service.model.XrMobRingToneEnterMethod;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.service.service.SceneType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanelV2;
import com.ss.android.ugc.aweme.im.share.utils.IMShareUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.permission.Permissions;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.tt.miniapp.debug.DebugSettingHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ACListenerS73S0100000_36 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05a0 A[PHI: r15
      0x05a0: PHI (r15v4 com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType) = 
      (r15v3 com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType)
      (r15v6 com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType)
     binds: [B:154:0x059e, B:146:0x04b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03ac  */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v42, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v43, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v50, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v52, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v53, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v15, types: [T, java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$61(Y.ACListenerS73S0100000_36 r97, android.view.View r98) {
        /*
            Method dump skipped, instructions count: 2394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$61(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static final void onClick$15(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ((C19405810pJ) aCListenerS73S0100000_36.l0).m2();
    }

    public ACListenerS73S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$75(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        RoundedLabelTitle roundedLabelTitle = (RoundedLabelTitle) aCListenerS73S0100000_36.l0;
        PlayMode playMode = PlayMode.PERSONAL_PK;
        InterfaceC1828630xZq interfaceC1828630xZq = roundedLabelTitle.d;
        if (interfaceC1828630xZq != null) {
            interfaceC1828630xZq.LIZ(playMode);
        }
    }

    public static final void onClick$76(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        RoundedLabelTitle roundedLabelTitle = (RoundedLabelTitle) aCListenerS73S0100000_36.l0;
        PlayMode playMode = PlayMode.TEAM_PK;
        InterfaceC1828630xZq interfaceC1828630xZq = roundedLabelTitle.d;
        if (interfaceC1828630xZq != null) {
            interfaceC1828630xZq.LIZ(playMode);
        }
    }

    public static final void onClick$0(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$0(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$1(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$1(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$10(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$10(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$11(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$11(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$12(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$12(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$16(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$13(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$17(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$14(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$18(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$15(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$19(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$16(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$2(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$2(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$20(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$17(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$21(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$18(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$22(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$19(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$23(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$20(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$24(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$21(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$25(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$22(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$26(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$23(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$27(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$24(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$28(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$25(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$29(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$26(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$3(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$3(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$30(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$27(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$31(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$28(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$32(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$29(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$33(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$30(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$34(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$31(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$35(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$32(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$36(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$33(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$37(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$34(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$38(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$35(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$39(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$36(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$4(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$4(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$40(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$37(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$41(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$38(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$42(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$39(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$43(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$40(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$44(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$41(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$45(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$42(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$46(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$43(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$47(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$44(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$48(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$45(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$49(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$46(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$5(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$5(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$50(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$47(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$51(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$48(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$52(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$49(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$53(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$50(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$54(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$51(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$55(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$52(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$56(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$53(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$57(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$54(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$58(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$55(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$59(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$56(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$6(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$6(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$60(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$57(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$61(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$58(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$62(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$59(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$63(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$60(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$64(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$61(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$65(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$62(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$66(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$63(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$67(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$64(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$68(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$65(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$69(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$66(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$7(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$7(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$70(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$67(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$71(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$68(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$72(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$69(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$73(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$70(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$74(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$71(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$77(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        C0B7U c0b7u;
        C1859020yMr c1859020yMr = (C1859020yMr) aCListenerS73S0100000_36.l0;
        if (c1859020yMr.y != null && (c0b7u = c1859020yMr.D) != null) {
            c0b7u.LLILII(c1859020yMr.B, 2, view.getContext(), c1859020yMr.y);
        }
    }

    public static final void onClick$78(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.V3();
        }
    }

    public static final void onClick$8(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$8(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$82(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.R3();
        }
    }

    public static final void onClick$83(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.S3();
        }
    }

    public static final void onClick$84(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.U3();
        }
    }

    public static final void onClick$85(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.W3();
        }
    }

    public static final void onClick$86(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.V3();
        }
    }

    public static final void onClick$9(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS73S0100000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS73S0100000_36.class.getName());
            LIZ$9(aCListenerS73S0100000_36, view);
        }
    }

    public static final void onClick$13(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1827910xYg interfaceC1827910xYg;
        C1827900xYf c1827900xYf = (C1827900xYf) aCListenerS73S0100000_36.l0;
        int adapterPosition = c1827900xYf.getAdapterPosition();
        if (adapterPosition != -1 && ((EffectModel) ((ArrayList) c1827900xYf.d.a).get(adapterPosition)).isEnabled && (interfaceC1827910xYg = c1827900xYf.d.b) != null && interfaceC1827910xYg.onItemClick(adapterPosition)) {
            C1827920xYh c1827920xYh = c1827900xYf.d;
            c1827920xYh.c = adapterPosition;
            c1827920xYh.notifyDataSetChanged();
        }
    }

    public static final void onClick$79(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && !C1866920yZb.LIZ(imTextTitleBar.getContext()) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.T3();
        }
    }

    public static final void onClick$80(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && !C1866920yZb.LIZ(imTextTitleBar.getContext()) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.Y3();
        }
    }

    public static final void onClick$81(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        InterfaceC1847080y3b interfaceC1847080y3b;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aCListenerS73S0100000_36.l0;
        imTextTitleBar.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && !C1866920yZb.LIZ(imTextTitleBar.getContext()) && (interfaceC1847080y3b = imTextTitleBar.f10877O) != null) {
            interfaceC1847080y3b.X3();
        }
    }

    public static void LIZ$18(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        Disposable disposableZk1;
        IMShareProfileDialog.IMShareProfileModel iMShareProfileModel = (IMShareProfileDialog.IMShareProfileModel) aCListenerS73S0100000_36.l0;
        Disposable disposable = iMShareProfileModel.g;
        if (disposable != null) {
            disposable.dispose();
        }
        IMShareProfileViewModel iMShareProfileViewModel = iMShareProfileModel.f;
        String simpleName = null;
        if (iMShareProfileViewModel != null && (disposableZk1 = iMShareProfileViewModel.Zk1(iMShareProfileModel.a, iMShareProfileModel.e)) != null) {
            IMExtKt.autoDispose(disposableZk1, iMShareProfileModel.h);
        } else {
            disposableZk1 = null;
        }
        iMShareProfileModel.g = disposableZk1;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$initStatusView$1$1$1", "com_ss_android_ugc_aweme_im_business_shareprofiledialog_IMShareProfileDialog$initStatusView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        ImAvatarPreviewFragment imAvatarPreviewFragment = (ImAvatarPreviewFragment) aCListenerS73S0100000_36.l0;
        InterfaceC1833140xh7 interfaceC1833140xh7 = imAvatarPreviewFragment.y;
        if (interfaceC1833140xh7 != null) {
            PlatformAbility.LIZIZ.getProfile().LJIILL();
            interfaceC1833140xh7.LJIIJ(12);
        }
        C1833180xhB.LIZ(imAvatarPreviewFragment.w, "change_group_profile_pic");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ImAvatarPreviewFragment$initParams$4", "com_ss_android_ugc_aweme_im_sdk_detail_ImAvatarPreviewFragment$initParams$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        ((SearchGenericEffectViewContainer) aCListenerS73S0100000_36.l0).LIZJ();
        ((SearchGenericEffectViewContainer) aCListenerS73S0100000_36.l0).LJIJJ(new C1825410xUe("click_icon"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.StickerSearchEntranceView$createSearchGenericEffectView$1", "com_ss_android_ugc_aweme_sticker_view_internal_search_StickerSearchEntranceView$createSearchGenericEffectView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        ((C1825320xUV) aCListenerS73S0100000_36.l0).LIZJ();
        ((C1825320xUV) aCListenerS73S0100000_36.l0).LJIJJ(new C1825410xUe("click_icon"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.StickerSearchEntranceView$createSearchStickerView$1", "com_ss_android_ugc_aweme_sticker_view_internal_search_StickerSearchEntranceView$createSearchStickerView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$14(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        C19405810pJ c19405810pJ = (C19405810pJ) aCListenerS73S0100000_36.l0;
        User user = c19405810pJ.c;
        if (user != null && c19405810pJ.k != null) {
            if (c19405810pJ.w == null && C1730510v1a.LIZ(user.getUid())) {
                c19405810pJ.k2("click");
                HashMap map = new HashMap();
                map.put("enter_from", c19405810pJ.r);
                map.put("click_from", c19405810pJ.r);
                map.put("enter_method", c19405810pJ.r);
                map.put("is_online", String.valueOf(c19405810pJ.s));
                C1853990yEk c1853990yEk = new C1853990yEk();
                c1853990yEk.LIZLLL = map;
                c1853990yEk.LJFF = 72;
                SceneType sceneType = SceneType.SCENE_TYPE_RAW_FRIEND;
                Intrinsics.checkNotNullParameter(sceneType, "<set-?>");
                c1853990yEk.LIZ = sceneType;
                c1853990yEk.LIZJ = c19405810pJ.c;
                c1853990yEk.LJ = new C1854110yEw(0, c19405810pJ.r);
                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getFeedService().LJIILIIL(c19405810pJ.k, c1853990yEk);
                return;
            }
            c19405810pJ.m2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        MutableLiveData mutableLiveData;
        Music music;
        String enterMethod;
        JumpRingToneParams jumpRingToneParams;
        ((XrRingToneDetailToneDlgFragment) aCListenerS73S0100000_36.l0).logPanelClick("use_same");
        XrRingToneDetailViewModel xrRingToneDetailViewModel = ((XrRingToneDetailToneDlgFragment) aCListenerS73S0100000_36.l0).viewModel;
        String simpleName = null;
        if (xrRingToneDetailViewModel != null && (mutableLiveData = xrRingToneDetailViewModel.e) != null && (music = (Music) mutableLiveData.getValue()) != null) {
            XrRingToneDetailToneDlgFragment xrRingToneDetailToneDlgFragment = (XrRingToneDetailToneDlgFragment) aCListenerS73S0100000_36.l0;
            JumpRingToneParams jumpRingToneParams2 = xrRingToneDetailToneDlgFragment.params;
            if (jumpRingToneParams2 != null) {
                enterMethod = jumpRingToneParams2.getEnterMethod();
            } else {
                enterMethod = null;
            }
            JumpRingToneParams jumpRingToneParams3 = xrRingToneDetailToneDlgFragment.params;
            if (jumpRingToneParams3 != null) {
                jumpRingToneParams = new JumpRingToneParams(jumpRingToneParams3.getMusicId(), jumpRingToneParams3.getEnterFrom(), XrMobRingToneEnterMethod.CLICK_CALL_RINGTONE_SET_PANEL_USE_SAME.getValue(), jumpRingToneParams3.getNoticeType(), jumpRingToneParams3.getMediaType(), jumpRingToneParams3.getToUserId());
                if (enterMethod == null) {
                    enterMethod = "";
                }
                jumpRingToneParams.setRingtoneSetPanelEnterMethod(enterMethod);
            } else {
                jumpRingToneParams = null;
            }
            XrRingToneMediatorViewModel xrRingToneMediatorViewModel = xrRingToneDetailToneDlgFragment.mediatorViewModel;
            if (xrRingToneMediatorViewModel != null) {
                Context contextRequireContext = xrRingToneDetailToneDlgFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                xrRingToneMediatorViewModel.el1(contextRequireContext, music, jumpRingToneParams, R.string.__res_0x7f11bb3d);
            }
            xrRingToneDetailToneDlgFragment.dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.XrRingToneDetailToneDlgFragment$initViews$1", "com_bytedance_android_xr_ringtone_ui_XrRingToneDetailToneDlgFragment$initViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        FragmentActivity fragmentActivity;
        ((XrRingToneDetailToneDlgFragment) aCListenerS73S0100000_36.l0).logPanelClick("set_mine");
        JumpRingToneParams jumpRingToneParams = ((XrRingToneDetailToneDlgFragment) aCListenerS73S0100000_36.l0).params;
        String simpleName = null;
        if (jumpRingToneParams != null) {
            JumpRingToneParams jumpRingToneParams2 = new JumpRingToneParams(null, jumpRingToneParams.getEnterFrom(), XrMobRingToneEnterMethod.CLICK_CALL_RINGTONE_SET_PANEL_SET_MINE.getValue(), jumpRingToneParams.getNoticeType(), jumpRingToneParams.getMediaType(), jumpRingToneParams.getToUserId());
            jumpRingToneParams2.setRingtoneSetPanelEnterFrom(jumpRingToneParams.getEnterFrom());
            jumpRingToneParams2.setRingtoneSetPanelEnterMethod(jumpRingToneParams.getEnterMethod());
            if (Intrinsics.areEqual(jumpRingToneParams.getEnterFrom(), XrMobRingToneEnterFrom.CHAT_CALL_DETAIL.getValue())) {
                Hive.INSTANCE.getClass();
                IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
                Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                if (activityLJ instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activityLJ;
                } else {
                    fragmentActivity = null;
                }
                if (iXrRingToneService != null) {
                    iXrRingToneService.LIZ(fragmentActivity, jumpRingToneParams2);
                }
            } else {
                PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIJL(XQContextImpl.LJIIIIZZ().LJ(), jumpRingToneParams2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.XrRingToneDetailToneDlgFragment$initViews$2", "com_bytedance_android_xr_ringtone_ui_XrRingToneDetailToneDlgFragment$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        Long lSafeToLong;
        XrEvnModel xrEvnModel;
        aCListenerS73S0100000_36.getClass();
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
            xrEvnModel.setEnterMethodForFollow("roomer_list");
        }
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        String strLJI = ((C1811430x86) aCListenerS73S0100000_36.l0).LIZIZ.LJI();
        String simpleName = null;
        if (strLJI != null) {
            lSafeToLong = ExtKt.safeToLong(strLJI);
        } else {
            lSafeToLong = null;
        }
        String strLJFF = ((C1811430x86) aCListenerS73S0100000_36.l0).LIZIZ.LJFF();
        Boolean bool = Boolean.FALSE;
        xrFeedShareSceneManager.getClass();
        XrFeedShareSceneManager.LJJJJJ(bool, lSafeToLong, strLJFF);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.w.di.XrParticipantViewHolder$bind$1", "com_bytedance_android_xr_widget_dialog_XrParticipantViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String str;
        InputMethodManager inputMethodManager;
        ((RawFriendListItemViewHolder) aCListenerS73S0100000_36.l0).p2("click");
        RawFriendListItemViewHolder rawFriendListItemViewHolder = (RawFriendListItemViewHolder) aCListenerS73S0100000_36.l0;
        User user = rawFriendListItemViewHolder.p;
        String simpleName = null;
        if (user != null) {
            if (rawFriendListItemViewHolder.w == null && C1730510v1a.LIZ(user.getUid())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                FriendList friendList = rawFriendListItemViewHolder.n;
                if (friendList != null && friendList.usedForRecent) {
                    str = "friends_list_recent_visit";
                } else {
                    str = "friends_list";
                }
                linkedHashMap.put("enter_from", str);
                rawFriendListItemViewHolder.r.put("previous_page", rawFriendListItemViewHolder.c.LJI());
                linkedHashMap.put("click_from", str);
                linkedHashMap.put("enter_method", str);
                linkedHashMap.put("is_online", String.valueOf(rawFriendListItemViewHolder.C));
                InterfaceC1854150yF0 feedService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getFeedService();
                DmtTextView dmtTextView = rawFriendListItemViewHolder.k;
                C1853990yEk c1853990yEk = new C1853990yEk();
                SceneType sceneType = SceneType.SCENE_TYPE_RAW_FRIEND;
                Intrinsics.checkNotNullParameter(sceneType, "<set-?>");
                c1853990yEk.LIZ = sceneType;
                c1853990yEk.LIZJ = user;
                c1853990yEk.LIZLLL = linkedHashMap;
                c1853990yEk.LJFF = 72;
                c1853990yEk.LJ = new C1854110yEw(0, str);
                feedService.LJIILIIL(dmtTextView, c1853990yEk);
                Object systemService = rawFriendListItemViewHolder.k.getContext().getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    inputMethodManager.hideSoftInputFromWindow(rawFriendListItemViewHolder.k.getWindowToken(), 0);
                }
            } else {
                rawFriendListItemViewHolder.t2();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.fri3.RawFriendListItemViewHolder$bindUserActiveStatus$1$1$onActiveStatusUpdate$2", "com_ss_android_ugc_aweme_friends_friendlist_RawFriendListItemViewHolder$bindUserActiveStatus$1$1$onActiveStatusUpdate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String string;
        String strLJJLIIIJLLLLLLLZ;
        Function0<Unit> function0 = ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).nextListener;
        if (function0 != null) {
            function0.invoke();
        }
        Bundle arguments = ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from", "")) == null) {
            string = "";
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).conversationId;
        String simpleName = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        C1835340xkf c1835340xkf = new C1835340xkf("im_message_publish_onboarding_btn_click", c20433414qfLIZ.LJII(str2), string, "click_start");
        GroupMsgPublishCheckDialog groupMsgPublishCheckDialog = (GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0;
        Map<String, String> map = groupMsgPublishCheckDialog.mobExt;
        GroupValidateInfoResponse groupValidateInfoResponse = groupMsgPublishCheckDialog.response;
        if (groupValidateInfoResponse != null && (strLJJLIIIJLLLLLLLZ = groupValidateInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            str = strLJJLIIIJLLLLLLLZ;
        }
        c1835340xkf.LJIIL(str, map);
        ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pu.che1.GroupMsgPublishCheckDialog$bindActionView$1", "com_ss_android_ugc_aweme_im_business_chat_feature_publish_check_GroupMsgPublishCheckDialog$bindActionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String string;
        String strLJJLIIIJLLLLLLLZ;
        ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).dismiss();
        Bundle arguments = ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from", "")) == null) {
            string = "";
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = ((GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0).conversationId;
        String simpleName = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        C1835340xkf c1835340xkf = new C1835340xkf("im_message_publish_onboarding_btn_click", c20433414qfLIZ.LJII(str2), string, "click_close");
        GroupMsgPublishCheckDialog groupMsgPublishCheckDialog = (GroupMsgPublishCheckDialog) aCListenerS73S0100000_36.l0;
        Map<String, String> map = groupMsgPublishCheckDialog.mobExt;
        GroupValidateInfoResponse groupValidateInfoResponse = groupMsgPublishCheckDialog.response;
        if (groupValidateInfoResponse != null && (strLJJLIIIJLLLLLLLZ = groupValidateInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            str = strLJJLIIIJLLLLLLLZ;
        }
        c1835340xkf.LJIIL(str, map);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pu.che1.GroupMsgPublishCheckDialog$initView$1", "com_ss_android_ugc_aweme_im_business_chat_feature_publish_check_GroupMsgPublishCheckDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        AppCompatCheckBox appCompatCheckBox = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mRoomManagerCb;
        String simpleName = null;
        if (appCompatCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoomManagerCb");
            appCompatCheckBox = null;
        }
        Boolean boolValueOf = Boolean.valueOf(appCompatCheckBox.isChecked());
        AppCompatCheckBox appCompatCheckBox2 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mGiftTwentyCb;
        if (appCompatCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGiftTwentyCb");
            appCompatCheckBox2 = null;
        }
        Boolean boolValueOf2 = Boolean.valueOf(appCompatCheckBox2.isChecked());
        AppCompatCheckBox appCompatCheckBox3 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mTimeTwentyCb;
        if (appCompatCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTimeTwentyCb");
            appCompatCheckBox3 = null;
        }
        Boolean boolValueOf3 = Boolean.valueOf(appCompatCheckBox3.isChecked());
        AppCompatCheckBox appCompatCheckBox4 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mLevelTwentyCb;
        if (appCompatCheckBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLevelTwentyCb");
            appCompatCheckBox4 = null;
        }
        C1854550yFe.LJLJJI(boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(appCompatCheckBox4.isChecked()));
        DmtTextView dmtTextView = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mInviteTxt;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView = null;
        }
        if (dmtTextView.isEnabled()) {
            ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).doRealInviteCoreMember();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            String str = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mConversationId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                str = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(str);
            if (conversationLJII != null) {
                C1754270vdu.LIZLLL().LJIIZILJ(conversationLJII);
            }
            Message message = ((LiveFansGroupOwnerInviteCellUI) aCListenerS73S0100000_36.l0).mMessage;
            if (message != null) {
                C1736770vBg.LIZJ(message, true, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI$initListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_livefansgroupownerinvite_LiveFansGroupOwnerInviteCellUI$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        int i;
        aCListenerS73S0100000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C16ET c16etLIZ = C1726060uuP.LIZ("//im/group/open_schema", "public_group_create_page");
            c16etLIZ.LIZJ.putExtra("target", "create_public_group");
            c16etLIZ.LIZJ.putExtra("biz_line", 999);
            c16etLIZ.LIZJ.putExtra("biz_scene", "comment_create_group");
            c16etLIZ.LIZJ.putExtra("source", "public_group_base");
            if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
                i = 1900;
            } else {
                i = 1000;
            }
            c16etLIZ.LIZJ.putExtra("group_type", i);
            c16etLIZ.LIZJ.putExtra("enter_from", ((C1837960xot) aCListenerS73S0100000_36.l0).LIZIZ);
            c16etLIZ.LIZJ.putExtra("enter_method", ((C1837960xot) aCListenerS73S0100000_36.l0).LIZJ);
            c16etLIZ.LIZJ.putExtra("start_time", jCurrentTimeMillis);
            c16etLIZ.LIZJ.putExtra("check_source", 1);
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
            String str = C1848800y6N.LIZ;
            C1837960xot c1837960xot = (C1837960xot) aCListenerS73S0100000_36.l0;
            C1848800y6N.LJJIJLIJ(c1837960xot.LIZIZ, c1837960xot.LIZJ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.pic.placerender.CreatePublicGroupPlaceRender$getPlaceItemView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_picker_placerender_CreatePublicGroupPlaceRender$getPlaceItemView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        XrSafeNotifyBannerView xrSafeNotifyBannerView = ((AvCallViewDelegate) aCListenerS73S0100000_36.l0).C1;
        if (xrSafeNotifyBannerView != null) {
            xrSafeNotifyBannerView.setVisibility(8);
        }
        XrRoomInfo xrRoomInfo = ((AvCallViewDelegate) aCListenerS73S0100000_36.l0).e;
        if (xrRoomInfo != null) {
            xrRoomInfo.LJJJJIZL = false;
        }
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJJIL("close", C1816950xH0.LIZ(xrRoomInfo), C1816950xH0.LIZLLL(((AvCallViewDelegate) aCListenerS73S0100000_36.l0).e), C1816950xH0.LJ(((AvCallViewDelegate) aCListenerS73S0100000_36.l0).e), null, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallViewDelegate$findView$1", "com_bytedance_android_xr_fusion_AvCallViewDelegate$findView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        GroupInvitePasswordV2Helper pwdHelper = ((GroupInvitePasswordBottomSheetV2Opt) aCListenerS73S0100000_36.l0).getPwdHelper();
        GroupInvitePasswordBottomSheetV2Opt dialog = (GroupInvitePasswordBottomSheetV2Opt) aCListenerS73S0100000_36.l0;
        pwdHelper.getClass();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJJLL("group_wx_command_copy_click", pwdHelper.LIZIZ.LIZIZ, pwdHelper.LIZJ(), pwdHelper.LIZIZ.LJIILJJIL, "success", "kouling");
        C1839270xr0.LIZIZ.LJIILJJIL(dialog, pwdHelper.LIZIZ, new ALambdaS867S0100000_36(pwdHelper, 318));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.op.GroupInvitePasswordBottomSheetV2Opt$initSingleChannel4CreateGroup$singleChannelBtnClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_dialog_opt_GroupInvitePasswordBottomSheetV2Opt$initSingleChannel4CreateGroup$singleChannelBtnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        GroupVerifyInfo groupVerifyInfo;
        String ownerUid;
        String ownerSecUid;
        GroupOwnerInfo groupOwner;
        GroupOwnerInfo groupOwner2;
        AbstractC1837100xnV viewModel = ((IMEnterGroupDialog) aCListenerS73S0100000_36.l0).getViewModel();
        String simpleName = null;
        if (viewModel != null && (groupVerifyInfo = viewModel.D) != null && !TextUtils.isEmpty(groupVerifyInfo.getInviterUserId())) {
            C1748700vUv c1748700vUv = C1748700vUv.LIZ;
            GroupVerifyInfo groupVerifyInfo2 = viewModel.D;
            if (groupVerifyInfo2 != null && (groupOwner2 = groupVerifyInfo2.getGroupOwner()) != null) {
                ownerUid = groupOwner2.getOwnerUid();
            } else {
                ownerUid = null;
            }
            GroupVerifyInfo groupVerifyInfo3 = viewModel.D;
            if (groupVerifyInfo3 != null && (groupOwner = groupVerifyInfo3.getGroupOwner()) != null) {
                ownerSecUid = groupOwner.getOwnerSecUid();
            } else {
                ownerSecUid = null;
            }
            c1748700vUv.LIZIZ(null, ownerUid, ownerSecUid);
            viewModel.ml1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.IMEnterGroupDialog$initClickListener$2", "com_ss_android_ugc_aweme_im_group_impl_business_join_dialog_IMEnterGroupDialog$initClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String conversationId;
        int role;
        long conversationShortId;
        Member member;
        ((GroupUpgradeActivity) aCListenerS73S0100000_36.l0).getClass();
        String simpleName = null;
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LJII(((GroupUpgradeActivity) aCListenerS73S0100000_36.l0).getApplicationContext(), R.string.__res_0x7f114227, 0, 8);
        } else {
            final GroupUpgradeActivity groupUpgradeActivity = (GroupUpgradeActivity) aCListenerS73S0100000_36.l0;
            Conversation conversation = groupUpgradeActivity.l;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            Conversation conversation2 = groupUpgradeActivity.l;
            if (conversation2 != null && (member = conversation2.getMember()) != null) {
                role = member.getRole();
            } else {
                role = -1;
            }
            C1854550yFe.LLI(GroupConfigsManager.LJJJJJ(groupUpgradeActivity.l), conversationId, C1854550yFe.LJJIJIIJIL(role), ConversationExtKt.LJJJLZIJ(groupUpgradeActivity.l), true);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ImGroupSettingApi.LIZ.getClass();
            ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
            Conversation conversation3 = groupUpgradeActivity.l;
            if (conversation3 != null) {
                conversationShortId = conversation3.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            C1831510xeU.LIZJ(imGroupSettingApiLIZ.sendGroupUpdateRequest(Long.valueOf(conversationShortId), 1, ""), new ApiObserver<GroupUpdateResponse>() { // from class: X.0xef
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e instanceof ApiServerException) {
                        C1745020vOz.LJIIIIZZ(groupUpgradeActivity, ((ApiServerException) e).getErrorMsg(), 0, 12);
                        groupUpgradeActivity.Y3().setEnabled(false);
                        groupUpgradeActivity.X3();
                        return;
                    }
                    C1745020vOz.LJII(groupUpgradeActivity, R.string.__res_0x7f114227, 0, 12);
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(GroupUpdateResponse groupUpdateResponse) {
                    GroupUpdateResponse groupUpdateResponse2 = groupUpdateResponse;
                    if (groupUpdateResponse2 != null) {
                        GroupUpgradeActivity groupUpgradeActivity2 = groupUpgradeActivity;
                        long j = jCurrentTimeMillis;
                        String conversationId2 = null;
                        if (groupUpdateResponse2.status_code == 0) {
                            groupUpgradeActivity2.o = 1;
                            C1745020vOz.LJII(groupUpgradeActivity2, R.string.__res_0x7f11422b, 0, 12);
                            groupUpgradeActivity2.Z3(R.string.__res_0x7f114224, R.color.__res_0x7f060ea6, ContextCompat.getDrawable(groupUpgradeActivity2, R.color.__res_0x7f06002e), false);
                            C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
                            Conversation conversation4 = groupUpgradeActivity2.l;
                            if (conversation4 != null) {
                                conversationId2 = conversation4.getConversationId();
                            }
                            c561310Lt8.LIZJ("GroupUpgradeActivity", "upgrade", "/aweme/v1/im/group/update/", conversationId2, ProfileManager.VERSION, Long.valueOf(System.currentTimeMillis() - j), null, null, null);
                            return;
                        }
                        C561310Lt8 c561310Lt82 = C561310Lt8.LIZIZ;
                        Conversation conversation5 = groupUpgradeActivity2.l;
                        if (conversation5 != null) {
                            conversationId2 = conversation5.getConversationId();
                        }
                        c561310Lt82.LIZJ("GroupUpgradeActivity", "upgrade", "/aweme/v1/im/group/update/", conversationId2, "0", Long.valueOf(System.currentTimeMillis() - j), Integer.valueOf(groupUpdateResponse2.error_code), Integer.valueOf(groupUpdateResponse2.status_code), null);
                        C398470Fd4.LIZ(C1740710vI2.LIZJ(), groupUpdateResponse2.status_msg);
                        groupUpgradeActivity2.Y3().setEnabled(false);
                        groupUpgradeActivity2.X3();
                    }
                }
            }, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupUpgradeActivity$updateUi$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupUpgradeActivity$updateUi$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        final GroupAvatarDetailActivity groupAvatarDetailActivity = (GroupAvatarDetailActivity) aCListenerS73S0100000_36.l0;
        if (!groupAvatarDetailActivity.f10614m) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1140fc, 0, 12);
        } else if (PermissionUtils.checkExternalStoragePermission(groupAvatarDetailActivity) != 0 && Build.VERSION.SDK_INT < 29) {
            final C1838120xp9 c1838120xp9 = new C1838120xp9(groupAvatarDetailActivity);
            Permissions.requestPermissions(groupAvatarDetailActivity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new Permissions.Callback() { // from class: X.0xp8
                @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
                public final void onRequestPermissionResult(String[] strArr, int[] iArr) {
                    C1838120xp9 c1838120xp92 = c1838120xp9;
                    QmiHandler.removeCallbacksAndMessages2(c1838120xp92.LIZIZ, null);
                    if (c1838120xp92.LIZJ) {
                        c1838120xp92.LIZ.LIZJ();
                    }
                    c1838120xp92.LIZJ = false;
                    if (iArr.length > 0) {
                        int i = iArr[0];
                        if (i == -1) {
                            if (!ActivityCompat.shouldShowRequestPermissionRationale(groupAvatarDetailActivity, strArr[0])) {
                                GroupAvatarDetailActivity groupAvatarDetailActivity2 = groupAvatarDetailActivity;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(groupAvatarDetailActivity2, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS558S0100000_36(groupAvatarDetailActivity2, 8)));
                                return;
                            }
                            return;
                        }
                        if (i != 0) {
                            return;
                        }
                        groupAvatarDetailActivity.Y3();
                    }
                }
            });
        } else {
            groupAvatarDetailActivity.Y3();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAvatarDetailActivity$initBottomListContainer$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAvatarDetailActivity$initBottomListContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        CouponDetail couponDetailLIZIZ;
        String couponMetaId;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1836440xmR c1836440xmR = ((C1836450xmS) aCListenerS73S0100000_36.l0).i;
            if (c1836440xmR != null && (couponDetailLIZIZ = c1836440xmR.LIZIZ()) != null && (couponMetaId = couponDetailLIZIZ.getCouponMetaId()) != null) {
                C1836440xmR c1836440xmR2 = ((C1836450xmS) aCListenerS73S0100000_36.l0).i;
                boolean z = true;
                if (c1836440xmR2 == null || c1836440xmR2.LIZ()) {
                    C1836450xmS c1836450xmS = (C1836450xmS) aCListenerS73S0100000_36.l0;
                    InterfaceC1836480xmV interfaceC1836480xmV = c1836450xmS.a;
                    C1836440xmR c1836440xmR3 = c1836450xmS.i;
                    if (c1836440xmR3 == null || c1836440xmR3.LIZJ() != CouponSetStatus.NotInOperation.getValue()) {
                        z = false;
                    }
                    interfaceC1836480xmV.selectCoupon(couponMetaId, z);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.fan8.JoinGroupGiftViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_chat_fanscoupon_JoinGroupGiftViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String enterFrom;
        aCListenerS73S0100000_36.getClass();
        C970390bFa.LIZ(((ImShareGroupDialog) aCListenerS73S0100000_36.l0).conversationId);
        IImGroupService groupService = IMInternalProxy.get().getGroupService();
        FragmentActivity activity = ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).getActivity();
        ImShareGroupDialog imShareGroupDialog = (ImShareGroupDialog) aCListenerS73S0100000_36.l0;
        String str = imShareGroupDialog.conversationId;
        MobParams mobParams = imShareGroupDialog.mobParams;
        String simpleName = null;
        if (mobParams != null) {
            enterFrom = mobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        groupService.LJJJJJ(19, activity, new MobParams(enterFrom, "share_group_dialog", null), str);
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).logGroupInvitePanelClick("token");
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ImShareGroupDialog$getSharePasswordCodeView$1$1", "com_ss_android_ugc_aweme_im_sdk_group_ImShareGroupDialog$getSharePasswordCodeView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String string;
        Bundle extras;
        aCListenerS73S0100000_36.getClass();
        C970390bFa.LIZ(((ImShareGroupDialog) aCListenerS73S0100000_36.l0).conversationId);
        InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
        FragmentActivity activity = ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).getActivity();
        C1839000xqZ c1839000xqZ = new C1839000xqZ(3, ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).conversationId);
        Pair[] pairArr = new Pair[2];
        SharePackage sharePackage = ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "chat";
        }
        pairArr[0] = TuplesKt.to("enter_from", string);
        pairArr[1] = TuplesKt.to("enter_method", "click_top_corner");
        c1839000xqZ.LJIIL = MapsKt__MapsKt.mapOf(pairArr);
        C1839010xqa c1839010xqaLIZ = c1839000xqZ.LIZ();
        String simpleName = null;
        interfaceC1838920xqRLJI.LJI(activity, c1839010xqaLIZ, null, null);
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).logGroupInvitePanelClick("qq");
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ImShareGroupDialog$getShareQQView$1$1", "com_ss_android_ugc_aweme_im_sdk_group_ImShareGroupDialog$getShareQQView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String string;
        Bundle extras;
        aCListenerS73S0100000_36.getClass();
        C970390bFa.LIZ(((ImShareGroupDialog) aCListenerS73S0100000_36.l0).conversationId);
        InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
        FragmentActivity activity = ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).getActivity();
        C1839000xqZ c1839000xqZ = new C1839000xqZ(1, ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).conversationId);
        Pair[] pairArr = new Pair[2];
        SharePackage sharePackage = ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).sharePackage;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "chat";
        }
        pairArr[0] = TuplesKt.to("enter_from", string);
        pairArr[1] = TuplesKt.to("enter_method", "click_top_corner");
        c1839000xqZ.LJIIL = MapsKt__MapsKt.mapOf(pairArr);
        String simpleName = null;
        interfaceC1838920xqRLJI.LJI(activity, c1839000xqZ.LIZ(), null, null);
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).logGroupInvitePanelClick("weixin");
        ((ImShareGroupDialog) aCListenerS73S0100000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ImShareGroupDialog$getShareWeiXinView$1$1", "com_ss_android_ugc_aweme_im_sdk_group_ImShareGroupDialog$getShareWeiXinView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$38(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        List<GroupInfoStruct> listEmptyList;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData;
        BatchInfoResponse value;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1835510xkw c1835510xkw = ((SelfFansBatchFragment) aCListenerS73S0100000_36.l0).e;
            if (c1835510xkw == null || (c1835520xkx = (C1835520xkx) c1835510xkw.LJIJ()) == null || (mutableLiveData = c1835520xkx.LIZ) == null || (value = mutableLiveData.getValue()) == null || (listEmptyList = value.LJJLJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((SelfFansBatchFragment) aCListenerS73S0100000_36.l0).uV(listEmptyList, BatchOperationType.Announcement, null);
            HashMap map = new HashMap();
            map.put("conversation_id", "");
            map.put("enter_from", "my_fans_group_page");
            C1866710yZG.LJFF("group_notice_button", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.SelfFansBatchFragment$onViewCreated$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_SelfFansBatchFragment$onViewCreated$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$39(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        List<GroupInfoStruct> listEmptyList;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData;
        BatchInfoResponse value;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1835510xkw c1835510xkw = ((SelfFansBatchFragment) aCListenerS73S0100000_36.l0).e;
            if (c1835510xkw == null || (c1835520xkx = (C1835520xkx) c1835510xkw.LJIJ()) == null || (mutableLiveData = c1835520xkx.LIZ) == null || (value = mutableLiveData.getValue()) == null || (listEmptyList = value.LJJLJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((SelfFansBatchFragment) aCListenerS73S0100000_36.l0).uV(listEmptyList, BatchOperationType.GroupDesc, null);
            C1854550yFe.LJJJJ(-1, "my_fans_group_page", "", "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.SelfFansBatchFragment$onViewCreated$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_SelfFansBatchFragment$onViewCreated$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        boolean z;
        String strLIZ;
        SessionManagerTagSelectComponent sessionManagerTagSelectComponent = (SessionManagerTagSelectComponent) ((SessionsManageComponent) aCListenerS73S0100000_36.l0).o.getValue();
        int size = 0;
        if (sessionManagerTagSelectComponent != null && sessionManagerTagSelectComponent.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            SessionManagerTagSelectComponent sessionManagerTagSelectComponent2 = (SessionManagerTagSelectComponent) ((SessionsManageComponent) aCListenerS73S0100000_36.l0).o.getValue();
            if (sessionManagerTagSelectComponent2 != null) {
                sessionManagerTagSelectComponent2.setVisibility(8, true);
                sessionManagerTagSelectComponent2.LJIJJLI(false);
            }
        } else {
            SessionManagerTagSelectComponent sessionManagerTagSelectComponent3 = (SessionManagerTagSelectComponent) ((SessionsManageComponent) aCListenerS73S0100000_36.l0).o.getValue();
            if (sessionManagerTagSelectComponent3 != null) {
                sessionManagerTagSelectComponent3.setVisibility(0, true);
                sessionManagerTagSelectComponent3.LJIJJLI(true);
                FilteredChatListComponent filteredChatListComponent = (FilteredChatListComponent) sessionManagerTagSelectComponent3.LJIILJJIL(FilteredChatListComponent.class);
                if (filteredChatListComponent != null) {
                    List<T> list = filteredChatListComponent.LJIJJ().mItems;
                    if (list != 0) {
                        size = list.size();
                    }
                    Integer numValueOf = Integer.valueOf(size);
                    if (numValueOf != null) {
                        numValueOf.intValue();
                        String str = C1848800y6N.LIZ;
                        int iIntValue = numValueOf.intValue();
                        InterfaceC1835920xlb value = sessionManagerTagSelectComponent3.i.LIZ().getValue();
                        if (value == null || (strLIZ = value.LIZ()) == null) {
                            strLIZ = "";
                        }
                        HashMap map = new HashMap();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(iIntValue);
                        map.put("cell_cnt", StringBuilderCache.release(sb));
                        map.put("filter", strLIZ);
                        C1866710yZG.LJFF("click_chat_manage_filter", map);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS73S0100000_36.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.unreadsessions.com3.SessionsManageComponent$onInflateView$3", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_unreadsessions_component_SessionsManageComponent$onInflateView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String strLIZJ;
        GroupMsgPartRemindNewStyleSecondPageDialog groupMsgPartRemindNewStyleSecondPageDialog = (GroupMsgPartRemindNewStyleSecondPageDialog) aCListenerS73S0100000_36.l0;
        GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController = groupMsgPartRemindNewStyleSecondPageDialog.controller;
        String simpleName = null;
        if (groupMsgPartRemindController != null) {
            List<C1434605cj> list = groupMsgPartRemindNewStyleSecondPageDialog.getList();
            IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
            AbstractC1754990vf4 abstractC1754990vf4 = groupMsgPartRemindController.LJ;
            if (abstractC1754990vf4 != null) {
                strLIZJ = abstractC1754990vf4.LIZJ();
            } else {
                strLIZJ = null;
            }
            iMessageListServiceLJI.LJIJ(strLIZJ, true);
            Conversation conversation = groupMsgPartRemindController.LIZLLL;
            if (conversation != null && !conversation.isMute()) {
                groupMsgPartRemindController.LIZ(new ALambdaS509S0200000_36(groupMsgPartRemindController, (GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController) list, (List<C1434605cj>) 40), new ALambdaS920S0100000_36(groupMsgPartRemindController, 256), true);
            } else {
                groupMsgPartRemindController.LIZJ(list, new ALambdaS509S0200000_36(groupMsgPartRemindController, (GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController) list, (List<C1434605cj>) 41), new ALambdaS920S0100000_36(groupMsgPartRemindController, 257));
            }
        }
        ((GroupMsgPartRemindNewStyleSecondPageDialog) aCListenerS73S0100000_36.l0).logOnEnSureBtnClick();
        ((GroupMsgPartRemindNewStyleSecondPageDialog) aCListenerS73S0100000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupMsgPartRemindNewStyleSecondPageDialog$initView$2", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgPartRemindNewStyleSecondPageDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        Bundle bundle;
        IMContact iMContactLJIILIIL;
        EditText editTextLIZLLL;
        Editable text;
        C1831300xe9 c1831300xe9 = ((ImFastReplyFragment) aCListenerS73S0100000_36.l0).pushReplyInputView;
        if (c1831300xe9 != null && (editTextLIZLLL = c1831300xe9.LIZLLL()) != null && (text = editTextLIZLLL.getText()) != null) {
            text.clear();
        }
        InterfaceC1848130y5I interfaceC1848130y5I = ((ImFastReplyFragment) aCListenerS73S0100000_36.l0).iFastReplyAdapter;
        String simpleName = null;
        if (interfaceC1848130y5I != null) {
            bundle = interfaceC1848130y5I.getBundle();
        } else {
            bundle = null;
        }
        InterfaceC1848130y5I interfaceC1848130y5I2 = ((ImFastReplyFragment) aCListenerS73S0100000_36.l0).iFastReplyAdapter;
        if (interfaceC1848130y5I2 != null) {
            iMContactLJIILIIL = interfaceC1848130y5I2.LJIILIIL();
        } else {
            iMContactLJIILIIL = null;
        }
        C1848060y5B.LIZ(bundle, iMContactLJIILIIL, "delete");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.fastreply.ImFastReplyFragment$initListener$3", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_inputpanel_fastreply_ImFastReplyFragment$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (PlatformAbility.LIZIZ.getSettings().LJIIIZ()) {
            C1847980y53 c1847980y53 = UserActivePrivacyHintDialogFragment.Companion;
            Context context = ((C1849790y7y) aCListenerS73S0100000_36.l0).itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c1847980y53.getClass();
            C1847980y53.LJ(supportFragmentManager, "popup", null);
        } else {
            C1726060uuP.LIZIZ("aweme://privacy/setting", "top_recommend_online_user");
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "setting");
        c1849320y7D.LJJIFFI("awe_type", "setting");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJIL(((C1849790y7y) aCListenerS73S0100000_36.l0).getAdapterPosition() + 1, "index");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context2 = ((C1849790y7y) aCListenerS73S0100000_36.l0).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ContextExtKt.LIZ(context2);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(((C1849790y7y) aCListenerS73S0100000_36.l0).e));
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.ada.OnlineListPrivacySettingViewHolder$bind$1", "com_ss_android_ugc_aweme_im_sdk_relations_adapter_OnlineListPrivacySettingViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws Throwable {
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            final UserActivePrivacyViewModel userActivePrivacyViewModel = ((UserActivePrivacyHintDialogFragment) aCListenerS73S0100000_36.l0).viewModel;
            if (userActivePrivacyViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                userActivePrivacyViewModel = null;
            }
            final C1848230y5S value = userActivePrivacyViewModel.a.getValue();
            if (value != null) {
                boolean z = true;
                final int i = !value.LJ ? 1 : 0;
                if (i != 1) {
                    z = false;
                }
                C1854550yFe.LLIIIJ("online_status_show_button_new", value.LJII, z);
                C1848240y5T c1848240y5T = userActivePrivacyViewModel.g;
                InterfaceC581420MkT interfaceC581420MkT = new InterfaceC581420MkT() { // from class: X.0y5P
                    @Override // X.InterfaceC581420MkT
                    public final void onSuccess() {
                        boolean z2;
                        IMLog.LIZIZ("UserActivePrivacyViewModel", "privacy setting change success");
                        if (i == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        userActivePrivacyViewModel.g.getClass();
                        UserActiveStatusManager.LJJIJIIJIL(z2, false);
                        Function1<? super Boolean, Unit> function1 = userActivePrivacyViewModel.e;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(z2));
                        }
                        userActivePrivacyViewModel.c.postValue(new C1848270y5W(z2));
                        userActivePrivacyViewModel.a.postValue(C1848230y5S.LIZ(value, 0, null, null, false, z2, 0, 0, null, 239));
                        userActivePrivacyViewModel.getClass();
                        if (z2) {
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity != null && (topActivity instanceof FragmentActivity)) {
                                C504990JkU.LIZ((FragmentActivity) topActivity).fl1(false, UserActiveFetchScene.SESSION_PULL);
                                return;
                            }
                            return;
                        }
                        userActivePrivacyViewModel.g.getClass();
                        if (C1754050vdY.LJ().LIZ.getInt("enable_enterprise_active_by_privacy", 0) != 1) {
                            return;
                        }
                        userActivePrivacyViewModel.c.postValue(new C1848250y5U(4, R.string.__res_0x7f113ad9));
                    }

                    @Override // X.InterfaceC581420MkT
                    public final void onFailed(Exception exc) {
                        userActivePrivacyViewModel.c.postValue(C1848340y5d.LIZ);
                    }
                };
                c1848240y5T.getClass();
                CommonNetApiUtil.LJI("enable_friend_active", i, interfaceC581420MkT);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.co.act8.UserActivePrivacyHintDialogFragment$setupOtherButtonClickListeners$5", "com_ss_android_ugc_aweme_im_sdk_relations_core_active_UserActivePrivacyHintDialogFragment$setupOtherButtonClickListeners$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String strLJIILLIIL;
        String strLJIIL;
        aCListenerS73S0100000_36.getClass();
        InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Bundle bundle = new Bundle();
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) ((C1849880y87) aCListenerS73S0100000_36.l0).LIZ;
        int i = 0;
        String str = "";
        if (recommendFriendsInfo == null || (strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false)) == null) {
            strLJIILLIIL = "";
        }
        RecommendFriendsInfo recommendFriendsInfo2 = (RecommendFriendsInfo) ((C1849880y87) aCListenerS73S0100000_36.l0).LIZ;
        if (recommendFriendsInfo2 != null && (strLJIIL = recommendFriendsInfo2.LJIIL()) != null) {
            str = strLJIIL;
        }
        if ((((Number) ImShareFeedTypeExperiment.LIZ.getValue()).intValue() & 1) != 0) {
            i = 2;
        }
        interaction.LIZJ(context, bundle, strLJIILLIIL, str, i);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(3, "online_dot");
        c1849320y7D.LJJIFFI("awe_type", "mention_feed");
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(((C1849880y87) aCListenerS73S0100000_36.l0).LIZ));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context2);
        c1736950vByLIZJ.getClass();
        if (C1736950vBy.LJIIIZ(activityLIZ)) {
            c1849320y7D.LJJIFFI("from_homepage_familiar", ProfileManager.VERSION);
        }
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS73S0100000_36.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.fastreply.MentionFeedComponent$onBind$1$1", "com_ss_android_ugc_aweme_im_sdk_relations_fastreply_MentionFeedComponent$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        XrRingToneInfo xrRingToneInfo;
        boolean zIsDigg;
        String value;
        String str;
        String strLJFF;
        XrMediaType xrMediaTypeLJIJJ;
        AvCallPanelContainer avCallPanelContainer = (AvCallPanelContainer) aCListenerS73S0100000_36.l0;
        XrRoomInfo xrRoomInfo = avCallPanelContainer.LJI;
        if (xrRoomInfo != null && (xrRingToneInfo = xrRoomInfo.LJII) != null) {
            RingToneInfoData ringToneInfoData = xrRingToneInfo.b;
            if (ringToneInfoData != null) {
                zIsDigg = ringToneInfoData.isDigg();
            } else {
                zIsDigg = false;
            }
            xrRingToneInfo.LJII(!zIsDigg);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", XrMobRingToneEnterFrom.CHAT_CALL_DETAIL.getValue());
            XrRoomInfo xrRoomInfo2 = avCallPanelContainer.LJI;
            String str2 = "";
            if (xrRoomInfo2 == null || (xrMediaTypeLJIJJ = xrRoomInfo2.LJIJJ()) == null || (value = xrMediaTypeLJIJJ.getValue()) == null) {
                value = "";
            }
            eventMapBuilderNewBuilder.appendParam("media_type", value);
            XrRoomInfo xrRoomInfo3 = avCallPanelContainer.LJI;
            if (xrRoomInfo3 != null && (strLJFF = C1816950xH0.LJFF(xrRoomInfo3)) != null) {
                str2 = strLJFF;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
            if (!zIsDigg) {
                str = "like";
            } else {
                str = "like_cancel";
            }
            eventMapBuilderNewBuilder.appendParam("button_name", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_banner_btn_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.fusion.AvCallPanelContainer", "com.bytedance.android.xr.fusion.AvCallPanelContainer$findView$2", "com_bytedance_android_xr_fusion_AvCallPanelContainer$findView$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallPanelContainer$findView$2", "com_bytedance_android_xr_fusion_AvCallPanelContainer$findView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        int length;
        SharePanelWidget sharePanelWidget = (SharePanelWidget) aCListenerS73S0100000_36.l0;
        sharePanelWidget.LJIIJ();
        String simpleName = null;
        if (!sharePanelWidget.c.onPreShare(sharePanelWidget.b.LIZIZ)) {
            CrashlyticsWrapper.log("SharePanelWidget cancel share by callback");
        } else {
            SharePanelViewModel sharePanelViewModel = sharePanelWidget.f;
            if (sharePanelViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel = null;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel.LIZJ());
            if (mutableList.isEmpty()) {
                DmtToast.makeNegativeToast(sharePanelWidget.e, R.string.__res_0x7f1112fb).show();
            } else {
                DmtEditText dmtEditText = sharePanelWidget.k;
                if (dmtEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    dmtEditText = null;
                }
                Editable text = dmtEditText.getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                if (length > Constants.LIZIZ) {
                    DmtToast.makeNegativeToast(sharePanelWidget.e, R.string.__res_0x7f11442a).show();
                } else {
                    sharePanelWidget.b.LIZIZ.getExtras().putString("is_with_create_group", ProfileManager.VERSION);
                    CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
                    Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(mutableList);
                    createGroupShareUtil.getClass();
                    if (!CreateGroupShareUtil.LIZ(CreateGroupShareUtil.LJFF(mutableSet))) {
                        CreateGroupShareUtil.LJ(mutableList, sharePanelWidget.b.LIZIZ, new ALambdaS920S0100000_36(sharePanelWidget, 426));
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
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$inflateSendLayout$2$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$inflateSendLayout$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039 A[PHI: r0
      0x0039: PHI (r0v16 com.ss.android.ugc.aweme.feed.model.Aweme) = (r0v15 com.ss.android.ugc.aweme.feed.model.Aweme), (r0v23 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:5:0x0015, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$55(Y.ACListenerS73S0100000_36 r12, android.view.View r13) {
        /*
            java.lang.Object r4 = r12.l0
            com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget r4 = (com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget) r4
            android.text.SpannableString r0 = r4.F
            r3 = 0
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.share.service.IShareUtilService r1 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            X.0y2i r0 = r4.b
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.extractAwemeFromSharePackage(r0)
            if (r0 != 0) goto L39
            X.0y2i r0 = r4.b
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZIZ
            android.os.Bundle r2 = r0.getExtras()
            java.lang.String r1 = "aid"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAwemeById(r1)
            if (r0 != 0) goto L39
        L31:
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget r0 = (com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget) r0
            r0.LIZLLL()
            goto L5c
        L39:
            java.lang.String r5 = r0.getAid()
            java.lang.String r6 = r0.getAuthorUid()
            java.lang.String r7 = X.C0FQE.LIZ()
            if (r7 != 0) goto L48
            r7 = r3
        L48:
            com.ss.ugc.aweme.ShareRiskWarningStruct r0 = r0.shareRiskWarning
            if (r0 == 0) goto L5a
            java.lang.String r8 = r0.remindType
        L4e:
            android.text.SpannableString r0 = r4.F
            java.lang.String r9 = java.lang.String.valueOf(r0)
            r10 = 0
            r11 = 1
            X.C1848800y6N.LJLLI(r5, r6, r7, r8, r9, r10, r11)
            goto L31
        L5a:
            r8 = r3
            goto L4e
        L5c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto Lb4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La8
            if (r0 == 0) goto Lb4
            java.lang.String r4 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> La8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La8
            r2.<init>()     // Catch: java.lang.Exception -> La8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La8
            r2.append(r0)     // Catch: java.lang.Exception -> La8
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> La8
            java.lang.String r0 = r12.toString()     // Catch: java.lang.Exception -> La8
            r2.append(r0)     // Catch: java.lang.Exception -> La8
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> La8
            if (r13 == 0) goto L95
            java.lang.Class r0 = r13.getClass()     // Catch: java.lang.Exception -> La8
            java.lang.String r3 = r0.getSimpleName()     // Catch: java.lang.Exception -> La8
        L95:
            r2.append(r3)     // Catch: java.lang.Exception -> La8
            r2.append(r1)     // Catch: java.lang.Exception -> La8
            r2.append(r4)     // Catch: java.lang.Exception -> La8
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> La8
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> La8
            r0.LIZ(r1)     // Catch: java.lang.Exception -> La8
            return
        La8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$updateSharingPanelStyle$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$updateSharingPanelStyle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$55(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.io.Serializable, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$56(Y.ACListenerS73S0100000_36 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$56(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$59(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        ((SearchHistoryListVH) aCListenerS73S0100000_36.l0).h2().setVisibility(8);
        ((SearchHistoryListVH) aCListenerS73S0100000_36.l0).e.a.clear();
        C1853530yE0.LJ(new ArrayList(0));
        C1857220yJx c1857220yJx = ((SearchHistoryListVH) aCListenerS73S0100000_36.l0).f;
        c1857220yJx.notifyItemRangeRemoved(0, c1857220yJx.getItemCount());
        C1866710yZG.onEventV3("im_search_history_clean");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.ui.SearchHistoryListVH$3", "com_ss_android_ugc_aweme_im_search_ui_SearchHistoryListVH$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        aCListenerS73S0100000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Context context = ((SearchResultContactVH) aCListenerS73S0100000_36.l0).a.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            EnterImSearchParams enterImSearchParams = new EnterImSearchParams((Activity) context);
            AbstractC1857320yK7 abstractC1857320yK7 = ((SearchResultContactVH) aCListenerS73S0100000_36.l0).y;
            if (abstractC1857320yK7 instanceof C1857240yJz) {
                enterImSearchParams.setType(1);
            } else if (abstractC1857320yK7 instanceof C559680LqV) {
                enterImSearchParams.setType(2);
            } else if (abstractC1857320yK7 instanceof C559670LqU) {
                enterImSearchParams.setType(3);
            } else if (abstractC1857320yK7 instanceof C1857290yK4) {
                enterImSearchParams.setType(5);
            }
            String str = ((SearchResultContactVH) aCListenerS73S0100000_36.l0).w.e;
            if (str == null) {
                str = "";
            }
            enterImSearchParams.setKeys(str);
            enterImSearchParams.setFrom("click_more_result");
            C1857360yKB.LIZ(enterImSearchParams);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.ui.SearchResultContactVH$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_ui_SearchResultContactVH$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String str;
        C559670LqU c559670LqU;
        Integer num;
        String string;
        String string2;
        ((SearchResultContactVH) aCListenerS73S0100000_36.l0).x2();
        String simpleName = null;
        if (ImSearchEnterChatMob.LIZ()) {
            C1857350yKA c1857350yKA = C1857350yKA.LIZ;
            SearchResultContactVH searchResultContactVH = (SearchResultContactVH) aCListenerS73S0100000_36.l0;
            ImSearchViewModel vm = searchResultContactVH.w;
            int i = searchResultContactVH.z;
            AbstractC1857320yK7 abstractC1857320yK7 = searchResultContactVH.y;
            c1857350yKA.getClass();
            Intrinsics.checkNotNullParameter(vm, "vm");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (vm.pA()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_recommended", str);
            if ((abstractC1857320yK7 instanceof C559670LqU) && (c559670LqU = (C559670LqU) abstractC1857320yK7) != null) {
                Integer numLIZIZ = c559670LqU.LIZIZ();
                if (numLIZIZ != null) {
                    linkedHashMap.put("online_status_timediff", String.valueOf(numLIZIZ.intValue()));
                }
                C0MF3 c0mf3 = c559670LqU.LJIIZILJ;
                if (c0mf3 != null && (string2 = Integer.valueOf(c0mf3.LIZ).toString()) != null) {
                    linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, string2);
                }
                C0MF3 c0mf32 = c559670LqU.LJIIZILJ;
                if (c0mf32 != null && (num = c0mf32.LIZIZ) != null && (string = num.toString()) != null) {
                    linkedHashMap.put("awe_type", string);
                }
            }
            C1857350yKA.LJ(Integer.valueOf(vm.a), vm.dl1(i), vm.f10885m, abstractC1857320yK7, "im_search_result_click", linkedHashMap);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.ui.SearchResultContactVH$bindSendMsgButtonClick$1", "com_ss_android_ugc_aweme_im_search_ui_SearchResultContactVH$bindSendMsgButtonClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        List<IMContact> listZk1;
        IMSharePostscriptPanel iMSharePostscriptPanel;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        AbstractC1844090xym abstractC1844090xym;
        C1034450cuu c1034450cuu = ((IMSharePostscriptPanel) aCListenerS73S0100000_36.l0).c;
        String simpleName = null;
        if (c1034450cuu != null && (listZk1 = c1034450cuu.Zk1()) != null && ((c1846430y2Y = (iMSharePostscriptPanel = (IMSharePostscriptPanel) aCListenerS73S0100000_36.l0).b) == null || (abstractC1844090xym = c1846430y2Y.LJIIIZ) == null || abstractC1844090xym.LIZ(listZk1))) {
            DuxButton duxButton = iMSharePostscriptPanel.g;
            if (duxButton != null) {
                duxButton.setVisibility(0);
            }
            DuxButton duxButton2 = iMSharePostscriptPanel.f;
            if (duxButton2 != null) {
                duxButton2.setVisibility(8);
            }
            DuxButton duxButton3 = iMSharePostscriptPanel.d;
            if (duxButton3 != null) {
                duxButton3.setVisibility(4);
            }
            C1846430y2Y c1846430y2Y2 = iMSharePostscriptPanel.b;
            if (c1846430y2Y2 != null) {
                sharePackage = c1846430y2Y2.LIZJ;
            } else {
                sharePackage = null;
            }
            IMShareUtils.LJII(sharePackage, "confirm_show");
        }
        ((IMSharePostscriptPanel) aCListenerS73S0100000_36.l0).H1("create_group");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.postscriptpanel.IMSharePostscriptPanel$setListener$2", "com_ss_android_ugc_aweme_im_share_postscriptpanel_IMSharePostscriptPanel$setListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        List<IMContact> listZk1;
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        AbstractC1844090xym abstractC1844090xym;
        C1034450cuu c1034450cuu = ((IMSharePostscriptPanelV2) aCListenerS73S0100000_36.l0).c;
        String simpleName = null;
        if (c1034450cuu != null && (listZk1 = c1034450cuu.Zk1()) != null && ((c1846430y2Y = (iMSharePostscriptPanelV2 = (IMSharePostscriptPanelV2) aCListenerS73S0100000_36.l0).b) == null || (abstractC1844090xym = c1846430y2Y.LJIIIZ) == null || abstractC1844090xym.LIZ(listZk1))) {
            DuxButton duxButton = iMSharePostscriptPanelV2.g;
            if (duxButton != null) {
                duxButton.setVisibility(0);
            }
            DuxButton duxButton2 = iMSharePostscriptPanelV2.f;
            if (duxButton2 != null) {
                duxButton2.setVisibility(8);
            }
            DuxButton duxButton3 = iMSharePostscriptPanelV2.d;
            if (duxButton3 != null) {
                duxButton3.setVisibility(4);
            }
            C1846430y2Y c1846430y2Y2 = iMSharePostscriptPanelV2.b;
            if (c1846430y2Y2 != null) {
                sharePackage = c1846430y2Y2.LIZJ;
            } else {
                sharePackage = null;
            }
            IMShareUtils.LJII(sharePackage, "confirm_show");
        }
        ((IMSharePostscriptPanelV2) aCListenerS73S0100000_36.l0).E1("create_group");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.postscriptpanel.IMSharePostscriptPanelV2$setListener$2", "com_ss_android_ugc_aweme_im_share_postscriptpanel_IMSharePostscriptPanelV2$setListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String str;
        String appId = ((DebugSettingActivity) aCListenerS73S0100000_36.l0).X3().getAppId();
        String appName = ((DebugSettingActivity) aCListenerS73S0100000_36.l0).X3().getAppName();
        DuxSwitch duxSwitch = ((DebugSettingActivity) aCListenerS73S0100000_36.l0).g;
        String simpleName = null;
        if (duxSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchSpecificVersion");
            duxSwitch = null;
        }
        if (duxSwitch.isChecked()) {
            str = "siwtch_open";
        } else {
            str = "siwtch_close";
        }
        DebugSettingHelper.reportEasterEggUseInfo(appId, appName, "easter_toggle", str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.act.DebugSettingActivity$initSpecificVersionView$2", "com_ss_android_ugc_aweme_sandbox_activity_DebugSettingActivity$initSpecificVersionView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        aCListenerS73S0100000_36.getClass();
        IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
        Context context = view.getContext();
        SharePackage sharePackage = null;
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(20, null);
        builderLIZ.LIZ.z = 3;
        SharePackage sharePackage2 = (SharePackage) aCListenerS73S0100000_36.l0;
        if (sharePackage2 != null) {
            if (IMShareVideoSuccessMobFixExp.LIZ()) {
                sharePackage2.getExtras().putString("click_from", "search");
            }
            sharePackage = sharePackage2;
        }
        builderLIZ.LIZ.b = sharePackage;
        ListParams.Builder builder = new ListParams.Builder();
        builder.chatIconLocation("more_share");
        builder.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        ListParams listParams = builder.build();
        Intrinsics.checkNotNullParameter(listParams, "listParams");
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.a = listParams;
        contactSelectPanelService.enterChooseContact(context, enterRelationParams);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS73S0100000_36.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha27.di.sharepanelmodel.LandscapeTitlePresenter$onBind$3", "com_ss_android_ugc_aweme_sharefeed_dialog_sharepanelmodel_LandscapeTitlePresenter$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        String strLJIIZILJ;
        IXrtcJsbService iXrtcJsbServiceLIZ;
        View view2 = ((AvCallViewDelegateKefuV2) aCListenerS73S0100000_36.l0).h;
        if (view2 != null && view2.getVisibility() == 0) {
            ((AvCallViewDelegateKefuV2) aCListenerS73S0100000_36.l0).getClass();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_customer_service_loading_fail_back", new EventMapBuilder().builder(), "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "logWebLoadClickBack", "()V", "0");
        }
        XrRoomInfo xrRoomInfo = C1814770xDU.f3758Y.c;
        if (xrRoomInfo != null && (strLJIIZILJ = xrRoomInfo.LJIIZILJ()) != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcJsbService.class, false);
            if (serviceFromMap != null) {
                iXrtcJsbServiceLIZ = (IXrtcJsbService) serviceFromMap;
            } else {
                iXrtcJsbServiceLIZ = XrtcJsbServiceImpl.LIZ();
            }
            iXrtcJsbServiceLIZ.LJIIJ(strLJIIZILJ, JsbRoomState.END);
        }
        TypeIntrinsics.asMutableMap(C1817880xIV.d).remove(((AvCallViewDelegateKefuV2) aCListenerS73S0100000_36.l0).c.getUuid());
        ((AvCallViewDelegateKefuV2) aCListenerS73S0100000_36.l0).a.finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallViewDelegateKefuV2$onCreate$1", "com_bytedance_android_xr_fusion_AvCallViewDelegateKefuV2$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        XrRingToneInfo xrRingToneInfo;
        boolean zIsDigg;
        String str;
        C1821610xOW c1821610xOW = (C1821610xOW) aCListenerS73S0100000_36.l0;
        XrRoomInfo xrRoomInfo = c1821610xOW.s;
        if (xrRoomInfo != null && (xrRingToneInfo = xrRoomInfo.LJII) != null) {
            RingToneInfoData ringToneInfoData = xrRingToneInfo.b;
            if (ringToneInfoData != null) {
                zIsDigg = ringToneInfoData.isDigg();
            } else {
                zIsDigg = false;
            }
            xrRingToneInfo.LJII(!zIsDigg);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "chat_call_detail");
            eventMapBuilderNewBuilder.appendParam("media_type", c1821610xOW.s.LJIJJ().getValue());
            String strLJFF = C1816950xH0.LJFF(c1821610xOW.s);
            if (strLJFF == null) {
                strLJFF = "";
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", strLJFF);
            if (!zIsDigg) {
                str = "like";
            } else {
                str = "like_cancel";
            }
            eventMapBuilderNewBuilder.appendParam("button_name", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_banner_btn_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView", "com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView$5", "com_bytedance_android_xr_group_commonpreview_CallingMemberInfoDisplayView$5__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.CallingMemberInfoDisplayView$5", "com_bytedance_android_xr_group_commonpreview_CallingMemberInfoDisplayView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        Long sharing_user;
        String roomId;
        String enterFromForFeed;
        String clickFrom;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        String simpleName = null;
        if (Intrinsics.areEqual("feedShareScene", ((C1812460x9l) aCListenerS73S0100000_36.l0).LIZLLL)) {
            String str = C1817500xHt.LIZ;
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
                sharing_user = itemSharingParam.getSharing_user();
            } else {
                sharing_user = null;
            }
            String strValueOf = String.valueOf(sharing_user);
            XrRoomInfo xrRoomInfo = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            XrRoomInfo xrRoomInfo2 = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo2 == null) {
                enterFromForFeed = "chat_room";
            } else if (xrRoomInfo2.LJI.getEnterFromForFeed() == null) {
                enterFromForFeed = "call";
            } else {
                enterFromForFeed = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ.LJI.getEnterFromForFeed();
            }
            XrRoomInfo xrRoomInfo3 = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
                clickFrom = xrEvnModel.getClickFrom();
            } else {
                clickFrom = null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", strValueOf);
                if (roomId != null) {
                    jSONObject.put("room_id", roomId);
                }
                jSONObject.put("privacy_status", "call");
                if (clickFrom != null) {
                    jSONObject.put("event_page", clickFrom);
                }
                if (enterFromForFeed != null) {
                    jSONObject.put("enter_from", enterFromForFeed);
                }
                jSONObject.put("function_type", "co_play_watch");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplsho4op", "org/json/JSONException", ProfileManager.VERSION);
            }
            C1817500xHt.LJJIIZI("co_play_shoot_open", jSONObject);
        }
        Function1<View, Unit> function1 = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJFF;
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
        C1812460x9l.LIZ((C1812460x9l) aCListenerS73S0100000_36.l0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ef.pa.XrCameraGuidePanel$initView$1$2", "com_bytedance_android_xr_business_effect_panel_XrCameraGuidePanel$initView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        Long sharing_user;
        String roomId;
        String enterFromForFeed;
        String clickFrom;
        XrEvnModel xrEvnModel;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        String simpleName = null;
        if (Intrinsics.areEqual("feedShareScene", ((C1812460x9l) aCListenerS73S0100000_36.l0).LIZLLL)) {
            String str = C1817500xHt.LIZ;
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
                sharing_user = itemSharingParam.getSharing_user();
            } else {
                sharing_user = null;
            }
            String strValueOf = String.valueOf(sharing_user);
            XrRoomInfo xrRoomInfo = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
                roomId = serverRoom.getRoomId();
            } else {
                roomId = null;
            }
            XrRoomInfo xrRoomInfo2 = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo2 == null) {
                enterFromForFeed = "chat_room";
            } else if (xrRoomInfo2.LJI.getEnterFromForFeed() == null) {
                enterFromForFeed = "call";
            } else {
                enterFromForFeed = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ.LJI.getEnterFromForFeed();
            }
            XrRoomInfo xrRoomInfo3 = ((C1812460x9l) aCListenerS73S0100000_36.l0).LJ;
            if (xrRoomInfo3 != null && (xrEvnModel = xrRoomInfo3.LJI) != null) {
                clickFrom = xrEvnModel.getClickFrom();
            } else {
                clickFrom = null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", strValueOf);
                if (roomId != null) {
                    jSONObject.put("room_id", roomId);
                }
                jSONObject.put("privacy_status", "call");
                if (clickFrom != null) {
                    jSONObject.put("event_page", clickFrom);
                }
                if (enterFromForFeed != null) {
                    jSONObject.put("enter_from", enterFromForFeed);
                }
                jSONObject.put("function_type", "co_play_watch");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplsho4clo", "org/json/JSONException", ProfileManager.VERSION);
            }
            C1817500xHt.LJJIIZI("co_play_shoot_close", jSONObject);
        }
        C1812460x9l.LIZ((C1812460x9l) aCListenerS73S0100000_36.l0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ef.pa.XrCameraGuidePanel$initView$1$3", "com_bytedance_android_xr_business_effect_panel_XrCameraGuidePanel$initView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS73S0100000_36 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$17(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$21(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        int i;
        String str;
        String str2;
        String simpleName;
        String str3;
        aCListenerS73S0100000_36.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C16ET c16etLIZ = C1726060uuP.LIZ("//im/group/open_schema", "public_group_create_page");
        c16etLIZ.LIZJ.putExtra("target", "create_public_group");
        c16etLIZ.LIZJ.putExtra("biz_line", 999);
        c16etLIZ.LIZJ.putExtra("biz_scene", "comment_create_group");
        c16etLIZ.LIZJ.putExtra("source", "public_group_base");
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            i = 1900;
        } else {
            i = 1000;
        }
        c16etLIZ.LIZJ.putExtra("group_type", i);
        C1056600dUd p = ((C1833540xhl) aCListenerS73S0100000_36.l0).getP();
        if (p == null || (str = p.LIZ) == null) {
            str = "CommentSelectPublicGroupListEmptyView";
        }
        c16etLIZ.LIZJ.putExtra("enter_from", str);
        c16etLIZ.LIZJ.putExtra("enter_method", "comment_group_blank_list");
        c16etLIZ.LIZJ.putExtra("start_time", jCurrentTimeMillis);
        c16etLIZ.LIZJ.putExtra("check_source", 1);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        String str4 = C1848800y6N.LIZ;
        C1056600dUd p2 = ((C1833540xhl) aCListenerS73S0100000_36.l0).getP();
        String str5 = "";
        if (p2 == null || (str2 = p2.LIZ) == null) {
            str2 = "";
        }
        C1056600dUd p3 = ((C1833540xhl) aCListenerS73S0100000_36.l0).getP();
        if (p3 != null && (str3 = p3.LIZIZ) != null) {
            str5 = str3;
        }
        C1848800y6N.LJJIJLIJ(str2, str5);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.com4.CommentSelectPublicGroupListEmptyView$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_comment_CommentSelectPublicGroupListEmptyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        String strRelease;
        GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog = (GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0;
        int i = groupEntryLimitUnReachBottomDialog.statusCode;
        if (i != 1 && i != 9) {
            if (i != 7819) {
                if (i != 9005 && i != 9006) {
                    if (i != 9010 && i != 9011) {
                        groupEntryLimitUnReachBottomDialog.dismissAllowingStateLoss();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sslocal://webcast_redirect?entry=vip_user_homepage&url_query=request_page%3Dim_other_fans%26show_joinvip_panel%3D1%26activeitem%3D2%26author_id%3D");
                        sb.append(((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).groupOwnerUid);
                        SmartRouter.buildRoute(((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).getActivity(), StringBuilderCache.release(sb)).open();
                        GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog2 = (GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0;
                        EventBusWrapper.post(new C1836550xmc(groupEntryLimitUnReachBottomDialog2.fansGroup, groupEntryLimitUnReachBottomDialog2.checkMsgInfo));
                        ((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).dismissAllowingStateLoss();
                    }
                } else if (!IMFlavorServiceImpl.LIZLLL().LIZIZ()) {
                    DuxToast.showText(C1740710vI2.LIZJ(), C817760Vvn.LJFF(R.string.__res_0x7f114569));
                } else if (LiveVipFeatureIterationSetting.LIZ()) {
                    Lazy lazy = JumpToLiveMemberShipSchemaSetting.LIZ;
                    String str = ((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).groupOwnerUid;
                    Lazy lazy2 = JumpToLiveMemberShipSchemaSetting.LIZ;
                    if (((String) lazy2.getValue()).length() > 0 && str != null && str.length() > 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) lazy2.getValue());
                        sb2.append(str);
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("params invalid: schemaPrefix: ");
                        sb3.append((String) lazy2.getValue());
                        sb3.append(", groupOwnerId: ");
                        sb3.append(str);
                        IMLog.i(StringBuilderCache.release(sb3));
                        strRelease = "";
                    }
                    if (strRelease.length() > 0) {
                        C1726060uuP.LIZIZ(strRelease, "other_fans_group_goto_open_membership");
                        GroupEntryLimitUnReachBottomDialog groupEntryLimitUnReachBottomDialog3 = (GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0;
                        EventBusWrapper.post(new C1836550xmc(groupEntryLimitUnReachBottomDialog3.fansGroup, groupEntryLimitUnReachBottomDialog3.checkMsgInfo));
                        ((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).dismissAllowingStateLoss();
                    }
                }
            } else {
                groupEntryLimitUnReachBottomDialog.reserveGroup(true);
                C1866710yZG.onEventV3("enter_fans_group_reserve_click");
            }
        } else {
            groupEntryLimitUnReachBottomDialog.enterGroup();
            ((GroupEntryLimitUnReachBottomDialog) aCListenerS73S0100000_36.l0).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS73S0100000_36.toString());
                sb4.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.di.GroupEntryLimitUnReachBottomDialog$onViewCreated$1", "com_ss_android_ugc_aweme_im_group_impl_business_join_dialog_GroupEntryLimitUnReachBottomDialog$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws Resources.NotFoundException {
        final int iLJJJJJ;
        long conversationShortId;
        Integer numValueOf;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!C438850H2q.LIZ(context)) {
                String string = ((GroupUpgradeConfirmBlock) aCListenerS73S0100000_36.l0).LJIILJJIL().getResources().getString(R.string.__res_0x7f114227);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), string, 0, 12);
            } else {
                final GroupUpgradeConfirmBlock groupUpgradeConfirmBlock = (GroupUpgradeConfirmBlock) aCListenerS73S0100000_36.l0;
                groupUpgradeConfirmBlock.getClass();
                final Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupUpgradeConfirmBlock.s);
                GroupUpgradeInfoResponse groupUpgradeInfoResponse = groupUpgradeConfirmBlock.x;
                if (groupUpgradeInfoResponse != null && (numValueOf = Integer.valueOf(groupUpgradeInfoResponse.getNextGroupMemberLimit())) != null) {
                    GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                    iLJJJJJ = numValueOf.intValue();
                } else {
                    iLJJJJJ = GroupConfigsManager.LJJJJJ(conversationLJII);
                }
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doUpgrade upgradeCount: ");
                sb.append(iLJJJJJ);
                sb.append(", groupUpgradeInfoResponse:");
                sb.append(groupUpgradeConfirmBlock.x);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                ImGroupSettingApi.LIZ.getClass();
                ImGroupSettingApi imGroupSettingApiLIZ = ImGroupSettingApi.Companion.LIZ();
                if (conversationLJII != null) {
                    conversationShortId = conversationLJII.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                C1831510xeU.LIZJ(imGroupSettingApiLIZ.sendGroupUpdateRequest(Long.valueOf(conversationShortId), 1, String.valueOf(iLJJJJJ)), new ApiObserver<GroupUpdateResponse>() { // from class: X.0xeg
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(GroupUpdateResponse groupUpdateResponse) {
                        int i;
                        Integer numValueOf2;
                        String str;
                        GroupUpdateResponse groupUpdateResponse2 = groupUpdateResponse;
                        if (groupUpdateResponse2 != null) {
                            i = groupUpdateResponse2.status_code;
                        } else {
                            i = -1;
                        }
                        if (groupUpdateResponse2 != null) {
                            numValueOf2 = Integer.valueOf(groupUpdateResponse2.error_code);
                            str = groupUpdateResponse2.status_msg;
                        } else {
                            numValueOf2 = null;
                            str = null;
                        }
                        groupUpgradeConfirmBlock.LJJIIJZLJL(i, str, groupUpdateResponse2, conversationLJII, iLJJJJJ);
                        groupUpgradeConfirmBlock.LJJIJ(i, jCurrentTimeMillis, numValueOf2);
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("group upgrade sendGroupUpdateRequest: ");
                        sb2.append(groupUpdateResponse2);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        String errorMsg;
                        Object rawResponse;
                        ApiServerException apiServerException;
                        ApiServerException apiServerException2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        GroupUpdateResponse groupUpdateResponse = null;
                        int statusCode = ObjectExtKt.getStatusCode(-1, e);
                        int statusCode2 = ObjectExtKt.getStatusCode(-1, e);
                        boolean z = e instanceof ApiServerException;
                        if (z && (apiServerException2 = (ApiServerException) e) != null) {
                            errorMsg = apiServerException2.getErrorMsg();
                        } else {
                            errorMsg = null;
                        }
                        if (z && (apiServerException = (ApiServerException) e) != null) {
                            rawResponse = apiServerException.getRawResponse();
                        } else {
                            rawResponse = null;
                        }
                        if (rawResponse instanceof GroupUpdateResponse) {
                            groupUpdateResponse = (GroupUpdateResponse) rawResponse;
                        }
                        groupUpgradeConfirmBlock.LJJIIJZLJL(statusCode, errorMsg, groupUpdateResponse, conversationLJII, iLJJJJJ);
                        groupUpgradeConfirmBlock.LJJIJ(statusCode, jCurrentTimeMillis, Integer.valueOf(statusCode2));
                        IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("group upgrade sendGroupUpdateRequest onError: ");
                        sb2.append(e);
                        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    }
                }, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.groupupgrade.GroupUpgradeConfirmBlock$updateUi$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_groupupgrade_GroupUpgradeConfirmBlock$updateUi$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$29(Y.ACListenerS73S0100000_36 r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$29(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$3(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String strLIZ;
        String value;
        IXrRingToneService iXrRingToneServiceLJFF;
        FragmentActivity fragmentActivity;
        String strLJFF;
        XrMediaType xrMediaTypeLJIJJ;
        XrRingToneInfo xrRingToneInfo;
        aCListenerS73S0100000_36.getClass();
        XrRoomInfo xrRoomInfo = ((AvCallPanelContainer) aCListenerS73S0100000_36.l0).LJI;
        String str = "";
        if (xrRoomInfo == null || (xrRingToneInfo = xrRoomInfo.LJII) == null) {
            strLIZ = "";
        } else {
            strLIZ = xrRingToneInfo.LIZ();
        }
        String value2 = XrMobRingToneEnterFrom.CHAT_CALL_DETAIL.getValue();
        String value3 = XrMobRingToneEnterMethod.RINGTONE_BANNER.getValue();
        XrRoomInfo xrRoomInfo2 = ((AvCallPanelContainer) aCListenerS73S0100000_36.l0).LJI;
        if (xrRoomInfo2 == null || (xrMediaTypeLJIJJ = xrRoomInfo2.LJIJJ()) == null || (value = xrMediaTypeLJIJJ.getValue()) == null) {
            value = "";
        }
        XrRoomInfo xrRoomInfo3 = ((AvCallPanelContainer) aCListenerS73S0100000_36.l0).LJI;
        if (xrRoomInfo3 != null && (strLJFF = C1816950xH0.LJFF(xrRoomInfo3)) != null) {
            str = strLJFF;
        }
        JumpRingToneParams jumpRingToneParams = new JumpRingToneParams(strLIZ, value2, value3, "", value, str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", jumpRingToneParams.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("media_type", jumpRingToneParams.getMediaType());
        eventMapBuilderNewBuilder.appendParam("to_user_id", jumpRingToneParams.getToUserId());
        eventMapBuilderNewBuilder.appendParam("button_name", "ringtone_show_region");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_banner_btn_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.fusion.AvCallPanelContainer", "com.bytedance.android.xr.fusion.AvCallPanelContainer$findView$1", "com_bytedance_android_xr_fusion_AvCallPanelContainer$findView$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrRingToneService.class, false);
        if (serviceFromMap != null) {
            iXrRingToneServiceLJFF = (IXrRingToneService) serviceFromMap;
        } else {
            iXrRingToneServiceLJFF = XrRingToneServiceImpl.LJFF();
        }
        String simpleName = null;
        if (iXrRingToneServiceLJFF != null) {
            Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
            if (activityLJ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLJ;
            } else {
                fragmentActivity = null;
            }
            iXrRingToneServiceLJFF.LIZJ(fragmentActivity, jumpRingToneParams, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.AvCallPanelContainer$findView$1", "com_bytedance_android_xr_fusion_AvCallPanelContainer$findView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        final ImAvatarPreviewFragment imAvatarPreviewFragment = (ImAvatarPreviewFragment) aCListenerS73S0100000_36.l0;
        FragmentActivity activity = imAvatarPreviewFragment.getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            if (!imAvatarPreviewFragment.C) {
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1140fc, 0, 12);
            } else {
                final FragmentActivity activity2 = imAvatarPreviewFragment.getActivity();
                if (activity2 != null) {
                    ((ImImageView) imAvatarPreviewFragment.f10678m.getValue()).setVisibility(0);
                    ((View) imAvatarPreviewFragment.n.getValue()).setVisibility(0);
                    ((ImImageView) imAvatarPreviewFragment.o.getValue()).setVisibility(8);
                    final ImImageView imImageView = (ImImageView) imAvatarPreviewFragment.f10678m.getValue();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imImageView, "rotation", 0.0f, 360.0f);
                    imAvatarPreviewFragment.B = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(600L);
                    }
                    ObjectAnimator objectAnimator = imAvatarPreviewFragment.B;
                    if (objectAnimator != null) {
                        objectAnimator.setRepeatCount(-1);
                    }
                    ObjectAnimator objectAnimator2 = imAvatarPreviewFragment.B;
                    if (objectAnimator2 != null) {
                        objectAnimator2.setInterpolator(new LinearInterpolator());
                    }
                    ObjectAnimator objectAnimator3 = imAvatarPreviewFragment.B;
                    if (objectAnimator3 != null) {
                        objectAnimator3.start();
                    }
                    ObjectAnimator objectAnimator4 = imAvatarPreviewFragment.B;
                    if (objectAnimator4 != null) {
                        TimonTransmit.android_animation_Animator_addListener(objectAnimator4, new Animator.AnimatorListener() { // from class: X.05X0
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
                                imImageView.setScaleX(0.0f);
                                imImageView.setScaleY(0.0f);
                                imImageView.setAlpha(0.0f);
                                imImageView.setRotation(0.0f);
                                imImageView.setVisibility(0);
                            }
                        });
                    }
                    if (PermissionUtils.checkExternalStoragePermission(imAvatarPreviewFragment.getContext()) != 0 && !TargetSdkAdaptKt.needAdaptToTarget33()) {
                        final C1838090xp6 c1838090xp6 = new C1838090xp6(activity2);
                        Permissions.requestPermissions(imAvatarPreviewFragment.getActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new Permissions.Callback() { // from class: X.0xp7
                            @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
                            public final void onRequestPermissionResult(String[] strArr, int[] iArr) {
                                C1838090xp6 c1838090xp62 = c1838090xp6;
                                QmiHandler.removeCallbacksAndMessages2(c1838090xp62.LIZIZ, null);
                                if (c1838090xp62.LIZJ) {
                                    c1838090xp62.LIZ.LIZJ();
                                }
                                c1838090xp62.LIZJ = false;
                                if (iArr.length > 0) {
                                    int i = iArr[0];
                                    if (i == -1) {
                                        if (!ActivityCompat.shouldShowRequestPermissionRationale(activity2, strArr[0])) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(imAvatarPreviewFragment.getContext(), R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS558S0100000_36(imAvatarPreviewFragment, 11)));
                                        }
                                        imAvatarPreviewFragment.zV();
                                    } else {
                                        if (i != 0) {
                                            return;
                                        }
                                        ImAvatarPreviewFragment imAvatarPreviewFragment2 = imAvatarPreviewFragment;
                                        imAvatarPreviewFragment2.getClass();
                                        Worker.postWorker(new RunnableC1893070zFm(imAvatarPreviewFragment2));
                                    }
                                }
                            }
                        });
                    } else {
                        Worker.postWorker(new RunnableC1893070zFm(imAvatarPreviewFragment));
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
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ImAvatarPreviewFragment$initParams$5", "com_ss_android_ugc_aweme_im_sdk_detail_ImAvatarPreviewFragment$initParams$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$36(Y.ACListenerS73S0100000_36 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$36(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$37(Y.ACListenerS73S0100000_36 r22, android.view.View r23) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$37(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$4(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        boolean z;
        Long sharing_user;
        String roomId;
        String enterFromForFeed;
        String enterFromForFeed2;
        String str;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrRoomInfo xrRoomInfo = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL;
        if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJ();
        }
        FeedShareInterPanelContainer feedShareInterPanelContainer = (FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = feedShareInterPanelContainer.LJJIJLIJ;
        String simpleName = null;
        if (feedShareMoreFunctionDialog != null) {
            XrRoomInfo xrRoomInfo3 = feedShareInterPanelContainer.LJJIJL;
            if (xrRoomInfo3 != null) {
                strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            ImageView imageView = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJIL;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                imageView = null;
            }
            feedShareMoreFunctionDialog.LIZLLL(imageView, strLJIIZILJ, z);
        }
        String str2 = C1817500xHt.LIZ;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        } else {
            sharing_user = null;
        }
        String strValueOf = String.valueOf(sharing_user);
        XrRoomInfo xrRoomInfo4 = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL;
        if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo5 = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL;
        if (xrRoomInfo5 != null && (xrEvnModel2 = xrRoomInfo5.LJI) != null) {
            enterFromForFeed = xrEvnModel2.getEnterFromForFeed();
        } else {
            enterFromForFeed = null;
        }
        String str3 = "call";
        if (enterFromForFeed != null) {
            XrRoomInfo xrRoomInfo6 = ((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL;
            if (xrRoomInfo6 != null && (xrEvnModel = xrRoomInfo6.LJI) != null) {
                enterFromForFeed2 = xrEvnModel.getEnterFromForFeed();
            } else {
                enterFromForFeed2 = null;
            }
        } else if (((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL != null) {
            enterFromForFeed2 = "call";
        } else {
            enterFromForFeed2 = "chat_room";
        }
        String str4 = "guest";
        if (XrFeedShareSceneManager.LJIL()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        if (XrFeedShareSceneManager.LJIL()) {
            str4 = "anchor";
        }
        if (((FeedShareInterPanelContainer) aCListenerS73S0100000_36.l0).LJJIJL == null) {
            str3 = "chat_room";
        }
        C1817500xHt.LJIIJ(strValueOf, roomId, enterFromForFeed2, str, str4, str3, "co_play_watch");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.FeedShareInterPanelContainer$initMoreFunctionView$2", "com_bytedance_android_xr_fusion_FeedShareInterPanelContainer$initMoreFunctionView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String simpleName;
        OtherPublicGroupActivity otherPublicGroupActivity;
        DuxPopover duxPopover;
        ImTextTitleBar imTextTitleBarD4;
        ImageView hintRightImageView;
        aCListenerS73S0100000_36.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L) && (((duxPopover = (otherPublicGroupActivity = (OtherPublicGroupActivity) aCListenerS73S0100000_36.l0).n) == null || !duxPopover.isShowing()) && (imTextTitleBarD4 = otherPublicGroupActivity.d4()) != null && (hintRightImageView = imTextTitleBarD4.getHintRightImageView()) != null)) {
            DuxPopover duxPopover2 = otherPublicGroupActivity.n;
            if (duxPopover2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
            }
            DuxPopover.Builder builder = new DuxPopover.Builder(otherPublicGroupActivity);
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) otherPublicGroupActivity.b.getValue(), R.color.__res_0x7f06012a));
            builder.LJJIIJZLJL = true;
            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
            C1366310lYA c1366310lYA = new C1366310lYA((Context) otherPublicGroupActivity.b.getValue());
            C1366310lYA.LIZ(c1366310lYA, otherPublicGroupActivity.getString(R.string.__res_0x7f1145f5), new ALambdaS920S0100000_36(otherPublicGroupActivity, 247), false, 12);
            C1366310lYA.LIZ(c1366310lYA, otherPublicGroupActivity.getString(R.string.__res_0x7f1145f4), new ALambdaS920S0100000_36(otherPublicGroupActivity, 248), false, 12);
            C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
            c1366290lY8LIZIZ.setElevation(100.0f);
            c1366290lY8LIZIZ.LIZLLL(Intrinsics.areEqual(otherPublicGroupActivity.a4().cl1().getValue(), Boolean.TRUE) ? 1 : 0);
            builder.setView(c1366290lY8LIZIZ);
            builder.setOutSideTouchable(true);
            builder.LIZ(80);
            otherPublicGroupActivity.n = builder.build();
            DuxPopover duxPopover3 = otherPublicGroupActivity.n;
            if (duxPopover3 != null) {
                PopoverHelper.LIZ.showPopoverSmartly(duxPopover3, hintRightImageView, 80, true, 0.0f, 0, (int) UExKt.dp(14), false);
                C1836680xmp c1836680xmp = (C1836680xmp) otherPublicGroupActivity.o.getValue();
                c1836680xmp.getClass();
                WeakReference<DuxPopover> weakReference = c1836680xmp.LIZ;
                if (weakReference != null) {
                    weakReference.clear();
                }
                c1836680xmp.LIZ = new WeakReference<>(duxPopover3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.OtherPublicGroupActivity$initTitleHint$1$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_OtherPublicGroupActivity$initTitleHint$1$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    public static void LIZ$47(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        boolean z;
        RelationSelectShareDelegate relationSelectShareDelegate;
        int length;
        Object obj;
        Bundle extras;
        int i;
        RelationSelectShareDelegate relationSelectShareDelegate2 = (RelationSelectShareDelegate) aCListenerS73S0100000_36.l0;
        LinkedHashSet<IMContact> linkedHashSet = relationSelectShareDelegate2.p;
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String simpleName = null;
        if (z) {
            relationSelectShareDelegate = relationSelectShareDelegate2;
        } else {
            relationSelectShareDelegate = null;
        }
        if (relationSelectShareDelegate != null) {
            if (relationSelectShareDelegate2.LJ()) {
                i = R.string.__res_0x7f111274;
            } else {
                i = R.string.__res_0x7f1112fb;
            }
            C1745020vOz.LIZIZ(relationSelectShareDelegate2.a, i, 0, 12);
        } else {
            Editable text = relationSelectShareDelegate2.k.getText();
            if (text != null) {
                length = text.length();
            } else {
                length = 0;
            }
            if (length > Constants.LIZIZ) {
                C1745020vOz.LIZIZ(relationSelectShareDelegate2.a, R.string.__res_0x7f11442a, 0, 12);
            } else {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                ?? ExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(relationSelectShareDelegate2.e);
                objectRef.element = ExtractAwemeFromSharePackage;
                if (ExtractAwemeFromSharePackage == 0) {
                    SharePackage sharePackage = relationSelectShareDelegate2.e;
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                        obj = extras.get("item_id_string");
                    } else {
                        obj = null;
                    }
                    objectRef.element = platformAbility.getAweme().getAwemeById((String) obj);
                }
                C1844280xz5 c1844280xz5 = relationSelectShareDelegate2.o;
                if (c1844280xz5 != null && c1844280xz5.LIZLLL) {
                    relationSelectShareDelegate2.l.setEnabled(false);
                    CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
                    LinkedHashSet<IMContact> linkedHashSet2 = relationSelectShareDelegate2.p;
                    Intrinsics.checkNotNull(linkedHashSet2);
                    createGroupShareUtil.LIZJ(linkedHashSet2, relationSelectShareDelegate2.e, new ALambdaS509S0200000_36(relationSelectShareDelegate2, (RelationSelectShareDelegate) objectRef, (Ref.ObjectRef<Aweme>) 59));
                } else {
                    InterfaceC1732920v5T privacy = platformAbility.getPrivacy();
                    Aweme aweme = (Aweme) objectRef.element;
                    LinkedHashSet<IMContact> linkedHashSet3 = relationSelectShareDelegate2.p;
                    Intrinsics.checkNotNull(linkedHashSet3);
                    privacy.LJIIIZ(aweme, CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3), new ALambdaS867S0100000_36(relationSelectShareDelegate2, 692));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.RelationSelectShareDelegate$initView$2", "com_ss_android_ugc_aweme_im_sdk_relations_RelationSelectShareDelegate$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        int i;
        FragmentActivity activity = ((RelationMemberSelectFragment) aCListenerS73S0100000_36.l0).getActivity();
        String simpleName = null;
        if (activity != null) {
            RelationMemberSelectFragment relationMemberSelectFragment = (RelationMemberSelectFragment) aCListenerS73S0100000_36.l0;
            C1854550yFe.LIZJ = System.currentTimeMillis();
            if (relationMemberSelectFragment.UV().rl1()) {
                i = 3;
            } else {
                i = 2;
            }
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(3, null);
            builderLIZ.LIZ.z = i;
            SharePackage sharePackage = relationMemberSelectFragment.u;
            if (sharePackage != null) {
                BaseContent baseContent = relationMemberSelectFragment.w;
                if (baseContent != null) {
                    baseContent.transformForIntent();
                } else {
                    baseContent = null;
                }
                C1841940xvJ.LIZJ(sharePackage, baseContent);
            } else {
                sharePackage = null;
            }
            builderLIZ.LIZ.b = sharePackage;
            List<IMContact> listPl1 = relationMemberSelectFragment.UV().pl1();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPl1) {
                IMContact iMContact = (IMContact) obj;
                if ((iMContact instanceof IMConversation) && ((IMConversation) iMContact).getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    arrayList.add(obj);
                }
            }
            if (relationMemberSelectFragment.UV().ql1() > arrayList.size()) {
                builderLIZ.LIZ.f10892O = 10 - (relationMemberSelectFragment.UV().ql1() - arrayList.size());
            }
            builderLIZ.LIZ.w = new LinkedHashSet<>(relationMemberSelectFragment.UV().K);
            builderLIZ.LIZ.x = new LinkedHashSet<>(arrayList);
            builderLIZ.setCallback(relationMemberSelectFragment.B);
            builderLIZ.LIZ.D = 224;
            C1838840xqJ.LIZIZ.create().LJ(activity, builderLIZ.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.RelationMemberSelectFragment$addGroupHeaderView$1", "com_ss_android_ugc_aweme_im_sdk_relations_RelationMemberSelectFragment$addGroupHeaderView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        boolean z;
        String uniqueId;
        UnderAgeSafeTipsDialog underAgeSafeTipsDialog = (UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0;
        underAgeSafeTipsDialog.clickActionType = "click_report";
        underAgeSafeTipsDialog.isCountDown = false;
        CountDownTimer countDownTimer = underAgeSafeTipsDialog.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C1754050vdY.LJ().LJLZ(((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getOption().LJI());
        ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).dismiss();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getConversationId());
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            IMUser fromUser = ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getFromUser();
            Activity activityLJ = C1740710vI2.LJ();
            if (fromUser != null) {
                uniqueId = fromUser.getUniqueId();
            } else {
                uniqueId = null;
            }
            if (ConversationExtKt.LLJJJJLIIL(conversationLJII, activityLJ, fromUser, uniqueId, ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getSessionChatType(), null, null, null)) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("author_id", ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getToUserId());
                c1849320y7D.LJJIFFI("object_id", ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getConversationId());
                c1849320y7D.LJJIFFI("object_type", "im");
                c1849320y7D.LJJIFFI("enter_method", "click_popup");
                C1866710yZG.LJFF("click_report", c1849320y7D.builder());
            }
        } else if (conversationLJII != null) {
            if (conversationLJII.isGroupChat()) {
                C398470Fd4.LIZIZ(((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getContext(), ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getConversationId(), new Runnable() { // from class: X.0Ljs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ConversationExtKt.LLJL(conversationLJII, C1740710vI2.LJ(), null, null, null);
                    }
                });
            } else if (conversationLJII.isThreadChat()) {
                C398470Fd4.LIZIZ(((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getContext(), ((UnderAgeSafeTipsDialog) aCListenerS73S0100000_36.l0).getConversationId(), new Runnable() { // from class: X.0MRy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ConversationExtKt.LLJLILLLLZIIL(conversationLJII, C1740710vI2.LJ(), null, null);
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
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.saf2.UnderAgeSafeTipsDialog$initData$3", "com_ss_android_ugc_aweme_im_sdk_safe_UnderAgeSafeTipsDialog$initData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        int i;
        Bundle bundle;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).getActivity() != null) {
                HashMap map = new HashMap();
                map.put("enter_method", ((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).f10851t);
                C1866710yZG.LJFF("my_groups_click", map);
                C1854550yFe.LIZJ = System.currentTimeMillis();
                FragmentActivity activity = ((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).getActivity();
                if (activity != null) {
                    CreateGroupAndShareSelectV1Fragment createGroupAndShareSelectV1Fragment = (CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0;
                    PlatformAbility.LIZIZ.getGold().LJFF();
                    createGroupAndShareSelectV1Fragment.getClass();
                    EnterRelationParams.V2.getClass();
                    EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(2, null);
                    builderLIZ.setEnterMethod(((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).f10851t);
                    EnterRelationParams enterRelationParams = ((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).k;
                    if (enterRelationParams != null) {
                        i = enterRelationParams.f10894Y;
                    } else {
                        i = -1;
                    }
                    builderLIZ.LIZ.f10894Y = i;
                    if (enterRelationParams == null || (bundle = enterRelationParams.H0) == null) {
                        bundle = new Bundle();
                    }
                    builderLIZ.LIZLLL(bundle);
                    CreateGroupAndShareSelectV1Fragment createGroupAndShareSelectV1Fragment2 = (CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0;
                    Callback<C1842280xvr> callback = createGroupAndShareSelectV1Fragment2.M;
                    EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
                    enterRelationParams2.V = callback;
                    enterRelationParams2.D = 224;
                    EnterRelationParams enterRelationParams3 = createGroupAndShareSelectV1Fragment2.k;
                    if (enterRelationParams3 != null) {
                        enterRelationParams2.M = enterRelationParams3.M;
                    }
                    C1838840xqJ.LIZIZ.create().LJ(activity, builderLIZ.LIZ);
                }
            }
            ((CreateGroupAndShareSelectV1Fragment) aCListenerS73S0100000_36.l0).getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.CreateGroupAndShareSelectV1Fragment$initEnteredGroupList$lambda$21$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_searchshare_CreateGroupAndShareSelectV1Fragment$initEnteredGroupList$lambda$21$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$53(Y.ACListenerS73S0100000_36 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$53(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$57(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        LiveData<List<IMContact>> liveDataLIZIZ;
        List<IMContact> value;
        String string;
        Bundle extras;
        String string2;
        Bundle extras2;
        Long longOrNull;
        String uid;
        aCListenerS73S0100000_36.getClass();
        ArrayList arrayList = new ArrayList();
        ((C1840300xsf) aCListenerS73S0100000_36.l0).LIZIZ("create_group_confirm");
        InterfaceC1838940xqT interfaceC1838940xqT = ((C1840300xsf) aCListenerS73S0100000_36.l0).LIZLLL;
        String simpleName = null;
        if (interfaceC1838940xqT != null && (liveDataLIZIZ = interfaceC1838940xqT.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            C1840300xsf c1840300xsf = (C1840300xsf) aCListenerS73S0100000_36.l0;
            CreateGroupShareUtil createGroupShareUtil = CreateGroupShareUtil.LIZ;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(value);
            createGroupShareUtil.getClass();
            if (CreateGroupShareUtil.LJFF(mutableSet) == 2) {
                Context context = c1840300xsf.LIZIZ;
                if (context != null) {
                    DuxToast.showText(context, context.getString(R.string.__res_0x7f118027));
                }
                c1840300xsf.LIZJ("display_toast", true);
            } else {
                for (IMContact iMContact : value) {
                    if (iMContact instanceof IMUser) {
                        arrayList.add(iMContact);
                    }
                }
                c1840300xsf.getClass();
                C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
                c1838280xpPLIZ.LIZIZ(0);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IMUser iMUser = (IMUser) it.next();
                    if ((iMUser instanceof IMUser) && iMUser != null && (uid = iMUser.getUid()) != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                    } else {
                        longOrNull = null;
                    }
                    arrayList2.add(Long.valueOf(C0G0D.LJII(longOrNull)));
                }
                c1838280xpPLIZ.LIZJ(arrayList2);
                c1838280xpPLIZ.LJFF = MapsKt__MapsKt.emptyMap();
                Pair[] pairArr = new Pair[4];
                SharePackage sharePackage = c1840300xsf.LJ;
                String str = "";
                if (sharePackage == null || (extras2 = sharePackage.getExtras()) == null || (string = extras2.getString("enter_from")) == null) {
                    string = "";
                }
                pairArr[0] = TuplesKt.to("enter_from", string);
                SharePackage sharePackage2 = c1840300xsf.LJ;
                if (sharePackage2 != null && (extras = sharePackage2.getExtras()) != null && (string2 = extras.getString("enter_method")) != null) {
                    str = string2;
                }
                pairArr[1] = TuplesKt.to("enter_method", str);
                pairArr[2] = TuplesKt.to("call_from", "PostscriptPanel");
                pairArr[3] = TuplesKt.to("qos_type", "direct_method");
                c1838280xpPLIZ.LJII = MapsKt__MapsKt.mapOf(pairArr);
                CreateGroupParams createGroupParamsLIZ = c1838280xpPLIZ.LIZ();
                CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
                ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(createGroupParamsLIZ, c1840300xsf, 76);
                createGroupHelper.getClass();
                CreateGroupHelper.LIZJ(createGroupParamsLIZ, aLambdaS509S0200000_36);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.postscriptpanel.SharePostscriptPanel$initView$5", "com_ss_android_ugc_aweme_im_sdk_share_postscriptpanel_SharePostscriptPanel$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        boolean z;
        String simpleName;
        String str;
        String str2;
        Map mapMapOf;
        Integer numValueOf;
        C1865580yXR c1865580yXR = ((C1865590yXS) aCListenerS73S0100000_36.l0).j;
        if (c1865580yXR != null && c1865580yXR.f3843m) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (c1865580yXR != null) {
                numValueOf = Integer.valueOf(c1865580yXR.f);
            } else {
                numValueOf = null;
            }
            C0KHD.LIZ(numValueOf);
        }
        C1865590yXS c1865590yXS = (C1865590yXS) aCListenerS73S0100000_36.l0;
        C1865580yXR c1865580yXR2 = c1865590yXS.j;
        if (c1865580yXR2 != null && (str = c1865580yXR2.h) != null) {
            C0LKL.LIZ.getClass();
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme", false, 2, null)) {
                if (!TextUtils.isEmpty(str)) {
                    C1726060uuP.LIZJ(str, "work_bench", "smart_router");
                }
            } else {
                C1032410crc.LIZ(str);
            }
            C1865580yXR c1865580yXR3 = c1865590yXS.j;
            if (c1865580yXR3 != null && (str2 = c1865580yXR3.a) != null) {
                String str3 = C1848800y6N.LIZ;
                int i = c1865580yXR3.i;
                String str4 = c1865590yXS.l;
                int i2 = c1865580yXR3.f;
                if (str4 != null) {
                    mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "invite_cooperation"), TuplesKt.to("conversation_id", str2), TuplesKt.to("task_source", String.valueOf(i)), TuplesKt.to("show_cnt", String.valueOf(i2)), TuplesKt.to("notice_type", str4), TuplesKt.to("privacy_security_seq", String.valueOf(C1865620yXV.LIZ())), TuplesKt.to("user_press_send_time", String.valueOf(C19912912ou.LIZ())));
                } else {
                    mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "invite_cooperation"), TuplesKt.to("conversation_id", str2), TuplesKt.to("task_source", String.valueOf(i)), TuplesKt.to("show_cnt", String.valueOf(i2)), TuplesKt.to("privacy_security_seq", String.valueOf(C1865620yXV.LIZ())), TuplesKt.to("user_press_send_time", String.valueOf(C19912912ou.LIZ())));
                }
                C1866710yZG.LJFF("enter_chat", mapMapOf);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.con3.CoopConversationViewHolder$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_conversation_CoopConversationViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) throws JSONException {
        boolean z;
        Long sharing_user;
        String roomId;
        String enterFromForFeed;
        String enterFromForFeed2;
        String str;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        ServerRoom serverRoom;
        ItemSharingParam itemSharingParam;
        String strLJIIZILJ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        XrRoomInfo xrRoomInfo = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ;
        boolean z2 = true;
        if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ2.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo2 = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ;
        if (xrRoomInfo2 == null || (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) == null || !xrCollectDeviceManagerLJIIIZ.LJ()) {
            z2 = false;
        }
        C1810960x7L c1810960x7L = (C1810960x7L) aCListenerS73S0100000_36.l0;
        FeedShareMoreFunctionDialog feedShareMoreFunctionDialog = c1810960x7L.LJJIIZI;
        String simpleName = null;
        if (feedShareMoreFunctionDialog != null) {
            XrRoomInfo xrRoomInfo3 = c1810960x7L.LJJIIZ;
            if (xrRoomInfo3 != null) {
                strLJIIZILJ = xrRoomInfo3.LJIIZILJ();
            } else {
                strLJIIZILJ = null;
            }
            View view2 = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJIIIIZZ;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreFunctionView");
                view2 = null;
            }
            feedShareMoreFunctionDialog.LIZJ(view2, strLJIIZILJ, z, z2);
        }
        String str2 = C1817500xHt.LIZ;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            sharing_user = itemSharingParam.getSharing_user();
        } else {
            sharing_user = null;
        }
        String strValueOf = String.valueOf(sharing_user);
        XrRoomInfo xrRoomInfo4 = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ;
        if (xrRoomInfo4 != null && (serverRoom = xrRoomInfo4.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrRoomInfo xrRoomInfo5 = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ;
        if (xrRoomInfo5 != null && (xrEvnModel2 = xrRoomInfo5.LJI) != null) {
            enterFromForFeed = xrEvnModel2.getEnterFromForFeed();
        } else {
            enterFromForFeed = null;
        }
        String str3 = "call";
        if (enterFromForFeed != null) {
            XrRoomInfo xrRoomInfo6 = ((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ;
            if (xrRoomInfo6 != null && (xrEvnModel = xrRoomInfo6.LJI) != null) {
                enterFromForFeed2 = xrEvnModel.getEnterFromForFeed();
            } else {
                enterFromForFeed2 = null;
            }
        } else if (((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ != null) {
            enterFromForFeed2 = "call";
        } else {
            enterFromForFeed2 = "chat_room";
        }
        String str4 = "anchor";
        if (XrFeedShareSceneManager.LJIL()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        if (!XrFeedShareSceneManager.LJIL()) {
            str4 = "guest";
        }
        if (((C1810960x7L) aCListenerS73S0100000_36.l0).LJJIIZ == null) {
            str3 = "chat_room";
        }
        C1817500xHt.LJIIJ(strValueOf, roomId, enterFromForFeed2, str, str4, str3, "co_play_watch");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.ChatInterPanelContainer$initMoreFunctionView$2", "com_bytedance_android_xr_fusion_ChatInterPanelContainer$initMoreFunctionView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.io.Serializable, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$63(Y.ACListenerS73S0100000_36 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$63(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.io.Serializable, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$65(Y.ACListenerS73S0100000_36 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$65(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$67(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String str;
        boolean z;
        aCListenerS73S0100000_36.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Idea idea = ((DouLabDetailActivity) aCListenerS73S0100000_36.l0).b;
        String simpleName = null;
        if (idea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea = null;
        }
        eventMapBuilder.appendParam("function_id", idea.getIdeaId());
        Idea idea2 = ((DouLabDetailActivity) aCListenerS73S0100000_36.l0).b;
        if (idea2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea2 = null;
        }
        eventMapBuilder.appendParam("function_name", idea2.getTitle());
        Idea idea3 = ((DouLabDetailActivity) aCListenerS73S0100000_36.l0).b;
        if (idea3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea3 = null;
        }
        DouLabType labType = idea3.getLabType();
        DouLabType douLabType = DouLabType.OUTER;
        if (labType == douLabType) {
            str = "outer";
        } else {
            str = "inner";
        }
        eventMapBuilder.appendParam("function_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_lab_feedback", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity", "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity$initDefaultView$2", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity$initDefaultView$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        DouLabDetailActivity douLabDetailActivity = (DouLabDetailActivity) aCListenerS73S0100000_36.l0;
        Idea idea4 = douLabDetailActivity.b;
        if (idea4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea4 = null;
        }
        String feedbackUrl = idea4.getFeedbackUrl();
        Idea idea5 = ((DouLabDetailActivity) aCListenerS73S0100000_36.l0).b;
        if (idea5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea5 = null;
        }
        if (idea5.getLabType() == douLabType) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(feedbackUrl)) {
            if (z) {
                FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZJ();
            } else {
                Intent intent = new Intent();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(feedbackUrl);
                sb.append("&enter_from=lab");
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                AppBaseUtils.LIZJ(douLabDetailActivity, intent);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS73S0100000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lab4.ui.DouLabDetailActivity$initDefaultView$2", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity$initDefaultView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        String strLIZ;
        String value;
        IXrRingToneService iXrRingToneServiceLJFF;
        FragmentActivity fragmentActivity;
        String strLJFF;
        XrMediaType xrMediaTypeLJIJJ;
        XrRingToneInfo xrRingToneInfo;
        aCListenerS73S0100000_36.getClass();
        XrRoomInfo xrRoomInfo = ((C1821610xOW) aCListenerS73S0100000_36.l0).s;
        String str = "";
        if (xrRoomInfo == null || (xrRingToneInfo = xrRoomInfo.LJII) == null) {
            strLIZ = "";
        } else {
            strLIZ = xrRingToneInfo.LIZ();
        }
        String value2 = XrMobRingToneEnterFrom.CHAT_CALL_DETAIL.getValue();
        String value3 = XrMobRingToneEnterMethod.RINGTONE_BANNER.getValue();
        XrRoomInfo xrRoomInfo2 = ((C1821610xOW) aCListenerS73S0100000_36.l0).s;
        if (xrRoomInfo2 == null || (xrMediaTypeLJIJJ = xrRoomInfo2.LJIJJ()) == null || (value = xrMediaTypeLJIJJ.getValue()) == null) {
            value = "";
        }
        XrRoomInfo xrRoomInfo3 = ((C1821610xOW) aCListenerS73S0100000_36.l0).s;
        if (xrRoomInfo3 != null && (strLJFF = C1816950xH0.LJFF(xrRoomInfo3)) != null) {
            str = strLJFF;
        }
        JumpRingToneParams jumpRingToneParams = new JumpRingToneParams(strLIZ, value2, value3, "", value, str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", jumpRingToneParams.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("media_type", jumpRingToneParams.getMediaType());
        eventMapBuilderNewBuilder.appendParam("to_user_id", jumpRingToneParams.getToUserId());
        eventMapBuilderNewBuilder.appendParam("button_name", "ringtone_show_region");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("call_ringtone_banner_btn_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView", "com.bytedance.android.xr.group.commonpreview.CallingMemberInfoDisplayView$4", "com_bytedance_android_xr_group_commonpreview_CallingMemberInfoDisplayView$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrRingToneService.class, false);
        if (serviceFromMap != null) {
            iXrRingToneServiceLJFF = (IXrRingToneService) serviceFromMap;
        } else {
            iXrRingToneServiceLJFF = XrRingToneServiceImpl.LJFF();
        }
        String simpleName = null;
        if (iXrRingToneServiceLJFF != null) {
            Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
            if (activityLJ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLJ;
            } else {
                fragmentActivity = null;
            }
            iXrRingToneServiceLJFF.LIZJ(fragmentActivity, jumpRingToneParams, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS73S0100000_36.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.CallingMemberInfoDisplayView$4", "com_bytedance_android_xr_group_commonpreview_CallingMemberInfoDisplayView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$24(Y.ACListenerS73S0100000_36 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$24(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    public static void LIZ$40(ACListenerS73S0100000_36 aCListenerS73S0100000_36, View view) {
        Object obj;
        Object obj2;
        Object obj3;
        long jLJII;
        Long lValueOf;
        String strLJJLIIJ;
        Editable text;
        CharSequence charSequenceTrim;
        Editable text2;
        String str;
        aCListenerS73S0100000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            AddCreatorFansGroupActivity addCreatorFansGroupActivity = (AddCreatorFansGroupActivity) aCListenerS73S0100000_36.l0;
            if (!addCreatorFansGroupActivity.A) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AvatarUri avatarUri = addCreatorFansGroupActivity.w;
                if (avatarUri != null) {
                    String str2 = "";
                    if (C0G0D.LIZIZ(avatarUri.getUrlList()).size() > 0) {
                        List<String> urlList = avatarUri.getUrlList();
                        if (urlList == null || (str = urlList.get(0)) == null) {
                            str = "";
                        }
                        linkedHashMap.put("group_icon", str);
                    } else {
                        C1745020vOz.LJII(addCreatorFansGroupActivity, R.string.__res_0x7f113f29, 0, 12);
                        IMLog.e("AddCreatorFansGroup", "the upload avator url is null");
                    }
                    DmtEditText dmtEditTextZ3 = addCreatorFansGroupActivity.Z3();
                    if (dmtEditTextZ3 != null && (text2 = dmtEditTextZ3.getText()) != null && text2.length() == 0) {
                        C1745020vOz.LJII(addCreatorFansGroupActivity, R.string.__res_0x7f113f2b, 0, 12);
                    } else {
                        DmtEditText dmtEditTextZ32 = addCreatorFansGroupActivity.Z3();
                        if (dmtEditTextZ32 != null && (text = dmtEditTextZ32.getText()) != null && (charSequenceTrim = StringsKt__StringsKt.trim(text)) != null && charSequenceTrim.length() == 0) {
                            C1745020vOz.LJII(addCreatorFansGroupActivity, R.string.__res_0x7f113f2c, 0, 12);
                        } else {
                            linkedHashMap.put("group_name", String.valueOf(addCreatorFansGroupActivity.Z3().getText()));
                            if (!TextUtils.isEmpty(addCreatorFansGroupActivity.D)) {
                                linkedHashMap.put("group_desc", addCreatorFansGroupActivity.D);
                            }
                            if (!addCreatorFansGroupActivity.z) {
                                C1745020vOz.LJII(addCreatorFansGroupActivity, R.string.__res_0x7f113f2d, 0, 12);
                            } else {
                                String str3 = "0";
                                if (!((GroupSettingItem) addCreatorFansGroupActivity.e.getValue()).getSwitch().isChecked()) {
                                    obj = "0";
                                } else {
                                    obj = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("show_at_profile", obj);
                                if (!addCreatorFansGroupActivity.s) {
                                    obj2 = "0";
                                } else {
                                    obj2 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("live_auto_sync", obj2);
                                if (!addCreatorFansGroupActivity.f10710t) {
                                    obj3 = "0";
                                } else {
                                    obj3 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("item_auto_sync", obj3);
                                if (addCreatorFansGroupActivity.u) {
                                    str3 = ProfileManager.VERSION;
                                }
                                linkedHashMap.put("open_audit_switch", str3);
                                GroupSettingsMenuResponse value = addCreatorFansGroupActivity.c4().b.getValue();
                                if (value != null && (strLJJLIIJ = value.LJJLIIJ()) != null) {
                                    str2 = strLJJLIIJ;
                                }
                                linkedHashMap.put("group_entry_limit", str2);
                                try {
                                    User user = (User) addCreatorFansGroupActivity.n.getValue();
                                    Intrinsics.checkNotNull(user);
                                    String uid = user.getUid();
                                    if (uid != null) {
                                        lValueOf = Long.valueOf(Long.parseLong(uid));
                                    } else {
                                        lValueOf = null;
                                    }
                                    jLJII = C0G0D.LJII(lValueOf);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.add11", "ccre2fangrifnot1", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("currentUser uid ");
                                    sb.append(-1L);
                                    sb.append(" is valid ");
                                    IMLog.e("AddCreatorFansGroup", StringBuilderCache.release(sb));
                                    jLJII = -1;
                                }
                                List<Long> listListOf = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLJII));
                                addCreatorFansGroupActivity.A = true;
                                ((View) addCreatorFansGroupActivity.c.getValue()).setVisibility(0);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("create group params is ");
                                sb2.append(linkedHashMap);
                                IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb2));
                                CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
                                CreateGroupParams createGroupParams = new CreateGroupParams();
                                createGroupParams.setFrom("AddCreatorFansGroup");
                                if (Intrinsics.areEqual(addCreatorFansGroupActivity.F, "notice_create_group_card") || Intrinsics.areEqual(addCreatorFansGroupActivity.F, "notice_create_group_list")) {
                                    C1754050vdY.LJ().LIZ.storeInt("key_prompt_enter_review_activity_ignore_times", 0);
                                }
                                createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", addCreatorFansGroupActivity.F), TuplesKt.to("enter_method", "AddCreatorFansGroup"), TuplesKt.to("call_from", "AddCreatorFansGroup")));
                                createGroupParams.addUserIdList(listListOf);
                                createGroupParams.setGroupCreateType(5);
                                createGroupParams.getExtParams().putAll(linkedHashMap);
                                createGroupParams.setShowGroupPasswordCard(false);
                                createGroupParams.setCallbackForInner(new ALambdaS973S0100000_36(addCreatorFansGroupActivity, 23));
                                createGroupHelper.getClass();
                                CreateGroupHelper.LIZ(createGroupParams);
                            }
                        }
                    }
                } else {
                    C1745020vOz.LJII(addCreatorFansGroupActivity, R.string.__res_0x7f113f28, 0, 12);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS73S0100000_36.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.fan.AddCreatorFansGroupActivity$initListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_AddCreatorFansGroupActivity$initListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$49(Y.ACListenerS73S0100000_36 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$49(Y.ACListenerS73S0100000_36, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS73S0100000_36 r26, android.view.View r27) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS73S0100000_36.LIZ$20(Y.ACListenerS73S0100000_36, android.view.View):void");
    }
}
