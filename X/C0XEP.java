package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0XEP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XEP implements InterfaceC293720BWl {
    public final List<Class<?>> LIZ = new ArrayList();
    public final List<C0XF0<?, ?>> LIZIZ = new ArrayList();
    public final List<C0XF2<?>> LIZJ = new ArrayList();

    public final C0XF0<?, ?> LIZ(int i) {
        return (C0XF0) ((ArrayList) this.LIZIZ).get(i);
    }

    public final boolean LIZIZ(Class<?> cls) {
        boolean z = false;
        while (true) {
            int iIndexOf = ((ArrayList) this.LIZ).indexOf(cls);
            if (iIndexOf != -1) {
                ((ArrayList) this.LIZ).remove(iIndexOf);
                ((ArrayList) this.LIZIZ).remove(iIndexOf);
                ((ArrayList) this.LIZJ).remove(iIndexOf);
                z = true;
            } else {
                return z;
            }
        }
    }
}
