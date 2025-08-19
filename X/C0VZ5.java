package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* renamed from: X.0VZ5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZ5<T> {
    public volatile C0VZ7<T> LIZ;
    public final T LIZIZ;

    public final C0VZ7 LIZ() {
        C0VZ7<T> c0vz7 = this.LIZ;
        if (c0vz7 != null) {
            return c0vz7;
        }
        final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 55);
        return new C0VZ7<T>(aLambdaS850S0100000_19) { // from class: X.0VZ4
            public final Function0<T> LIZ;

            @Override // X.C0VZ7
            public final T LIZ() {
                return this.LIZ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = aLambdaS850S0100000_19;
            }
        };
    }

    public C0VZ5(T t2) {
        this.LIZIZ = t2;
    }
}
