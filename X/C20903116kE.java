package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903116kE {
    public static final AbstractC20975316vs LIZ(InterfaceC20900416jn interfaceC20900416jn) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(interfaceC20900416jn, "<this>");
        Boolean value = interfaceC20900416jn.getContext().y().zN0().getValue();
        boolean zBooleanValue2 = false;
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean value2 = interfaceC20900416jn.getContext().y().IF0().getValue();
        if (value2 != null) {
            zBooleanValue2 = value2.booleanValue();
        }
        if (!zBooleanValue && !zBooleanValue2) {
            return C20976916w8.LJ;
        }
        String strY5 = interfaceC20900416jn.getContext().Y5();
        String strLJIJ = C20900316jm.LJIJ(interfaceC20900416jn);
        if (strLJIJ == null) {
            strLJIJ = "";
        }
        return new C20976616w5(zBooleanValue, zBooleanValue2, strY5, strLJIJ);
    }
}
