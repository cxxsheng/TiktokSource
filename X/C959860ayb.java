package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959860ayb {

    @SerializedName("new_time")
    public final Integer LIZ;

    @SerializedName("playlet_ad_token")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959860ayb)) {
            return false;
        }
        C959860ayb c959860ayb = (C959860ayb) obj;
        return Intrinsics.areEqual(this.LIZ, c959860ayb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959860ayb.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public C959860ayb() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CircleItem(newTime=");
        sb.append(this.LIZ);
        sb.append(", playletAdToken=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959860ayb(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
