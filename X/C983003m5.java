package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C983003m5<T> extends C982903m4<T> {
    public final void LIZ(T t2) {
        if (Intrinsics.areEqual(getValue(), t2)) {
            return;
        }
        setValue(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public final void postValue(final T t2) {
        this.c.post(new Runnable(this) { // from class: X.03m6
            public CallbackRunnable _d_p;
            public final /* synthetic */ C983003m5<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setValue(t2);
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.a++;
        super.setValue(t2);
    }
}
