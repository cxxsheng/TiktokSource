package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1274604s1 implements View.OnClickListener {
    public final Function1<View, Unit> a;
    public final long b;
    public boolean c;
    public final RunnableC1274704s2 d;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1274604s1.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.04s2] */
    public ViewOnClickListenerC1274604s1(Function1<? super View, Unit> onClickMethod, long j) {
        Intrinsics.checkNotNullParameter(onClickMethod, "onClickMethod");
        this.a = onClickMethod;
        this.b = j;
        this.c = true;
        this.d = new Runnable() { // from class: X.04s2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = true;
            }
        };
    }

    public static void LIZ(ViewOnClickListenerC1274604s1 viewOnClickListenerC1274604s1, View view) {
        String simpleName;
        if (view == null) {
            viewOnClickListenerC1274604s1.getClass();
        } else if (viewOnClickListenerC1274604s1.c) {
            viewOnClickListenerC1274604s1.c = false;
            TimonTransmit.android_view_View_postDelayed(view, viewOnClickListenerC1274604s1.d, viewOnClickListenerC1274604s1.b);
            viewOnClickListenerC1274604s1.a.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1274604s1.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.DebounceOnClickListener", "com_bytedance_android_livesdk_utils_DebounceOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
