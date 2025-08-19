package X;

import Y.AObjectS321S0100000_30;
import Y.ARunnableS366S0100000_30;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.dialog.AutoReplySettingDialog;
import com.bytedance.android.live.broadcast.dialog.CopyPushUrlDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0nmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451990nmM extends AbstractC1450760nkN implements LifecycleOwner {
    public View e;
    public View f;
    public CopyPushUrlDialog g;
    public AutoReplySettingDialog h;
    public boolean i;
    public AbsLivePlayerView j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public LifecycleRegistry f3356m;

    @Override // X.AbstractC1450760nkN
    public final boolean LIZ() {
        return false;
    }

    @Override // X.AbstractC1450760nkN
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC1450760nkN
    public final void LJI() {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f3356m;
    }

    @Override // X.AbstractC1450760nkN
    public final void LJII() {
        this.f3356m.markState(Lifecycle.State.RESUMED);
    }

    @Override // X.AbstractC1450760nkN
    public final void LJIIIIZZ() {
        TimonTransmit.android_view_View_postDelayed(this.f, new ARunnableS366S0100000_30(this, 10), 2000L);
    }

    @Override // X.AbstractC1450760nkN
    public final void LJFF() {
        super.LJFF();
        CopyPushUrlDialog copyPushUrlDialog = this.g;
        if (copyPushUrlDialog != null && copyPushUrlDialog.isShowing()) {
            this.g.dismiss();
        }
        this.g = null;
        this.j.getClient().stopAndRelease(null);
        this.f3356m.markState(Lifecycle.State.DESTROYED);
    }

    @Override // X.AbstractC1450760nkN
    public final void LJIIIZ() {
        this.i = true;
        this.f.setVisibility(8);
        this.e.setVisibility(8);
        CopyPushUrlDialog copyPushUrlDialog = this.g;
        if (copyPushUrlDialog != null && copyPushUrlDialog.isShowing()) {
            this.g.dismiss();
        }
        this.j.getClient().stopAndRelease(null);
    }

    public final void LJIIJ() {
        if (this.g == null) {
            this.g = new CopyPushUrlDialog(this.c, this.a.getStreamUrl().getRtmpPushUrl(), this.a);
        }
        if (!this.g.isShowing() && this.l) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.g);
        }
    }

    @Override // X.AbstractC1450760nkN
    public final void LJ() {
        super.LJ();
        this.f3356m = new LifecycleRegistry(this);
        this.f3356m.markState(Lifecycle.State.CREATED);
        this.f = this.c.findViewById(R.id.ao2);
        this.e = this.c.findViewById(R.id.progress_bar);
        this.f.setVisibility(0);
        this.e.setVisibility(0);
        this.j = (AbsLivePlayerView) this.c.findViewById(R.id.snb);
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.LJII = !this.k;
        builder.streamData(this.a.getMultiStreamData());
        builder.LIZJ(C0ZTC.LIZ(this.a.getStreamType()));
        this.j.getClient().stream(builder.build(), new AObjectS321S0100000_30(this, 7));
        this.i = false;
        C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06Pc
            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1644106Pc.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C1644106Pc c1644106Pc, View view) {
                String simpleName;
                c1644106Pc.a.LJIIJ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1644106Pc.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.thirdparty.ThirdPartyUiStrategy$ToolbarCopyUrlBehavior", "com_bytedance_android_live_broadcast_bgbroadcast_thirdparty_ThirdPartyUiStrategy$ToolbarCopyUrlBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }, ToolbarButton.PUSH_URL);
    }

    @Override // X.AbstractC1450760nkN
    public void onEvent(LiveEvent liveEvent) {
        if (liveEvent.getAction() == 27) {
            if (this.h == null) {
                this.h = new AutoReplySettingDialog(this.c);
            }
            if (!this.h.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.h);
            }
        }
    }

    public C1451990nmM(Room room, InterfaceC1452000nmN interfaceC1452000nmN) {
        super(room, interfaceC1452000nmN);
        this.k = UserIdCompat.CC.compareEqual(room.getOwnerUserIdString(), ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
        this.l = true;
    }
}
