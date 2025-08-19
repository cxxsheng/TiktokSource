package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ets, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383410Ets {

    @SerializedName("user_id")
    public final Long LIZ;

    @SerializedName("mate_fission")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383410Ets)) {
            return false;
        }
        C383410Ets c383410Ets = (C383410Ets) obj;
        return Intrinsics.areEqual(this.LIZ, c383410Ets.LIZ) && Intrinsics.areEqual(this.LIZIZ, c383410Ets.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Payload(userId=");
        sb.append(this.LIZ);
        sb.append(", mateFission=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C383410Ets() {
        this(null, null);
    }

    public C383410Ets(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
