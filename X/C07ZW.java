package X;

import com.bytedance.android.live.broadcast.datalayer.RoomStats;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZW {
    public final C07ZV LIZ;
    public final List<RoomStats> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07ZW)) {
            return false;
        }
        C07ZW c07zw = (C07ZW) obj;
        return Intrinsics.areEqual(this.LIZ, c07zw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c07zw.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<RoomStats> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorAreaData(titleData=");
        sb.append(this.LIZ);
        sb.append(", indicatorData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07ZW(C07ZV titleData, List<RoomStats> list) {
        Intrinsics.checkNotNullParameter(titleData, "titleData");
        this.LIZ = titleData;
        this.LIZIZ = list;
    }
}
