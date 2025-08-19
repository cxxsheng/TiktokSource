package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.02l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C722102l6 {
    public boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public List<String> LJFF;
    public final C722502lA LJI;
    public Map<String, ? extends Object> LJII;
    public final Throwable LJIIIIZZ;
    public final ArrayList<C722402l9> LJIIIZ;
    public final List<? extends Object> LJIIJ;
    public boolean LJIIJJI;

    public C722102l6() {
        this(0, null, null, null, null, null, null, null, 1023);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[code = ");
        sb.append(this.LIZLLL);
        sb.append(", msg = ");
        sb.append(this.LJ);
        sb.append(", error = ");
        sb.append(this.LJIIIIZZ);
        sb.append(", strategyNames=");
        sb.append(this.LJFF);
        sb.append(", result = ");
        sb.append(this.LJIIIZ);
        sb.append(", ");
        sb.append("fffRuleResults=");
        sb.append(this.LJIIJ);
        sb.append(" params = ");
        Map<String, ? extends Object> map = this.LJII;
        if (map != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", performance = ");
        sb.append(this.LJI);
        sb.append(", ");
        sb.append("useFFF = ");
        sb.append(this.LIZ);
        sb.append(", useRuleFFF = ");
        sb.append(this.LIZIZ);
        sb.append(" useHardCode = ");
        sb.append(this.LJIIJJI);
        sb.append("] ");
        return StringBuilderCache.release(sb);
    }

    public C722102l6(int i, String str, List list, C722502lA c722502lA, Map map, Throwable th, ArrayList arrayList, List list2, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        str = (i2 & 2) != 0 ? null : str;
        list = (i2 & 8) != 0 ? new ArrayList() : list;
        c722502lA = (i2 & 16) != 0 ? new C722502lA(0) : c722502lA;
        map = (i2 & 32) != 0 ? null : map;
        th = (i2 & 64) != 0 ? null : th;
        arrayList = (i2 & 128) != 0 ? new ArrayList() : arrayList;
        list2 = (i2 & 256) != 0 ? new ArrayList() : list2;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = list;
        this.LJI = c722502lA;
        this.LJII = map;
        this.LJIIIIZZ = th;
        this.LJIIIZ = arrayList;
        this.LJIIJ = list2;
        this.LJIIJJI = false;
        this.LIZJ = "";
    }
}
