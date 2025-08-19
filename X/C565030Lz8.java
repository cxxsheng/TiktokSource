package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Lz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565030Lz8 {

    @SerializedName("filter_type")
    public final int LIZ;

    @SerializedName("duration")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C565030Lz8) {
            return CheckNpe.checkEqual(((C565030Lz8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterParams:%s,%s", LIZ());
    }

    public C565030Lz8() {
        this(FilterType.ITEM_DURATION.getValue(), 0L);
    }

    public C565030Lz8(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
