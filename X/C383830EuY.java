package X;

import android.view.View;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383830EuY<T extends View> implements Lazy<T> {
    public final Function0<T> a;
    public T b;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        T t2 = this.b;
        if (t2 == null) {
            T tInvoke = this.a.invoke();
            this.b = tInvoke;
            return tInvoke;
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C383830EuY(Function0<? extends T> initView) {
        Intrinsics.checkNotNullParameter(initView, "initView");
        this.a = initView;
    }
}
