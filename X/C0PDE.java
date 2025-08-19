package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDE<T> implements Observer<T> {
    public final Observer<T> a;

    public C0PDE(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a = observer;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNull(stackTrace);
        if (stackTrace.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(stackTrace);
            while (it.hasNext()) {
                StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                if (Intrinsics.areEqual("android.arch.lifecycle.LiveData", stackTraceElement.getClassName()) && Intrinsics.areEqual("observeForever", stackTraceElement.getMethodName())) {
                    return;
                }
            }
        }
        this.a.onChanged(t2);
    }
}
