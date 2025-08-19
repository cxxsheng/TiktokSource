package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.153t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205010153t {
    public List<String> LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;
    public List<String> LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public C205010153t() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C205010153t) {
            return CheckNpe.checkEqual(((C205010153t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageMemCollectConfig$MemCollectStrategy:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C205010153t(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
        this.LIZJ = arrayList3;
        this.LIZLLL = arrayList4;
        this.LJ = 300L;
        this.LJFF = 1000L;
        this.LJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJII = 2;
        this.LJIIIIZZ = 3;
        this.LJIIIZ = 10;
        this.LJIIJ = 1;
        this.LJIIJJI = 0;
    }
}
