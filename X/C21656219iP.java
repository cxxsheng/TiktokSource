package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21656219iP {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final int LJII() {
        return this.LIZIZ;
    }

    public static int LJFF(JSONArray jSONArray) {
        return LJIIJ(jSONArray) + 18;
    }

    public static boolean LIZ(int i) {
        if (i < C21657419ib.LIZLLL) {
            return true;
        }
        return false;
    }

    public final void LJ(JSONObject jSONObject) {
        this.LIZJ = 0;
        this.LIZLLL = 0;
        int iLJIIJJI = LJIIJJI(jSONObject) + 5120;
        this.LIZIZ = iLJIIJJI;
        this.LIZ = iLJIIJJI;
    }

    public static int LJI(String str) {
        if (str != null && str.length() * 4 > C21657419ib.LIZJ) {
            int iLJIIIZ = LJIIIZ(str);
            if (iLJIIIZ > C21657419ib.LIZJ) {
                return iLJIIIZ;
            }
        }
        return -1;
    }

    public static int LJIIJ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return 0;
        }
        boolean z = true;
        int iLJIIL = 2;
        int i = 0;
        while (i < jSONArray.length()) {
            if (!z) {
                iLJIIL++;
            }
            iLJIIL += LJIIL(jSONArray.opt(i));
            i++;
            z = false;
        }
        return iLJIIL;
    }

    public final boolean LIZLLL(int i) {
        if (this.LIZ + i >= C21657419ib.LIZLLL) {
            return false;
        }
        this.LIZ += i;
        return true;
    }

    public static int LJIIIZ(String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                i2++;
            } else if (cCharAt <= 2047) {
                i2 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i2 += 4;
                i++;
            } else {
                i2 += 3;
            }
            i++;
        }
        return i2;
    }

    public static int LJIIJJI(JSONObject jSONObject) {
        int iLJIIIZ;
        if (jSONObject == null) {
            return 0;
        }
        Iterator<String> itKeys = jSONObject.keys();
        boolean z = true;
        int iLJIIL = 2;
        while (itKeys.hasNext()) {
            if (!z) {
                iLJIIL++;
            }
            String next = itKeys.next();
            if (C21657419ib.LJ) {
                iLJIIIZ = next.length();
            } else {
                iLJIIIZ = LJIIIZ(next);
            }
            iLJIIL = iLJIIL + iLJIIIZ + 3 + LJIIL(jSONObject.opt(next));
            z = false;
        }
        return iLJIIL;
    }

    public final boolean LIZIZ(C21656719iU c21656719iU) {
        int i;
        if (this.LIZLLL == 0) {
            i = 11;
        } else {
            i = 1;
        }
        int iLJIIJJI = i + LJIIJJI(c21656719iU);
        if (this.LIZ + iLJIIJJI >= C21657419ib.LIZLLL) {
            return false;
        }
        this.LIZ += iLJIIJJI;
        this.LIZLLL++;
        return true;
    }

    public final boolean LIZJ(C21656719iU c21656719iU) {
        int i;
        if (this.LIZJ == 0) {
            i = 14;
        } else {
            i = 1;
        }
        int iLJIIJJI = i + LJIIJJI(c21656719iU);
        if (this.LIZ + iLJIIJJI >= C21657419ib.LIZLLL) {
            return false;
        }
        this.LIZ += iLJIIJJI;
        this.LIZJ++;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005c A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIIL(java.lang.Object r4) {
        /*
            boolean r0 = r4 instanceof org.json.JSONObject
            if (r0 == 0) goto Lb
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            int r0 = LJIIJJI(r4)
            return r0
        Lb:
            boolean r0 = r4 instanceof org.json.JSONArray
            if (r0 == 0) goto L16
            org.json.JSONArray r4 = (org.json.JSONArray) r4
            int r0 = LJIIJ(r4)
            return r0
        L16:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L63
            java.lang.String r4 = (java.lang.String) r4
            r3 = 0
            if (r4 == 0) goto L60
            r2 = 0
        L20:
            int r0 = r4.length()
            if (r3 >= r0) goto L5f
            char r1 = r4.charAt(r3)
            r0 = 12
            if (r1 == r0) goto L5c
            r0 = 13
            if (r1 == r0) goto L5c
            r0 = 34
            if (r1 == r0) goto L5c
            r0 = 47
            if (r1 == r0) goto L5c
            r0 = 92
            if (r1 == r0) goto L5c
            switch(r1) {
                case 8: goto L5c;
                case 9: goto L5c;
                case 10: goto L5c;
                default: goto L41;
            }
        L41:
            r0 = 127(0x7f, float:1.78E-43)
            if (r1 > r0) goto L4a
            int r2 = r2 + 1
        L47:
            int r3 = r3 + 1
            goto L20
        L4a:
            r0 = 2047(0x7ff, float:2.868E-42)
            if (r1 <= r0) goto L5c
            boolean r0 = java.lang.Character.isHighSurrogate(r1)
            if (r0 == 0) goto L59
            int r2 = r2 + 4
            int r3 = r3 + 1
            goto L47
        L59:
            int r2 = r2 + 3
            goto L47
        L5c:
            int r2 = r2 + 2
            goto L47
        L5f:
            r3 = r2
        L60:
            int r0 = r3 + 2
            return r0
        L63:
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21656219iP.LJIIL(java.lang.Object):int");
    }

    public static String LJIIIIZZ(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"_event_v3\":1,\"params_cleared_by_event_size_limit\":\"");
            sb.append(i);
            sb.append("\",\"max_event_size\":\"");
            sb.append(C21657419ib.LIZJ);
            sb.append("\"}");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\"params_cleared_by_event_size_limit\":\"");
        sb2.append(i);
        sb2.append("\",\"max_event_size\":\"");
        sb2.append(C21657419ib.LIZJ);
        sb2.append("\"}");
        return StringBuilderCache.release(sb2);
    }
}
