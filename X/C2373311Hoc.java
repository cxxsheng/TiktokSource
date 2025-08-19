package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.TreeMap;

/* renamed from: X.1Hoc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373311Hoc {
    public final C2373171HoO LIZ;
    public C2373081HoF LIZIZ;
    public byte[] LIZJ;
    public int LIZLLL;
    public TreeMap<C2373111HoI, Integer> LJ;

    public final void LIZIZ() {
        if (this.LIZIZ == null) {
            C2373171HoO c2373171HoO = this.LIZ;
            c2373171HoO.LIZ();
            this.LIZIZ = c2373171HoO.LIZLLL;
        }
    }

    public C2373311Hoc(C2373171HoO c2373171HoO) {
        this.LIZ = c2373171HoO;
    }

    public static void LIZ(C2373111HoI c2373111HoI, int i, int i2, String str, C2373391Hok c2373391Hok) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2374501HqX.LIZJ(i));
        sb.append(": ");
        c2373391Hok.LIZIZ(i2, c2373111HoI.LJIIIIZZ(str, StringBuilderCache.release(sb)));
    }
}
