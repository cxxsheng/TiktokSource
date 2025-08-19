package X;

import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.07xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2073107xW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2073307xY a;
    public final /* synthetic */ int b;

    public RunnableC2073107xW(C2073307xY c2073307xY, int i) {
        this.a = c2073307xY;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.a.LIZ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = this.b;
        }
    }
}
