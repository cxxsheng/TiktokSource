package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1227340hw1 implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ AiBottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        C1227400hw7 c1227400hw7 = this.c.p;
        if (c1227400hw7 != null && c1227400hw7.LJII()) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public RunnableC1227340hw1(AiBottomSheetBehavior aiBottomSheetBehavior, View view, int i) {
        this.c = aiBottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
