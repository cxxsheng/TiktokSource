package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewOnClickListenerC1812500x9p implements View.OnClickListener {
    public final Function2<View, Boolean, Unit> a;
    public final long b;
    public final long c;
    public boolean d;
    public boolean e;
    public int f;
    public View g;
    public final RunnableC1812510x9q h;
    public final RunnableC1812520x9r i;

    public /* synthetic */ ViewOnClickListenerC1812500x9p(Function2 function2) {
        this(500L, 200L, function2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1812500x9p.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p, View view) {
        String simpleName;
        if (view == null) {
            viewOnClickListenerC1812500x9p.getClass();
        } else {
            viewOnClickListenerC1812500x9p.g = view;
            if (!viewOnClickListenerC1812500x9p.e) {
                viewOnClickListenerC1812500x9p.e = true;
                XQContext.INSTANCE.getMainHandler().postDelayed(viewOnClickListenerC1812500x9p.h, viewOnClickListenerC1812500x9p.c);
            }
            if (!viewOnClickListenerC1812500x9p.d) {
                viewOnClickListenerC1812500x9p.d = true;
                View view2 = viewOnClickListenerC1812500x9p.g;
                if (view2 != null) {
                    viewOnClickListenerC1812500x9p.a.invoke(view2, Boolean.FALSE);
                }
                XQContext.INSTANCE.getMainHandler().postDelayed(viewOnClickListenerC1812500x9p.i, viewOnClickListenerC1812500x9p.b);
            }
            viewOnClickListenerC1812500x9p.f++;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1812500x9p.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.bu.w.XrScreenClickListener", "com_bytedance_android_xr_xrsdk_api_business_widget_XrScreenClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0x9q] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0x9r] */
    public ViewOnClickListenerC1812500x9p(long j, long j2, Function2 onClickMethod) {
        Intrinsics.checkNotNullParameter(onClickMethod, "onClickMethod");
        this.a = onClickMethod;
        this.b = j;
        this.c = j2;
        this.h = new Runnable() { // from class: X.0x9q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p = this.a;
                if (viewOnClickListenerC1812500x9p.f >= 2 && (view = viewOnClickListenerC1812500x9p.g) != null) {
                    viewOnClickListenerC1812500x9p.a.invoke(view, Boolean.TRUE);
                }
                ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p2 = this.a;
                viewOnClickListenerC1812500x9p2.e = false;
                viewOnClickListenerC1812500x9p2.f = 0;
            }
        };
        this.i = new Runnable() { // from class: X.0x9r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = false;
            }
        };
    }
}
