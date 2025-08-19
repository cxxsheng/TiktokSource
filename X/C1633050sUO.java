package X;

import io.reactivex.internal.util.NotificationLite;

/* renamed from: X.0sUO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633050sUO<T> {
    public final Object[] LIZ;
    public Object[] LIZIZ;
    public int LIZJ;

    public C1633050sUO() {
        Object[] objArr = new Object[5];
        this.LIZ = objArr;
        this.LIZIZ = objArr;
    }

    public final <U> boolean LIZ(InterfaceC1631510sRu<? super U> interfaceC1631510sRu) {
        Object[] objArr;
        Object[] objArr2 = this.LIZ;
        while (true) {
            if (objArr2 == null) {
                return false;
            }
            for (int i = 0; i < 4 && (objArr = objArr2[i]) != null; i++) {
                if (NotificationLite.acceptFull(objArr, interfaceC1631510sRu)) {
                    return true;
                }
            }
            objArr2 = objArr2[4];
        }
    }

    public final void LIZIZ(T t2) {
        int i = this.LIZJ;
        if (i == 4) {
            Object[] objArr = new Object[5];
            this.LIZIZ[4] = objArr;
            this.LIZIZ = objArr;
            i = 0;
        }
        this.LIZIZ[i] = t2;
        this.LIZJ = i + 1;
    }

    public final void LIZJ(InterfaceC1633090sUS<? super T> interfaceC1633090sUS) {
        Object obj;
        for (Object[] objArr = this.LIZ; objArr != null; objArr = (Object[]) objArr[4]) {
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (interfaceC1633090sUS.test(obj)) {
                    return;
                }
            }
        }
    }
}
