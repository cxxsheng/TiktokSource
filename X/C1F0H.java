package X;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.inner.ILogWriter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

@Deprecated(message = "use ALogger")
/* renamed from: X.1F0H, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0H implements ILogWriter {
    public static final C1F0H LIZ = new C1F0H();

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void api(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.d(str, strValueOf);
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void d(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.d(str, strValueOf);
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void e(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.e(str, strValueOf);
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void i(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.i(str, strValueOf);
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void v(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.v(str, strValueOf);
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.ILogWriter
    public final void w(final String str, final Function0<? extends Object> function0) {
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1F0L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf = String.valueOf(function0.invoke());
                ILogDepend logDepend = BtmHostDependManager.INSTANCE.getLogDepend();
                if (logDepend != null) {
                    logDepend.w(str, strValueOf);
                }
            }
        }, true);
    }
}
