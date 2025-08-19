package X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.1GG5, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GG5<V> extends C1GG7<V> {
    public final ListenableFuture<V> a;

    @Override // X.AnonymousClass1856
    public final Object delegate() {
        return this.a;
    }

    public C1GG5(AbstractFuture abstractFuture) {
        Preconditions.checkNotNull(abstractFuture);
        this.a = abstractFuture;
    }
}
