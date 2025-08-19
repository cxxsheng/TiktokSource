package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class ViewOnClickListenerC311400C2l implements View.OnClickListener {
    public final DataCenter a;
    public final LinkPlayerInfo b;
    public final String c;
    public boolean d;
    public final RunnableC311410C2m e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC311400C2l.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[PHI: r1
      0x0055: PHI (r1v4 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) = 
      (r1v3 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
      (r1v6 com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge)
     binds: [B:15:0x0035, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.ViewOnClickListenerC311400C2l r5, android.view.View r6) {
        /*
            r4 = 0
            if (r6 != 0) goto L8
            r5.getClass()
            goto L9d
        L8:
            boolean r0 = r5.d
            if (r0 == 0) goto L9d
            r0 = 0
            r5.d = r0
            X.0C2m r2 = r5.e
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r6, r2, r0)
            X.0CC0 r0 = X.C0CC1.LJIIJJI
            r0.getClass()
            X.0CC1 r0 = X.C0CC0.LIZ()
            r1 = 1
            if (r0 == 0) goto L6f
            boolean r0 = r0.isEngineOn()
            if (r0 != r1) goto L6f
        L28:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.a
            if (r2 == 0) goto L33
            java.lang.String r1 = "cmd_open_interact_manage_dialog_by_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.lambda$put$1(r1, r0)
        L33:
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r1 = r5.b
            if (r1 != 0) goto L55
            X.0CBy r0 = X.InterfaceC314030CCo.LJIIIZ
            r0.getClass()
            X.0CCo r0 = X.C313870CBy.LIZ()
            if (r0 == 0) goto L9d
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r2 = r0.getLinkUserInfoCenter()
            if (r2 == 0) goto L9d
            java.lang.String r1 = r5.c
            r1.toString()
            java.lang.String r0 = ""
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r1 = r2.z(r1, r0)
            if (r1 == 0) goto L9d
        L55:
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZ
            java.lang.String r3 = r5.c
            r3.toString()
            boolean r0 = X.C309430Bxq.LJJ(r1)
            if (r0 == 0) goto L6c
            java.lang.String r2 = "oneself"
        L64:
            long r0 = com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt.getLinkMicPosTagType(r1)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LIZLLL(r0, r3, r2)
            goto L9d
        L6c:
            java.lang.String r2 = "anchor"
            goto L64
        L6f:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.a
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.0rPs r0 = X.C313670CBe.LJI(r0, r2)
            if (r0 == 0) goto L28
            X.04Zt r0 = r0.getCleanMode()
            if (r0 == 0) goto L28
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L28
            boolean r0 = X.C0Q6W.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L28
            java.lang.String r1 = "ktv_seat_view_manager"
            java.lang.String r0 = "rejected anchor avatar click for pure clean mode"
            com.bytedance.android.live.core.log.ALogger.w(r1, r0)
        L9d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le9
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le9
            if (r0 == 0) goto Lf5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le9
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le9
            if (r0 == 0) goto Lf5
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le9
            r2.<init>()     // Catch: java.lang.Exception -> Le9
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le9
            r2.append(r0)     // Catch: java.lang.Exception -> Le9
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Le9
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Le9
            r2.append(r0)     // Catch: java.lang.Exception -> Le9
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Le9
            if (r6 == 0) goto Ld6
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Le9
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le9
        Ld6:
            r2.append(r4)     // Catch: java.lang.Exception -> Le9
            r2.append(r1)     // Catch: java.lang.Exception -> Le9
            r2.append(r3)     // Catch: java.lang.Exception -> Le9
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Le9
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le9
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le9
            return
        Le9:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ktv.ktv1.sea388.vm.KtvRoomViewManager$AvatarClickListener"
            java.lang.String r2 = "com_bytedance_android_livesdk_ktvimpl_ktvroom_seat_vm_KtvRoomViewManager$AvatarClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC311400C2l.LIZ(X.0C2l, android.view.View):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0C2m] */
    public ViewOnClickListenerC311400C2l(DataCenter dataCenter, LinkPlayerInfo linkPlayerInfo, String mOwnerUid) {
        Intrinsics.checkNotNullParameter(mOwnerUid, "mOwnerUid");
        this.a = dataCenter;
        this.b = linkPlayerInfo;
        this.c = mOwnerUid;
        this.d = true;
        this.e = new Runnable() { // from class: X.0C2m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = true;
            }
        };
    }
}
