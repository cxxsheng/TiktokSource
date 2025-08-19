package X;

import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Spanned;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0X9S, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X9S implements InputFilter {
    public String a;
    public final TransmitHandler b;
    public long c;

    public C0X9S() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanDisableInputFilter_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.a != null) {
            this.b.post(new Runnable() { // from class: X.0X9R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    C0X9S c0x9s = this.a;
                    if (jUptimeMillis - c0x9s.c > 5000) {
                        c0x9s.c = SystemClock.uptimeMillis();
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), this.a.a, null, null, 0, false, null, false, 252, null);
                    }
                }
            });
            return "";
        }
        return null;
    }
}
