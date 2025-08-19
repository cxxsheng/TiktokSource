package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.02l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C722302l8 {
    public boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final C722502lA LIZLLL;
    public final List<String> LJ;

    public C722302l8() {
        this(0, null, null, 15);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[code = ");
        sb.append(this.LIZIZ);
        sb.append(", msg = ");
        sb.append(this.LIZJ);
        sb.append(", strategyNames = ");
        sb.append(this.LJ);
        sb.append(", performance = ");
        sb.append(this.LIZLLL);
        sb.append(", useFFF = ");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C722302l8(int i, String str, List list, int i2) {
        C722502lA c722502lA;
        i = (i2 & 1) != 0 ? -1 : i;
        str = (i2 & 2) != 0 ? null : str;
        if ((i2 & 4) != 0) {
            c722502lA = new C722502lA(0);
        } else {
            c722502lA = null;
        }
        list = (i2 & 8) != 0 ? null : list;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = c722502lA;
        this.LJ = list;
    }
}
