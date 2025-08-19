package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081707yu {

    @SerializedName("local_time_ms")
    public Long LIZ;

    @SerializedName("user_id")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081707yu)) {
            return false;
        }
        C2081707yu c2081707yu = (C2081707yu) obj;
        return Intrinsics.areEqual(this.LIZ, c2081707yu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2081707yu.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageAppEventBaseParams(timestamp=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2081707yu() {
        this(null, null);
    }

    public C2081707yu(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
