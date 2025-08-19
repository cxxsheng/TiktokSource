package X;

import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Er9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2298441Er9 implements InterfaceC2298481ErD, Runnable {
    public CallbackRunnable _d_p;
    public final TextView a;

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.a;
        textView.setText(textView.getText());
    }

    public RunnableC2298441Er9(TextView textView) {
        this.a = textView;
    }
}
