package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C359401Kz {

    @SerializedName("intercept_movie")
    public final int LIZ;

    @SerializedName("intercept_host_url")
    public final List<String> LIZIZ;

    @SerializedName("intercept_order_rule")
    public final List<Object> LIZJ;

    @SerializedName("intercept_live_host_url")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C359401Kz)) {
            return false;
        }
        C359401Kz c359401Kz = (C359401Kz) obj;
        return this.LIZ == c359401Kz.LIZ && Intrinsics.areEqual(this.LIZIZ, c359401Kz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c359401Kz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c359401Kz.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptSettings(interceptMovie=");
        sb.append(this.LIZ);
        sb.append(", interceptHostUrl=");
        sb.append(this.LIZIZ);
        sb.append(", interceptOrderRule=");
        sb.append(this.LIZJ);
        sb.append(", interceptLiveHostUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public C359401Kz() {
        this(1, null, null, null);
    }

    public C359401Kz(int i, List<String> list, List<Object> list2, List<String> list3) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
