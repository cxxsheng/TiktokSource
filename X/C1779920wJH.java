package X;

import java.nio.charset.Charset;

/* renamed from: X.0wJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779920wJH {
    public static final String LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        String strName = Charset.defaultCharset().name();
        LIZ = strName;
        if (!"SJIS".equalsIgnoreCase(strName) && !"EUC_JP".equalsIgnoreCase(strName)) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
    }
}
