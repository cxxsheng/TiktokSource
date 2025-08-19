package com.bytedance.android.live.liveinteract.voicechat.emoji;

import X.C0A2M;
import X.C0AOC;
import X.C0AZ6;
import X.C0BQN;
import X.C0BVD;
import X.C0C0I;
import X.C0C0L;
import X.C0C0R;
import X.C0C1K;
import X.C0C1L;
import X.C0C7H;
import X.C0CB7;
import X.C0Q6W;
import X.C0Q6X;
import X.C1254790ieI;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.C293140BUf;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310770C0a;
import X.C311770C3w;
import X.C313810CBs;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1698806eF;
import X.InterfaceC2168008Up;
import X.InterfaceC310990C0w;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S1200000_6;
import Y.AConsumerS94S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.gift.IMiddlewareGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.view.GuestHonorView;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS73S0110000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public abstract class InteractEmojiPanel extends LinkCommonBottomDialog implements InterfaceC2168008Up, InterfaceC310990C0w, C0AZ6 {
    public static final C0C0L Companion = new C0C0L();
    public static long sendInteractEmojiLastTime;
    public int currentPosition;
    public final DataCenter dataCenter;
    public C0C0I emojiListAdapter;
    public final int emojiPageColumn;
    public final int emojiPageRow;
    public List<ILinkmicEntranceList> entranceList;
    public boolean hasLogGuestLinkInviteButtonShow;
    public final boolean isAnchor;
    public boolean isNeedHideEmoji;
    public final InterfaceC1698806eF<Integer> linkStateObserver;
    public boolean logPerformerSettingShow;
    public final Context mContext;
    public final CompositeDisposable mDisposable;
    public boolean mIsCrossRoom;
    public Set<Long> mLoggedEntry;
    public LiveDialog mProgressDialog;
    public int mTargetUserPosition;
    public C293140BUf multiPanelReportHelper;
    public final int pageItemCount;
    public int pageNum;
    public C0C1K panelItemAdapter;
    public final InteractEmojiPanelPresenter presenter;
    public String requestPage;
    public final IRoom room;
    public String sendEmojiLimitDesc;
    public long sendEmojiLimitTime;
    public IBaseUser targetUser;
    public int totalPages;
    public final ILinkPlayerInfoBridge userInfo;

    @JvmStatic
    public static final void showAdminExceptionToast(TalkRoomOperate talkRoomOperate) {
        Companion.getClass();
        C0C0L.LIZ(talkRoomOperate);
    }

    @Override // X.InterfaceC310990C0w
    public void addLinkTime() {
    }

    @Override // X.InterfaceC310990C0w
    public void cPosition(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void cameraOperation() {
    }

    @Override // X.InterfaceC310990C0w
    public abstract /* synthetic */ void disconnect();

    @Override // X.InterfaceC310990C0w
    public void doDigitAvatarRecognition() {
    }

    @Override // X.InterfaceC310990C0w
    public void fastMatch() {
    }

    public abstract int getEmojiCategories();

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39b3;
    }

    public abstract List<C0C1L> getPanelItems();

    @Override // X.InterfaceC310990C0w
    public void inviteToKtvGroup() {
    }

    public abstract boolean isTargetUserOnline();

    @Override // X.C0AZ6
    public void onFetchInteractEntranceFailed(Throwable th) {
    }

    @Override // X.InterfaceC310990C0w
    public void openContributionList() {
    }

    @Override // X.InterfaceC310990C0w
    public void openKtvSingModePanel() {
    }

    @Override // X.InterfaceC310990C0w
    public void openOrderSongSingImagePanel() {
    }

    @Override // X.InterfaceC310990C0w
    public void setKtvHost() {
    }

    @Override // X.InterfaceC310990C0w
    public void setRealtimeChorusHost() {
    }

    @Override // X.InterfaceC310990C0w
    public void setRealtimeChorusPermanentGuest() {
    }

    @Override // X.InterfaceC310990C0w
    public void showBeautyDialog(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
    }

    @Override // X.InterfaceC310990C0w
    public void showEnlargeCPositionDialog(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void showPairDialog() {
    }

    @Override // X.InterfaceC310990C0w
    public abstract /* synthetic */ void silence();

    public void switchCamera() {
    }

    @Override // X.InterfaceC310990C0w
    public void switchCamera(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public abstract /* synthetic */ void unSilence();

    @Override // X.InterfaceC310990C0w
    public void unsetKtvHost() {
    }

    @Override // X.InterfaceC310990C0w
    public void updatePerformer(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void updateTeamFightCamp(int i, int i2, long j, String str) {
    }

    public void zhufenGameClick() {
    }

    @Override // X.C0CDK
    public void dismissDialog() {
        dismiss();
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final boolean getLogPerformerSettingShow() {
        return this.logPerformerSettingShow;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final CompositeDisposable getMDisposable() {
        return this.mDisposable;
    }

    public final boolean getMIsCrossRoom() {
        return this.mIsCrossRoom;
    }

    public final Set<Long> getMLoggedEntry() {
        return this.mLoggedEntry;
    }

    public final LiveDialog getMProgressDialog() {
        return this.mProgressDialog;
    }

    public final C293140BUf getMultiPanelReportHelper() {
        return this.multiPanelReportHelper;
    }

    public final C0C1K getPanelItemAdapter() {
        return this.panelItemAdapter;
    }

    public final InteractEmojiPanelPresenter getPresenter() {
        return this.presenter;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final IBaseUser getTargetUser() {
        return this.targetUser;
    }

    public final ILinkPlayerInfoBridge getUserInfo() {
        return this.userInfo;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    @Override // X.C0CDK
    public void showDialog() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // X.C0CDK
    public boolean isDialogShowing() {
        return super.isShowing();
    }

    public final boolean isCrossRoom() {
        if (!this.mIsCrossRoom && C311770C3w.LIZIZ(this.userInfo)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0C7H.LJIIJ().LJI(this.linkStateObserver);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ((RecyclerView) findViewById(R.id.z04)).setAdapter(null);
        this.panelItemAdapter = null;
    }

    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            return iVoiceChatAdminServiceLIZ.getLinkUserInfoCenter();
        }
        return null;
    }

    public final void hideProgressDialog() {
        LiveDialog liveDialog;
        LiveDialog liveDialog2 = this.mProgressDialog;
        if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.mProgressDialog) != null) {
            liveDialog.dismiss();
        }
    }

    public final boolean isSilence() {
        if (isCrossRoom()) {
            if (this.userInfo.getRoomLinkSilenceStatus() != 1) {
                return false;
            }
        } else if (this.userInfo.getSilenceStatus() == 0) {
            return false;
        }
        return true;
    }

    public final boolean notEqualRoom() {
        if (!C309430Bxq.LJJIJIL() || C309430Bxq.LJIIZILJ()) {
            if (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.room)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0C7H.LJIIJ().LJIIIZ(this.linkStateObserver);
        this.presenter.detachView();
    }

    @Override // X.InterfaceC310990C0w
    public void report() {
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
        } else {
            dismiss();
            reportWithUserProfileEvent();
        }
    }

    private final void attachSnapHelper() {
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0C0Q
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int position;
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                InteractEmojiPanel interactEmojiPanel = this.LJIIIIZZ;
                if (layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                interactEmojiPanel.currentPosition = position;
                InteractEmojiPanel interactEmojiPanel2 = this.LJIIIIZZ;
                interactEmojiPanel2.updatePage(interactEmojiPanel2.currentPosition);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                this.LJIIIIZZ.currentPosition = super.findTargetSnapPosition(layoutManager, i, i2);
                InteractEmojiPanel interactEmojiPanel = this.LJIIIIZZ;
                interactEmojiPanel.updatePage(interactEmojiPanel.currentPosition);
                return this.LJIIIIZZ.currentPosition;
            }
        };
        gridPagerSnapHelper.setRow(this.emojiPageRow);
        gridPagerSnapHelper.setColumn(this.emojiPageColumn);
        gridPagerSnapHelper.attachToRecyclerView((RecyclerView) findViewById(R.id.z06));
        ((RecyclerView) findViewById(R.id.z06)).addOnScrollListener(new ASListenerS2S0100000_6(this, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<ITalkRoomDynamicEmojiFlex> getLocalDynamicEmojiList() {
        String str = (String) new PluginProperty("interact_emoji_list", "").LIZ();
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((ITalkRoomEmojiListResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), str, ITalkRoomEmojiListResponse.class)).getEmojiList();
    }

    private final void reportWithUserProfileEvent() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.LJIIJ(IMiddlewareReportService.class);
        ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.NewProfile;
        IBaseUser user = this.userInfo.getUser();
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.userInfo.getUser());
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        iMiddlewareReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, user, value, userProfileEvent);
    }

    public final void hideEmojiPanel() {
        this.isNeedHideEmoji = true;
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.z06));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.hmo));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.szm));
    }

    @Override // X.InterfaceC310990C0w
    public void sendGift() {
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
        } else {
            dismiss();
            Bundle bundle = new Bundle();
            bundle.putString("gift_show_from", "emoji_panel");
            ((IMiddlewareGiftCoreService) ServiceManager.LJIIJ(IMiddlewareGiftCoreService.class)).openGiftDialog(this.targetUser, bundle);
        }
    }

    public final void showEmojiPanel() {
        this.isNeedHideEmoji = false;
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.z06));
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.hmo));
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.szm));
    }

    @Override // X.InterfaceC310990C0w
    public void showProfile() {
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        dismiss();
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(this.targetUser);
        userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
        userProfileEvent.setFromInteractEmojiPanel(true);
        userProfileEvent.setShowSendGift(true);
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    @Override // X.InterfaceC310990C0w
    public void follow() {
        String str;
        IBaseUser iBaseUser = this.targetUser;
        if (iBaseUser == null) {
            return;
        }
        if (this.isAnchor) {
            str = "live_anchor_c_audience";
        } else if (Intrinsics.areEqual(iBaseUser.getIdString(), this.room.getOwnerUserIdString())) {
            str = "live_audience_c_anchor";
        } else {
            str = "live_audience_c_audience";
        }
        this.presenter.LJJJJZ(this.room.getId(), this.room.getRequestId(), iBaseUser.getIdString(), str, this.room.getLabels());
        InteractEmojiPanelPresenter interactEmojiPanelPresenter = this.presenter;
        IRoom iRoom = this.room;
        String idString = iBaseUser.getIdString();
        boolean z = this.isAnchor;
        interactEmojiPanelPresenter.getClass();
        InteractEmojiPanelPresenter.LJJJJZI(iRoom, true, idString, z);
    }

    @Override // X.InterfaceC310990C0w
    public void unFollow() {
        String str;
        IBaseUser iBaseUser = this.targetUser;
        if (iBaseUser == null) {
            return;
        }
        if (this.isAnchor) {
            str = "live_anchor_c_audience";
        } else if (Intrinsics.areEqual(iBaseUser.getIdString(), this.room.getOwnerUserIdString())) {
            str = "live_audience_c_anchor";
        } else {
            str = "live_audience_c_audience";
        }
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = this.mContext;
        c0bvdLIZ.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        builder.LJFF(R.string.__res_0x7f11b0c3);
        builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS57S1200000_6(iBaseUser, str, this, 0));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0C0W
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJII();
    }

    private final void initUserView() {
        String realNickName;
        String realNickName2;
        IImageModel avatarThumb;
        String realNickName3 = null;
        if (C0BQN.LIZ(this.room)) {
            TextView textView = (TextView) findViewById(R.id.w0m);
            IBaseUser iBaseUser = this.targetUser;
            if (iBaseUser != null) {
                realNickName = iBaseUser.getRealNickName();
            } else {
                realNickName = null;
            }
            textView.setText(realNickName);
            IBaseUser iBaseUser2 = this.targetUser;
            if (iBaseUser2 != null && (avatarThumb = iBaseUser2.getAvatarThumb()) != null) {
                ImageLoader.LIZ((HSImageView) findViewById(R.id.ljq), avatarThumb, UtilityKotlinExtentionsKt.LJIIJ(48), UtilityKotlinExtentionsKt.LJIIJ(48));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ljq), new ACListenerS40S0100000_2(this, 425));
            View viewFindViewById = findViewById(R.id.w0m);
            IBaseUser iBaseUser3 = this.targetUser;
            if (iBaseUser3 != null) {
                realNickName2 = iBaseUser3.getRealNickName();
            } else {
                realNickName2 = null;
            }
            LiveAccessibilityHelper.LIZIZ(viewFindViewById, realNickName2, false);
            View viewFindViewById2 = findViewById(R.id.ljq);
            StringBuilder sb = StringBuilderCache.get();
            IBaseUser iBaseUser4 = this.targetUser;
            if (iBaseUser4 != null) {
                realNickName3 = iBaseUser4.getRealNickName();
            }
            sb.append(realNickName3);
            sb.append("的头像");
            LiveAccessibilityHelper.LIZIZ(viewFindViewById2, StringBuilderCache.release(sb), true);
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id._0r4_res_0x7f0aae44));
        TextView textView2 = (TextView) findViewById(R.id._0r4_res_0x7f0aae44);
        Object[] objArr = new Object[1];
        IBaseUser iBaseUser5 = this.targetUser;
        if (iBaseUser5 != null) {
            realNickName3 = iBaseUser5.getRealNickName();
        }
        objArr[0] = realNickName3;
        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0c1, objArr));
        TimonTransmit.android_view_View_post(findViewById(R.id.xv9), new Runnable() { // from class: X.05B1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((TextView) this.a.findViewById(R.id._0r4_res_0x7f0aae44)).setMaxWidth((C1621630sBy.LJJI() - this.a.findViewById(R.id.xv9).getWidth()) - C1621630sBy.LIZJ(48.0f));
            }
        });
        LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(56), findViewById(R.id.z04));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.w0m));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ljq));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._4oe_res_0x7f0ac6ed));
    }

    public final void setLogPerformerSettingShow(boolean z) {
        this.logPerformerSettingShow = z;
    }

    public final void setMIsCrossRoom(boolean z) {
        this.mIsCrossRoom = z;
    }

    public final void setMProgressDialog(LiveDialog liveDialog) {
        this.mProgressDialog = liveDialog;
    }

    public final void setMultiPanelReportHelper(C293140BUf c293140BUf) {
        this.multiPanelReportHelper = c293140BUf;
    }

    public final void setPanelItemAdapter(C0C1K c0c1k) {
        this.panelItemAdapter = c0c1k;
    }

    public final void setTargetUser(IBaseUser iBaseUser) {
        this.targetUser = iBaseUser;
    }

    @Override // X.C0CEO
    public void setVideoOtherPanelTargetPosition(int i) {
        this.mTargetUserPosition = i;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkCommonBottomDialog);
        C1254790ieI.LIZ(linkCommonBottomDialog);
    }

    public final void setMLoggedEntry(Set<Long> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.mLoggedEntry = set;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        Intrinsics.checkNotNull(linkCommonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LinkCommonBottomDialog linkCommonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        } else {
            ModalEventMonitor.record(3, linkCommonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        }
    }

    private final void updateLocalCache(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse) {
        C289910BHu.LJ(new PluginProperty("interact_emoji_list", ""), GsonProtectorUtils.toJson(GsonHelper.get(), iTalkRoomEmojiListResponse));
    }

    @Override // X.C0AZ6
    public void onFetchEntranceListSuccess(List<? extends ILinkmicEntranceList> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.entranceList.clear();
        this.entranceList.addAll(newList);
        C0C1K c0c1k = this.panelItemAdapter;
        if (c0c1k != null) {
            c0c1k.LLLLIL(getPanelItems());
        }
    }

    @Override // X.C0AZ6
    public void onFetchGuestHonorFailed(Throwable th) {
        ((GuestHonorView) findViewById(R.id._4oe_res_0x7f0ac6ed)).LIZ(null, this.targetUser);
        ALogger.e("ttlive_link", th);
    }

    @Override // X.C0AZ6
    public void onFetchGuestHonorSuccess(ContributeShowResponse.OwnerHonorInfo response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ((GuestHonorView) findViewById(R.id._4oe_res_0x7f0ac6ed)).LIZ(response, this.targetUser);
    }

    @Override // X.C0AZ6
    public void onFollowOperationFailed(Throwable th) {
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(this.mContext, ((ApiServerException) th).getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a3b8);
        }
    }

    @Override // X.C0AZ6
    public void onSendInteractEmojiFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) throwable).getPrompt());
        } else {
            ExceptionUtils.handleException(getContext(), throwable);
            dismiss();
        }
    }

    public final void updatePage(int i) {
        int i2 = i / this.pageItemCount;
        if (i2 >= 0 && i2 < this.totalPages) {
            this.pageNum = i2;
            ((RtlViewPagerShower) findViewById(R.id.szm)).LIZIZ(this.pageNum);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(linkCommonBottomDialog);
        if (linkCommonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((linkCommonBottomDialog instanceof BottomSheetDialog) || (linkCommonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (linkCommonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(linkCommonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(linkCommonBottomDialog);
    }

    private final void showEmptyListTips(boolean z) {
        if (z) {
            findViewById(R.id.hoh).setVisibility(0);
            findViewById(R.id.z06).setVisibility(4);
            findViewById(R.id.szm).setVisibility(8);
        } else {
            findViewById(R.id.hoh).setVisibility(8);
            findViewById(R.id.z06).setVisibility(0);
        }
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiShow(TalkRoomBaseDynamicEmoji emoji) {
        String idString;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) ModelUtilsKt.LIZ(ITalkRoomDynamicEmojiFlex.class, emoji);
        if (iTalkRoomDynamicEmojiFlex == null) {
            return;
        }
        IBaseUser iBaseUser = this.targetUser;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIIIZ(iTalkRoomDynamicEmojiFlex, this.requestPage, this.isAnchor, false);
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 7) {
            TalkRoomLogUtils.LLIIJLIL("emoji_panel_guest", idString);
        }
    }

    @Override // X.C0AZ6
    public void onFollowOperationSuccess(IFollowPair iFollowPair) {
        IFollowInfo followInfo;
        IBaseUser iBaseUser = this.targetUser;
        if (iBaseUser != null && (followInfo = iBaseUser.getFollowInfo()) != null) {
            long followStatus = followInfo.getFollowStatus();
            if (iFollowPair != null && ((int) followStatus) != iFollowPair.getFollowStatus()) {
                IBaseUser iBaseUser2 = this.targetUser;
                if (iBaseUser2 != null) {
                    iBaseUser2.setFollowStatus(iFollowPair.getFollowStatus());
                }
                C0C1K c0c1k = this.panelItemAdapter;
                if (c0c1k != null) {
                    c0c1k.LLLLIL(getPanelItems());
                }
            }
        }
    }

    public final void showProgressDialog(int i) {
        LiveDialog liveDialog;
        if (this.mProgressDialog == null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
            builder.LJFF(i);
            builder.LIZ.LJIIJ = false;
            this.mProgressDialog = builder.LIZ();
        }
        LiveDialog liveDialog2 = this.mProgressDialog;
        if (liveDialog2 != null && !liveDialog2.isShowing() && (liveDialog = this.mProgressDialog) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_voicechat_emoji_InteractEmojiPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(linkCommonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(linkCommonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(linkCommonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(linkCommonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(linkCommonBottomDialog));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0009, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logGuestLinkEntranceShow(java.util.List<? extends com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList> r11) {
        /*
            r10 = this;
            boolean r0 = r10.hasLogGuestLinkInviteButtonShow
            if (r0 == 0) goto L5
            return
        L5:
            java.util.Iterator r9 = r11.iterator()
        L9:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r9.next()
            com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList r0 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList) r0
            java.util.List r0 = r0.getLinkmicEntranceList()
            r8 = 0
            r4 = 1
            if (r0 == 0) goto L9
            java.util.Iterator r7 = r0.iterator()
        L21:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9
            java.lang.Object r3 = r7.next()
            r1 = r3
            com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance r1 = (com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance) r1
            com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance$LinkmicInteractEntranceID r0 = com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_GUEST_LINK_INVITE
            long r5 = r0.getValue()
            long r1 = r1.getEntranceId()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L21
            if (r3 == 0) goto L9
            r10.hasLogGuestLinkInviteButtonShow = r4
            java.lang.String r2 = "audience_interact"
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = X.C293090BUa.LJII()
            java.lang.String r0 = "user_id"
            r3.put(r0, r1)
            java.lang.String r1 = X.C293090BUa.LIZ()
            java.lang.String r0 = "user_type"
            r3.put(r0, r1)
            java.lang.String r0 = "request_page"
            r3.put(r0, r2)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r8] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r4] = r0
            java.lang.String r0 = "livesdk_chatroom_audiencelink_icon_show"
            r2.sendLog(r0, r3, r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel.logGuestLinkEntranceShow(java.util.List):void");
    }

    private final void updateEmojiData(List<? extends ITalkRoomDynamicEmojiFlex> list) {
        int i;
        C0C0I c0c0i = this.emojiListAdapter;
        if (c0c0i != null) {
            c0c0i.LLLLIL(KotlinTypeUtilsKt.LIZ(list));
        }
        int size = list.size() / this.pageItemCount;
        int i2 = 0;
        if (list.size() % this.pageItemCount > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.totalPages = size + i;
        ((RtlViewPagerShower) findViewById(R.id.szm)).LIZ(this.totalPages, this.pageNum);
        View viewFindViewById = findViewById(R.id.szm);
        if (this.totalPages == 1 || ((Boolean) C0Q6W.h1.getValue(null, C0Q6W.LIZ[343])).booleanValue()) {
            i2 = 4;
        }
        viewFindViewById.setVisibility(i2);
    }

    public final void addLinkmicEntranceLynxItem(List<C0C1L> panelItems) {
        Intrinsics.checkNotNullParameter(panelItems, "panelItems");
        if (!C0Q6X.LIZJ()) {
            return;
        }
        Iterator<C0C1L> it = panelItems.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof C0C0R) {
                it.remove();
            }
        }
        int i = 0;
        for (Object obj : this.entranceList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            panelItems.add(i, new C0C0R(this, C310770C0a.LIZJ((ILinkmicEntranceList) obj)));
            i = i2;
        }
        logGuestLinkEntranceShow(this.entranceList);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    @Override // X.C0AZ6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFetchInteractEntranceSuccess(java.util.List<? extends com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "newList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.targetUser
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getIdString()
            if (r0 != 0) goto L1e
        L10:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.targetUser
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getIdString()
        L18:
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L4b
        L1e:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L2c
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r1 = r0.getLinkUserInfoCenter()
        L2c:
            boolean r0 = r1 instanceof com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2
            if (r0 == 0) goto L4b
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r1 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r1
            if (r1 == 0) goto L4b
            java.util.Map<java.lang.String, java.util.List<com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance>> r2 = r1.H
            if (r2 == 0) goto L4b
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.targetUser
            if (r0 == 0) goto L42
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L44
        L42:
            java.lang.String r1 = ""
        L44:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r4)
            r2.put(r1, r0)
        L4b:
            X.0C1K r1 = r3.panelItemAdapter
            if (r1 == 0) goto L56
            java.util.List r0 = r3.getPanelItems()
            r1.LLLLIL(r0)
        L56:
            return
        L57:
            r0 = r1
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel.onFetchInteractEntranceSuccess(java.util.List):void");
    }

    @Override // X.C0AZ6
    public void onGetInteractEmojiListFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        C293140BUf c293140BUf = this.multiPanelReportHelper;
        if (c293140BUf != null) {
            c293140BUf.LIZJ = System.currentTimeMillis() - c293140BUf.LIZ;
            c293140BUf.LJ = false;
            C293140BUf c293140BUfLIZIZ = c293140BUf.LIZIZ();
            if (c293140BUfLIZIZ != null) {
                c293140BUfLIZIZ.LIZJ("emoji_panel_type");
                this.multiPanelReportHelper = null;
            }
        }
        List<ITalkRoomDynamicEmojiFlex> localDynamicEmojiList = getLocalDynamicEmojiList();
        if (localDynamicEmojiList != null) {
            updateEmojiData(localDynamicEmojiList);
        }
        C0C0I c0c0i = this.emojiListAdapter;
        if (c0c0i != null && c0c0i.getItemCount() == 0) {
            showEmptyListTips(true);
        }
        C0CB7.LJIILIIL(throwable, true);
    }

    @Override // X.C0AZ6
    public void onGetInteractEmojiListSuccess(ITalkRoomEmojiListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        C293140BUf c293140BUf = this.multiPanelReportHelper;
        if (c293140BUf != null) {
            c293140BUf.LIZJ = System.currentTimeMillis() - c293140BUf.LIZ;
            c293140BUf.LJ = true;
            C293140BUf c293140BUfLIZIZ = c293140BUf.LIZIZ();
            if (c293140BUfLIZIZ != null) {
                c293140BUfLIZIZ.LIZJ("emoji_panel_type");
                this.multiPanelReportHelper = null;
            }
        }
        if (this.isNeedHideEmoji) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.z06));
            return;
        }
        List<ITalkRoomDynamicEmojiFlex> emojiList = response.getEmojiList();
        if (emojiList != null && !emojiList.isEmpty()) {
            showEmptyListTips(false);
            updateEmojiData(emojiList);
            updateLocalCache(response);
        } else {
            showEmptyListTips(true);
        }
        long sendLimitTime = 1000;
        if (response.getSendLimitTime() > 1000) {
            sendLimitTime = response.getSendLimitTime();
        }
        this.sendEmojiLimitTime = sendLimitTime;
        String sendLimitDesc = response.getSendLimitDesc();
        if (sendLimitDesc != null && sendLimitDesc.length() != 0) {
            this.sendEmojiLimitDesc = response.getSendLimitDesc();
        }
    }

    @Override // X.C0AZ6
    public void onSendInteractEmojiSuccess(C0A2M response) {
        String idString;
        Intrinsics.checkNotNullParameter(response, "response");
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = response.LIZ;
        String idString2 = null;
        if ((iLinkMicDynamicEmojiMessage instanceof ILinkMicDynamicEmojiMessage) && iLinkMicDynamicEmojiMessage != null) {
            IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
            iLinkMicDynamicEmojiMessage.setCurrUserIsAnchor(this.isAnchor);
            if (iMessageManager != null) {
                iMessageManager.insertMessage(iLinkMicDynamicEmojiMessage);
            }
            boolean z = this.isAnchor;
            String str = this.requestPage;
            int iLJ = C309430Bxq.LJ();
            ITalkRoomDynamicEmojiFlex dynamicEmojiFlex = iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex();
            IBaseUser toUser = iLinkMicDynamicEmojiMessage.getToUser();
            if (toUser != null) {
                idString = toUser.getIdString();
            } else {
                idString = null;
            }
            IBaseUser toUser2 = iLinkMicDynamicEmojiMessage.getToUser();
            if (toUser2 != null) {
                idString2 = toUser2.getIdString();
            }
            TalkRoomLogUtils.LJIIJJI(z, str, iLJ, dynamicEmojiFlex, idString, Boolean.valueOf(Intrinsics.areEqual(idString2, this.room.getOwnerUserIdString())));
            dismiss();
        }
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiClick(TalkRoomBaseDynamicEmoji emoji) {
        String idString;
        String str;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        IBaseUser iBaseUser = this.targetUser;
        if (iBaseUser != null && (idString = iBaseUser.getIdString()) != null) {
            if (emoji.emojiCategory == 7) {
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIIJI("emoji_panel_guest", idString);
            }
            if (!isTargetUserOnline()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
                dismiss();
                return;
            }
            ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) ModelUtilsKt.LIZ(ITalkRoomDynamicEmojiFlex.class, emoji);
            if (iTalkRoomDynamicEmojiFlex == null) {
                return;
            }
            TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJIIIIZZ(iTalkRoomDynamicEmojiFlex, this.requestPage, this.isAnchor, false);
            C0AOC emojiPermission = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
            String str2 = null;
            if (emojiPermission != null) {
                str = emojiPermission.schemaJumpUrl;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                Context context = getContext();
                C0AOC emojiPermission2 = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
                if (emojiPermission2 != null) {
                    str2 = emojiPermission2.schemaJumpUrl;
                }
                iBaseLiveActionHandler.handle(context, str2);
                dismiss();
                return;
            }
            C0AOC emojiPermission3 = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
            if (emojiPermission3 != null && emojiPermission3.hasPermission && System.currentTimeMillis() - sendInteractEmojiLastTime < this.sendEmojiLimitTime) {
                ToastUtil.centerToast(this.sendEmojiLimitDesc);
            } else {
                sendInteractEmojiLastTime = System.currentTimeMillis();
                this.presenter.LJJJLL(this.room.getId(), iTalkRoomDynamicEmojiFlex, C309430Bxq.LJ(), idString);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0227  */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 1015
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC310990C0w
    public void switchShowMode(C0C1L panelItem, VideoShowMode selectMode) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        Intrinsics.checkNotNullParameter(selectMode, "selectMode");
    }

    public final String getUserSimpleNameById(String targetUserId, int i) {
        IBaseUser iBaseUserH;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (iBaseUserH = linkUserInfoCenter.H(targetUserId)) == null) {
            return "";
        }
        if (iBaseUserH.getNickName().length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            String nickName = iBaseUserH.getNickName();
            Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
            String strSubstring = nickName.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return iBaseUserH.getNickName();
    }

    @Override // X.InterfaceC310990C0w
    public void openProgramPanel(LinkScreenCastType castType, String appId, String appName) {
        Intrinsics.checkNotNullParameter(castType, "castType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractEmojiPanel(Context mContext, DataCenter dataCenter, ILinkPlayerInfoBridge userInfo) {
        int i;
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.mContext = mContext;
        this.dataCenter = dataCenter;
        this.userInfo = userInfo;
        this.sendEmojiLimitTime = 1000L;
        this.sendEmojiLimitDesc = C1621630sBy.LJJIII(R.string.__res_0x7f11b0ac);
        if (((Boolean) C0Q6W.h1.getValue(null, C0Q6W.LIZ[343])).booleanValue()) {
            i = 1;
        } else {
            i = 2;
        }
        this.emojiPageRow = i;
        this.emojiPageColumn = 6;
        this.pageItemCount = i * 6;
        this.room = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.isAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.requestPage = "seat";
        this.targetUser = userInfo.getUser();
        this.presenter = new InteractEmojiPanelPresenter();
        this.mLoggedEntry = new LinkedHashSet();
        this.mDisposable = new CompositeDisposable();
        this.mTargetUserPosition = -1;
        this.entranceList = new ArrayList();
        this.multiPanelReportHelper = new C293140BUf();
        this.linkStateObserver = new InterfaceC1698806eF() { // from class: X.0Bf9
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num == null || num.intValue() != 2) {
                    this.a.dismiss();
                }
            }
        };
    }

    public final void muteOtherRoom(long j, long j2, final boolean z, CompositeDisposable disposable, final Function2<? super Boolean, ? super Throwable, Unit> function2) {
        Single singleUnSilenceLinkRoom;
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        if (z) {
            singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).silenceLinkRoom(j, j2, 2);
        } else {
            singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilenceLinkRoom(j, j2, 1);
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        disposable.add(singleUnSilenceLinkRoom.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS73S0110000_2((Function2) function2, (Function2<? super Boolean, ? super Throwable, Unit>) z, false), 204), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel.muteOtherRoom.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function2<Boolean, Throwable, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.valueOf(z), th2);
                }
                return Unit.INSTANCE;
            }
        }, 204)));
    }
}
