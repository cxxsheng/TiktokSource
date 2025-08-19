package com.bytedance.android.ec.hybrid.list.util;

import X.C587150Mti;
import X.C588390Mvi;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECFMPLynxLoadResult {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public final C587150Mti LJI;
    public final C587150Mti LJII;
    public List<Long> LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<C588390Mvi> LJIIJ;

    public final boolean isFromCache() {
        return Intrinsics.areEqual(this.LIZ, "cache");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flag:");
        sb.append(this.LIZ);
        sb.append("\ntotalLynxCardCount:");
        sb.append(this.LIZIZ);
        sb.append("\nsuccessLynxCardCount:");
        sb.append(this.LIZJ);
        sb.append("\nfailLynxCardCount:");
        sb.append(this.LIZLLL);
        sb.append("\nabnormalCardLoadResult:");
        sb.append(this.LJIIJ);
        return StringBuilderCache.release(sb);
    }

    public ECFMPLynxLoadResult(String flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.LIZ = flag;
        this.LJI = new C587150Mti(0);
        this.LJII = new C587150Mti(0);
        this.LJIIJ = new ArrayList();
    }

    public static void LIZ(C587150Mti c587150Mti, C587150Mti c587150Mti2) {
        c587150Mti.LIZLLL += c587150Mti2.LIZLLL;
        c587150Mti.LIZ += c587150Mti2.LIZ;
        c587150Mti.LIZJ += c587150Mti2.LIZJ;
        c587150Mti.LIZIZ += c587150Mti2.LIZIZ;
    }
}
