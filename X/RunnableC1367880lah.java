package X;

import android.widget.TextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0lah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1367880lah implements Runnable {
    public CallbackRunnable _d_p;
    public final CharSequence a;
    public final CharSequence b;
    public final boolean c;
    public final /* synthetic */ C1367870lag d;

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        TextView textView;
        TextView textView2;
        float f2;
        C1367870lag c1367870lag = this.d;
        if (c1367870lag.a != null && c1367870lag.b != null) {
            c1367870lag.animate().cancel();
            this.d.a.animate().cancel();
            this.d.b.animate().cancel();
            C1367870lag c1367870lag2 = this.d;
            TimonTransmit.android_view_View_removeCallbacks(c1367870lag2, c1367870lag2.e);
            this.d.setAlpha(1.0f);
            this.d.setVisibility(0);
            boolean z = this.c;
            if (z) {
                f = this.d.c;
            } else {
                f = 0.0f;
            }
            C1367870lag c1367870lag3 = this.d;
            if (z) {
                textView = c1367870lag3.a;
                textView2 = c1367870lag3.b;
                f2 = 0.0f;
            } else {
                textView = c1367870lag3.b;
                textView2 = c1367870lag3.a;
                f2 = c1367870lag3.c;
            }
            textView.setTranslationX(f2);
            textView2.setTranslationX(f2);
            textView.setAlpha(1.0f);
            textView2.setAlpha(0.0f);
            textView.setText(this.a);
            textView2.setText(this.b);
            textView.animate().translationX(f).alpha(0.0f).withEndAction(new Runnable() { // from class: X.0laj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1367870lag c1367870lag4 = this.a.d;
                    TimonTransmit.android_view_View_postDelayed(c1367870lag4, c1367870lag4.e, 600L);
                }
            }).setDuration(300L).start();
            textView2.animate().translationX(f).alpha(1.0f).setDuration(300L).start();
        }
    }

    public RunnableC1367880lah(C1367870lag c1367870lag, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.d = c1367870lag;
        this.a = charSequence;
        this.b = charSequence2;
        this.c = z;
    }
}
