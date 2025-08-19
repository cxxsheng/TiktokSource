package X;

import android.widget.TextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.pin.business.comment.AutoEllipsesTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0XDP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TextView a;

    public C0XDP(AutoEllipsesTextView autoEllipsesTextView) {
        this.a = autoEllipsesTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getLineCount() == 1) {
            TextView textView = this.a;
            textView.setPadding(textView.getPaddingLeft(), this.a.getPaddingTop(), UtilityKotlinExtentionsKt.LJIIJ(3), this.a.getPaddingBottom());
        }
    }
}
