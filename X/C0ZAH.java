package X;

import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZAH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAH extends PopupWindow {
    public int LIZ;
    public final TransmitHandler LIZIZ;
    public final C0ZAI LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZAI] */
    public C0ZAH() {
        super(-2, -2);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ToastPopWindow_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new Runnable() { // from class: X.0ZAI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
    }

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZIZ, this.LIZJ);
        if (isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }
}
