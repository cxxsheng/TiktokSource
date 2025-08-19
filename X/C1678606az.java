package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1678606az implements C078W {
    public DataCenter a;
    public View b;
    public TextView c;
    public final C1678706b0 d = new InterfaceC1734706k2() { // from class: X.06b0
        @Override // X.InterfaceC1734706k2
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1734706k2
        public final void onPlayEnd() {
        }

        @Override // X.InterfaceC1734706k2
        public final void LIZ() {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            C1678806b1 c1678806b1 = (C1678806b1) ReplayRoomFragmentScopeUtil.LIZ(C1678806b1.class);
            C1678606az c1678606az = this.LIZ;
            c1678806b1.LJIILL(c1678606az.b, c1678606az.c);
        }

        @Override // X.InterfaceC1734706k2
        public final void LIZJ() {
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            C1678806b1 c1678806b1 = (C1678806b1) ReplayRoomFragmentScopeUtil.LIZ(C1678806b1.class);
            C1678606az c1678606az = this.LIZ;
            c1678806b1.LJIILL(c1678606az.b, c1678606az.c);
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
    public final void setAlpha(float f) {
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
            OperateMonitor.onClick(view, C1678606az.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        C1678706b0 listener = this.d;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ReplayScheduleCloseTimeManager.LIZ).remove(listener);
    }

    public static void LIZ(C1678606az c1678606az, View view) {
        Boolean boolValueOf;
        DataCenter dataCenter = c1678606az.a;
        String simpleName = null;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("timing_off_icon_click", null, new Object[0]);
            DataCenter dataCenter2 = c1678606az.a;
            if (dataCenter2 != null) {
                boolValueOf = Boolean.valueOf(DataCenterExtensionsKt.LIZLLL(dataCenter2, true));
            } else {
                boolValueOf = null;
            }
            dataCenter.lambda$put$1("cmd_show_schedule_close_action_sheet", boolValueOf);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1678606az.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayScheduleCloseBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayScheduleCloseBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        view.getContext();
        this.a = dataCenter;
        C1721806hx.LIZ(dataCenter).LIZLLL("timing_off_icon_show", null, new Object[0]);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        C1678706b0 listener = this.d;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ReplayScheduleCloseTimeManager.LIZ).add(listener);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ((C1678806b1) ReplayRoomFragmentScopeUtil.LIZ(C1678806b1.class)).LJIILL(this.b, this.c);
    }
}
