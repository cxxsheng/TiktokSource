package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1274104rw implements View.OnClickListener {
    public static final TransmitHandler e;
    public final Function1<View, Unit> a;
    public final long b;
    public boolean c;
    public final RunnableC1274204rx d;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RocketOnClickListener_<clinit>_mainHandler");
        e = transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.04rx] */
    public ViewOnClickListenerC1274104rw(Function1 onClickMethod) {
        Intrinsics.checkNotNullParameter(onClickMethod, "onClickMethod");
        this.a = onClickMethod;
        this.b = 500L;
        this.c = true;
        this.d = new Runnable() { // from class: X.04rx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = true;
            }
        };
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1274104rw.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1274104rw viewOnClickListenerC1274104rw, View view) {
        String simpleName;
        if (view == null) {
            viewOnClickListenerC1274104rw.getClass();
        } else if (viewOnClickListenerC1274104rw.c) {
            viewOnClickListenerC1274104rw.c = false;
            e.postDelayed(viewOnClickListenerC1274104rw.d, viewOnClickListenerC1274104rw.b);
            viewOnClickListenerC1274104rw.a.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1274104rw.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.h.RocketOnClickListener", "com_ss_android_ugc_aweme_feedliveshare_helper_RocketOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
