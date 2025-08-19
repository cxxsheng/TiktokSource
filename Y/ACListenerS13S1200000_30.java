package Y;

import X.C0XNL;
import X.C1430440nDb;
import X.C1430450nDc;
import X.C1536570pym;
import X.C1542660q8b;
import android.content.Context;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS13S1200000_30 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS13S1200000_30 aCListenerS13S1200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S1200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S1200000_30.class.getName());
            LIZ$0(aCListenerS13S1200000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS13S1200000_30 aCListenerS13S1200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S1200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S1200000_30.class.getName());
            LIZ$1(aCListenerS13S1200000_30, view);
        }
    }

    public static void LIZ$1(ACListenerS13S1200000_30 aCListenerS13S1200000_30, View view) {
        aCListenerS13S1200000_30.getClass();
        C1536570pym c1536570pym = (C1536570pym) ServiceCenter.Companion.instance().get(((IContainer) aCListenerS13S1200000_30.l1).getBid(), C1536570pym.class);
        if (c1536570pym != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "it.context");
            C1430450nDc c1430450nDc = new C1430440nDb().LIZ;
            c1430450nDc.LIZJ = "annie_x_title_bar";
            c1430450nDc.LIZLLL = "search_amplifier";
            c1536570pym.LJJLL(context, c1430450nDc);
        }
        String simpleName = null;
        if (((C1542660q8b) aCListenerS13S1200000_30.l2).LIZ) {
            MonitorCenter.LIZJ.onEvent(aCListenerS13S1200000_30.s0, MapsKt__MapsKt.mapOf(TuplesKt.to("event_source", "event_source_title_bar"), TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("button_name", "search_amplifier")), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S1200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.ui.AnnieXTitleBar$createSearchButton$1$1", "com_bytedance_android_anniex_container_ui_AnnieXTitleBar$createSearchButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS13S1200000_30 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS13S1200000_30.LIZ$0(Y.ACListenerS13S1200000_30, android.view.View):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS13S1200000_30(com.bytedance.android.anniex.base.container.IContainer r2, X.C1542660q8b r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.l1 = r2
            r0.l2 = r3
            r0.s0 = r4
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l1 = r2
            r0.s0 = r4
            r0.l2 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS13S1200000_30.<init>(com.bytedance.android.anniex.base.container.IContainer, X.0q8b, java.lang.String, int):void");
    }
}
