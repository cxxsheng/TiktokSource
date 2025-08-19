package X;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewDialog;
import com.bytedance.android.livesdk.chatroom.liverecord.RecordEntranceDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;

/* renamed from: X.06pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1768506pU implements C078W, Observer<KVData> {
    public DataCenter a;
    public View b;
    public LiveCircleProgressView c;
    public IAnchorBacktrackService d;
    public final FragmentActivity f;
    public InterfaceC639450Ovs g;
    public final boolean h;
    public boolean e = true;
    public boolean i = true;
    public final C06PY j = new C06PW() { // from class: X.06PY
        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
        public final void onRecorderStarted() {
            this.a.i = false;
        }

        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
        public final void onStartRecorder() {
            C1768506pU c1768506pU = this.a;
            InterfaceC639450Ovs interfaceC639450Ovs = c1768506pU.g;
            if (interfaceC639450Ovs != null && c1768506pU.h) {
                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                    Object[] objArr = {"live record"};
                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                        extraInfo.setHashTokenValue(-1239664942);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                interfaceC639450Ovs.LJJJJL("live record");
            }
        }

        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
        public final void onRecorderStoped(String str) {
            C1768506pU c1768506pU = this.a;
            c1768506pU.i = true;
            InterfaceC639450Ovs interfaceC639450Ovs = c1768506pU.g;
            if (interfaceC639450Ovs != null && c1768506pU.h) {
                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                    Object[] objArr = {"live record"};
                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                        extraInfo.setHashTokenValue(-1911198727);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                interfaceC639450Ovs.LJJJJL("live record");
            }
        }

        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
        public final void onRecorderError(int i, Exception exc) {
            C1768506pU c1768506pU = this.a;
            InterfaceC639450Ovs interfaceC639450Ovs = c1768506pU.g;
            if (interfaceC639450Ovs != null && c1768506pU.h) {
                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                    Object[] objArr = {"live record"};
                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                        extraInfo.setHashTokenValue(1794981151);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                interfaceC639450Ovs.LJJJJL("live record");
            }
        }
    };
    public final C1768606pV k = new InterfaceC1768706pW() { // from class: X.06pV
        @Override // X.InterfaceC1768706pW
        public final void LIZ(C1768906pY c1768906pY, View view) {
            C1768506pU c1768506pU = this.LIZ;
            c1768506pU.getClass();
            int i = c1768906pY.LIZ;
            if (i != 1) {
                if (i == 2) {
                    c1768506pU.LIZIZ();
                    return;
                }
                return;
            }
            c1768506pU.LIZJ();
        }
    };

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJIIZILJ;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        return LivePluginProperties.LIVE_SHOW_ANCHOR_RECORD_COMBINE_RED_DOT.LIZ().booleanValue();
    }

    public final void LIZJ() {
        if (this.g == null) {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).init();
            this.g = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getRecordLiveStream(this.f);
        }
        RxBus.LIZJ().LIZ(new C1644006Pb(this.g, this.j, false, 0L, false, "more_function"));
    }

    public final void LIZIZ() {
        C1773206qF.LIZ(String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()), String.valueOf(this.a.get("data_room_id", (String) 0L)), (LiveMode) this.a.get("data_live_mode", (String) LiveMode.VIDEO));
        if (!NetworkUtils.isNetworkAvailable(this.f)) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
            return;
        }
        if ((System.currentTimeMillis() / 1000) - ((Room) this.a.get("data_room", (String) null)).getCreateTime() < 60) {
            ToastUtil.centerToast(R.string.__res_0x7f118e8e);
            return;
        }
        IAnchorBacktrackService.State state = this.d.getState();
        if (state == IAnchorBacktrackService.State.IDLE) {
            if (C1952607e5.LIZLLL(this.a)) {
                ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
            } else {
                this.d.LIZIZ();
            }
            this.e = true;
            return;
        }
        if (state == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(this.b.getContext(), this.a));
            this.e = true;
            return;
        }
        if (state == IAnchorBacktrackService.State.DOWNLOAD) {
            ToastUtil.centerToast(R.string.__res_0x7f1190d9);
            this.e = true;
        } else if (state == IAnchorBacktrackService.State.SAVE_DRAFT) {
            ToastUtil.centerToast(R.string.__res_0x7f1190da);
            this.e = true;
        } else {
            if (state != IAnchorBacktrackService.State.BACKTRACK_DONE) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(this.b.getContext(), this.a));
            this.e = true;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1768506pU.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        if ((abstractC1128204Mr instanceof C1797406u9) && this.b != null) {
            this.i = ((C1797406u9) abstractC1128204Mr).LIZ;
        } else {
            if (!(abstractC1128204Mr instanceof C04MV)) {
                return;
            }
            LIZJ();
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        this.a.removeObserver(this);
        this.e = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06PY] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06pV] */
    public C1768506pU(FragmentActivity fragmentActivity, InterfaceC639450Ovs interfaceC639450Ovs) {
        this.f = fragmentActivity;
        this.g = interfaceC639450Ovs;
        this.h = interfaceC639450Ovs == null;
    }

    public static void LIZ(C1768506pU c1768506pU, View view) {
        String simpleName;
        c1768506pU.getClass();
        HashMap map = new HashMap();
        map.put("is_anchor", ProfileManager.VERSION);
        map.put("is_landscape", "0");
        C2359291HGy.LIZLLL().sendLog("livesdk_combined_record_button_click", map, Room.class, C274780Aj3.class);
        if (!c1768506pU.i) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
        } else {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHOW_ANCHOR_RECORD_COMBINE_RED_DOT;
            if (pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
            }
            if (c1768506pU.d.getState() == IAnchorBacktrackService.State.IDLE) {
                RecordEntranceDialog.open(c1768506pU.f, C1769206pb.LIZ((Room) c1768506pU.a.get("data_room")), c1768506pU.k, true);
                c1768506pU.a.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", new Object());
            } else {
                c1768506pU.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1768506pU.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorRecordBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorRecordBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        this.b = view;
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alx);
        this.c = liveCircleProgressView;
        if (liveCircleProgressView != null) {
            liveCircleProgressView.setProgressColor(-1291845633);
            this.c.setCircleWidth(C1621630sBy.LIZJ(2.0f));
            this.c.setBgCircleWidth(C1621630sBy.LIZJ(2.0f));
            this.c.setBgCircleColor(432325828);
            this.c.setMaxProgress(100);
        }
        this.a = dataCenter;
        dataCenter.observe("data_backtrack_state_changed", this);
        this.a.observe("data_backtrack_progress_changed", this);
        this.d = (IAnchorBacktrackService) this.a.get("data_backtrack_service", (String) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.icon);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.alw)).setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086b2a);
        HashMap map = new HashMap();
        map.put("is_anchor", ProfileManager.VERSION);
        map.put("is_landscape", "0");
        C2359291HGy.LIZLLL().sendLog("livesdk_combined_record_button_show", map, Room.class, C274780Aj3.class);
    }
}
