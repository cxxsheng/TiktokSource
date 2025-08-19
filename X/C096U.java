package X;

import Y.AObjectS144S0100000_4;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.ab.FeedComponentContentPrepareDelayAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096U, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096U<T> implements Observer<T> {
    public final Observer<T> a;

    public C096U(AObjectS144S0100000_4 originObserver) {
        Intrinsics.checkNotNullParameter(originObserver, "originObserver");
        this.a = originObserver;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(final T t2) {
        ThreadUtils.LIZJ(((Number) FeedComponentContentPrepareDelayAB.LIZ.getValue()).longValue(), new Runnable(this) { // from class: X.096V
            public CallbackRunnable _d_p;
            public final /* synthetic */ C096U<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.onChanged(t2);
            }
        });
    }
}
