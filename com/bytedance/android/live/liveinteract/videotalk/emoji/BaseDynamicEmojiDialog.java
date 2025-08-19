package com.bytedance.android.live.liveinteract.videotalk.emoji;

import X.AbstractC311190C1q;
import X.C07KC;
import X.C0A2M;
import X.C0AOC;
import X.C0AZ5;
import X.C0BQN;
import X.C0BSD;
import X.C0C07;
import X.C0C0I;
import X.C0C0M;
import X.C0C0R;
import X.C0C0X;
import X.C0C0Y;
import X.C0C0Z;
import X.C0C1K;
import X.C0C1L;
import X.C0C2Z;
import X.C0C3C;
import X.C0C58;
import X.C0C7H;
import X.C0CB7;
import X.C0Q6W;
import X.C0Q6X;
import X.C1254790ieI;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1823006yH;
import X.C183P;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.C293140BUf;
import X.C297810Bf6;
import X.C297820Bf7;
import X.C302750Bn4;
import X.C306630BtK;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310600Bzj;
import X.C310650Bzo;
import X.C310720Bzv;
import X.C310770C0a;
import X.C311320C2d;
import X.C311630C3i;
import X.C312800C7v;
import X.C313810CBs;
import X.C945080aal;
import X.InterfaceC1616790s4A;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC2168008Up;
import X.InterfaceC309940Byf;
import X.InterfaceC310990C0w;
import X.InterfaceC311380C2j;
import X.InterfaceC312270C5u;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS7S0300000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.hybrid.HybridComponentDelegate;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.view.GuestHonorView;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ButtonInfo;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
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
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS7S0101100_5;
import kotlin.jvm.internal.ALambdaS7S0300100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public abstract class BaseDynamicEmojiDialog extends LinkCommonBottomDialog implements C0AZ5, InterfaceC2168008Up, InterfaceC310990C0w {
    public static final C0C0Y Companion = new Object() { // from class: X.0C0Y
    };
    public static long sendEmojiLastTime;
    public final int DYNAMIC_EMOJI_PAGE_COLUMN;
    public final int DYNAMIC_EMOJI_PAGE_ROW;
    public final DataCenter dataCenter;
    public final CompositeDisposable disposables;
    public boolean isAdmin;
    public boolean isNeedHideEmoji;
    public C0C0I mAdapter;
    public int mCurPosition;
    public boolean mIsAnchor;
    public boolean mIsSilenced;
    public final InterfaceC1698806eF<Integer> mLinkStateObserver;
    public HybridComponentDelegate mLynxComponentDelegate;
    public int mPageColumnCount;
    public int mPageItemCount;
    public int mPageNum;
    public int mPageRowCount;
    public AbstractC311190C1q mPresenter;
    public LiveDialog mProgressDialog;
    public long mRoomId;
    public int mTotalPages;
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> mUserInfoCenter;
    public C293140BUf multiPanelReportHelper;
    public final C0C0Z muteStateChecker;
    public C0C1K panelItemAdapter;
    public List<C0C1L> panelItems;
    public C0C1L radioEffectSelectionItem;
    public String requestPage;
    public IRoom room;
    public String sendEmojiLimitDesc;
    public long sendEmojiLimitTime;
    public final boolean showExtraButton;
    public C0C1L silenceItem;

    public abstract void addExtraOperationFrontItems();

    public abstract void addExtraOperationItems();

    @Override // X.InterfaceC310990C0w
    public void addLinkTime() {
    }

    public abstract void addSilenceItem();

    public abstract void addSingImageItem();

    @Override // X.InterfaceC310990C0w
    public void cPosition(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void cameraOperation() {
    }

    public abstract boolean canSilence();

    @Override // X.InterfaceC310990C0w
    public void doDigitAvatarRecognition() {
    }

    @Override // X.InterfaceC310990C0w
    public void follow() {
    }

    public int getFixPosition(int i) {
        return i;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d396d;
    }

    public abstract void handleExceptionScene();

    public abstract void initExtraView();

    public abstract void initPresenter();

    @Override // X.InterfaceC310990C0w
    public void inviteToKtvGroup() {
    }

    public boolean isSelfEnlarged() {
        return false;
    }

    public abstract void leaveChannelAndShowLinkResult();

    @Override // X.C0AZ5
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

    public abstract void realDisconnect();

    @Override // X.InterfaceC310990C0w
    public void report() {
    }

    @Override // X.InterfaceC310990C0w
    public void sendGift() {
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

    @Override // X.C0CEO
    public /* bridge */ /* synthetic */ void setVideoOtherPanelTargetPosition(int i) {
    }

    @Override // X.InterfaceC310990C0w
    public void showEnlargeCPositionDialog(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void showPairDialog() {
    }

    @Override // X.InterfaceC310990C0w
    public void showProfile() {
    }

    public void switchCamera() {
    }

    @Override // X.InterfaceC310990C0w
    public void switchCamera(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public void unFollow() {
    }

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

    public final CompositeDisposable getDisposables() {
        return this.disposables;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final boolean getMIsSilenced() {
        return this.mIsSilenced;
    }

    public final AbstractC311190C1q getMPresenter() {
        return this.mPresenter;
    }

    public final long getMRoomId() {
        return this.mRoomId;
    }

    public final C293140BUf getMultiPanelReportHelper() {
        return this.multiPanelReportHelper;
    }

    public final C0C0Z getMuteStateChecker() {
        return this.muteStateChecker;
    }

    public final C0C1K getPanelItemAdapter() {
        return this.panelItemAdapter;
    }

    public final List<C0C1L> getPanelItems() {
        return this.panelItems;
    }

    public final C0C1L getRadioEffectSelectionItem() {
        return this.radioEffectSelectionItem;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final boolean getShowExtraButton() {
        return this.showExtraButton;
    }

    public final C0C1L getSilenceItem() {
        return this.silenceItem;
    }

    @Override // X.C0CDK
    public void showDialog() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }

    @Override // X.C0CDK
    public boolean isDialogShowing() {
        return super.isShowing();
    }

    public boolean canShowTVSetting() {
        if (this.mIsAnchor || C310720Bzv.LIZ() == 0) {
            return false;
        }
        return true;
    }

    public int getEmojiCategory() {
        InterfaceC311380C2j.LJJJJJL.getClass();
        if (C0C2Z.LIZIZ()) {
            return 5;
        }
        return 1;
    }

    public final C0C0I getMAdapter() {
        C0C0I c0c0i = this.mAdapter;
        if (c0c0i != null) {
            return c0c0i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final void hideProgressDialog() {
        LiveDialog liveDialog = this.mProgressDialog;
        if (liveDialog != null && liveDialog.isShowing()) {
            liveDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        boolean z = this.mIsAnchor;
        String str = this.requestPage;
        C309430Bxq.LJIJI();
        TalkRoomLogUtils.LJIIJ(str, z, true);
    }

    private final boolean notEqualRoom() {
        if (!C309430Bxq.LJJIJIL() || C309430Bxq.LJIIZILJ()) {
            if (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.room)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ALogger.w("ttlive_link", "self panel dismissed");
        ((RecyclerView) findViewById(R.id.z04)).setAdapter(null);
        this.panelItemAdapter = null;
        super.dismiss();
    }

    public final void showEmojiPanel() {
        this.isNeedHideEmoji = false;
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.z06));
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.szm));
    }

    private final void addCityMatchItem() {
        if (!this.mIsAnchor && C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget") != null) {
            this.panelItems.add(new C0C1L(this) { // from class: X.0C0B
                @Override // X.C0C1L
                public final int LIZLLL() {
                    return R.drawable.__res_0x7f086cf0;
                }

                @Override // X.C0C1L
                public final String LJIIIZ() {
                    if (((Boolean) C668970Q5s.a2.getValue(null, C668970Q5s.LIZ[389])).booleanValue()) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a270);
                        Intrinsics.checkNotNull(strLJJIII);
                        return strLJJIII;
                    }
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a1fb);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    return strLJJIII2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "action");
                }

                @Override // X.C0C1L
                public final void LJIIJ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.LIZ.fastMatch();
                }
            });
            ChatMatchWidget.q = "normal_panel";
            IRoom iRoom = this.room;
            if (iRoom != null) {
                new C302750Bn4(iRoom).LIZJ(LinkMatchType.MATCH.getValue());
            }
        }
    }

    private final void attachSnapHelper() {
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0C0P
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int position;
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                BaseDynamicEmojiDialog baseDynamicEmojiDialog = this.LJIIIIZZ;
                if (layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                baseDynamicEmojiDialog.mCurPosition = position;
                BaseDynamicEmojiDialog baseDynamicEmojiDialog2 = this.LJIIIIZZ;
                baseDynamicEmojiDialog2.updatePage(baseDynamicEmojiDialog2.mCurPosition);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                this.LJIIIIZZ.mCurPosition = super.findTargetSnapPosition(layoutManager, i, i2);
                BaseDynamicEmojiDialog baseDynamicEmojiDialog = this.LJIIIIZZ;
                baseDynamicEmojiDialog.updatePage(baseDynamicEmojiDialog.mCurPosition);
                return this.LJIIIIZZ.mCurPosition;
            }
        };
        gridPagerSnapHelper.setRow(this.mPageRowCount);
        gridPagerSnapHelper.setColumn(this.mPageColumnCount);
        gridPagerSnapHelper.attachToRecyclerView((RecyclerView) findViewById(R.id.z06));
        ((RecyclerView) findViewById(R.id.z06)).addOnScrollListener(new ASListenerS2S0100000_6(this, 7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<ITalkRoomDynamicEmojiFlex> getLocalDynamicEmojiList() {
        String str = (String) new PluginProperty("dynamic_emoji_list", "").LIZ();
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((ITalkRoomEmojiListResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), str, ITalkRoomEmojiListResponse.class)).getEmojiList();
    }

    private final boolean isNotAIGuest() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        if (!C310600Bzj.LIZ()) {
            return false;
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
        if (iLinkUserInfoCenter != null && (iLinkPlayerInfoBridgeS = iLinkUserInfoCenter.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF)) != null && iLinkPlayerInfoBridgeS.getAiGuestType() > 0) {
            return false;
        }
        return true;
    }

    private final boolean isNotRealtimeChorusGuest() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        if (C310600Bzj.LIZ()) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
            if (iLinkUserInfoCenter == null || (iLinkPlayerInfoBridgeS = iLinkUserInfoCenter.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF)) == null || iLinkPlayerInfoBridgeS.getChorusGuestStatus() <= 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void hideEmojiPanel() {
        this.isNeedHideEmoji = true;
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.z06));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.szm));
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C293140BUf c293140BUf = this.multiPanelReportHelper;
        if (c293140BUf != null) {
            c293140BUf.LIZIZ = System.currentTimeMillis() - c293140BUf.LIZ;
            C293140BUf c293140BUfLIZIZ = c293140BUf.LIZIZ();
            if (c293140BUfLIZIZ != null) {
                c293140BUfLIZIZ.LIZJ("emoji_panel_type");
                this.multiPanelReportHelper = null;
            }
        }
        C0C7H.LJIIJ().LJI(this.mLinkStateObserver);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        AbstractC311190C1q abstractC311190C1q = this.mPresenter;
        if (abstractC311190C1q != null) {
            abstractC311190C1q.detachView();
        }
        C0C7H.LJIIJ().LJIIIZ(this.mLinkStateObserver);
        this.disposables.clear();
        HybridComponentDelegate hybridComponentDelegate = this.mLynxComponentDelegate;
        if (hybridComponentDelegate != null) {
            hybridComponentDelegate.release();
        }
        this.mLynxComponentDelegate = null;
        super.onDetachedFromWindow();
    }

    public void prepareDisconnectText() {
        int i;
        if (!this.mIsAnchor && !isNotRealtimeChorusGuest()) {
            i = 0;
        } else {
            i = 8;
        }
        setDisconnectVisible(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._15p_res_0x7f0ab6bc), new ACListenerS40S0100000_2(this, 415));
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            ((TextView) findViewById(R.id._15p_res_0x7f0ab6bc)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0ef));
        }
    }

    private final void initExtraOperationButton() {
        if (!this.showExtraButton) {
            findViewById(R.id.v3q).setVisibility(8);
            findViewById(R.id.keg).setVisibility(8);
            setDisconnectVisible(8);
            handleExceptionScene();
            return;
        }
        findViewById(R.id.keg).setVisibility(0);
        prepareDisconnectText();
        prepareEditLinkmicPositionText();
        prepareSettingText();
        addExtraOperationFrontItems();
        addSilenceItem();
        addSingImageItem();
        addRadioEffectSelectionItem();
        addCityMatchItem();
        addExtraOperationItems();
        addCommonActivityItems();
        initHorizontalList();
    }

    public final void initHorizontalList() {
        this.panelItemAdapter = new C0C1K(this.panelItems);
        int i = 0;
        ((RecyclerView) findViewById(R.id.z04)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) findViewById(R.id.z04)).setAdapter(this.panelItemAdapter);
        ((RecyclerView) findViewById(R.id.z04)).setHasFixedSize(true);
        View viewFindViewById = findViewById(R.id.z04);
        if (this.panelItems.size() <= 0) {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        findViewById(R.id.keg).setVisibility(findViewById(R.id.z04).getVisibility());
    }

    public void prepareSettingText() {
        if (canShowTVSetting()) {
            findViewById(R.id._2_x_res_0x7f0abddd).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2_x_res_0x7f0abddd), new ACListenerS41S0100000_3(this, 70));
            if (findViewById(R.id._15p_res_0x7f0ab6bc).getVisibility() == 0) {
                findViewById(R.id.divider).setVisibility(0);
                return;
            }
            return;
        }
        findViewById(R.id._2_x_res_0x7f0abddd).setVisibility(8);
    }

    private final void addCommonActivityItems() {
        List<IButtonInfo> buttons;
        String toast;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        if (!C0Q6X.LIZJ() && C0Q6W.LJJIJL()) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
            List<ILinkmicInteractEntrance> list = null;
            if ((iLinkUserInfoCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) iLinkUserInfoCenter) != null) {
                list = linkUserInfoCenterV2.G;
            }
            C310770C0a.LIZ(list);
            if (list != null) {
                for (ILinkmicInteractEntrance iLinkmicInteractEntrance : list) {
                    if ((iLinkmicInteractEntrance instanceof ILinkmicInteractEntrance) && (buttons = iLinkmicInteractEntrance.getButtons()) != null && (!buttons.isEmpty()) && iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_UNKONWN.getValue() && iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_SHUTDOWN.getValue()) {
                        String source = iLinkmicInteractEntrance.getSource();
                        if (source == null) {
                            source = "";
                        }
                        List<IButtonInfo> buttons2 = iLinkmicInteractEntrance.getButtons();
                        Intrinsics.checkNotNull(buttons2);
                        IButtonInfo iButtonInfo = buttons2.get(0);
                        if (iButtonInfo == null || (toast = iButtonInfo.getToast()) == null) {
                            toast = "";
                        }
                        C1823006yH.LIZ("self", source, toast, "");
                        List<C0C1L> list2 = this.panelItems;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        IRoom iRoom = this.room;
                        if (iRoom != null) {
                            iRoom.getRoomId();
                        }
                        list2.add(new C0C0M(this, context, "", iLinkmicInteractEntrance));
                    }
                }
            }
        }
    }

    private final void addRadioEffectSelectionItem() {
        Integer numLIZ;
        final boolean zBooleanValue;
        InterfaceC312270C5u value;
        if ((C309430Bxq.LJJIJL() && this.mIsAnchor) || C310600Bzj.LIZ()) {
            return;
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZIZ(value)) {
            return;
        }
        if ((!C311630C3i.LJI() || isSelfEnlarged()) && (numLIZ = C0C07.LLFZ.LIZ()) != null) {
            if (numLIZ.intValue() == 1 || numLIZ.intValue() == 2 || numLIZ.intValue() == 4) {
                PluginProperty<List<ButtonInfo>> pluginProperty = C0C07.LLIFFJFJJ;
                Intrinsics.checkNotNullExpressionValue(pluginProperty.LIZ(), "getValue(...)");
                if (!(!r1.isEmpty()) || pluginProperty.LIZ().get(0) == null) {
                    return;
                }
                final String toast = pluginProperty.LIZ().get(0).getToast();
                if (toast == null) {
                    toast = "";
                }
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                IRoom iRoom = this.room;
                if (iRoom != null) {
                    iRoom.getRoomId();
                }
                Boolean disable = pluginProperty.LIZ().get(0).getDisable();
                if (disable != null) {
                    zBooleanValue = disable.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C0C1L c0c1l = new C0C1L(this, toast, context, zBooleanValue) { // from class: X.07cU
                    public final Context LJFF;
                    public final String LJI;
                    public final boolean LJII;

                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return R.drawable.__res_0x7f086cf8;
                    }

                    @Override // X.C0C1L
                    public final String LJFF() {
                        return this.LJI;
                    }

                    @Override // X.C0C1L
                    public final boolean LJIIIIZZ() {
                        return this.LJII;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a40e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        IRoom value2;
                        boolean zBooleanValue2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        PluginProperty<List<ButtonInfo>> pluginProperty2 = C0C07.LLIFFJFJJ;
                        Intrinsics.checkNotNullExpressionValue(pluginProperty2.LIZ(), "getValue(...)");
                        if (!r1.isEmpty()) {
                            String schema = pluginProperty2.LIZ().get(0).getSchema();
                            if (schema == null) {
                                schema = "";
                            }
                            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                            if (room != null && (value2 = room.getValue()) != null) {
                                if (schema.length() > 0) {
                                    C07Y1 c07y1 = new C07Y1(schema);
                                    C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                                    c07y1LIZLLL.LIZIZ("room_id", String.valueOf(value2.getRoomId()));
                                    String ownerUserIdString = value2.getOwnerUserIdString();
                                    ownerUserIdString.toString();
                                    c07y1LIZLLL.LIZIZ("anchor_id", ownerUserIdString);
                                    if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                                        c07y1LIZLLL.LIZIZ("user_type", "anchor");
                                    } else {
                                        c07y1LIZLLL.LIZIZ("user_type", "guest");
                                    }
                                    c07y1LIZLLL.LIZIZ("request_page", "link_interact");
                                    int iLJ = C309430Bxq.LJ();
                                    if (iLJ != 4) {
                                        if (iLJ != 5) {
                                            if (iLJ != 8) {
                                                if (iLJ != 9) {
                                                    if (iLJ == 12) {
                                                        c07y1LIZLLL.LIZIZ("live_type", "video_live");
                                                        c07y1LIZLLL.LIZIZ("function_type", "party");
                                                    }
                                                } else {
                                                    c07y1LIZLLL.LIZIZ("live_type", "voice_live");
                                                    c07y1LIZLLL.LIZIZ("function_type", "ktv");
                                                }
                                            } else {
                                                c07y1LIZLLL.LIZIZ("live_type", "video_live");
                                                c07y1LIZLLL.LIZIZ("function_type", "radio");
                                            }
                                        } else {
                                            if (LinkMicPlayMode.isEqualOnVoice(value2)) {
                                                c07y1LIZLLL.LIZIZ("function_type", "party");
                                            } else {
                                                c07y1LIZLLL.LIZIZ("function_type", "radio");
                                            }
                                            c07y1LIZLLL.LIZIZ("live_type", "voice_live");
                                        }
                                    } else {
                                        c07y1LIZLLL.LIZIZ("live_type", "video_live");
                                        c07y1LIZLLL.LIZIZ("function_type", "audience");
                                    }
                                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.LJFF, c07y1.LIZJ());
                                }
                                MiddlewareLiveLogger.inst().sendLog("livesdk_link_interact_panel_head_decorate_icon_click", new HashMap(), IRoom.class);
                                List<ButtonInfo> listLIZ = pluginProperty2.LIZ();
                                Intrinsics.checkNotNull(listLIZ);
                                if (!listLIZ.isEmpty()) {
                                    Boolean clickToNext = listLIZ.get(0).getClickToNext();
                                    if (clickToNext != null) {
                                        zBooleanValue2 = clickToNext.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    int size = listLIZ.size();
                                    if (zBooleanValue2 && size > 1) {
                                        listLIZ.remove(0);
                                        C289910BHu.LJ(pluginProperty2, listLIZ);
                                    }
                                }
                                this.LIZ.dismissDialog();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                        Intrinsics.checkNotNullParameter(toast, "bubbleText");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.LJFF = context;
                        this.LJI = toast;
                        this.LJII = zBooleanValue;
                    }
                };
                this.radioEffectSelectionItem = c0c1l;
                this.panelItems.add(c0c1l);
                MiddlewareLiveLogger.inst().sendLog("livesdk_link_interact_panel_head_decorate_icon_show", new HashMap(), IRoom.class);
            }
        }
    }

    private final void initUserView() {
        if (C0BQN.LIZ(this.room)) {
            final IBaseUser user = C309360Bxj.LJIIJ().getUser();
            if (user == null) {
                user = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
                Intrinsics.checkNotNullExpressionValue(user, "getCurrentUser(...)");
            }
            TimonTransmit.android_view_View_post(findViewById(R.id.v3q), new Runnable() { // from class: X.06qg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((TextView) this.a.findViewById(R.id.w0m)).setMaxWidth((C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(90)) - this.a.findViewById(R.id.v3q).getWidth());
                    ((TextView) this.a.findViewById(R.id.w0m)).setText(user.getRealNickName());
                }
            });
            IImageModel avatarThumb = user.getAvatarThumb();
            if (avatarThumb != null) {
                ImageLoader.LIZ((HSImageView) findViewById(R.id.ljq), avatarThumb, UtilityKotlinExtentionsKt.LJIIJ(48), UtilityKotlinExtentionsKt.LJIIJ(48));
            }
            LiveAccessibilityHelper.LIZIZ(findViewById(R.id.w0m), user.getRealNickName(), false);
            View viewFindViewById = findViewById(R.id.ljq);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(user.getRealNickName());
            sb.append("的头像");
            LiveAccessibilityHelper.LIZIZ(viewFindViewById, StringBuilderCache.release(sb), false);
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.title));
        LayoutParamExtensionsKt.LJIIJ(findViewById(R.id.vx1), UtilityKotlinExtentionsKt.LJIIJ(52));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ljq));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.w0m));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._4oe_res_0x7f0ac6ed));
    }

    private final void initView() {
        int screenWidth;
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(0);
        if (OrientationUtils.LJIIL()) {
            screenWidth = C1621630sBy.LIZJ(375.0f);
        } else {
            screenWidth = UIUtils.getScreenWidth(getContext());
        }
        setMAdapter(new C0C0I(this.DYNAMIC_EMOJI_PAGE_ROW, this.DYNAMIC_EMOJI_PAGE_COLUMN, screenWidth));
        C0C0I mAdapter = getMAdapter();
        mAdapter.getClass();
        mAdapter.f = this;
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), this.mPageRowCount, 0);
        ((RecyclerView) findViewById(R.id.z06)).setAdapter(getMAdapter());
        ((RecyclerView) findViewById(R.id.z06)).setLayoutManager(sSGridLayoutManager);
        ((RecyclerView) findViewById(R.id.z06)).setHasFixedSize(true);
        ((RecyclerView) findViewById(R.id.z06)).setItemViewCacheSize(this.mPageItemCount * 2);
        ((ViewGroup) findViewById(R.id.z06)).setClipChildren(false);
        ((RecyclerView) findViewById(R.id.z06)).setClipToPadding(false);
        attachSnapHelper();
        ((RtlViewPagerShower) findViewById(R.id.szm)).setMargin(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc4));
        RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) findViewById(R.id.szm);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fc);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fd);
        rtlViewPagerShower.c = drawableLJIIJJI;
        rtlViewPagerShower.d = drawableLJIIJJI2;
        initUserView();
        initExtraView();
        if (C310600Bzj.LIZ()) {
            hideEmojiPanel();
        } else {
            showEmojiPanel();
        }
    }

    @Override // X.InterfaceC310990C0w
    public void fastMatch() {
        int i;
        if (OrientationUtils.LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b7a);
            return;
        }
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        if (chatMatchViewModel != null) {
            IRoom iRoom = this.room;
            if (iRoom != null) {
                new C302750Bn4(iRoom).LIZLLL(0, false);
            }
            if (Intrinsics.areEqual(chatMatchViewModel.e.getValue(), Boolean.TRUE)) {
                chatMatchViewModel.dl1(false);
                dismiss();
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C07KC c07kc = new C07KC(context);
            if (C0C3C.LIZ.getValue().booleanValue()) {
                i = R.string.__res_0x7f119bc7;
            } else {
                i = R.string.__res_0x7f119bc6;
            }
            c07kc.LIZIZ = C1621630sBy.LJJIII(i);
            c07kc.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            c07kc.LIZJ = new DialogInterface.OnClickListener() { // from class: X.0C0V
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            };
            c07kc.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f119bc8);
            c07kc.LJ = new ACListenerS242S0200000_6(chatMatchViewModel, this, 20);
            c07kc.LIZJ();
        }
    }

    @Override // X.InterfaceC310990C0w
    public void silence() throws JSONException {
        Integer numValueOf;
        if (canSilence()) {
            String str = this.requestPage;
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
            if (iLinkUserInfoCenter != null) {
                numValueOf = Integer.valueOf(C309430Bxq.LJIIIIZZ(iLinkUserInfoCenter));
            } else {
                numValueOf = null;
            }
            TalkRoomLogUtils.LJJII(numValueOf, str, C309430Bxq.LJJJJZI(), C309430Bxq.LJJJJLL());
            showProgressDialog(R.string.__res_0x7f11a41e);
            AbstractC311190C1q abstractC311190C1q = this.mPresenter;
            if (abstractC311190C1q != null) {
                long j = this.mRoomId;
                String toUserId = C309430Bxq.LJJJJZI();
                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                if (!abstractC311190C1q.c) {
                    abstractC311190C1q.c = true;
                    VoiceChatMuteManager voiceChatMuteManagerLJJJJL = AbstractC311190C1q.LJJJJL();
                    if (voiceChatMuteManagerLJJJJL != null) {
                        voiceChatMuteManagerLJJJJL.n = System.currentTimeMillis();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InteractLinkFullLinkMonitor.LJJJJIZL(toUserId);
                    ((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(j, toUserId, toUserId).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(122), 16)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(toUserId, abstractC311190C1q, jCurrentTimeMillis, 16), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(abstractC311190C1q, toUserId, jCurrentTimeMillis, 17), 189));
                }
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a1be);
        }
        C0C0Z c0c0z = this.muteStateChecker;
        if (c0c0z != null) {
            c0c0z.LIZ("click_silence", true);
        }
    }

    @Override // X.InterfaceC310990C0w
    public void unSilence() throws JSONException {
        String str = this.requestPage;
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            iVoiceChatAdminServiceLIZ.isKtvOn();
        }
        TalkRoomLogUtils.LJJIFFI(str, C309430Bxq.LJJJJLL(), C309430Bxq.LJJJJZI());
        showProgressDialog(R.string.__res_0x7f11a421);
        AbstractC311190C1q abstractC311190C1q = this.mPresenter;
        if (abstractC311190C1q != null) {
            long j = this.mRoomId;
            String toUserId = C309430Bxq.LJJJJZI();
            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
            if (!abstractC311190C1q.d) {
                abstractC311190C1q.d = true;
                VoiceChatMuteManager voiceChatMuteManagerLJJJJL = AbstractC311190C1q.LJJJJL();
                if (voiceChatMuteManagerLJJJJL != null) {
                    voiceChatMuteManagerLJJJJL.n = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                InteractLinkFullLinkMonitor.LJJLIIIJJIZ(toUserId);
                ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(j, toUserId, toUserId).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(123), 16)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(abstractC311190C1q, toUserId, jCurrentTimeMillis, 18), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(abstractC311190C1q, toUserId, jCurrentTimeMillis, 19), 189));
            }
        }
        C0C0Z c0c0z = this.muteStateChecker;
        if (c0c0z != null) {
            c0c0z.LIZ("click_unSilence", true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void prepareEditLinkmicPositionText() {
        boolean z;
        Integer numLJI;
        TextView textView;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        ILinkPlayerInfoBridge next;
        String idString;
        String ownerUserIdString;
        Integer numLJI2 = C309430Bxq.LJI();
        int iIntValue = 0;
        if (numLJI2 != null && numLJI2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C297820Bf7.LIZ() && this.mIsAnchor) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = "";
            objectRef.element = "";
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
            LinkmicPositionItem linkmicPositionItem = null;
            if ((iLinkUserInfoCenter instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) iLinkUserInfoCenter) != null) {
                CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = linkUserInfoCenterV2.e;
                if (copyOnWriteArrayList != null) {
                    Iterator<ILinkPlayerInfoBridge> it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            IBaseUser user = next.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            IRoom iRoom = this.room;
                            if (iRoom != null) {
                                ownerUserIdString = iRoom.getOwnerUserIdString();
                            } else {
                                ownerUserIdString = null;
                            }
                            if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = next;
                    if (iLinkPlayerInfoBridge != null) {
                        intRef.element = iLinkPlayerInfoBridge.getUserPositionFlex();
                    }
                }
                Iterator<LinkmicPositionItem> it2 = linkUserInfoCenterV2.g.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    LinkmicPositionItem next2 = it2.next();
                    if (next2.getPosition() == intRef.element) {
                        linkmicPositionItem = next2;
                        break;
                    }
                }
                LinkmicPositionItem linkmicPositionItem2 = linkmicPositionItem;
                if (linkmicPositionItem2 != null) {
                    String activeName = linkmicPositionItem2.getActiveName();
                    T t2 = str;
                    if (activeName != null) {
                        t2 = activeName;
                    }
                    objectRef.element = t2;
                }
            }
            int fixPosition = getFixPosition(intRef.element);
            if (notEqualRoom() && !z) {
                fixPosition++;
            }
            if (!C309430Bxq.LJJIJIL() || C309430Bxq.LJIIZILJ()) {
                fixPosition++;
            }
            if (fixPosition == 0) {
                TextView textView2 = (TextView) findViewById(R.id._2_t_res_0x7f0abdd9);
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0df));
                }
            } else {
                TextView textView3 = (TextView) findViewById(R.id._2_t_res_0x7f0abdd9);
                if (textView3 != null) {
                    textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a0e1, String.valueOf(fixPosition)));
                }
            }
            Integer numLJI3 = C309430Bxq.LJI();
            if ((numLJI3 != null && numLJI3.intValue() == 6) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 112)) {
                TextView textView4 = (TextView) findViewById(R.id._2_t_res_0x7f0abdd9);
                if (textView4 != null) {
                    textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0df));
                }
            } else {
                IInteractService iInteractService = (IInteractService) ServiceManager.LJIIJ(IInteractService.class);
                Integer numLJI4 = C309430Bxq.LJI();
                if (numLJI4 != null) {
                    iIntValue = numLJI4.intValue();
                }
                if (iInteractService.isVoiceMultiEnlargeSeat(iIntValue, intRef.element) && (textView = (TextView) findViewById(R.id._2_t_res_0x7f0abdd9)) != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0de));
                }
            }
            if (C309430Bxq.LJ() != 16) {
                Integer numLJI5 = C309430Bxq.LJI();
                if (numLJI5 == null || numLJI5.intValue() != 24) {
                    Integer numLJI6 = C309430Bxq.LJI();
                    if (numLJI6 == null || numLJI6.intValue() != 29) {
                        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id._2_t_res_0x7f0abdd9));
                        if (C297810Bf6.LJFF()) {
                            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._2_t_res_0x7f0abdd9));
                        }
                        Integer numLJI7 = C309430Bxq.LJI();
                        if (numLJI7 != null && numLJI7.intValue() == 1 && fixPosition == 0) {
                            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._2_t_res_0x7f0abdd9));
                        }
                        Integer numLJI8 = C309430Bxq.LJI();
                        if (numLJI8 != null && numLJI8.intValue() == 28 && intRef.element == 0) {
                            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._2_t_res_0x7f0abdd9));
                        }
                        Integer numLJI9 = C309430Bxq.LJI();
                        if (numLJI9 != null && numLJI9.intValue() == 30 && intRef.element == 0) {
                            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id._2_t_res_0x7f0abdd9));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._2_t_res_0x7f0abdd9), new ACListenerS7S0300000_6(this, intRef, objectRef, 14));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, X.C309430Bxq.LJJJJZI()) != false) goto L23;
     */
    @Override // X.InterfaceC310990C0w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void disconnect() {
        /*
            r6 = this;
            java.lang.String r1 = r6.requestPage
            X.C309430Bxq.LJIJI()
            java.util.List r0 = X.C309430Bxq.LJJJJLL()
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJIII(r1, r0)
            r6.dismiss()
            X.0BtK r0 = com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext.j
            r0.getClass()
            boolean r0 = X.C306630BtK.LJI()
            if (r0 != 0) goto L20
            boolean r0 = X.C306630BtK.LJFF()
            if (r0 == 0) goto Lee
        L20:
            com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r3 = X.C306630BtK.LIZIZ()
            r5 = 1
            r4 = 0
            if (r3 == 0) goto Lee
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r1 = X.C308510BwM.LJIIIIZZ(r3)
            java.lang.String r2 = ""
            if (r1 == 0) goto Lbb
            java.util.List r0 = r1.getPlayers()
            if (r0 == 0) goto Lbb
            int r0 = r0.size()
            if (r0 != r5) goto Lbb
            java.util.List r0 = r1.getPlayers()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r0.get(r4)
            com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer r0 = (com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer) r0
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.getUserIdString()
            if (r1 != 0) goto L51
        L50:
            r1 = r2
        L51:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbb
        L5b:
            X.07KC r3 = new X.07KC
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.<init>(r1)
            com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo r1 = X.C306630BtK.LIZIZ()
            if (r1 == 0) goto Lb3
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            int r0 = com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt.getUserTeamId(r1, r0)
            if (r0 != r5) goto Lb3
            r0 = 2131865848(0x7f11b0f8, float:1.9365693E38)
            java.lang.String r2 = X.C1621630sBy.LJJIII(r0)
        L80:
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r1[r4] = r2
            r1[r5] = r2
            r0 = 2131865826(0x7f11b0e2, float:1.9365649E38)
            java.lang.String r0 = X.C1621630sBy.LJJIIJ(r0, r1)
            r3.LIZIZ = r0
            r0 = 2131857950(0x7f11921e, float:1.9349674E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r3.LIZLLL = r0
            X.0C0U r0 = new android.content.DialogInterface.OnClickListener() { // from class: X.0C0U
                static {
                    /*
                        X.0C0U r0 = new X.0C0U
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0C0U) X.0C0U.a X.0C0U
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0C0U.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0C0U.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        if (r1 == 0) goto L5
                        r1.dismiss()
                    L5:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0C0U.onClick(android.content.DialogInterface, int):void");
                }
            }
            r3.LIZJ = r0
            r0 = 2131858452(0x7f119414, float:1.9350692E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r3.LJFF = r0
            Y.ACListenerS535S0100000_6 r1 = new Y.ACListenerS535S0100000_6
            r0 = 42
            r1.<init>(r6, r0)
            r3.LJ = r1
            r3.LIZJ()
            return
        Lb3:
            r0 = 2131865820(0x7f11b0dc, float:1.9365637E38)
            java.lang.String r2 = X.C1621630sBy.LJJIII(r0)
            goto L80
        Lbb:
            com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo r1 = X.C308510BwM.LIZ(r3)
            if (r1 == 0) goto Lee
            java.util.List r0 = r1.getPlayers()
            if (r0 == 0) goto Lee
            int r0 = r0.size()
            if (r0 != r5) goto Lee
            java.util.List r0 = r1.getPlayers()
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r0.get(r4)
            com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer r0 = (com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer) r0
            if (r0 == 0) goto Le2
            java.lang.String r0 = r0.getUserIdString()
            if (r0 == 0) goto Le2
            r2 = r0
        Le2:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Lee
            goto L5b
        Lee:
            boolean r0 = X.C302690Bmy.LIZIZ()
            if (r0 == 0) goto Lfe
            boolean r0 = X.C293030BTu.LIZ()
            if (r0 != 0) goto Lfe
            r6.leaveChannelAndShowLinkResult()
            return
        Lfe:
            r6.realDisconnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog.disconnect():void");
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final void setMIsSilenced(boolean z) {
        this.mIsSilenced = z;
    }

    public final void setMPresenter(AbstractC311190C1q abstractC311190C1q) {
        this.mPresenter = abstractC311190C1q;
    }

    public final void setMRoomId(long j) {
        this.mRoomId = j;
    }

    public final void setMultiPanelReportHelper(C293140BUf c293140BUf) {
        this.multiPanelReportHelper = c293140BUf;
    }

    public final void setPanelItemAdapter(C0C1K c0c1k) {
        this.panelItemAdapter = c0c1k;
    }

    public final void setRadioEffectSelectionItem(C0C1L c0c1l) {
        this.radioEffectSelectionItem = c0c1l;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setSilenceItem(C0C1L c0c1l) {
        this.silenceItem = c0c1l;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkCommonBottomDialog);
        C1254790ieI.LIZ(linkCommonBottomDialog);
    }

    public final void setMAdapter(C0C0I c0c0i) {
        Intrinsics.checkNotNullParameter(c0c0i, "<set-?>");
        this.mAdapter = c0c0i;
    }

    public final void setPanelItems(List<C0C1L> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.panelItems = list;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    @Override // X.InterfaceC310990C0w
    public void showBeautyDialog(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
    }

    @Override // X.C0AZ5
    public void onSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = true;
    }

    @Override // X.C0AZ5
    public void onUnSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = false;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        Intrinsics.checkNotNull(linkCommonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LinkCommonBottomDialog linkCommonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        } else {
            ModalEventMonitor.record(3, linkCommonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        }
    }

    private final boolean tryShowServerToast(Throwable th) {
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
                return true;
            }
            return false;
        }
        return false;
    }

    private final void updateLocalCache(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse) {
        C289910BHu.LJ(new PluginProperty("dynamic_emoji_list", ""), GsonProtectorUtils.toJson(GsonHelper.get(), iTalkRoomEmojiListResponse));
    }

    @Override // X.C0AZ5
    public void onSendDynamicEmojiFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!tryShowServerToast(throwable)) {
            ExceptionUtils.handleException(getContext(), throwable);
            dismiss();
        }
        C0CB7.LJLJI(throwable, false);
    }

    public final void updatePage(int i) {
        int i2 = i / this.mPageItemCount;
        if (i2 >= 0 && i2 < this.mTotalPages) {
            this.mPageNum = i2;
            ((RtlViewPagerShower) findViewById(R.id.szm)).LIZIZ(this.mPageNum);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(linkCommonBottomDialog);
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
            findViewById(R.id.z06).setVisibility(8);
            findViewById(R.id.szm).setVisibility(8);
        } else {
            findViewById(R.id.hoh).setVisibility(8);
            findViewById(R.id.z06).setVisibility(0);
        }
    }

    private final void updateEmojiData(List<? extends ITalkRoomDynamicEmojiFlex> list) {
        int i;
        getMAdapter().LLLLIL(KotlinTypeUtilsKt.LIZ(list));
        int size = list.size() / this.mPageItemCount;
        int i2 = 0;
        if (list.size() % this.mPageItemCount > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.mTotalPages = size + i;
        ((RtlViewPagerShower) findViewById(R.id.szm)).LIZ(this.mTotalPages, this.mPageNum);
        View viewFindViewById = findViewById(R.id.szm);
        if (this.mTotalPages == 1) {
            i2 = 4;
        }
        viewFindViewById.setVisibility(i2);
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiShow(TalkRoomBaseDynamicEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) ModelUtilsKt.LIZ(ITalkRoomDynamicEmojiFlex.class, emoji);
        if (iTalkRoomDynamicEmojiFlex == null) {
            return;
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIIIZ(iTalkRoomDynamicEmojiFlex, this.requestPage, this.mIsAnchor, true);
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 7) {
            TalkRoomLogUtils.LLIIJLIL("emoji_panel_oneself", null);
        }
    }

    @Override // X.C0AZ5
    public void onFetchGuestHonorFailed(Throwable th) {
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        ((GuestHonorView) findViewById(R.id._4oe_res_0x7f0ac6ed)).LIZ(null, currentUser);
        ALogger.e("ttlive_link", th);
    }

    @Override // X.C0AZ5
    public void onFetchGuestHonorSuccess(ContributeShowResponse.OwnerHonorInfo response) {
        Intrinsics.checkNotNullParameter(response, "response");
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        ((GuestHonorView) findViewById(R.id._4oe_res_0x7f0ac6ed)).LIZ(response, currentUser);
    }

    public final boolean preCheckConflict(boolean z) {
        IInteractService iInteractService;
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) || !z || (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || !iInteractService.isLinkCasting()) {
            return false;
        }
        return true;
    }

    public final BaseDynamicEmojiDialog setDisconnectVisible(int i) {
        if (i == 0) {
            findViewById(R.id.divider).setVisibility(8);
            findViewById(R.id._15p_res_0x7f0ab6bc).setVisibility(0);
            return this;
        }
        findViewById(R.id.divider).setVisibility(8);
        findViewById(R.id._15p_res_0x7f0ab6bc).setVisibility(8);
        return this;
    }

    public final void showProgressDialog(int i) {
        if (this.mProgressDialog == null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
            builder.LJFF(i);
            builder.LIZ.LJIIJ = false;
            this.mProgressDialog = builder.LIZ();
        }
        LiveDialog liveDialog = this.mProgressDialog;
        if (liveDialog != null && !liveDialog.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_videotalk_emoji_BaseDynamicEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(linkCommonBottomDialog);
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

    @Override // X.C0AZ5
    public void onFetchBannerListSuccess(List<? extends ILinkmicInteractEntrance> bannerList) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        if (!C0C3C.LIZ.getValue().booleanValue() || bannerList.isEmpty()) {
            return;
        }
        String strLIZ = new SSettingKey<C0C0X>() { // from class: X.0C0T
            {
                new C0C0X();
                new C0C0X();
            }
        }.getValue().LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            return;
        }
        String string = Uri.parse(strLIZ).buildUpon().appendQueryParameter("banner_list", GsonProtectorUtils.toJson(GsonHelper.get(), bannerList)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ark);
        final Context context = getContext();
        final Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(string);
        final int iLJJI = C1621630sBy.LJJI();
        AnnieHybridComponentDelegate annieHybridComponentDelegate = new AnnieHybridComponentDelegate(viewGroup, context, uriCreateLynxSchemeByUrl, iLJJI) { // from class: X.0C0O
            public final /* synthetic */ ViewGroup LIZJ;

            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
            public final void LIZ(HybridCard hybridCard, String str) {
                ViewGroup viewGroup2 = this.LIZJ;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }

            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
            public final void LIZIZ(HybridCard hybridCard, View view, int i) {
                ViewGroup viewGroup2 = this.LIZJ;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                ViewGroup viewGroup3 = this.LIZJ;
                if (viewGroup3 != null) {
                    viewGroup3.addView(hybridCard);
                }
                ViewGroup viewGroup4 = this.LIZJ;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, uriCreateLynxSchemeByUrl, iLJJI);
                Intrinsics.checkNotNull(context);
            }
        };
        this.mLynxComponentDelegate = annieHybridComponentDelegate;
        annieHybridComponentDelegate.loadUrl(string);
    }

    @Override // X.C0AZ5
    public void onFetchEntranceListSuccess(List<? extends ILinkmicEntranceList> entranceList) {
        Intrinsics.checkNotNullParameter(entranceList, "entranceList");
        if (!C0Q6X.LIZJ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.panelItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int i = 0;
        for (Object obj : entranceList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(i, new C0C0R(this, C310770C0a.LIZJ((ILinkmicEntranceList) obj)));
            i = i2;
        }
        C0C1K c0c1k = this.panelItemAdapter;
        if (c0c1k != null) {
            c0c1k.LLLLJI(arrayList);
        }
    }

    @Override // X.C0AZ5
    public void onGetDynamicEmojiListFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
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
        if (getMAdapter().getItemCount() == 0) {
            showEmptyListTips(true);
        }
        C0CB7.LJIILIIL(throwable, false);
    }

    @Override // X.C0AZ5
    public void onGetDynamicEmojiListSuccess(ITalkRoomEmojiListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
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
        if (!Lists.isEmpty(response.getEmojiList())) {
            showEmptyListTips(false);
            List<ITalkRoomDynamicEmojiFlex> emojiList = response.getEmojiList();
            Intrinsics.checkNotNullExpressionValue(emojiList, "getEmojiList(...)");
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
        if (sendLimitDesc != null) {
            this.sendEmojiLimitDesc = sendLimitDesc;
        }
    }

    @Override // X.C0AZ5
    public void onSendDynamicEmojiSuccess(C0A2M response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = response.LIZ;
        Intrinsics.checkNotNull(iLinkMicDynamicEmojiMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage");
        dismiss();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        iLinkMicDynamicEmojiMessage.setCurrUserIsAnchor(this.mIsAnchor);
        if (iMessageManager != null) {
            iMessageManager.insertMessage(iLinkMicDynamicEmojiMessage);
        }
        TalkRoomLogUtils.LJIIJJI(this.mIsAnchor, this.requestPage, C309430Bxq.LJ(), iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex(), null, null);
        C0CB7.LJLJJI(response.LIZ.getMessageId(), iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex());
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        long id;
        AbstractC311190C1q abstractC311190C1q;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        super.onCreate(bundle);
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.mIsAnchor = ((Boolean) obj).booleanValue();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.mUserInfoCenter;
        if (iLinkUserInfoCenter != null && (iLinkPlayerInfoBridgeS = iLinkUserInfoCenter.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF)) != null && iLinkPlayerInfoBridgeS.getSilenceStatus() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsSilenced = z;
        IRoom iRoom = (IRoom) this.dataCenter.get("data_room");
        this.room = iRoom;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        this.mRoomId = id;
        this.isAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        initPresenter();
        int i = this.DYNAMIC_EMOJI_PAGE_ROW;
        this.mPageRowCount = i;
        int i2 = this.DYNAMIC_EMOJI_PAGE_COLUMN;
        this.mPageColumnCount = i2;
        this.mPageItemCount = i * i2;
        initView();
        AbstractC311190C1q abstractC311190C1q2 = this.mPresenter;
        if (abstractC311190C1q2 != null) {
            long j = this.mRoomId;
            int emojiCategory = getEmojiCategory();
            String selfId = C309430Bxq.LJJJJZI();
            Intrinsics.checkNotNullParameter(selfId, "selfId");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<C12M5<ITalkRoomEmojiListResponse>> talkRoomEmojiList = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getTalkRoomEmojiList(j, C309430Bxq.LJ(), 1, emojiCategory, selfId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            abstractC311190C1q2.g.add(talkRoomEmojiList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS7S0101100_5(emojiCategory, jCurrentTimeMillis, abstractC311190C1q2, 0), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS7S0101100_5(emojiCategory, jCurrentTimeMillis, abstractC311190C1q2, 1), 189)));
        }
        initExtraOperationButton();
        AbstractC311190C1q abstractC311190C1q3 = this.mPresenter;
        if (abstractC311190C1q3 != null) {
            Observable<C12M5<IInteractEntranceResponse>> observableFetchInteractEntrances = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).fetchInteractEntrances(this.mRoomId);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            observableFetchInteractEntrances.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(abstractC311190C1q3, 53), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(abstractC311190C1q3, 54), 189));
        }
        if (C0BQN.LIZ(this.room) && (abstractC311190C1q = this.mPresenter) != null) {
            long j2 = this.mRoomId;
            String targetUserId = C309430Bxq.LJJJJZI();
            Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
            Observable<ContributeShowResponse> observableContributeShow = ((LinkApi) LiveClient.get().getService(LinkApi.class)).contributeShow(j2, KtExtFunsKt.parseLong(targetUserId), targetUserId, 0L, 1L);
            C1637570sbg c1637570sbg3 = RxUtil.LIZ;
            observableContributeShow.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(abstractC311190C1q, 51), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(abstractC311190C1q, 52), 189));
        }
        C0C0Z c0c0z = this.muteStateChecker;
        if (c0c0z != null) {
            c0c0z.LIZ("self_panel", true);
        }
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiClick(TalkRoomBaseDynamicEmoji emoji) {
        String str;
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) ModelUtilsKt.LIZ(ITalkRoomDynamicEmojiFlex.class, emoji);
        if (iTalkRoomDynamicEmojiFlex == null) {
            return;
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIIIIZZ(iTalkRoomDynamicEmojiFlex, this.requestPage, this.mIsAnchor, true);
        String str2 = null;
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 7) {
            TalkRoomLogUtils.LLIIJI("emoji_panel_oneself", null);
        }
        C0AOC emojiPermission = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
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
        if (emojiPermission3 != null && emojiPermission3.hasPermission) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InteractEmojiPanel.Companion.getClass();
            if (jCurrentTimeMillis - InteractEmojiPanel.sendInteractEmojiLastTime < this.sendEmojiLimitTime) {
                ToastUtil.centerToast(this.sendEmojiLimitDesc);
                return;
            }
        }
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 2) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null) {
                interfaceC1616790s4AFl1.LIZ(iTalkRoomDynamicEmojiFlex);
            }
            dismiss();
            return;
        }
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 4) {
            InterfaceC311380C2j.LJJJJJL.getClass();
            InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
            if (interfaceC311380C2jLIZ != null) {
                interfaceC311380C2jLIZ.q6(String.valueOf(iTalkRoomDynamicEmojiFlex.getEmojiId()));
            }
            dismiss();
            return;
        }
        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 6 && iTalkRoomDynamicEmojiFlex.getDisable()) {
            return;
        }
        AbstractC311190C1q abstractC311190C1q = this.mPresenter;
        if (abstractC311190C1q != null) {
            long j = this.mRoomId;
            if (!abstractC311190C1q.e && System.currentTimeMillis() - abstractC311190C1q.f >= 1000) {
                Ref.LongRef longRef = new Ref.LongRef();
                EmojiCustomizedRandomResource customizedRandomResource = iTalkRoomDynamicEmojiFlex.getCustomizedRandomResource();
                if (customizedRandomResource != null && customizedRandomResource.getType() > 0) {
                    if (iTalkRoomDynamicEmojiFlex.getDisable()) {
                        ToastUtil.centerToast("已有随机表情正在进行，此随机表情暂不可发");
                    } else {
                        if (customizedRandomResource.getStatus() == 1) {
                            longRef.element = 1L;
                        }
                        abstractC311190C1q.e = true;
                        abstractC311190C1q.f = System.currentTimeMillis();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Observable<C12M5<C0A2M>> observableSendTalkRoomEmoji = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendTalkRoomEmoji(j, iTalkRoomDynamicEmojiFlex.getEmojiId(), longRef.element);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        abstractC311190C1q.g.add(observableSendTalkRoomEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS7S0300100_5(abstractC311190C1q, iTalkRoomDynamicEmojiFlex, jCurrentTimeMillis2, longRef, 0), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS22S0200100_5(abstractC311190C1q, iTalkRoomDynamicEmojiFlex, jCurrentTimeMillis2, 1), 189)));
                    }
                } else {
                    abstractC311190C1q.e = true;
                    abstractC311190C1q.f = System.currentTimeMillis();
                    long jCurrentTimeMillis22 = System.currentTimeMillis();
                    Observable<C12M5<C0A2M>> observableSendTalkRoomEmoji2 = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendTalkRoomEmoji(j, iTalkRoomDynamicEmojiFlex.getEmojiId(), longRef.element);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    abstractC311190C1q.g.add(observableSendTalkRoomEmoji2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS7S0300100_5(abstractC311190C1q, iTalkRoomDynamicEmojiFlex, jCurrentTimeMillis22, longRef, 0), 189), new AConsumerS94S0100000_6((Function1) new ALambdaS22S0200100_5(abstractC311190C1q, iTalkRoomDynamicEmojiFlex, jCurrentTimeMillis22, 1), 189)));
                }
            }
        }
        sendEmojiLastTime = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    @Override // X.C0AZ5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFetchInteractEntranceSuccess(java.util.List<? extends com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance> r16) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog.onFetchInteractEntranceSuccess(java.util.List):void");
    }

    @Override // X.InterfaceC310990C0w
    public void switchShowMode(C0C1L panelItem, VideoShowMode selectMode) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        Intrinsics.checkNotNullParameter(selectMode, "selectMode");
    }

    @Override // X.C0AZ5
    public void onSilenceFailed(String toUserId, Throwable throwable) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    @Override // X.C0AZ5
    public void onUnSilenceFailed(String toUserId, Throwable throwable) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    @Override // X.InterfaceC310990C0w
    public void openProgramPanel(LinkScreenCastType castType, String appId, String appName) {
        Intrinsics.checkNotNullParameter(castType, "castType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z) {
        C0C0Z c0c0zMuteChecker;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.showExtraButton = z;
        this.DYNAMIC_EMOJI_PAGE_ROW = 2;
        this.DYNAMIC_EMOJI_PAGE_COLUMN = 6;
        this.sendEmojiLimitTime = 1000L;
        this.sendEmojiLimitDesc = C1621630sBy.LJJIII(R.string.__res_0x7f11b0ac);
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ == null || (c0c0zMuteChecker = iVoiceChatAdminServiceLIZ.muteChecker()) == null) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                c0c0zMuteChecker = interfaceC309940ByfLIZ.muteChecker();
            } else {
                c0c0zMuteChecker = null;
            }
        }
        this.muteStateChecker = c0c0zMuteChecker;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        this.mUserInfoCenter = iInteractService != null ? iInteractService.getLinkUserInfoCenter() : null;
        this.requestPage = "";
        this.panelItems = new ArrayList();
        this.disposables = new CompositeDisposable();
        this.multiPanelReportHelper = new C293140BUf();
        this.mLinkStateObserver = new InterfaceC1698806eF() { // from class: X.0BzR
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if ((num == null || num.intValue() != 2) && !C0C7H.LJIIJ().LJIILIIL()) {
                    this.a.dismiss();
                }
            }
        };
    }
}
