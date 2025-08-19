package X;

import com.bytedance.objectcontainer.ObjectContainer;

/* renamed from: X.0RxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716770RxI<T> extends AbstractC716790RxK<T> {
    public final AbstractC716790RxK<T> LIZIZ;
    public T LIZJ;
    public boolean LIZLLL;

    public C716770RxI(AbstractC716790RxK<T> abstractC716790RxK) {
        this.LIZIZ = abstractC716790RxK;
    }

    @Override // X.AbstractC716790RxK
    public final T LIZIZ(ObjectContainer objectContainer) {
        T t2 = this.LIZJ;
        if (t2 != null) {
            return t2;
        }
        T tLIZIZ = this.LIZIZ.LIZIZ(objectContainer);
        this.LIZJ = tLIZIZ;
        return tLIZIZ;
    }

    @Override // X.AbstractC716790RxK
    public final void LIZ(ObjectContainer objectContainer, Object obj) {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        super.LIZ(objectContainer, obj);
    }
}
