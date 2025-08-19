package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C07F3;
import X.C07HW;
import X.C1127904Mo;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1295704vQ;
import X.C1627510sLS;
import X.C1808006vr;
import X.C183P;
import X.C1865307Ce;
import X.C1878407Hf;
import X.C1880007Hv;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C818860VxZ;
import X.InterfaceC1702306eo;
import X.InterfaceC1804306vG;
import Y.ACListenerS8S0101000_3;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS697S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.admin.presenter.AdminPresenter;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageViewPager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.roommanage.LiveRoomManageListView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public final class LiveProfileManageDialogV2 extends Dialog implements ILiveLifecycleObserver {
    public static final C1880007Hv Companion = new Object() { // from class: X.07Hv
    };
    public final User adminUser;
    public final Bundle bundle;
    public Disposable liveEndDisposable;
    public LiveDialogFragment mFansChatDialogFragment;
    public HybridDialog mFansChatDialogFragmentNew;
    public final boolean mIsVertical;
    public boolean mIsViewValid;
    public boolean mKeyboardShown;
    public final View.OnLayoutChangeListener mLayoutChangeListener;
    public final Room mRoom;
    public View mRootView;
    public final int mScreenHeightPixels;
    public boolean mShowAdminAction;
    public final boolean mShowAdminPrivilegeList;
    public boolean mShowManageList;
    public final User mUser;
    public final UserProfileEvent mUserProfileEvent;
    public C1878407Hf manageAdminDataContextDisposable;
    public final InterfaceC1804306vG manageClickCallback;
    public final List<Disposable> rxBusDisposable;

    public void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
    }

    public final InterfaceC1804306vG getManageClickCallback() {
        return this.manageClickCallback;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        IBinder windowToken;
        if (this.mKeyboardShown) {
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            View view = this.mRootView;
            if (view != null) {
                windowToken = view.getWindowToken();
            } else {
                windowToken = null;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        super.dismiss();
        sendLogOnDismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mIsViewValid = false;
        for (Disposable disposable : this.rxBusDisposable) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        this.rxBusDisposable.clear();
        super.onDetachedFromWindow();
        Disposable disposable2 = this.liveEndDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.manageAdminDataContextDisposable.dispose();
        ((ILiveLifecycle) ServiceManager.LJIIJ(ILiveLifecycle.class)).removeObserver(this);
    }

    private final void sendLogOnDismiss() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Fo1()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("live_type", "media");
            int iIntValue = roomContextLIZLLL.cm1().getValue().intValue();
            String str = ProfileManager.VERSION;
            if (iIntValue < 5) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("live_status", obj);
            if (!LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("replay_status", obj2);
            RoomAuthStatus roomAuthStatus = roomContextLIZLLL.getRoom().getValue().getRoomAuthStatus();
            if (roomAuthStatus == null || !roomAuthStatus.isEnableUserCard()) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("check_status", obj3);
            if (!LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ().booleanValue()) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("gift_status", obj4);
            if (!LivePluginProperties.LIVE_SETTING_COMMENT_OPEN.LIZ().booleanValue()) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map.put("comment_status", obj5);
            if (!LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN.LIZ().booleanValue()) {
                str = "0";
            }
            map.put("share_status", str);
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_inlive_setting_close", map, new Object[0]);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onAttachedToWindow();
        this.mIsViewValid = true;
        this.liveEndDisposable = RxBus.LIZJ().LIZIZ(C1127904Mo.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 454), 241));
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) == null || interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            Pair pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(174));
            C183P.LIZLLL(Reflection.getOrCreateKotlinClass(C07HW.class), (C1627510sLS) pairLIZ.getFirst());
            this.manageAdminDataContextDisposable.LIZ((Disposable) pairLIZ.getSecond());
        }
        ((ILiveLifecycle) ServiceManager.LJIIJ(ILiveLifecycle.class)).addObserver(this);
        if (PadConfigUtils.LIZJ()) {
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(ConfigurationChangedEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new LiveProfileManageDialogV2$onAttachedToWindow$disposable$1(this), 241));
            List<Disposable> list = this.rxBusDisposable;
            Intrinsics.checkNotNull(disposableSubscribe);
            list.add(disposableSubscribe);
        }
    }

    public final void showFansChatDialog() {
        Long lValueOf;
        String idStr;
        String idStr2;
        String secUid;
        String secUid2;
        String str;
        Dialog dialog;
        int i;
        User owner;
        Uri uri = Uri.parse(C1808006vr.LIZ.getValue());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("url")).buildUpon();
        Room room = this.mRoom;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("room_id", String.valueOf(lValueOf));
        User user = this.mUser;
        if (user != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", String.valueOf(idStr));
        User user2 = this.mUser;
        if (user2 != null) {
            idStr2 = user2.getIdStr();
        } else {
            idStr2 = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("user_id", String.valueOf(idStr2));
        User user3 = this.mUser;
        if (user3 != null) {
            secUid = user3.getSecUid();
        } else {
            secUid = null;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("sec_user_id", String.valueOf(secUid));
        Room room2 = this.mRoom;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            secUid2 = owner.getSecUid();
        } else {
            secUid2 = null;
        }
        String string = builderAppendQueryParameter4.appendQueryParameter("sec_anchor_id", String.valueOf(secUid2)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String queryParameter = uri.getQueryParameter("fallback_url");
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int i3 = (int) ((displayMetrics.heightPixels / r1) * 0.7d);
        if (!SettingKeyUtils.LIZ()) {
            LiveDialogFragment liveDialogFragment = this.mFansChatDialogFragment;
            if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
                LiveDialogFragment liveDialogFragment2 = this.mFansChatDialogFragment;
                Intrinsics.checkNotNull(liveDialogFragment2);
                liveDialogFragment2.dismissAllowingStateLoss();
                this.mFansChatDialogFragment = null;
            }
            IWebDialogBuilder landScapeCustomHeight = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildLynxDialog(string, queryParameter, null).setWidth(i2).setHeight(i3).setShowDim(false).setLandScapeCustomHeight(!this.mIsVertical);
            if (this.mIsVertical) {
                i = 80;
            } else {
                i = 8388613;
            }
            this.mFansChatDialogFragment = landScapeCustomHeight.setGravity(i).build();
            C07F3.LIZLLL().LIZ();
            BaseDialogFragment.show(C1295704vQ.LIZIZ(getContext()), this.mFansChatDialogFragment);
            LiveDialogFragment liveDialogFragment3 = this.mFansChatDialogFragment;
            Intrinsics.checkNotNull(liveDialogFragment3, "null cannot be cast to non-null type com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment");
            liveDialogFragment3.setOnDismissListener(new ADListenerS697S0100000_3(this, 8));
            return;
        }
        HybridDialog hybridDialog = this.mFansChatDialogFragmentNew;
        if (hybridDialog != null && (dialog = hybridDialog.getDialog()) != null && dialog.isShowing()) {
            hybridDialog.dismissAllowingStateLoss();
            this.mFansChatDialogFragmentNew = null;
        }
        String renderUrlByH5Service = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getRenderUrlByH5Service(string);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = "0";
        Uri.Builder builderAppendQueryParameter5 = AnnieHelper.createLynxSchemeBuilderByUrl(renderUrlByH5Service).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf(i2)).appendQueryParameter("height", String.valueOf(i3)).appendQueryParameter("show_dim", "0");
        if (!this.mIsVertical) {
            str2 = ProfileManager.VERSION;
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("landscape_custom_height", str2);
        if (this.mIsVertical) {
            str = "bottom";
        } else {
            str = "end";
        }
        Uri uriBuild = builderAppendQueryParameter6.appendQueryParameter("gravity", str).appendQueryParameter("fallback_url", queryParameter).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        HybridDialog hybridDialogShowHybridDialogWithListener = iBaseBrowserService.showHybridDialogWithListener(context, uriBuild, null, new ADListenerS697S0100000_3(this, 9));
        this.mFansChatDialogFragmentNew = hybridDialogShowHybridDialogWithListener;
        if (hybridDialogShowHybridDialogWithListener == null) {
            return;
        }
        C07F3.LIZLLL().LIZ();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveProfileManageDialogV2 liveProfileManageDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveProfileManageDialogV2, false);
        }
        liveProfileManageDialogV2.com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveProfileManageDialogV2 liveProfileManageDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveProfileManageDialogV2, true);
        }
        liveProfileManageDialogV2.com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveProfileManageDialogV2 liveProfileManageDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveProfileManageDialogV2, false);
        }
        liveProfileManageDialogV2.com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2__onStop$___twin___();
    }

    public final void onEvent(ConfigurationChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LiveProfileManageDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2.onCreate(android.os.Bundle):void");
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver
    public void onLifecycleEvent(ILiveLifecycleObserver.Event event, String roomId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (isShowing() && event == ILiveLifecycleObserver.Event.EndSession) {
            dismiss();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2) {
        this(context, room, user, z, z2, true, null, Bundle.EMPTY, false, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3) {
        this(context, room, user, z, z2, z3, null, Bundle.EMPTY, false, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent) {
        this(context, room, user, z, z2, z3, userProfileEvent, Bundle.EMPTY, false, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle) {
        this(context, room, user, z, z2, z3, userProfileEvent, bundle, false, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle, boolean z4) {
        this(context, room, user, z, z2, z3, userProfileEvent, bundle, z4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveProfileManageDialogV2(Context context, Room room, User user, boolean z, boolean z2, boolean z3, UserProfileEvent userProfileEvent, Bundle bundle, boolean z4, User user2) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (z2) {
            i = R.style.__res_0x7f120b83;
        } else {
            i = R.style.__res_0x7f120b84;
        }
        super(context, i);
        this.mRoom = room;
        this.mUser = user;
        this.mShowManageList = z;
        this.mIsVertical = z2;
        this.mShowAdminAction = z3;
        this.mUserProfileEvent = userProfileEvent;
        this.bundle = bundle;
        this.mShowAdminPrivilegeList = z4;
        this.adminUser = user2;
        this.mScreenHeightPixels = context.getResources().getDisplayMetrics().heightPixels;
        this.manageAdminDataContextDisposable = new C1878407Hf();
        this.rxBusDisposable = new ArrayList();
        this.manageClickCallback = new InterfaceC1804306vG() { // from class: X.07I1
            @Override // X.InterfaceC1804306vG
            public final void dismissDialog() {
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC1804306vG
            public final void onClick(int i2) throws Resources.NotFoundException {
                String str;
                InterfaceC1879207Hn interfaceC1879207Hn;
                if (i2 != 0) {
                    switch (i2) {
                        case 3:
                            LiveProfileManageViewPager liveProfileManageViewPager = (LiveProfileManageViewPager) this.LIZ.findViewById(R.id.xzk);
                            LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter = liveProfileManageViewPager.a;
                            if (profileManageViewAdapter != null) {
                                liveProfileManageViewPager.setCurrentItem(0, false);
                                liveProfileManageViewPager.LJIIJ(profileManageViewAdapter.g);
                                liveProfileManageViewPager.b = true;
                                break;
                            }
                            break;
                        case 4:
                            this.LIZ.showFansChatDialog();
                            break;
                        case 5:
                            LiveProfileManageViewPager liveProfileManageViewPager2 = (LiveProfileManageViewPager) this.LIZ.findViewById(R.id.xzk);
                            LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter2 = liveProfileManageViewPager2.a;
                            if (profileManageViewAdapter2 != null) {
                                profileManageViewAdapter2.LJJI(null);
                                liveProfileManageViewPager2.setCurrentItem(2, false);
                                liveProfileManageViewPager2.LJIIJ(profileManageViewAdapter2.k);
                                LiveRoomManageAppLogger.LJIIJ();
                                break;
                            }
                            break;
                        case 6:
                            ((LiveProfileManageViewPager) this.LIZ.findViewById(R.id.xzk)).LJIIIZ();
                            break;
                        case 7:
                            LiveProfileManageViewPager liveProfileManageViewPager3 = (LiveProfileManageViewPager) this.LIZ.findViewById(R.id.xzk);
                            LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter3 = liveProfileManageViewPager3.a;
                            if (profileManageViewAdapter3 != null) {
                                liveProfileManageViewPager3.setCurrentItem(3, false);
                                KeyEvent.Callback callbackLJJ = profileManageViewAdapter3.LJJ();
                                if ((callbackLJJ instanceof InterfaceC1879207Hn) && (interfaceC1879207Hn = (InterfaceC1879207Hn) callbackLJJ) != null) {
                                    interfaceC1879207Hn.onPageSelected();
                                }
                                LiveRoomManageAppLogger.LJII();
                                break;
                            }
                            break;
                        case 8:
                            dismissDialog();
                            break;
                    }
                    return;
                }
                LiveProfileManageViewPager liveProfileManageViewPager4 = (LiveProfileManageViewPager) this.LIZ.findViewById(R.id.xzk);
                LiveProfileManageViewPager.ProfileManageViewAdapter profileManageViewAdapter4 = liveProfileManageViewPager4.a;
                if (profileManageViewAdapter4 == null) {
                    return;
                }
                LiveRoomManageListView liveRoomManageListView = profileManageViewAdapter4.h;
                if (liveRoomManageListView.a != null && (str = liveRoomManageListView.b) != null && C280530AsK.LIZIZ(str)) {
                    ((RecyclerView) liveRoomManageListView.LIZ(R.id.wgd)).setLayoutManager(new SSLinearLayoutManager(liveRoomManageListView.getContext(), 1));
                    liveRoomManageListView.e = R.string.__res_0x7f11a0ef;
                    liveRoomManageListView.LIZ(R.id.wgd).setVisibility(0);
                    liveRoomManageListView.d = R.string.__res_0x7f11a0ed;
                    liveRoomManageListView.f = liveRoomManageListView.getContext().getString(R.string.__res_0x7f118dfd);
                    liveRoomManageListView.j = new AdminPresenter(liveRoomManageListView.l);
                    liveRoomManageListView.k = new C1804806vL(liveRoomManageListView.getContext(), liveRoomManageListView.b, liveRoomManageListView.a.longValue());
                    ((RecyclerView) liveRoomManageListView.LIZ(R.id.wgd)).setAdapter(liveRoomManageListView.k);
                    liveRoomManageListView.LIZIZ();
                    ((TextView) liveRoomManageListView.LIZ(R.id.wgf)).setText(liveRoomManageListView.f);
                    View viewInflate = LayoutInflater.from(liveRoomManageListView.getContext()).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS8S0101000_3(liveRoomManageListView, 1));
                    Context context2 = liveRoomManageListView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1063103z0 c1063103z0 = new C1063103z0(context2);
                    ImageView imageView = c1063103z0.b;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f087009);
                    }
                    ImageView imageView2 = c1063103z0.b;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    String string = liveRoomManageListView.getContext().getString(liveRoomManageListView.d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    TextView textView = c1063103z0.c;
                    if (textView != null) {
                        textView.setText(string);
                    }
                    TextView textView2 = c1063103z0.c;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    String string2 = liveRoomManageListView.getContext().getString(liveRoomManageListView.e);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    TextView textView3 = c1063103z0.d;
                    if (textView3 != null) {
                        textView3.setText(string2);
                    }
                    TextView textView4 = c1063103z0.d;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1063103z0, new FrameLayout.LayoutParams(-1, -1));
                    LoadingStatusView loadingStatusView = (LoadingStatusView) liveRoomManageListView.LIZ(R.id.wge);
                    C07IB c07ibLIZ = C07IB.LIZ(liveRoomManageListView.getContext());
                    c07ibLIZ.LIZJ = c1063103z0;
                    c07ibLIZ.LIZLLL = viewInflate;
                    c07ibLIZ.LIZIZ(liveRoomManageListView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b3d));
                    loadingStatusView.setBuilder(c07ibLIZ);
                }
                liveProfileManageViewPager4.setCurrentItem(2, false);
                liveProfileManageViewPager4.LJIIJ(profileManageViewAdapter4.h);
                LiveRoomManageAppLogger.LJIIJ();
            }
        };
        this.mLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.07Hu
            public float a = -1.0f;

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View v, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (PadConfigUtils.LIZJ()) {
                    return;
                }
                LiveProfileManageDialogV2 liveProfileManageDialogV2 = this.b;
                if (!liveProfileManageDialogV2.mIsViewValid) {
                    return;
                }
                if (this.a < 0.0f) {
                    this.a = liveProfileManageDialogV2.mScreenHeightPixels * 0.75f;
                }
                if (i5 < this.a) {
                    if (!liveProfileManageDialogV2.mKeyboardShown) {
                        liveProfileManageDialogV2.mKeyboardShown = true;
                        RxBus.LIZJ().LIZ(new C1483580obJ(i5 - i9, true));
                        ((LiveProfileManageViewPager) this.b.findViewById(R.id.xzk)).LJII();
                        return;
                    }
                    return;
                }
                if (!liveProfileManageDialogV2.mKeyboardShown) {
                    return;
                }
                liveProfileManageDialogV2.mKeyboardShown = false;
                RxBus.LIZJ().LIZ(new C1483580obJ(i5 - i9, false));
                ((LiveProfileManageViewPager) this.b.findViewById(R.id.xzk)).LJII();
            }
        };
    }
}
