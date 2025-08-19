package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.mob.TrackParamsSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908512oC {

    @SerializedName("currentVal")
    public final Object LIZ;

    @SerializedName("currentSource")
    public final TrackParamsSource LIZIZ;

    @SerializedName("preValue")
    public final Object LIZJ;

    @SerializedName("preSource")
    public final TrackParamsSource LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19908512oC)) {
            return false;
        }
        C19908512oC c19908512oC = (C19908512oC) obj;
        return Intrinsics.areEqual(this.LIZ, c19908512oC.LIZ) && this.LIZIZ == c19908512oC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19908512oC.LIZJ) && this.LIZLLL == c19908512oC.LIZLLL;
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        TrackParamsSource trackParamsSource = this.LIZIZ;
        int iHashCode2 = (iHashCode + (trackParamsSource == null ? 0 : trackParamsSource.hashCode())) * 31;
        Object obj2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        TrackParamsSource trackParamsSource2 = this.LIZLLL;
        return iHashCode3 + (trackParamsSource2 != null ? trackParamsSource2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WriteActionRecord(currentVal=");
        sb.append(this.LIZ);
        sb.append(", currentSource=");
        sb.append(this.LIZIZ);
        sb.append(", preValue=");
        sb.append(this.LIZJ);
        sb.append(", preSource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZ;
    }

    public final Object LIZIZ() {
        return this.LIZJ;
    }

    public C19908512oC() {
        this(null, null, null, null);
    }

    public C19908512oC(Object obj, TrackParamsSource trackParamsSource, Object obj2, TrackParamsSource trackParamsSource2) {
        this.LIZ = obj;
        this.LIZIZ = trackParamsSource;
        this.LIZJ = obj2;
        this.LIZLLL = trackParamsSource2;
    }
}
