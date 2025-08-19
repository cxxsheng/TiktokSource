package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Ios, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C482230Ios {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String[] LJ;

    public final String LIZ() {
        if (this.LJ != null) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            do {
                String[] strArr = this.LJ;
                if (i >= strArr.length) {
                    break;
                }
                sb.append(strArr[i]);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                i++;
            } while (i < 3);
            return sb.toString();
        }
        return "";
    }

    public C482230Ios(boolean z, long j, long j2, long j3, String[] strArr) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = strArr;
    }
}
