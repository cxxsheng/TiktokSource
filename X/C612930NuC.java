package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612930NuC extends AbstractC612920NuB {
    public static final /* synthetic */ int k = 0;
    public C612960NuF i;
    public C612980NuH j;

    public C612930NuC() {
        super(2);
    }

    @Override // X.AbstractC612920NuB
    public final boolean LIZIZ() {
        if (super.LIZIZ() && this.i == null && this.j == null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC612920NuB, X.InterfaceC609260NoH
    public final <T> T LIZ(C609280NoJ<T> elementKey) {
        T t2;
        Intrinsics.checkNotNullParameter(elementKey, "elementKey");
        if (Intrinsics.areEqual(elementKey, C613020NuL.LIZ)) {
            t2 = (T) this.i;
            if (t2 == null) {
                return null;
            }
        } else if (Intrinsics.areEqual(elementKey, C613030NuM.LIZ)) {
            t2 = (T) this.j;
            if (t2 == null) {
                return null;
            }
        } else {
            return (T) super.LIZ(elementKey);
        }
        return t2;
    }
}
