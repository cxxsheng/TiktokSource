package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235400i91 {
    public static final C1235420i93 LIZ(C1235380i8z c1235380i8z) {
        String strLJ;
        String strLIZ;
        String encodedPath;
        int iIntValue;
        C02G4 c02g4 = c1235380i8z.LIZ;
        if (c02g4 == null || (strLJ = c02g4.LJ()) == null) {
            strLJ = "";
        }
        C02G4 c02g42 = c1235380i8z.LIZ;
        if (c02g42 == null || (strLIZ = c02g42.LIZ()) == null) {
            strLIZ = "";
        }
        C02G4 c02g43 = c1235380i8z.LIZ;
        if (c02g43 == null || (encodedPath = c02g43.LIZJ.getEncodedPath()) == null) {
            encodedPath = "";
        }
        String str = c1235380i8z.LJIILJJIL;
        String str2 = c1235380i8z.LJIILL;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = c1235380i8z.LJIILIIL;
        if (str3 == null) {
            str3 = "";
        }
        boolean z = c1235380i8z.LJIIL;
        boolean z2 = c1235380i8z.LJIIJJI;
        C1235450i96 c1235450i96 = c1235380i8z.LJ;
        String str4 = c1235450i96.LIZLLL;
        String str5 = c1235450i96.LJ;
        long j = c1235380i8z.LIZLLL;
        String str6 = c1235380i8z.LIZJ;
        long j2 = c1235380i8z.LJIIIIZZ;
        Integer num = c1235380i8z.LJIIZILJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1235440i95 c1235440i95 = c1235380i8z.LJIILLIIL;
        String str7 = c1235440i95.LIZ;
        String str8 = c1235440i95.LIZIZ;
        C1235420i93 c1235420i93 = new C1235420i93(strLJ, strLIZ, encodedPath, null, null, null, str4, str5, str, str3, str2, z, z2, iIntValue, str7, c1235380i8z.LJIJ ? 1 : 0, c1235440i95.LIZJ, str8, Intrinsics.areEqual(c1235380i8z.LJIJJ, Boolean.TRUE) ? 1 : 0, c1235380i8z.LJIJI.getValue(), str6, j, "", j2);
        C02G4 c02g44 = c1235380i8z.LIZ;
        if (c02g44 != null) {
            Map<String, String> mapLIZLLL = c02g44.LIZLLL(C1239070iEw.LIZ("secure_url_query_cache_enable", true));
            List<String> listLIZJ = C1235590i9K.LJII.LIZJ().LIZJ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
                if (listLIZJ.isEmpty() || listLIZJ.contains(entry.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                linkedHashMap.put(entry.getKey(), C02G6.LIZ(entry.getValue()));
            }
            c1235420i93.LJ(C1242220iK1.LIZJ(linkedHashMap));
            c1235420i93.LIZLLL(C1242220iK1.LIZJ(linkedHashMap2));
            c1235420i93.LIZJ(mapLIZLLL);
        }
        return c1235420i93;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010 A[PHI: r10
      0x0010: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:70:0x00e1, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5 A[PHI: r10
      0x00e5: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:70:0x00e1, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1235410i92 LIZIZ(X.C1235360i8x r55) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1235400i91.LIZIZ(X.0i8x):X.0i92");
    }
}
