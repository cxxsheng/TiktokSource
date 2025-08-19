package X;

import com.bytedance.ies.ugc.aweme.book.book.BookDetailFullScreenActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.08Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2146008Md implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BookDetailFullScreenActivity a;

    public RunnableC2146008Md(BookDetailFullScreenActivity bookDetailFullScreenActivity) {
        this.a = bookDetailFullScreenActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.finish();
    }
}
