package X;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850720XIt implements InputFilter {
    public final TextView a;
    public final Function0<CharSequence> b;
    public final long c;
    public final TransmitHandler d;

    /* JADX WARN: Multi-variable type inference failed */
    public C850720XIt(TextView textView, Function0<? extends CharSequence> showingHintProvider, long j) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(showingHintProvider, "showingHintProvider");
        this.a = textView;
        this.b = showingHintProvider;
        this.c = j;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanAdaptHintInputFilter_<init>_handler");
        this.d = transmitHandler;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        boolean z;
        if (spanned != null && spanned.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && i2 > i) {
            QmiHandler.removeCallbacksAndMessages2(this.d, null);
            this.d.post(new Runnable() { // from class: X.0XIv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.setHint((CharSequence) null);
                }
            });
        } else if (spanned != null && spanned.length() != 0 && i3 == 0 && i4 == spanned.length() && i == 0 && i2 == 0) {
            QmiHandler.removeCallbacksAndMessages2(this.d, null);
            this.d.postDelayed(new Runnable() { // from class: X.0XIu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C850720XIt c850720XIt = this.a;
                    c850720XIt.a.setHint(c850720XIt.b.invoke());
                }
            }, this.c + 100);
            return null;
        }
        return null;
    }
}
