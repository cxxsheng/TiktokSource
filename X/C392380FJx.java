package X;

/* renamed from: X.0FJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392380FJx {
    public static final C0FK7 LIZ(InterfaceC390020FAv interfaceC390020FAv, int i) {
        C0FK7 c0fk7 = interfaceC390020FAv.getNode().f;
        if (c0fk7 == null || (c0fk7.d & i) == 0) {
            return null;
        }
        do {
            int i2 = c0fk7.c;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return c0fk7;
            }
            c0fk7 = c0fk7.f;
        } while (c0fk7 != null);
        return null;
    }
}
