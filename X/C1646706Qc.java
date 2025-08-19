package X;

import android.view.View;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1646706Qc implements C078W {
    public final C078W a;
    public DataCenter b;
    public boolean c;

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
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            Intrinsics.checkNotNull(dataCenter);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) dataCenter.get("data_has_interact_more", (String) bool);
            DataCenter dataCenter2 = this.b;
            Intrinsics.checkNotNull(dataCenter2);
            Boolean bool3 = (Boolean) dataCenter2.get("data_interact_dot_show", (String) bool);
            if (bool2.booleanValue() && !bool3.booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1646706Qc(C078W parentBehavior) {
        Intrinsics.checkNotNullParameter(parentBehavior, "parentBehavior");
        this.a = parentBehavior;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1646706Qc.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.c = false;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = dataCenter;
        C0C58.LJIIL().LJJIFFI = "more_panel_show";
        if (!this.c) {
            C310300BzF.LJIIIIZZ();
            this.c = true;
        }
    }

    public static void LIZ(C1646706Qc c1646706Qc, View v) {
        c1646706Qc.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        DataCenter dataCenter = c1646706Qc.b;
        if (dataCenter != null) {
            Intrinsics.checkNotNull(dataCenter);
            dataCenter.lambda$put$1("data_interact_dot_show", Boolean.TRUE);
        }
        PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LIVE_LAST_CLICK_APPLY_ICON;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        c1646706Qc.a.onClick(v);
        C0C58.LJIIL().LJJIFFI = "more_panel_show";
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1646706Qc.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ToolbarInteractMoreBehavior", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ToolbarInteractMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
