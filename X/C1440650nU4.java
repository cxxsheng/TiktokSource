package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0nU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440650nU4 {
    public final List<C2376871HuM> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        return LJ();
    }

    public C1440650nU4() {
        this.LIZ = new ArrayList();
        this.LIZJ = "UTF-8";
        this.LIZIZ = null;
    }

    public final String LJ() {
        if (((ArrayList) this.LIZ).isEmpty()) {
            return this.LIZIZ;
        }
        String strLIZIZ = C603502Gw.LIZIZ(this.LIZ, this.LIZJ);
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            if (this.LIZIZ.indexOf(63) >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("&");
                sb.append(strLIZIZ);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ);
            sb2.append("?");
            sb2.append(strLIZIZ);
            return StringBuilderCache.release(sb2);
        }
        return strLIZIZ;
    }

    public C1440650nU4(String str) {
        this.LIZ = new ArrayList();
        this.LIZJ = "UTF-8";
        this.LIZIZ = str;
    }

    public final void LIZLLL(String str, String str2) {
        ((ArrayList) this.LIZ).add(new C2376871HuM(str, str2));
    }

    public final void LIZ(String str, double d) {
        ((ArrayList) this.LIZ).add(new C2376871HuM(str, String.valueOf(d)));
    }

    public final void LIZIZ(String str, int i) {
        ((ArrayList) this.LIZ).add(new C2376871HuM(str, String.valueOf(i)));
    }

    public final void LIZJ(String str, long j) {
        ((ArrayList) this.LIZ).add(new C2376871HuM(str, String.valueOf(j)));
    }
}
