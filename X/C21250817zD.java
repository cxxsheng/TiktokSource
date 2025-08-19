package X;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21250817zD<V> {
    public final Field LIZ;
    public volatile Boolean LIZIZ;
    public volatile Boolean LIZJ;
    public volatile Function1<Object, ? extends V> LIZLLL;
    public volatile Function1<? super V, ? extends Object> LJ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C21250817zD(Field jvmField) {
        Intrinsics.checkNotNullParameter(jvmField, "jvmField");
        this.LIZ = jvmField;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C21250817zD) && Intrinsics.areEqual(this.LIZ, ((C21250817zD) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
