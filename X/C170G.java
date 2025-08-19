package X;

import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.170G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170G {
    public static final boolean LIZ;
    public static final int LIZIZ;
    public static final boolean LIZJ;

    static {
        int i;
        boolean z;
        C21000816zz c21000816zz = C21000816zz.LIZ;
        c21000816zz.getClass();
        ReadOnlyProperty readOnlyProperty = C21000816zz.LJIIZILJ;
        KProperty<?>[] kPropertyArr = C21000816zz.LIZIZ;
        boolean zBooleanValue = ((Boolean) readOnlyProperty.getValue(c21000816zz, kPropertyArr[15])).booleanValue();
        LIZ = zBooleanValue;
        if (zBooleanValue) {
            i = 9;
        } else {
            i = 4;
        }
        LIZIZ = i;
        if (((Boolean) readOnlyProperty.getValue(c21000816zz, kPropertyArr[15])).booleanValue() && ((Boolean) C21000816zz.LJIJ.getValue(c21000816zz, kPropertyArr[16])).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
    }
}
