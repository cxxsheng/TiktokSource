package X;

import com.GlobalProxyLancet;
import com.facebook.common.internal.Preconditions;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.regex.Pattern;

/* renamed from: X.0wcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791730wcK {
    public static Pattern LIZ;
    public final int from;
    public final int to;

    public int hashCode() {
        return ((this.from + 31) * 31) + this.to;
    }

    public String toHttpRangeHeaderValue() {
        return String.format(null, "bytes=%s-%s", LIZ(this.from), LIZ(this.to));
    }

    public String toString() {
        return String.format(null, "%s-%s", LIZ(this.from), LIZ(this.to));
    }

    public static String LIZ(int i) {
        if (i == Integer.MAX_VALUE) {
            return "";
        }
        return Integer.toString(i);
    }

    public static C1791730wcK toMax(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        return new C1791730wcK(0, i);
    }

    public static C1791730wcK from(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        return new C1791730wcK(i, UserPublishActiveness.INVALID_VALUE);
    }

    public boolean contains(C1791730wcK c1791730wcK) {
        if (c1791730wcK == null || this.from > c1791730wcK.from || this.to < c1791730wcK.to) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1791730wcK)) {
            return false;
        }
        C1791730wcK c1791730wcK = (C1791730wcK) obj;
        if (this.from == c1791730wcK.from && this.to == c1791730wcK.to) {
            return true;
        }
        return false;
    }

    public static C1791730wcK fromContentRangeHeader(String str) throws NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        if (str == null) {
            return null;
        }
        if (LIZ == null) {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[-/ ]");
        }
        try {
            String[] strArrSplit = LIZ.split(str);
            if (strArrSplit.length == 4) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z);
            Preconditions.checkArgument(strArrSplit[0].equals("bytes"));
            int i = Integer.parseInt(strArrSplit[1]);
            int i2 = Integer.parseInt(strArrSplit[2]);
            int i3 = Integer.parseInt(strArrSplit[3]);
            if (i2 > i) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkArgument(z2);
            if (i3 > i2) {
                z3 = true;
            } else {
                z3 = false;
            }
            Preconditions.checkArgument(z3);
            if (i2 < i3 - 1) {
                return new C1791730wcK(i, i2);
            }
            return new C1791730wcK(i, UserPublishActiveness.INVALID_VALUE);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", str), e);
        }
    }

    public C1791730wcK(int i, int i2) {
        this.from = i;
        this.to = i2;
    }
}
