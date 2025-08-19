package X;

import android.text.TextUtils;

/* renamed from: X.0qtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571590qtG {
    public final long LIZ = System.currentTimeMillis();
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public C1557280qWB LJ;
    public String LJFF;
    public boolean LJI;

    public C1571590qtG(String str, String str2, String str3) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }

    public static String LIZ(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            if (sb.length() > 0) {
                sb.append("_");
            }
            sb.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (sb.length() > 0) {
                sb.append("_");
            }
            sb.append(str3);
        }
        return sb.toString();
    }
}
