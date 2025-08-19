package X;

import android.widget.TextView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2254408lf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TextView a;
    public final /* synthetic */ AbstractC1587520rIx<?> b;

    public RunnableC2254408lf(TextView textView, AbstractC1587520rIx<?> abstractC1587520rIx) {
        this.a = textView;
        this.b = abstractC1587520rIx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Intrinsics.areEqual(this.a.getTag(R.id._1d__res_0x7f0ab26b), this.b) && this.a.getLineCount() == 1) {
            TextView textView = this.a;
            textView.setPadding(textView.getPaddingLeft(), this.a.getPaddingTop(), UtilityKotlinExtentionsKt.LJIIJ(3), this.a.getPaddingBottom());
        }
    }
}
