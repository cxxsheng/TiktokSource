package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Hdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366641Hdr {
    public final List<String> LIZ;
    public InterfaceC2366301HdJ LIZIZ;

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyPath{keys=");
        sb.append(this.LIZ);
        sb.append(",resolved=");
        if (this.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2366641Hdr(String... strArr) {
        this.LIZ = Arrays.asList(strArr);
    }

    public C2366641Hdr(C2366641Hdr c2366641Hdr) {
        this.LIZ = new ArrayList(c2366641Hdr.LIZ);
        this.LIZIZ = c2366641Hdr.LIZIZ;
    }

    public final int LIZIZ(String str, int i) {
        if (str.equals("__container")) {
            return 0;
        }
        if (!this.LIZ.get(i).equals("**")) {
            return 1;
        }
        if (i == this.LIZ.size() - 1 || !this.LIZ.get(i + 1).equals(str)) {
            return 0;
        }
        return 2;
    }

    public final boolean LIZLLL(String str, int i) {
        if (str.equals("__container") || i < this.LIZ.size() - 1 || this.LIZ.get(i).equals("**")) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(String str, int i) {
        if (str.equals("__container")) {
            return true;
        }
        if (i >= this.LIZ.size()) {
            return false;
        }
        if (this.LIZ.get(i).equals(str) || this.LIZ.get(i).equals("**") || this.LIZ.get(i).equals("*")) {
            return true;
        }
        return false;
    }

    public final boolean LIZ(String str, int i) {
        boolean z;
        boolean z2;
        if (i >= this.LIZ.size()) {
            return false;
        }
        if (i == this.LIZ.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = this.LIZ.get(i);
        if (!str2.equals("**")) {
            if (!str2.equals(str) && !str2.equals("*")) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z) {
                if (i != this.LIZ.size() - 2) {
                    return false;
                }
                if (!this.LIZ.get(r1.size() - 1).equals("**")) {
                    return false;
                }
            }
            if (!z2) {
                return false;
            }
            return true;
        }
        if (z) {
            return true;
        }
        if (this.LIZ.get(i + 1).equals(str)) {
            if (i != this.LIZ.size() - 2) {
                if (i != this.LIZ.size() - 3) {
                    return false;
                }
                if (!this.LIZ.get(r1.size() - 1).equals("**")) {
                    return false;
                }
            }
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.LIZ.size() - 1) {
            return false;
        }
        return this.LIZ.get(i2).equals(str);
    }
}
