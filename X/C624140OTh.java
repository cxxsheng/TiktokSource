package X;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624140OTh {

    @SerializedName("absolute_position")
    public final Integer LIZ;

    @SerializedName("region")
    public final DynamicRegion LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C624140OTh)) {
            return false;
        }
        C624140OTh c624140OTh = (C624140OTh) obj;
        return Intrinsics.areEqual(this.LIZ, c624140OTh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c624140OTh.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        DynamicRegion dynamicRegion = this.LIZIZ;
        return iHashCode + (dynamicRegion != null ? dynamicRegion.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicSlot(absolutePosition=");
        sb.append(this.LIZ);
        sb.append(", region=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final DynamicRegion LIZIZ() {
        return this.LIZIZ;
    }

    public C624140OTh() {
        this(null, null);
    }

    public C624140OTh(Integer num, DynamicRegion dynamicRegion) {
        this.LIZ = num;
        this.LIZIZ = dynamicRegion;
    }
}
