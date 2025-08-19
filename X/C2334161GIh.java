package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1GIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334161GIh {
    public transient int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public long LJFF;
    public float LJI;
    public double LJII;
    public String LJIIIIZZ;
    public byte[] LJIIIZ;
    public List<String> LJIIJ = new ArrayList();

    public final void LIZJ() {
        this.LIZLLL = false;
        this.LJ = 0;
        this.LJFF = 0L;
        this.LJI = 0.0f;
        this.LJII = 0.0d;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ.clear();
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int i2 = this.LIZ;
        if (i2 == 0) {
            int iHashCode2 = ((this.LIZIZ.hashCode() * 37) + this.LIZJ) * 37;
            if (this.LIZLLL) {
                i = 1231;
            } else {
                i = 1237;
            }
            int i3 = (((iHashCode2 + i) * 37) + this.LJ) * 37;
            long j = this.LJFF;
            int iFloatToIntBits = ((i3 + ((int) (j ^ (j >>> 32)))) * 37) + Float.floatToIntBits(this.LJI);
            long jDoubleToLongBits = Double.doubleToLongBits(this.LJII);
            int i4 = ((iFloatToIntBits * 37) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 37;
            String str = this.LJIIIIZZ;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i5 = (i4 + iHashCode) * 37;
            byte[] bArr = this.LJIIIZ;
            if (bArr != null) {
                iHashCode3 = Arrays.hashCode(bArr);
            }
            int iHashCode4 = ((i5 + iHashCode3) * 37) + this.LJIIJ.hashCode();
            this.LIZ = iHashCode4;
            return iHashCode4;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KVProto{ key=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", booleanValue=");
        sb.append(this.LIZLLL);
        sb.append(", intValue=");
        sb.append(this.LJ);
        sb.append(", longValue=");
        sb.append(this.LJFF);
        sb.append(", floatValue=");
        sb.append(this.LJI);
        sb.append(", doubleValue=");
        sb.append(this.LJII);
        sb.append(", stringValue=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bytesValue=");
        sb.append(Arrays.toString(this.LJIIIZ));
        sb.append(", stringListValue=");
        sb.append(this.LJIIJ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(Integer num) {
        if (num == null) {
            return null;
        }
        switch (num.intValue()) {
            case 2:
                return "TYPE";
            case 3:
                return "Boolean";
            case 4:
                return "Integer";
            case 5:
                return "Long";
            case 6:
                return "Float";
            case 7:
                return "Double";
            case 8:
                return "String";
            case 9:
                return "Bytes";
            case 10:
                return "StringList";
            default:
                return "UNKNOWN";
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2334161GIh)) {
            return false;
        }
        C2334161GIh c2334161GIh = (C2334161GIh) obj;
        if (LIZ(this.LIZIZ, c2334161GIh.LIZIZ) && LIZ(Integer.valueOf(this.LIZJ), Integer.valueOf(c2334161GIh.LIZJ)) && LIZ(Boolean.valueOf(this.LIZLLL), Boolean.valueOf(c2334161GIh.LIZLLL)) && LIZ(Integer.valueOf(this.LJ), Integer.valueOf(c2334161GIh.LJ)) && LIZ(Long.valueOf(this.LJFF), Long.valueOf(c2334161GIh.LJFF)) && LIZ(Float.valueOf(this.LJI), Float.valueOf(c2334161GIh.LJI)) && LIZ(Double.valueOf(this.LJII), Double.valueOf(c2334161GIh.LJII)) && LIZ(this.LJIIIIZZ, c2334161GIh.LJIIIIZZ) && Arrays.equals(this.LJIIIZ, c2334161GIh.LJIIIZ) && this.LJIIJ.equals(c2334161GIh.LJIIJ)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
