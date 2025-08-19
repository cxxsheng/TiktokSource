package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;

/* renamed from: X.0rBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1583090rBo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1583100rBp a;

    public RunnableC1583090rBo(C1583100rBp c1583100rBp) {
        this.a = c1583100rBp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Observer<? super CharSequence> observer = this.a.c;
        if (observer != null) {
            CharSequence text = this.a.a.getText();
            if (text == null) {
                text = "";
            }
            observer.onNext(new SpannableStringBuilder(text));
        }
    }
}
