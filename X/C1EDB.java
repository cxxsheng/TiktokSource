package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1EDB, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EDB implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final int b;
    public final /* synthetic */ BottomSheetBehavior c;

    @Override // java.lang.Runnable
    public final void run() {
        C1227400hw7 c1227400hw7 = this.c.q;
        if (c1227400hw7 != null && c1227400hw7.LJII()) {
            ViewCompat.postOnAnimation(this.a, this);
        } else {
            this.c.setStateInternal(this.b);
        }
    }

    public C1EDB(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.c = bottomSheetBehavior;
        this.a = view;
        this.b = i;
    }
}
