package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367701Oe {

    @SerializedName("data")
    public final Map<String, C19279910Oc> LIZ;

    @SerializedName("log_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367701Oe)) {
            return false;
        }
        C367701Oe c367701Oe = (C367701Oe) obj;
        return Intrinsics.areEqual(this.LIZ, c367701Oe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367701Oe.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfilePayloadStruct(data=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C19279910Oc> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C367701Oe() {
        this(MapsKt__MapsKt.emptyMap(), "");
    }

    public C367701Oe(Map<String, C19279910Oc> data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = str;
    }
}
