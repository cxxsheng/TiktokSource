package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Hsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2375981Hsv {
    public int LIZ;
    public Map LIZIZ;

    public AbstractC2375981Hsv() {
    }

    public void LIZ(int i) {
    }

    public final void LIZIZ(int i) throws XMPException {
        int i2 = (~LJFF()) & i;
        if (i2 == 0) {
            LIZ(i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The option bit(s) 0x");
        sb.append(Integer.toHexString(i2));
        sb.append(" are invalid!");
        throw new XMPException(StringBuilderCache.release(sb), 103);
    }

    public abstract String LIZJ(int i);

    public final boolean LIZLLL(int i) {
        return (i & this.LIZ) != 0;
    }

    public abstract int LJFF();

    public final void LJI(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.LIZ;
        } else {
            i2 = (~i) & this.LIZ;
        }
        this.LIZ = i2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Integer.toHexString(this.LIZ));
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ;
    }

    public final void LJ() {
        if (this.LIZ != 0) {
            StringBuffer stringBuffer = new StringBuffer();
            int i = this.LIZ;
            while (i != 0) {
                int i2 = (i - 1) & i;
                int i3 = i ^ i2;
                if (this.LIZIZ == null) {
                    this.LIZIZ = new HashMap();
                }
                Map map = this.LIZIZ;
                Integer num = new Integer(i3);
                HashMap map2 = (HashMap) map;
                String strLIZJ = (String) map2.get(num);
                if (strLIZJ == null) {
                    strLIZJ = LIZJ(i3);
                    if (strLIZJ != null) {
                        map2.put(num, strLIZJ);
                    } else {
                        strLIZJ = "<option name not defined>";
                    }
                }
                stringBuffer.append(strLIZJ);
                if (i2 != 0) {
                    stringBuffer.append(" | ");
                    i = i2;
                } else {
                    return;
                }
            }
        }
    }

    public AbstractC2375981Hsv(int i) throws XMPException {
        LIZIZ(i);
        LIZIZ(i);
        this.LIZ = i;
    }

    public final boolean equals(Object obj) {
        if (this.LIZ == ((AbstractC2375981Hsv) obj).LIZ) {
            return true;
        }
        return false;
    }
}
