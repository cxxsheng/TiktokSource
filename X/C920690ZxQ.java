package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920690ZxQ {
    public final int LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final String LJIIIIZZ;
    public final Function1<Integer, Unit> LJIIIZ;
    public final Function1<Long, Unit> LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C920690ZxQ) {
            return CheckNpe.checkEqual(((C920690ZxQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewCommonMobWidget$GapConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C920690ZxQ(int i, long j, String positionFeature, String endTimeFeature, int i2, int i3, String lastRoomFeature, List<String> recentRoomList, String shrinkTotalCountFeature, Function1<? super Integer, Unit> updateMaxLivePosition, Function1<? super Long, Unit> updatemaxLiveEndTime) {
        Intrinsics.checkNotNullParameter(positionFeature, "positionFeature");
        Intrinsics.checkNotNullParameter(endTimeFeature, "endTimeFeature");
        Intrinsics.checkNotNullParameter(lastRoomFeature, "lastRoomFeature");
        Intrinsics.checkNotNullParameter(recentRoomList, "recentRoomList");
        Intrinsics.checkNotNullParameter(shrinkTotalCountFeature, "shrinkTotalCountFeature");
        Intrinsics.checkNotNullParameter(updateMaxLivePosition, "updateMaxLivePosition");
        Intrinsics.checkNotNullParameter(updatemaxLiveEndTime, "updatemaxLiveEndTime");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = positionFeature;
        this.LIZLLL = endTimeFeature;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = lastRoomFeature;
        this.LJII = recentRoomList;
        this.LJIIIIZZ = shrinkTotalCountFeature;
        this.LJIIIZ = updateMaxLivePosition;
        this.LJIIJ = updatemaxLiveEndTime;
    }
}
