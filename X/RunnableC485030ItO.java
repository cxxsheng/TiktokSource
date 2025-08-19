package X;

import android.widget.TextView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ItO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485030ItO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InteractLoadingView a;
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ int c;

    public RunnableC485030ItO(InteractLoadingView interactLoadingView, int i) {
        this.a = interactLoadingView;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.p) {
            return;
        }
        TextView textView = this.a.h;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(this.b);
        TextView textView2 = this.a.h;
        Intrinsics.checkNotNull(textView2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append('%');
        textView2.setText(StringBuilderCache.release(sb));
    }
}
