package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260340A2b extends C0A2X {
    public final Class<?> LIZJ;

    @Override // X.C0A2X
    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.C0A2X
    public final boolean equals(Object obj) {
        if (!(obj instanceof C260340A2b)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C0A2X) obj).LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C260340A2b(String name, Class<?> cls) {
        super(name, false);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZJ = cls;
    }
}
