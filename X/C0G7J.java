package X;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.0G7J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7J<T> implements Callable<List<T>> {
    public final int a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new ArrayList(this.a);
    }

    public C0G7J(int i) {
        this.a = i;
    }
}
