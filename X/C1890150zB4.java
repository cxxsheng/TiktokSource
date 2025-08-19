package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890150zB4 {
    public static final <T> InterfaceC1890140zB3<T> lazySet(final Function0<? extends T> function0) {
        final Object obj = null;
        return new InterfaceC1890140zB3<T>(function0, obj) { // from class: X.0zB5
            public Function0<? extends T> LIZ;
            public volatile Object LIZIZ = C1890400zBT.INSTANCE;
            public final Object LIZJ;

            public boolean isInitialized() {
                if (this.LIZIZ != C1890400zBT.INSTANCE) {
                    return true;
                }
                return false;
            }

            public String toString() {
                if (isInitialized()) {
                    return String.valueOf(getValue());
                }
                return "Lazy value not initialized yet.";
            }

            @Override // X.InterfaceC1890140zB3
            public T getValue() {
                T tInvoke;
                T t2 = (T) this.LIZIZ;
                C1890400zBT c1890400zBT = C1890400zBT.INSTANCE;
                if (t2 != c1890400zBT) {
                    return t2;
                }
                synchronized (this.LIZJ) {
                    tInvoke = (T) this.LIZIZ;
                    if (tInvoke == c1890400zBT) {
                        Function0<? extends T> function02 = this.LIZ;
                        if (function02 == null) {
                            Intrinsics.throwNpe();
                        }
                        tInvoke = function02.invoke();
                        this.LIZIZ = tInvoke;
                        this.LIZ = null;
                    }
                }
                return tInvoke;
            }

            @Override // X.InterfaceC1890140zB3
            public void setValue(T t2) {
                if (Intrinsics.areEqual(this.LIZIZ, C1890400zBT.INSTANCE)) {
                    synchronized (this.LIZJ) {
                        this.LIZIZ = t2;
                        this.LIZ = null;
                    }
                    return;
                }
                this.LIZIZ = t2;
            }

            {
                this.LIZ = function0;
                this.LIZJ = obj == null ? this : obj;
            }
        };
    }
}
