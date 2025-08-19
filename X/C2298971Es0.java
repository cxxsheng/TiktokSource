package X;

import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1Es0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298971Es0 implements InterfaceC2297541Eph {
    public final RunnableC2298981Es1 LIZ = new Runnable() { // from class: X.1Es1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            TextView textView = this.a.LIZIZ;
            textView.setText(textView.getText());
        }
    };
    public final /* synthetic */ TextView LIZIZ;

    @Override // X.InterfaceC2297541Eph
    public final void invalidate() {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZIZ, this.LIZ);
        TimonTransmit.android_view_View_post(this.LIZIZ, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Es1] */
    public C2298971Es0(TextView textView) {
        this.LIZIZ = textView;
    }
}
