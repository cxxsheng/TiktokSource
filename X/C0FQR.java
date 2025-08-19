package X;

import androidx.compose.runtime.collection.IdentityArraySet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0FQR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQR<T> implements Iterator<T>, KMappedMarker {
    public int a;
    public final /* synthetic */ IdentityArraySet<T> b;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        Object[] objArr = this.b.b;
        int i = this.a;
        this.a = i + 1;
        T t2 = (T) objArr[i];
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
        return t2;
    }

    public C0FQR(IdentityArraySet<T> identityArraySet) {
        this.b = identityArraySet;
    }
}
