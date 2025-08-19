package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1228530hxw implements Runnable {
    public CallbackRunnable _d_p;
    public final View a;
    public final View b;
    public final int c;
    public final int d;
    public final String e;
    public final /* synthetic */ SearchTouchDelegate f;

    @Override // java.lang.Runnable
    public final void run() {
        int width = (this.c - this.a.getWidth()) / 2;
        int height = (this.d - this.a.getHeight()) / 2;
        if (width <= 0 && height <= 0) {
            return;
        }
        new RunnableC1228500hxt(this.f, this.a, this.b, width, height, width, height, this.e, null, false, false, 896).run();
    }

    public RunnableC1228530hxw(SearchTouchDelegate searchTouchDelegate, View delegateView, View parentView, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(delegateView, "delegateView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.f = searchTouchDelegate;
        this.a = delegateView;
        this.b = parentView;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
