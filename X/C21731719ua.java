package X;

/* renamed from: X.19ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21731719ua implements InterfaceC21731319uW {
    public final String LIZ = "method-execution";
    public final InterfaceC21731819ub LIZIZ;

    public final String toString() {
        C21732319ug c21732319ug = C21732319ug.LJFF;
        StringBuffer stringBuffer = new StringBuffer();
        String strSubstring = this.LIZ;
        int iLastIndexOf = strSubstring.lastIndexOf(45);
        if (iLastIndexOf != -1) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        stringBuffer.append(strSubstring);
        stringBuffer.append("(");
        stringBuffer.append(((AbstractC21731919uc) this.LIZIZ).LIZIZ());
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public C21731719ua(C21732219uf c21732219uf) {
        this.LIZIZ = c21732219uf;
    }
}
