package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289281EcN {
    public int LIZ;
    public int LIZIZ;
    public Object LIZJ;
    public int LIZLLL;

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        str = "??";
                    } else {
                        str = "mv";
                    }
                } else {
                    str = "up";
                }
            } else {
                str = "rm";
            }
        } else {
            str = "add";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.LIZIZ);
        sb.append("c:");
        sb.append(this.LIZLLL);
        sb.append(",p:");
        sb.append(this.LIZJ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2289281EcN.class != obj.getClass()) {
            return false;
        }
        C2289281EcN c2289281EcN = (C2289281EcN) obj;
        int i = this.LIZ;
        if (i != c2289281EcN.LIZ) {
            return false;
        }
        if (i == 8 && Math.abs(this.LIZLLL - this.LIZIZ) == 1 && this.LIZLLL == c2289281EcN.LIZIZ && this.LIZIZ == c2289281EcN.LIZLLL) {
            return true;
        }
        if (this.LIZLLL != c2289281EcN.LIZLLL || this.LIZIZ != c2289281EcN.LIZIZ) {
            return false;
        }
        Object obj2 = this.LIZJ;
        if (obj2 != null) {
            if (!obj2.equals(c2289281EcN.LIZJ)) {
                return false;
            }
        } else if (c2289281EcN.LIZJ != null) {
            return false;
        }
        return true;
    }

    public C2289281EcN(int i, int i2, int i3, Object obj) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
        this.LIZJ = obj;
    }
}
