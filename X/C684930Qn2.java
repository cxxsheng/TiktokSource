package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684930Qn2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("shoot_way_white_list")
    public final List<String> LIZIZ;

    @SerializedName("component_black_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C684930Qn2)) {
            return false;
        }
        C684930Qn2 c684930Qn2 = (C684930Qn2) obj;
        return this.LIZ == c684930Qn2.LIZ && Intrinsics.areEqual(this.LIZIZ, c684930Qn2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c684930Qn2.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentDelayLoadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", shootWayWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", componentBlackList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C684930Qn2() {
        this(false, null, null);
    }

    public C684930Qn2(boolean z, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
