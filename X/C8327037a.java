package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8327037a {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("enable_top_tabs")
    public final List<String> LIZIZ;

    @SerializedName("enable_bottom_tabs")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8327037a)) {
            return false;
        }
        C8327037a c8327037a = (C8327037a) obj;
        return Intrinsics.areEqual(this.LIZ, c8327037a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8327037a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c8327037a.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabExpEnableConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableTopTab=");
        sb.append(this.LIZIZ);
        sb.append(", enableBottomTab=");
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

    public C8327037a() {
        this(null, null, null);
    }

    public final boolean LIZJ(String str) {
        List<String> list;
        if (!Intrinsics.areEqual(this.LIZ, Boolean.TRUE) || str == null) {
            return false;
        }
        C1BXN c1bxn = C1BXN.LIZIZ;
        if (c1bxn.L7(str)) {
            List<String> list2 = this.LIZJ;
            if (list2 == null || !list2.contains(str)) {
                return false;
            }
        } else if (!c1bxn.f8(str) || (list = this.LIZIZ) == null || !list.contains(str)) {
            return false;
        }
        return true;
    }

    public C8327037a(Boolean bool, List<String> list, List<String> list2) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
