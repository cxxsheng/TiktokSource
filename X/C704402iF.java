package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C704402iF<T> {
    public volatile Function0<? extends T> LIZ;
    public volatile boolean LIZIZ;
    public volatile T LIZJ;

    public C704402iF(Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = initializer;
    }

    public final Object LIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.LIZIZ) {
            return this.LIZJ;
        }
        Function0<? extends T> function0 = this.LIZ;
        if (function0 != null) {
            this.LIZJ = function0.invoke();
            this.LIZIZ = true;
            this.LIZ = null;
        }
        return this.LIZJ;
    }

    public void LIZIZ(Object obj, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZJ = t2;
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            this.LIZ = null;
        }
    }
}
