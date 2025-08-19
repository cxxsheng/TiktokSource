package X;

import X.InterfaceC1530705sE;

/* renamed from: X.06GX, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06GX<T extends InterfaceC1530705sE> {
    public T a;

    public void detachView() {
        this.a = null;
    }

    public T getViewInterface() {
        return this.a;
    }

    public void attachView(T t2) {
        this.a = t2;
    }
}
