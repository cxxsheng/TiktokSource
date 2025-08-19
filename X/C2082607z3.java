package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082607z3 {

    @SerializedName("enable_background_timeout_detect")
    public final Boolean LIZ;

    @SerializedName("leave_room_time_threshold")
    public final Long LIZIZ;

    @SerializedName("enable_scene")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2082607z3)) {
            return false;
        }
        C2082607z3 c2082607z3 = (C2082607z3) obj;
        return Intrinsics.areEqual(this.LIZ, c2082607z3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2082607z3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2082607z3.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundTimeOutConfig(enableBackgroundTimeoutDetect=");
        sb.append(this.LIZ);
        sb.append(", suicideTimeThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", enableScene=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LIZIZ;
    }

    public C2082607z3() {
        this(Boolean.FALSE, 3600000L, CollectionsKt__CollectionsKt.emptyList());
    }

    public C2082607z3(Boolean bool, Long l, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
