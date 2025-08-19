package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.16gG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20878516gG {
    public static final HashMap<String, Object> LIZIZ(C406270Fpe c406270Fpe) {
        Intrinsics.checkNotNullParameter(c406270Fpe, "<this>");
        return ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJII(c406270Fpe.LIZ);
    }

    public static final InterfaceC20989816yD LIZ(C20993716yq c20993716yq) {
        Intrinsics.checkNotNullParameter(c20993716yq, "<this>");
        Object obj = c20993716yq.LIZ;
        Object obj2 = null;
        if (obj instanceof InterfaceC406280Fpf) {
            if (!(obj instanceof InterfaceC20989816yD)) {
                obj = null;
            }
            return (InterfaceC20989816yD) obj;
        }
        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), c20993716yq.LIZIZ);
        if (objLJ instanceof InterfaceC20989816yD) {
            obj2 = objLJ;
        }
        return (InterfaceC20989816yD) obj2;
    }
}
