package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1235404lh implements View.OnClickListener {
    public final Function1<View, Unit> a;
    public final Function1<View, Unit> b;
    public final long c;
    public boolean d;
    public final RunnableC1235504li e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1235404lh.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.04li] */
    public ViewOnClickListenerC1235404lh(Function1 onClickable, Function1 onNotClickable) {
        Intrinsics.checkNotNullParameter(onClickable, "onClickable");
        Intrinsics.checkNotNullParameter(onNotClickable, "onNotClickable");
        this.a = onClickable;
        this.b = onNotClickable;
        this.c = PageSessionHandleDelay.DEFAULT;
        this.d = true;
        this.e = new Runnable() { // from class: X.04li
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = true;
            }
        };
    }

    public static void LIZ(ViewOnClickListenerC1235404lh viewOnClickListenerC1235404lh, View view) {
        String simpleName;
        if (view == null) {
            viewOnClickListenerC1235404lh.getClass();
        } else if (!viewOnClickListenerC1235404lh.d) {
            viewOnClickListenerC1235404lh.b.invoke(view);
        } else {
            viewOnClickListenerC1235404lh.d = false;
            TimonTransmit.android_view_View_postDelayed(view, viewOnClickListenerC1235404lh.e, viewOnClickListenerC1235404lh.c);
            viewOnClickListenerC1235404lh.a.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1235404lh.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.EchoDebounceOnClickListener", "com_bytedance_android_livesdk_utils_EchoDebounceOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
