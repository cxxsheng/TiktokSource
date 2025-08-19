package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408000FsR {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("forbid_list")
    public final List<String> LIZIZ;

    @SerializedName("search_goods_detail_show_mob_opt_scene")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408000FsR)) {
            return false;
        }
        C408000FsR c408000FsR = (C408000FsR) obj;
        return this.LIZ == c408000FsR.LIZ && Intrinsics.areEqual(this.LIZIZ, c408000FsR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408000FsR.LIZJ);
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
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", forbidList=");
        sb.append(this.LIZIZ);
        sb.append(", optScene=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C408000FsR() {
        this(true, new ArrayList(), CollectionsKt__CollectionsKt.mutableListOf("goods_detail"));
    }

    public C408000FsR(boolean z, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
