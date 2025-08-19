package X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.13SM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13SM extends C20052913Rk {
    public final String[] LJFF;
    public final C0IOL LJI;
    public HashMap<String, String> LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public long LJIILIIL;
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public int LJIILJJIL = -1;

    @Override // X.C20052913Rk
    public final int hashCode() {
        int iHashCode = super.hashCode();
        if (this.LJI != null) {
            iHashCode = Objects.hash(Integer.valueOf(super.hashCode()), this.LJI);
        }
        String[] strArr = this.LJFF;
        if (strArr != null) {
            return (iHashCode * 31) + Arrays.hashCode(strArr);
        }
        return iHashCode;
    }

    public static String LIZ(HashMap map) {
        if (map != null && map.size() >= 1) {
            StringBuilder sb = new StringBuilder();
            for (String str : map.keySet()) {
                sb.append(str);
                sb.append(": ");
                sb.append((String) map.get(str));
                sb.append("\r\n");
            }
            return sb.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
    @Override // X.C20052913Rk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            boolean r1 = super.equals(r7)
            r0 = 1
            if (r1 == 0) goto Lc
            return r0
        Lc:
            boolean r0 = r7 instanceof X.C13SM
            if (r0 != 0) goto L11
            return r5
        L11:
            X.13SM r7 = (X.C13SM) r7
            long r3 = r6.LIZJ
            long r1 = r7.LIZJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L53
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = r7.LIZ
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L53
            r2 = 1
        L26:
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r1 = r6.LJ
            if (r1 != 0) goto L45
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r0 = r7.LJ
            if (r0 == 0) goto L2f
        L2e:
            r2 = 0
        L2f:
            X.0IOL r1 = r6.LJI
            if (r1 != 0) goto L39
            X.0IOL r0 = r7.LJI
            if (r0 == 0) goto L38
        L37:
            r2 = 0
        L38:
            return r2
        L39:
            X.0IOL r0 = r7.LJI
            if (r0 == 0) goto L37
            if (r2 == 0) goto L38
            X.0IOL r0 = r7.LJI
            if (r1 != r0) goto L44
            r5 = 1
        L44:
            return r5
        L45:
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r0 = r7.LJ
            if (r0 == 0) goto L2e
            if (r2 == 0) goto L2f
            com.ss.ttvideoengine.IPreLoaderItemCallBackListener r0 = r7.LJ
            if (r1 != r0) goto L51
            r2 = 1
            goto L2f
        L51:
            r2 = 0
            goto L2f
        L53:
            r2 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13SM.equals(java.lang.Object):boolean");
    }

    public C13SM(String str, String str2, long j, String[] strArr) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LJFF = strArr;
    }

    public C13SM(String str, String str2, long j, C0IOL c0iol) {
        this.LJI = c0iol;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZ = str;
    }
}
