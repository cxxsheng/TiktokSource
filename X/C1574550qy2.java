package X;

/* renamed from: X.0qy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574550qy2 extends AbstractC1574610qy8 {
    @Override // X.AbstractC1574610qy8
    public final byte[] LIZIZ() {
        String str;
        byte[] bArr;
        C1791940wcf<String, byte[]> c1791940wcf = C1574590qy6.LIZ;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null) {
            str = c1574520qxz.LIZIZ;
        } else {
            str = null;
        }
        C1791940wcf<String, byte[]> c1791940wcf2 = C1574590qy6.LIZ;
        if (str == null) {
            str = "";
        }
        synchronized (c1791940wcf2) {
            bArr = c1791940wcf2.LIZ.get(str);
        }
        return bArr;
    }

    @Override // X.AbstractC1574610qy8
    public final boolean LIZ() {
        String str;
        String str2;
        byte[] bArr;
        C1574520qxz c1574520qxz;
        C1574520qxz c1574520qxz2 = this.LIZ;
        if (c1574520qxz2 != null && (str = c1574520qxz2.LIZIZ) != null && str.length() != 0) {
            C1791940wcf<String, byte[]> c1791940wcf = C1574590qy6.LIZ;
            C1574520qxz c1574520qxz3 = this.LIZ;
            if (c1574520qxz3 != null) {
                str2 = c1574520qxz3.LIZIZ;
            } else {
                str2 = null;
            }
            C1791940wcf<String, byte[]> c1791940wcf2 = C1574590qy6.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            synchronized (c1791940wcf2) {
                bArr = c1791940wcf2.LIZ.get(str2);
            }
            byte[] bArr2 = bArr;
            if (bArr2 != null && bArr2.length != 0 && (c1574520qxz = this.LIZ) != null && !c1574520qxz.LJI) {
                return true;
            }
        }
        return false;
    }
}
