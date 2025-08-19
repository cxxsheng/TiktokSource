package X;

/* renamed from: X.0Qln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684160Qln {
    public static boolean LIZ(String str) {
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        InterfaceC698510RLi interfaceC698510RLiLJLJJLL;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1165870106) {
                if (iHashCode != 3524221) {
                    if (iHashCode == 563217739 && str.equals("qr_code")) {
                        return C684170Qlo.LIZ;
                    }
                    return false;
                }
                if (str.equals("scan")) {
                    return true;
                }
                return false;
            }
            if (str.equals("question") && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (interfaceC698510RLiLJLJJLL = interfaceC765020TsvLIZ.LJLJJLL()) != null && interfaceC698510RLiLJLJJLL.LJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
