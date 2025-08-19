package X;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914630Zne<T> {
    public final String LIZ;
    public final T LIZIZ;
    public final T LIZJ;
    public final Type LIZLLL;
    public final boolean LJ;

    public /* synthetic */ C914630Zne(String str, Object obj, Object obj2, Type type) {
        this(str, obj, obj2, type, false);
    }

    public C914630Zne(String name, T t2, T t3, Type type, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = t2;
        this.LIZJ = t3;
        this.LIZLLL = type;
        this.LJ = z;
    }
}
