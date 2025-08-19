package X;

import com.bytedance.android.xferrari.toast.IXQToast;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0x7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1811330x7w implements Runnable {
    public static final RunnableC1811330x7w a = new RunnableC1811330x7w();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        IXQToast iXQToast = XrToast.f;
        if (iXQToast != null) {
            iXQToast.LIZJ();
        }
        XrToast xrToast = XrToast.a;
        XrToast.f = null;
        if (XrToast.g) {
            XrToast xrToast2 = XrToast.a;
            xrToast2.getClass();
            XrToast.d.clear();
            XrToast.g = false;
            xrToast2.getClass();
            XrToast.e = false;
            return;
        }
        XrToast.a.LIZ();
    }
}
