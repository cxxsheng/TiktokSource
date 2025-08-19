package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1710306g6 extends ReplayAbsToolbarMoreBehavior implements InterfaceC1702006el {
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f1215m;
    public final NextLiveData<Pair<Integer, Integer>> n;

    @Override // X.InterfaceC1702006el
    public final NextLiveData<Pair<Integer, Integer>> LJIIZILJ() {
        return this.n;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1710306g6.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if ((command instanceof C1797306u8) && this.g != null) {
            LIZ();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        this.b.removeObserver(this);
        this.f = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1710306g6(Context mContext, DataCenter mDataCenter) {
        super(mContext, mDataCenter, true);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        NextLiveData<Pair<Integer, Integer>> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new Pair<>(0, -1));
        this.n = nextLiveData;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.l = view;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.f1215m = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.drawable.__res_0x7f0870ea);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.C1710306g6 r5, final android.view.View r6) {
        /*
            r5.getClass()
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r1 = r5.e
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.VS_VISIBILITY_SETTING
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L39
            com.bytedance.android.live.plugin_api.LivePluginSPIManager r0 = com.bytedance.android.live.plugin_api.LivePluginSPIManager.LJFF
            r0.getClass()
            boolean r0 = com.bytedance.android.live.plugin_api.LivePluginSPIManager.LIZJ()
            if (r0 != 0) goto L39
            X.0Q7O r1 = com.bytedance.android.live.plugin_api.LivePluginSPIManager.LIZ()
            X.06g4 r0 = new X.06g4
            r0.<init>()
            X.1Fle r1 = (X.C2320511Fle) r1
            r1.LJ(r0)
            r1.LIZ()
            r1.LIZIZ()
            java.lang.String r0 = "ReplayAbsToolbarMoreBehavior"
            r1.requireByUser(r0)
            goto L73
        L39:
            android.app.Dialog r0 = r5.f
            if (r0 == 0) goto L40
            r0.dismiss()
        L40:
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ
            java.lang.Class<X.06kZ> r0 = X.C1738006kZ.class
            X.06gF r4 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ(r0)
            X.06kZ r4 = (X.C1738006kZ) r4
            android.content.Context r3 = r5.a
            java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r2 = r5.d
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.b
            java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r0 = r5.e
            android.app.Dialog r0 = r4.LJIIZILJ(r3, r2, r1, r0)
            r5.f = r0
            java.lang.Class<X.06kZ> r0 = X.C1738006kZ.class
            X.06gF r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ(r0)
            boolean r0 = r0.LJIIL()
            if (r0 == 0) goto L70
            android.app.Dialog r1 = r5.f
            if (r1 == 0) goto L70
            X.06g9 r0 = new X.06g9
            r0.<init>()
            r1.setOnShowListener(r0)
        L70:
            super.onClick(r6)
        L73:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbd
            if (r0 == 0) goto Lc9
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lbd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lbd
            r2.<init>()     // Catch: java.lang.Exception -> Lbd
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbd
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Lbd
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lbd
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lbd
            r2.append(r0)     // Catch: java.lang.Exception -> Lbd
            r2.append(r1)     // Catch: java.lang.Exception -> Lbd
            r2.append(r3)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lbd
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lbd
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lbd
            return
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.rep2.to.beh.ReplayPortraitToolbarMoreBehavior"
            java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayPortraitToolbarMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1710306g6.LIZIZ(X.06g6, android.view.View):void");
    }
}
