package X;

import android.widget.TextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0BOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC291710BOs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TextView a;

    public RunnableC291710BOs(TextView textView) {
        this.a = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getLineCount() == 1) {
            TextView textView = this.a;
            textView.setPadding(textView.getPaddingLeft(), this.a.getPaddingTop(), UtilityKotlinExtentionsKt.LJIIJ(3), this.a.getPaddingBottom());
        }
    }
}
