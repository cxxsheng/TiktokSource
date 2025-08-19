package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.reflect.Field;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429200GlX {
    public final Class<?> LIZ;
    public final Field LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C429200GlX) {
            return CheckNpe.checkEqual(((C429200GlX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FieldWrap:%s,%s", LIZ());
    }

    public C429200GlX(Field field, Class owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(field, "field");
        this.LIZ = owner;
        this.LIZIZ = field;
    }
}
