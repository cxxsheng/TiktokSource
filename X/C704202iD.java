package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C704202iD<T> {
    public final boolean LIZ;
    public volatile Function0<? extends T> LIZIZ;
    public volatile boolean LIZJ;
    public volatile T LIZLLL;

    public final Object LIZ(KProperty property) {
        T t2;
        Intrinsics.checkNotNullParameter(property, "property");
        T t3 = this.LIZLLL;
        if (t3 != null) {
            return t3;
        }
        synchronized (this) {
            Function0<? extends T> function0 = this.LIZIZ;
            if (function0 != null) {
                this.LIZLLL = function0.invoke();
                this.LIZJ = true;
                if (!this.LIZ) {
                    this.LIZIZ = null;
                }
            }
            t2 = this.LIZLLL;
        }
        return t2;
    }

    public C704202iD(boolean z, Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = z;
        this.LIZIZ = initializer;
    }
}
