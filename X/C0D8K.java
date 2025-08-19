package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8K, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8K<T> {
    public static final C0CSE LIZIZ = new Object() { // from class: X.0CSE
    };
    public static final C0D8K LIZJ = new C0D8K(new Object());
    public final Object LIZ;

    public final T LIZ() {
        if (Intrinsics.areEqual(this, LIZJ)) {
            return null;
        }
        return (T) this.LIZ;
    }

    public C0D8K(Object element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.LIZ = element;
    }
}
