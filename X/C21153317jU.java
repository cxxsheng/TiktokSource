package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21153317jU {
    public static final InterfaceC21153417jV LIZ(C21155217jn entranceParams) {
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        InterfaceC21153417jV interfaceC21153417jV = (InterfaceC21153417jV) C21248617yr.LIZLLL(InterfaceC21153417jV.class);
        interfaceC21153417jV.setChargeScene(entranceParams.LJII);
        interfaceC21153417jV.setChargeReason(entranceParams.LIZIZ);
        String bioType = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).getBioType();
        String str = "";
        if (bioType == null) {
            bioType = "";
        }
        interfaceC21153417jV.setBioType(bioType);
        String strLJJJJZI = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJJJZI();
        if (strLJJJJZI != null) {
            str = strLJJJJZI;
        }
        interfaceC21153417jV.setCjSdkVersion(str);
        interfaceC21153417jV.setRoomType(String.valueOf(C21046517Ho.LIZIZ()));
        String string = C21046517Ho.LIZ().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        interfaceC21153417jV.setPayScene(string);
        interfaceC21153417jV.setLiveType(C21060817Nb.LIZ());
        return interfaceC21153417jV;
    }
}
