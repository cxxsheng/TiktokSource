package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0sWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634360sWV<T, U> {
    public static final C1634370sWW LJ = new Object() { // from class: X.0sWW
    };
    public final Function0<T> LIZ;
    public final Function1<T, U> LIZIZ;
    public Object LIZJ;
    public Object LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1634360sWV(Function0<? extends T> provider, Function1<? super T, ? extends U> transformer) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZ = provider;
        this.LIZIZ = transformer;
        C1634370sWW c1634370sWW = LJ;
        this.LIZJ = c1634370sWW;
        this.LIZLLL = c1634370sWW;
    }

    public final U LIZ(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T tInvoke = this.LIZ.invoke();
        if (this.LIZLLL == LJ || !Intrinsics.areEqual(this.LIZJ, tInvoke)) {
            this.LIZJ = tInvoke;
            this.LIZLLL = this.LIZIZ.invoke(tInvoke);
        }
        return (U) this.LIZLLL;
    }
}
