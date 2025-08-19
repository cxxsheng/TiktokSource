package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C384701Us {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("show_duration")
    public final Integer LIZIZ;

    @SerializedName("timer_enable")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384701Us)) {
            return false;
        }
        C384701Us c384701Us = (C384701Us) obj;
        return Intrinsics.areEqual(this.LIZ, c384701Us.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384701Us.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384701Us.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCooperationPartnerExplainCardConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", timerEnable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C384701Us() {
        this(Boolean.TRUE, null, Boolean.FALSE);
    }

    public C384701Us(Boolean bool, Integer num, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = bool2;
    }
}
