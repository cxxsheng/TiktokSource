package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1487150oh4<T> extends AbstractC1487140oh3<T> {
    public final Function0<T> a;

    @Override // X.AbstractC1487140oh3
    public T LJIIIZ() {
        return this.a.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1487150oh4(Function0<? extends T> getInstance) {
        Intrinsics.checkNotNullParameter(getInstance, "getInstance");
        this.a = getInstance;
    }
}
