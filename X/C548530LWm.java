package X;

import dagger.internal.Preconditions;

/* renamed from: X.0LWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548530LWm<T> implements InterfaceC343630DSk<T>, InterfaceC548550LWo<T> {
    public final T LIZ;

    @Override // X.InterfaceC343270DRa
    public final T get() {
        return this.LIZ;
    }

    public C548530LWm(T t2) {
        this.LIZ = t2;
    }

    public static C548530LWm LIZ(Object obj) {
        Preconditions.LIZIZ(obj, "instance cannot be null");
        return new C548530LWm(obj);
    }
}
