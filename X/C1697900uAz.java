package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697900uAz {
    public C1695010u6K LIZ;

    public final Aweme LIZ() {
        SeriesFlowVM seriesFlowVM;
        C1695010u6K c1695010u6K = this.LIZ;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null) {
            return seriesFlowVM.K;
        }
        return null;
    }

    public C1697900uAz(C1695010u6K c1695010u6K) {
        this.LIZ = c1695010u6K;
    }

    public final boolean LIZIZ(Aweme model) {
        SeriesFlowVM seriesFlowVM;
        Intrinsics.checkNotNullParameter(model, "model");
        C1695010u6K c1695010u6K = this.LIZ;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null) {
            return seriesFlowVM.Ml1(model);
        }
        return false;
    }

    public final Aweme LIZJ(Aweme model) {
        Aweme awemeLIZIZ;
        long jLongValue;
        SeriesFlowVM seriesFlowVM;
        Integer numGl1;
        SeriesFlowVM seriesFlowVM2;
        List<Aweme> listNl1;
        C1695010u6K c1695010u6K;
        SeriesFlowVM seriesFlowVM3;
        Integer numGl12;
        SeriesFlowVM seriesFlowVM4;
        List<Aweme> listNl12;
        Intrinsics.checkNotNullParameter(model, "model");
        C1695010u6K c1695010u6K2 = this.LIZ;
        if (c1695010u6K2 == null || c1695010u6K2.a == null) {
            return null;
        }
        if (model.isSeriesContinueAdAweme()) {
            awemeLIZIZ = C1697690uAe.LIZIZ(model);
            if (awemeLIZIZ == null) {
                return null;
            }
        } else {
            awemeLIZIZ = model;
        }
        if (awemeLIZIZ.seriesPlayInfo != null) {
            Long lLIZLLL = C1697890uAy.LIZLLL(awemeLIZIZ);
            if (lLIZLLL == null || (c1695010u6K = this.LIZ) == null || (seriesFlowVM3 = c1695010u6K.a) == null || (numGl12 = seriesFlowVM3.Gl1(lLIZLLL.longValue())) == null) {
                return null;
            }
            int iIntValue = numGl12.intValue();
            int iIntValue2 = numGl12.intValue();
            if (iIntValue < 0) {
                iIntValue2 = -iIntValue2;
            }
            C1695010u6K c1695010u6K3 = this.LIZ;
            if (c1695010u6K3 == null || (seriesFlowVM4 = c1695010u6K3.a) == null || (listNl12 = seriesFlowVM4.nl1()) == null) {
                return null;
            }
            return (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl12, iIntValue2);
        }
        Long lLIZIZ = C1697890uAy.LIZIZ(model);
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        C1695010u6K c1695010u6K4 = this.LIZ;
        if (c1695010u6K4 == null || (seriesFlowVM = c1695010u6K4.a) == null || (numGl1 = seriesFlowVM.Gl1(jLongValue)) == null) {
            return null;
        }
        int iIntValue3 = numGl1.intValue() + 1;
        if (iIntValue3 < 0) {
            iIntValue3 = -iIntValue3;
        }
        C1695010u6K c1695010u6K5 = this.LIZ;
        if (c1695010u6K5 == null || (seriesFlowVM2 = c1695010u6K5.a) == null || (listNl1 = seriesFlowVM2.nl1()) == null) {
            return null;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, iIntValue3);
    }

    public final void LIZLLL(Aweme model, long j, long j2, int i, String str, String str2, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZ == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        long jLongValue = 1;
        if (model.isSeriesContinueAdAweme()) {
            Aweme awemeLIZIZ = C1697690uAe.LIZIZ(model);
            if (awemeLIZIZ == null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            Aweme awemeLIZ = C1697690uAe.LIZ(model);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(awemeLIZIZ);
            if (awemeLIZ != null) {
                listMutableListOf.add(awemeLIZ);
            }
            Long lLIZIZ = C1697890uAy.LIZIZ(awemeLIZIZ);
            C1695010u6K c1695010u6K = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K);
            long jLIZ = C1697890uAy.LIZ(awemeLIZIZ);
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            }
            SeriesFlowVM seriesFlowVM = new SeriesFlowVM(listMutableListOf, jLIZ, jLongValue, j, str, str2);
            SeriesFlowVM seriesFlowVM2 = c1695010u6K.a;
            if (seriesFlowVM2 != null) {
                seriesFlowVM2.onCleared();
            }
            c1695010u6K.a = seriesFlowVM;
            C1695010u6K c1695010u6K2 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K2);
            SeriesFlowVM seriesFlowVM3 = c1695010u6K2.a;
            Intrinsics.checkNotNull(seriesFlowVM3);
            seriesFlowVM3.H = true;
            C1695010u6K c1695010u6K3 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K3);
            SeriesFlowVM seriesFlowVM4 = c1695010u6K3.a;
            Intrinsics.checkNotNull(seriesFlowVM4);
            seriesFlowVM4.D = C1697890uAy.LIZJ(awemeLIZIZ);
            C1695010u6K c1695010u6K4 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K4);
            SeriesFlowVM seriesFlowVM5 = c1695010u6K4.a;
            Intrinsics.checkNotNull(seriesFlowVM5);
            seriesFlowVM5.F = j2;
            C1695010u6K c1695010u6K5 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K5);
            SeriesFlowVM seriesFlowVM6 = c1695010u6K5.a;
            Intrinsics.checkNotNull(seriesFlowVM6);
            seriesFlowVM6.G = i;
        } else {
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(model);
            Long lLIZIZ2 = C1697890uAy.LIZIZ(model);
            C1695010u6K c1695010u6K6 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K6);
            long jLIZ2 = C1697890uAy.LIZ(model);
            if (lLIZIZ2 != null) {
                jLongValue = lLIZIZ2.longValue();
            }
            SeriesFlowVM seriesFlowVM7 = new SeriesFlowVM(listMutableListOf2, jLIZ2, jLongValue, j, str, str2);
            SeriesFlowVM seriesFlowVM8 = c1695010u6K6.a;
            if (seriesFlowVM8 != null) {
                seriesFlowVM8.onCleared();
            }
            c1695010u6K6.a = seriesFlowVM7;
            C1695010u6K c1695010u6K7 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K7);
            SeriesFlowVM seriesFlowVM9 = c1695010u6K7.a;
            Intrinsics.checkNotNull(seriesFlowVM9);
            seriesFlowVM9.H = false;
            C1695010u6K c1695010u6K8 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K8);
            SeriesFlowVM seriesFlowVM10 = c1695010u6K8.a;
            Intrinsics.checkNotNull(seriesFlowVM10);
            seriesFlowVM10.D = C1697890uAy.LIZJ(model);
            C1695010u6K c1695010u6K9 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K9);
            SeriesFlowVM seriesFlowVM11 = c1695010u6K9.a;
            Intrinsics.checkNotNull(seriesFlowVM11);
            seriesFlowVM11.F = j2;
            C1695010u6K c1695010u6K10 = this.LIZ;
            Intrinsics.checkNotNull(c1695010u6K10);
            SeriesFlowVM seriesFlowVM12 = c1695010u6K10.a;
            Intrinsics.checkNotNull(seriesFlowVM12);
            seriesFlowVM12.G = i;
        }
        function1.invoke(Boolean.TRUE);
    }
}
