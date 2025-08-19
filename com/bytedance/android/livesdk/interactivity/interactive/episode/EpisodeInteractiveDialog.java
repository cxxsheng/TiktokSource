package com.bytedance.android.livesdk.interactivity.interactive.episode;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C07JV;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1636640saB;
import X.C18444074d;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC18484075r;
import X.InterfaceC1923107Yk;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class EpisodeInteractiveDialog extends Dialog implements Observer<KVData> {
    public final String TAG;
    public final FragmentActivity activity;
    public final DataCenter dataCenter;
    public View hybridRootView;
    public CompositeDisposable mCd;
    public final Lazy mEpisodeInteractiveContainer$delegate;
    public int navigationBarHeight;
    public final Function1<Boolean, Unit> notify;
    public View rootView;
    public final int windowHeight;
    public final int windowWidth;

    public void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    private final FrameLayout getMEpisodeInteractiveContainer() {
        return (FrameLayout) this.mEpisodeInteractiveContainer$delegate.getValue();
    }

    private final List<String> getObserveKeys() {
        return CollectionsKt__CollectionsKt.mutableListOf("data_live_screen_orientation_change");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.mCd.dispose();
    }

    @Override // android.app.Dialog
    public void show() {
        AnonymousClass0701.LJIIIIZZ().LJIJJ(getWindow());
        observeEvents();
        updateDialogPosition();
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void observeEvents() {
        C07JV c07jvLJIJI;
        Room roomLJIJI;
        VSRoom vSRoom;
        EpisodeExtraInfo episodeExtra;
        InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJII;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true) && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (roomLJIJI = c07jvLJIJI.LJIJI()) != null && (vSRoom = (VSRoom) roomLJIJI.castToOrNull(VSRoom.class)) != null && (episodeExtra = vSRoom.getEpisodeExtra()) != null && episodeExtra.style == 2 && (interfaceC1923107YkLJIIIIZZ = AnonymousClass0701.LJIIIIZZ()) != null && (interfaceC1162204ZtLJII = interfaceC1923107YkLJIIIIZZ.LJII(dataCenter)) != null && (observableOnValueChanged = interfaceC1162204ZtLJII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 786), 512))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.mCd);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter2, true) && !PadConfigUtils.LIZJ()) {
            AnonymousClass0701.LJIIIIZZ().LJIIJ(this.dataCenter, this.mCd, new ALambdaS834S0100000_3(this, 352));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean needAdaptProgressBar() {
        /*
            r6 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r6.dataCenter
            r5 = 0
            if (r1 != 0) goto L6
            return r5
        L6:
            X.07Yk r0 = X.AnonymousClass0701.LJIIIIZZ()
            r4 = 1
            if (r0 == 0) goto L3e
            X.04Zt r0 = r0.LJII(r1)
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto L3e
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            r2 = 2
            r3 = 0
            if (r0 == 0) goto L41
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.dataCenter
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r0, r3)
            if (r0 == 0) goto L3f
            X.04Zy r0 = r0.LJII()
            if (r0 == 0) goto L3f
            java.lang.Object r1 = r0.getValue()
        L39:
            com.bytedance.android.livesdk.chatroom.model.PadOrientation r0 = com.bytedance.android.livesdk.chatroom.model.PadOrientation.LANDSCAPE
            if (r1 != r0) goto L41
        L3d:
            r5 = 1
        L3e:
            return r5
        L3f:
            r1 = r3
            goto L39
        L41:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.dataCenter
            boolean r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZLLL(r0, r4)
            if (r0 == 0) goto L3e
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.dataCenter
            X.07JV r0 = X.AnonymousClass0701.LJIJI(r0, r3)
            if (r0 == 0) goto L3e
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r0.LJIJI()
            if (r1 == 0) goto L3e
            java.lang.Class<com.bytedance.android.livesdk.vs.model.VSRoom> r0 = com.bytedance.android.livesdk.vs.model.VSRoom.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdk.vs.model.VSRoom r0 = (com.bytedance.android.livesdk.vs.model.VSRoom) r0
            if (r0 == 0) goto L3e
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r0.getEpisodeExtra()
            if (r0 == 0) goto L3e
            int r0 = r0.style
            if (r0 != r2) goto L3e
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog.needAdaptProgressBar():boolean");
    }

    private final void initView() {
        FragmentActivity fragmentActivity;
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe;
        DataCenter dataCenter;
        FrameLayout mEpisodeInteractiveContainer;
        ViewParent parent;
        if (this.hybridRootView == null || ((fragmentActivity = this.activity) != null && fragmentActivity.isFinishing())) {
            logInteractViewInit(false);
            return;
        }
        View view = this.hybridRootView;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.hybridRootView);
        }
        FrameLayout mEpisodeInteractiveContainer2 = getMEpisodeInteractiveContainer();
        if (mEpisodeInteractiveContainer2 != null && mEpisodeInteractiveContainer2.getChildCount() > 0 && (mEpisodeInteractiveContainer = getMEpisodeInteractiveContainer()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(mEpisodeInteractiveContainer);
        }
        FrameLayout mEpisodeInteractiveContainer3 = getMEpisodeInteractiveContainer();
        if (mEpisodeInteractiveContainer3 != null) {
            mEpisodeInteractiveContainer3.addView(this.hybridRootView);
        }
        FrameLayout mEpisodeInteractiveContainer4 = getMEpisodeInteractiveContainer();
        if (mEpisodeInteractiveContainer4 != null) {
            LayoutParamExtensionsKt.LJIILL(mEpisodeInteractiveContainer4, this.windowWidth);
        }
        FrameLayout mEpisodeInteractiveContainer5 = getMEpisodeInteractiveContainer();
        if (mEpisodeInteractiveContainer5 != null) {
            LayoutParamExtensionsKt.LJIIJ(mEpisodeInteractiveContainer5, this.windowHeight);
        }
        View view2 = this.hybridRootView;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJIIIZ(view2, 17);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && dataCenter2.get("data_room", (String) null) != null && (dataCenter = this.dataCenter) != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            View view3 = this.rootView;
            if (view3 != null) {
                view3.setScaleX(1.07f);
            }
            View view4 = this.rootView;
            if (view4 != null) {
                view4.setScaleY(1.07f);
            }
        }
        if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 784), 512))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.mCd);
        }
        C1636640saB.LIZ("EpisodeInteractiveDialog add hybridRootView complete");
        logInteractViewInit(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDialogPosition() {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog.updateDialogPosition():void");
    }

    public final void setHybridRootView(View view) {
        this.hybridRootView = view;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EpisodeInteractiveDialog episodeInteractiveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(episodeInteractiveDialog, false);
        }
        episodeInteractiveDialog.com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EpisodeInteractiveDialog episodeInteractiveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(episodeInteractiveDialog, true);
        }
        episodeInteractiveDialog.com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EpisodeInteractiveDialog episodeInteractiveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(episodeInteractiveDialog, false);
        }
        episodeInteractiveDialog.com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.activity.dispatchKeyEvent(event);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(final KVData kVData) {
        View view = this.rootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07JS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KVData kVData2 = kVData;
                    if (kVData2 != null) {
                        EpisodeInteractiveDialog episodeInteractiveDialog = this;
                        String key = kVData2.getKey();
                        if (key.hashCode() == 364236116 && key.equals("data_live_screen_orientation_change")) {
                            episodeInteractiveDialog.updateDialogPosition();
                        }
                    }
                }
            });
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final void logInteractViewInit(boolean z) {
        String str;
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("create_success", str);
        interfaceC18484075rLJIIJJI.LJIILL("livesdk_flexinteract_view_init", "live", "show", "live_detail", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_interactive_episode_EpisodeInteractiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        ALogger.d(this.TAG, "onCreate");
        this.mCd = new CompositeDisposable();
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setLayout(this.windowWidth, this.windowHeight);
            window.setAttributes(window.getAttributes());
            window.setDimAmount(0.0f);
            window.setGravity(8388693);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 262144, 262144);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.activity), R.layout.__res_0x7f0d3f0d, null, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            initView();
        }
        List<String> observeKeys = getObserveKeys();
        if (observeKeys != null) {
            for (String str : observeKeys) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.observe(str, this);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeInteractiveDialog(FragmentActivity activity, DataCenter dataCenter, int i, int i2) {
        super(activity, R.style.__res_0x7f120c60);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.dataCenter = dataCenter;
        this.windowWidth = i;
        this.windowHeight = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeInteractiveDialog[");
        sb.append(hashCode());
        sb.append(']');
        this.TAG = StringBuilderCache.release(sb);
        this.notify = new ALambdaS887S0100000_3(this, 785);
        this.mCd = new CompositeDisposable();
        this.mEpisodeInteractiveContainer$delegate = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 351));
    }
}
