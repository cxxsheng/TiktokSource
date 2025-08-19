package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1321470kNq<T> implements Observer<T> {
    public abstract void LIZ(T t2);

    @Override // androidx.lifecycle.Observer
    public void onChanged(final T t2) {
        QExecutor.INSTANCE.LIZIZ().post(new Runnable(this) { // from class: X.0kNr
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractC1321470kNq<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1321470kNq<T> abstractC1321470kNq = this.a;
                T t3 = t2;
                Intrinsics.checkNotNull(t3);
                abstractC1321470kNq.LIZ(t3);
            }
        });
    }
}
