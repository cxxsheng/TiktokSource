package X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.lang.reflect.TypeVariable;

/* renamed from: X.1870, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1870 {
    public final TypeVariable<?> LIZ;

    public final String toString() {
        return this.LIZ.toString();
    }

    public final int hashCode() {
        return Objects.hashCode(this.LIZ.getGenericDeclaration(), this.LIZ.getName());
    }

    public AnonymousClass1870(TypeVariable<?> typeVariable) {
        Preconditions.checkNotNull(typeVariable);
        this.LIZ = typeVariable;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AnonymousClass1870) {
            return LIZ(((AnonymousClass1870) obj).LIZ);
        }
        return false;
    }

    public final boolean LIZ(TypeVariable<?> typeVariable) {
        if (this.LIZ.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.LIZ.getName().equals(typeVariable.getName())) {
            return true;
        }
        return false;
    }
}
