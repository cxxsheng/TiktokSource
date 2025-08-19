package X;

import android.widget.HorizontalScrollView;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0XrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC866060XrV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchProgressBar a;

    public RunnableC866060XrV(SearchProgressBar searchProgressBar) {
        this.a = searchProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HorizontalScrollView horizontalScrollView = this.a.a;
        if (horizontalScrollView != null) {
            horizontalScrollView.fullScroll(17);
        }
    }
}
