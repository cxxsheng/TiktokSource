package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDF<T> implements Observer<T> {
    public final Observer<T> a;

    public C0PDF(Observer<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a = observer;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        if (stackTrace.length != 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (Intrinsics.areEqual("android.arch.lifecycle.LiveData", stackTraceElement.getClassName()) && Intrinsics.areEqual("observeForever", stackTraceElement.getMethodName())) {
                    return;
                }
            }
        }
        this.a.onChanged(t2);
    }
}
