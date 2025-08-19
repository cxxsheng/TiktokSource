package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368101Oi {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("amount")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368101Oi)) {
            return false;
        }
        C368101Oi c368101Oi = (C368101Oi) obj;
        return Intrinsics.areEqual(this.LIZ, c368101Oi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368101Oi.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardTaskStruct(tag=");
        sb.append(this.LIZ);
        sb.append(", amount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C368101Oi() {
        this(null, 0);
    }

    public C368101Oi(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
