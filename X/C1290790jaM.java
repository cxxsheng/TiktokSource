package X;

import java.io.IOException;
import java.io.StringReader;

/* renamed from: X.0jaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290790jaM {
    public static String LIZ(String str, String str2) {
        return LIZIZ(str2, new String[]{str});
    }

    public static String LIZIZ(String str, String[] strArr) throws IOException {
        int i;
        C1290750jaI c1290750jaI = new C1290750jaI(new StringReader(str));
        c1290750jaI.b = true;
        c1290750jaI.LJFF(0, strArr);
        if (c1290750jaI.i) {
            return c1290750jaI.j;
        }
        int i2 = c1290750jaI.k;
        if (i2 != -1 && (i = c1290750jaI.l) != -1 && i >= i2 && i < str.length()) {
            return str.substring(c1290750jaI.k, c1290750jaI.l);
        }
        return null;
    }
}
