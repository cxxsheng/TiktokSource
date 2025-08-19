package X;

import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;

/* renamed from: X.0Ywy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894930Ywy {
    public static final int[] LIZ = new int[103];

    static {
        int i = 48;
        do {
            LIZ[i] = i - 48;
            i++;
        } while (i <= 57);
        int i2 = 65;
        do {
            LIZ[i2] = (i2 - 65) + 10;
            i2++;
        } while (i2 <= 70);
        int i3 = 97;
        do {
            LIZ[i3] = (i3 - 97) + 10;
            i3++;
        } while (i3 <= 102);
    }

    public static byte[] LIZ(String str) {
        int i;
        int i2;
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("SearchHexUtils.hexStringToBytes");
        if (str != null && str.length() != 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = i3 * 2;
                char cCharAt = str.charAt(i4);
                if (cCharAt < 'A') {
                    i = cCharAt & 15;
                } else {
                    i = (cCharAt & 15) + 9;
                }
                int i5 = i << 4;
                char cCharAt2 = str.charAt(i4 + 1);
                if (cCharAt2 < 'A') {
                    i2 = cCharAt2 & 15;
                } else {
                    i2 = (cCharAt2 & 15) + 9;
                }
                bArr[i3] = (byte) (i2 | i5);
            }
            SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
            SearchDynamicTools.LJIIL("SearchHexUtils.hexStringToBytes");
            return bArr;
        }
        return null;
    }
}
