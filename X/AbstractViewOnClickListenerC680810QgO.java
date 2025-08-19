package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0QgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractViewOnClickListenerC680810QgO implements View.OnClickListener {
    public final TransmitHandler a;
    public final long b;
    public boolean c;
    public final RunnableC680820QgP d;

    public abstract void LIZ(View view);

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0QgP] */
    public AbstractViewOnClickListenerC680810QgO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewDebounceClickListener_<init>_handler");
        this.a = transmitHandler;
        this.b = 500L;
        this.c = true;
        this.d = new Runnable() { // from class: X.0QgP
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
        if (this.c) {
            this.c = false;
            this.a.postDelayed(this.d, this.b);
            if (view != null) {
                LIZ(view);
            }
        }
    }
}
