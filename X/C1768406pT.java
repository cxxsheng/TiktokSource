package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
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

/* renamed from: X.06pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1768406pT implements C078W, Observer<KVData> {
    public DataCenter a;
    public View b;
    public IAnchorBacktrackService c;
    public boolean d;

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
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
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
    public final boolean showRedDot() {
        return C1773706qK.LIZLLL();
    }

    public final void LIZIZ() {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.icon);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ob2)).setText(R.string.__res_0x7f118e90);
        int iIntValue = C1769806ph.LIZ.getValue().intValue();
        if (iIntValue <= 0) {
            iIntValue = 5;
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        i = R.drawable.__res_0x7f08688b;
                    } else {
                        i = R.drawable.__res_0x7f08688c;
                    }
                } else {
                    i = R.drawable.__res_0x7f08688e;
                }
            } else {
                i = R.drawable.__res_0x7f08688f;
            }
        } else {
            i = R.drawable.__res_0x7f08688d;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
        if (!C1773706qK.LIZIZ() && this.c.getState() == IAnchorBacktrackService.State.IDLE) {
            this.b.setAlpha(0.5f);
        } else {
            this.b.setAlpha(1.0f);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && "data_backtrack_state_changed".equals(kVData.getKey())) {
            LIZIZ();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1768406pT.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        this.a.removeObserver(this);
        this.a = null;
        this.c = null;
        this.b = null;
        this.d = false;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        this.b = view;
        this.a = dataCenter;
        dataCenter.observe("data_backtrack_state_changed", this);
        this.c = (IAnchorBacktrackService) this.a.get("data_backtrack_service", (String) null);
        LIZIZ();
    }

    public static void LIZ(C1768406pT c1768406pT, View view) {
        c1768406pT.getClass();
        if (C1773706qK.LIZLLL()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        C1773206qF.LIZ(String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()), String.valueOf(c1768406pT.a.get("data_room_id", (String) 0L)), (LiveMode) c1768406pT.a.get("data_live_mode", (String) LiveMode.VIDEO));
        if (!NetworkUtils.isNetworkAvailable(view.getContext())) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
        } else if (!C1773706qK.LIZIZ() && c1768406pT.c.getState() == IAnchorBacktrackService.State.IDLE) {
            ToastUtil.centerToast(R.string.__res_0x7f118e8b);
        } else {
            if ((System.currentTimeMillis() / 1000) - ((Room) c1768406pT.a.get("data_room", (String) null)).getCreateTime() < 60) {
                ToastUtil.centerToast(R.string.__res_0x7f118e8e);
            } else {
                IAnchorBacktrackService.State state = c1768406pT.c.getState();
                if (state == IAnchorBacktrackService.State.IDLE) {
                    if (C1952607e5.LIZLLL(c1768406pT.a)) {
                        ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
                    } else {
                        c1768406pT.c.LIZIZ();
                    }
                    c1768406pT.d = true;
                } else if (state == IAnchorBacktrackService.State.BACKTRACK_DOING) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(c1768406pT.b.getContext(), c1768406pT.a));
                    c1768406pT.d = true;
                } else if (state == IAnchorBacktrackService.State.DOWNLOAD) {
                    ToastUtil.centerToast(R.string.__res_0x7f1190d9);
                    c1768406pT.d = true;
                } else if (state == IAnchorBacktrackService.State.SAVE_DRAFT) {
                    ToastUtil.centerToast(R.string.__res_0x7f1190da);
                    c1768406pT.d = true;
                } else if (state == IAnchorBacktrackService.State.BACKTRACK_DONE) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(c1768406pT.b.getContext(), c1768406pT.a));
                    c1768406pT.d = true;
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1768406pT.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorBacktrackBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorBacktrackBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
