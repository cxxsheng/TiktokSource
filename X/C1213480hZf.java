package X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213480hZf implements C0Z8Q {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final HashSet<Integer> LJ;
    public final Integer LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final List<C1G9V> LJIIIZ;
    public final List<C1G9V> LJIIJ;
    public final HashMap<String, Object> LJIIJJI;

    public C1213480hZf(int i, long j, int i2, int i3, HashSet<Integer> cardBindTypeSet, Integer num, String cardNames, int i4, int i5, List<C1G9V> bindCostRecordDataList, List<C1G9V> createCostRecordDataList, HashMap<String, Object> extraForFluencyMonitor) {
        Intrinsics.checkNotNullParameter(cardBindTypeSet, "cardBindTypeSet");
        Intrinsics.checkNotNullParameter(cardNames, "cardNames");
        Intrinsics.checkNotNullParameter(bindCostRecordDataList, "bindCostRecordDataList");
        Intrinsics.checkNotNullParameter(createCostRecordDataList, "createCostRecordDataList");
        Intrinsics.checkNotNullParameter(extraForFluencyMonitor, "extraForFluencyMonitor");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = cardBindTypeSet;
        this.LJFF = num;
        this.LJI = cardNames;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = bindCostRecordDataList;
        this.LJIIJ = createCostRecordDataList;
        this.LJIIJJI = extraForFluencyMonitor;
    }
}
