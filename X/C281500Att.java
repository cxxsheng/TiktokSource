package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Att, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281500Att {

    @SerializedName("is_other_channel")
    public final String LIZ;

    @SerializedName("traffic_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C281500Att)) {
            return false;
        }
        C281500Att c281500Att = (C281500Att) obj;
        return Intrinsics.areEqual(this.LIZ, c281500Att.LIZ) && Intrinsics.areEqual(this.LIZIZ, c281500Att.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrafficExtra(isOtherChannel=");
        sb.append(this.LIZ);
        sb.append(", trafficType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C281500Att() {
        this(null, null);
    }

    public C281500Att(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
