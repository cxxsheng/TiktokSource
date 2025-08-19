package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C982203lx<T> extends C982103lw<T> {
    @Override // androidx.lifecycle.LiveData
    public final void postValue(final T t2) {
        this.c.post(new Runnable(this) { // from class: X.03ly
            public CallbackRunnable _d_p;
            public final /* synthetic */ C982203lx<T> a;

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

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C1023490cdE c1023490cdE) {
        if (Intrinsics.areEqual(this.c.getLooper(), Looper.myLooper())) {
            this.a++;
            super.setValue(c1023490cdE);
        } else {
            postValue(c1023490cdE);
        }
    }
}
