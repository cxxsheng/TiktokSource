package X;

import android.widget.ImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WJR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ActivityC826010WLs a;

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.a.b;
        if (imageView == null) {
            return;
        }
        imageView.clearAnimation();
        this.a.b.setVisibility(4);
    }

    public C0WJR(ActivityC826010WLs activityC826010WLs) {
        this.a = activityC826010WLs;
    }
}
