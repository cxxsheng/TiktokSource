package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.FilterCardViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20563215Rr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FilterCardViewHolder a;

    public RunnableC20563215Rr(FilterCardViewHolder filterCardViewHolder) {
        this.a = filterCardViewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = this.a.b.getHeight();
        if (height <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.a.b.getLayoutParams();
        if (layoutParams != null) {
            FilterCardViewHolder filterCardViewHolder = this.a;
            layoutParams.height = height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterCardViewHolder.b, layoutParams);
        }
        Function1<? super Integer, Unit> function1 = this.a.n;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(height));
        }
    }
}
