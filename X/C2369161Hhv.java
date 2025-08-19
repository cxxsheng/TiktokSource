package X;

/* renamed from: X.1Hhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2369161Hhv {
    public final String LIZ;

    public C2369161Hhv(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0) {
            this.LIZ = "";
        } else {
            this.LIZ = str.substring(0, iIndexOf);
            str.substring(iIndexOf + 1);
        }
    }
}
