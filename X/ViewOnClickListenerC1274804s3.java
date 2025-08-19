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

/* renamed from: X.04s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1274804s3 implements View.OnClickListener {
    public static final TransmitHandler e;
    public final Function1<View, Unit> a;
    public final long b;
    public boolean c;
    public final RunnableC1274904s4 d;

    public ViewOnClickListenerC1274804s3() {
        throw null;
    }

    static {
        new Object() { // from class: X.04s5
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RocketOnClickListener_<clinit>_mainHandler");
        e = transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.04s4] */
    public ViewOnClickListenerC1274804s3(Function1 onClickMethod) {
        Intrinsics.checkNotNullParameter(onClickMethod, "onClickMethod");
        this.a = onClickMethod;
        this.b = 500L;
        this.c = true;
        this.d = new Runnable() { // from class: X.04s4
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
            OperateMonitor.onClick(view, ViewOnClickListenerC1274804s3.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1274804s3 viewOnClickListenerC1274804s3, View view) {
        String simpleName;
        if (view == null) {
            viewOnClickListenerC1274804s3.getClass();
        } else if (viewOnClickListenerC1274804s3.c) {
            viewOnClickListenerC1274804s3.c = false;
            e.postDelayed(viewOnClickListenerC1274804s3.d, viewOnClickListenerC1274804s3.b);
            viewOnClickListenerC1274804s3.a.invoke(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1274804s3.toString());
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
            CatcherTrace.reportThrowable(e2, "c.b.a.x.xrs.bu.w.RocketOnClickListener", "com_bytedance_android_xr_xrsdk_api_business_widget_RocketOnClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
