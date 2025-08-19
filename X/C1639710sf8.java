package X;

import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639710sf8 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ() {
        ReadOnlyProperty readOnlyProperty = C1646440spz.LIZJ;
        KProperty<?>[] kPropertyArr = C1646440spz.LIZ;
        if ((((Number) readOnlyProperty.getValue(null, kPropertyArr[1])).intValue() & 1) == 0) {
            return -1L;
        }
        return ((Number) C1646440spz.LJIIL.getValue(null, kPropertyArr[11])).longValue() * 1000;
    }
}
