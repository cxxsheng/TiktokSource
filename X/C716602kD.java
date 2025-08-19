package X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.02kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C716602kD<T> implements C025X<T> {
    public final String LIZ;
    public final Function0<T> LIZIZ;

    @Override // X.C025X
    public final String name() {
        return this.LIZ;
    }

    @Override // X.C025X
    public final T getValue() {
        return this.LIZIZ.invoke();
    }

    public C716602kD(String str, Function0 function0) {
        this.LIZ = str;
        this.LIZIZ = function0;
    }
}
