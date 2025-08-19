package X;

import android.view.View;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300570BjY implements C078W {
    public long a;
    public DataCenter b;
    public final Map<String, String> c = new HashMap();
    public LiveMode d = LiveMode.VIDEO;
    public boolean e = true;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
            OperateMonitor.onClick(view, C300570BjY.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        Object obj = dataCenter.get("data_room_id", (String) Long.valueOf(this.a));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.a = ((Number) obj).longValue();
        ((HashMap) this.c).put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        ((HashMap) this.c).put("entrance_type", "tool_panel");
        Object obj2 = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.d = (LiveMode) obj2;
        this.e = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[PHI: r4
      0x0036: PHI (r4v7 java.lang.String) = (r4v3 java.lang.String), (r4v8 java.lang.String) binds: [B:9:0x0034, B:7:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.C300570BjY r9, android.view.View r10) {
        /*
            r9.getClass()
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r0 = java.lang.System.currentTimeMillis()
            com.bytedance.android.livesdk.log.ILiveLogger r6 = X.C2359291HGy.LIZLLL()
            java.util.Map<java.lang.String, java.lang.String> r5 = r9.c
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r2 = "livesdk_anchor_challenge_click"
            r6.sendLog(r2, r5, r4)
            com.bytedance.ies.sdk.widgets.DataCenter r5 = r9.b
            if (r5 == 0) goto L99
            java.lang.String r4 = "cmd_update_live_challenge"
            r2 = 0
            java.lang.Object r2 = r5.get(r4, r2)
            com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag r2 = (com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag) r2
            com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag r8 = new com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag
            java.lang.String r6 = ""
            if (r2 == 0) goto L33
            java.lang.String r4 = r2.getId()
            if (r4 != 0) goto L36
        L33:
            r4 = r6
            if (r2 == 0) goto L3d
        L36:
            java.lang.String r2 = r2.getName()
            if (r2 == 0) goto L3d
            r6 = r2
        L3d:
            r8.<init>(r4, r6)
            X.0BjX r4 = new X.0BjX
            r4.<init>()
            long r6 = r9.a
            java.lang.String r2 = java.lang.String.valueOf(r6)
            r4.LIZ = r2
            r4.LIZIZ = r8
            r2 = 1
            r4.LIZJ = r2
            java.lang.String r2 = "tool_panel"
            r4.LIZLLL = r2
            X.1HMb r4 = r4.LIZ()
            X.0Bjd r2 = new X.0Bjd
            r2.<init>()
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.foundation.IHostApp r1 = r0.LJ()
            android.content.Context r0 = r10.getContext()
            r1.selectHashTag(r0, r4, r2)
            java.lang.String r1 = "data_need_show_task_challenge_toast"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r5.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8c
            boolean r0 = r9.e
            if (r0 == 0) goto L8c
            r0 = 2131858391(0x7f1193d7, float:1.9350569E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            r9.e = r3
        L8c:
            java.lang.Class<com.bytedance.android.livesdkapi.service.IPerformanceManager> r0 = com.bytedance.android.livesdkapi.service.IPerformanceManager.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdkapi.service.IPerformanceManager r1 = (com.bytedance.android.livesdkapi.service.IPerformanceManager) r1
            java.lang.String r0 = "challenge"
            r1.monitorPerformance(r0)
        L99:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le3
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto Lef
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le3
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto Lef
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le3
            r2.<init>()     // Catch: java.lang.Exception -> Le3
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le3
            r2.append(r0)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> Le3
            r2.append(r0)     // Catch: java.lang.Exception -> Le3
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Le3
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> Le3
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le3
            r2.append(r0)     // Catch: java.lang.Exception -> Le3
            r2.append(r1)     // Catch: java.lang.Exception -> Le3
            r2.append(r3)     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Le3
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le3
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le3
            return
        Le3:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.to.ToolbarHashtagBehavior"
            java.lang.String r2 = "com_bytedance_android_live_broadcast_toolbar_ToolbarHashtagBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C300570BjY.LIZ(X.0BjY, android.view.View):void");
    }
}
