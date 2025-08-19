package X;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21679319m8<T> implements Lazy<T> {
    public final InterfaceC21678919m4<T> a;
    public T b;

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // kotlin.Lazy
    public final T getValue() {
        if (this.b == null) {
            this.b = this.a.load();
        }
        T t2 = this.b;
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    public C21679319m8(InterfaceC21678919m4<T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.a = initializer;
    }
}
