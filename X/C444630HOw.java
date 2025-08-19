package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444630HOw {
    public final List<C0HP0> LIZ = new ArrayList();
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        List<C0HP0> list = this.LIZ;
        int iHashCode5 = 0;
        if (list != null) {
            iHashCode = ((ArrayList) list).hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str4 = this.LJ;
        if (str4 != null) {
            iHashCode5 = str4.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Component{name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", intentFilter=");
        sb.append(this.LIZ);
        sb.append(", processName='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", permission='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", authorities='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C444630HOw(String str) {
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C444630HOw)) {
            return false;
        }
        C444630HOw c444630HOw = (C444630HOw) obj;
        List<C0HP0> list = this.LIZ;
        if (list != null) {
            if (!((ArrayList) list).equals(c444630HOw.LIZ)) {
                return false;
            }
        } else if (c444630HOw.LIZ != null) {
            return false;
        }
        String str = this.LIZIZ;
        if (str != null) {
            if (!str.equals(c444630HOw.LIZIZ)) {
                return false;
            }
        } else if (c444630HOw.LIZIZ != null) {
            return false;
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            if (!str2.equals(c444630HOw.LIZJ)) {
                return false;
            }
        } else if (c444630HOw.LIZJ != null) {
            return false;
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            if (!str3.equals(c444630HOw.LIZLLL)) {
                return false;
            }
        } else if (c444630HOw.LIZLLL != null) {
            return false;
        }
        String str4 = this.LJ;
        String str5 = c444630HOw.LJ;
        if (str4 != null) {
            if (!str4.equals(str5)) {
                return false;
            }
        } else if (str5 != null) {
            return false;
        }
        return true;
    }
}
