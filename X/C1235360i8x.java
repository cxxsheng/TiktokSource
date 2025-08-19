package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* renamed from: X.0i8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235360i8x extends C1235430i94 {
    public C1235360i8x LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final C02G4 LJIILJJIL;
    public C02G4 LJIILL;
    public final C1235750i9a LJIILLIIL;
    public final long LJIIZILJ;
    public final long LJIJ;
    public final boolean LJIJI;
    public transient C1235380i8z LJIJJ;
    public C1235330i8u LJIJJLI;
    public int LJIL;
    public Future<List<String>> LJJ;
    public final String LJJI;

    public C1235360i8x() {
        throw null;
    }

    public final List<C1235330i8u> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        C1235330i8u c1235330i8u = this.LJIJJLI;
        if (c1235330i8u != null) {
            arrayList.add(c1235330i8u);
        }
        List list = (List) this.LJIIL.getValue();
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final List<String> LIZJ() {
        ArrayList arrayList = new ArrayList();
        C1235330i8u c1235330i8u = this.LJIJJLI;
        if (c1235330i8u != null) {
            arrayList.add(c1235330i8u.LIZJ());
        }
        Iterator it = ((List) this.LJIILIIL.getValue()).iterator();
        while (it.hasNext()) {
            arrayList.add(((C1235330i8u) it.next()).LIZJ());
        }
        return arrayList;
    }

    public final Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1235330i8u c1235330i8u = this.LJIJJLI;
        if (c1235330i8u != null) {
            Iterator<T> it = c1235330i8u.LIZIZ().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!linkedHashMap.containsKey(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Iterator it2 = ((List) this.LJIILIIL.getValue()).iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = ((C1235330i8u) it2.next()).LIZIZ().entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                if (!linkedHashMap.containsKey(entry2.getKey())) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1235360i8x(C02G4 c02g4, C1235750i9a c1235750i9a, long j, boolean z, C1235360i8x c1235360i8x, String str, C1235750i9a c1235750i9a2, C1235470i98 c1235470i98, C1235460i97 c1235460i97, String str2, int i) {
        C1235450i96 c1235450i96;
        C02G4 c02g42;
        String str3 = str2;
        C1235460i97 c1235460i972 = c1235460i97;
        C1235750i9a c1235750i9a3 = c1235750i9a2;
        C1235360i8x c1235360i8x2 = c1235360i8x;
        String str4 = str;
        long j2 = j;
        boolean z2 = z;
        C1235750i9a c1235750i9a4 = c1235750i9a;
        C02G4 c02g43 = (i & 1) != 0 ? null : c02g4;
        c1235750i9a4 = (i & 4) != 0 ? null : c1235750i9a4;
        j2 = (i & 8) != 0 ? -1L : j2;
        long j3 = (i & 16) == 0 ? 0L : -1L;
        z2 = (i & 32) != 0 ? false : z2;
        c1235360i8x2 = (i & 128) != 0 ? null : c1235360i8x2;
        str4 = (i & 512) != 0 ? "internal" : str4;
        if ((i & 1024) != 0) {
            c1235450i96 = C1235370i8y.LIZ;
        } else {
            c1235450i96 = null;
        }
        c1235750i9a3 = (i & 2048) != 0 ? null : c1235750i9a3;
        c1235460i972 = (i & 8192) != 0 ? C1235370i8y.LIZIZ : c1235460i972;
        str3 = (i & 131072) != 0 ? "main" : str3;
        if (c02g43 != null) {
            c02g42 = c02g43;
        } else {
            c02g42 = null;
        }
        super(c02g42, c1235360i8x2, str4, 0L, c1235450i96, c1235750i9a3, c1235460i972, c1235470i98);
        this.LJIILJJIL = c02g43;
        this.LJIILL = null;
        this.LJIILLIIL = c1235750i9a4;
        this.LJIIZILJ = j2;
        this.LJIJ = j3;
        this.LJIJI = z2;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = 0;
        this.LJJ = null;
        this.LJJI = str3;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(c1235360i8x2, 70));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 71));
    }
}
