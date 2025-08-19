package X;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q60, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q60<T> {
    public final String LIZ;
    public final T LIZIZ;
    public final Type LIZJ;
    public final boolean LIZLLL;

    public final T LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Type LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C0Q60(String name, T t2, Type type, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = t2;
        this.LIZJ = type;
        this.LIZLLL = z;
    }
}
