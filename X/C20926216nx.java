package X;

/* renamed from: X.16nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926216nx {
    public final InterfaceC20901816k1 LIZ;
    public String LIZIZ = "link_participate";
    public String LIZJ = "live_pk_icon";
    public String LIZLLL = "";
    public String LJ = "";

    public final String LIZ() {
        int iLIZJ;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20900116jk c20900116jkI;
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        InterfaceC20887716hk interfaceC20887716hkO = null;
        if (interfaceC20901816k12 != null) {
            interfaceC20887716hkO = interfaceC20901816k12.O();
        }
        if (interfaceC20887716hkO != null) {
            iLIZJ = interfaceC20887716hkO.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C20863616dr.LIZ(iLIZJ, 4)) {
            if (C20863616dr.LIZ(iLIZJ, 64) && (interfaceC20901816k1 = this.LIZ) != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LJI()) {
                return "pk";
            }
            if (C20863616dr.LIZ(iLIZJ, 64)) {
                return "connection";
            }
            return "live";
        }
        return "pk";
    }

    public final void LIZIZ() {
        String str;
        C20900116jk c20900116jkI;
        C20900116jk c20900116jkI2;
        if (this.LIZLLL.length() > 0) {
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20900116jkI2 = interfaceC20901816k1.i()) != null && c20900116jkI2.LIZLLL()) {
            str = "pve_participate";
        } else {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
            if (interfaceC20901816k12 != null && (c20900116jkI = interfaceC20901816k12.i()) != null && c20900116jkI.LIZJ()) {
                str = "pk_participate";
            } else {
                str = "link_participate";
            }
        }
        this.LIZLLL = str;
    }

    public C20926216nx(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
