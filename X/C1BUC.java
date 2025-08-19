package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BUC {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("refresh_style")
    public final int LIZIZ;

    @SerializedName("refresh_text")
    public final String LIZJ;

    @SerializedName("max_loading_time_ms")
    public final long LIZLLL;

    @SerializedName("min_loading_time_ms")
    public final long LJ;

    @SerializedName("c2_tab_id_list")
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BUC)) {
            return false;
        }
        C1BUC c1buc = (C1BUC) obj;
        return this.LIZ == c1buc.LIZ && this.LIZIZ == c1buc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1buc.LIZJ) && this.LIZLLL == c1buc.LIZLLL && this.LJ == c1buc.LJ && Intrinsics.areEqual(this.LJFF, c1buc.LJFF);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZLLL;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<String> list = this.LJFF;
        return i3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HpTabRefreshStyleConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", refreshStyle=");
        sb.append(this.LIZIZ);
        sb.append(", refreshText=");
        sb.append(this.LIZJ);
        sb.append(", maxLoadingTimeMs=");
        sb.append(this.LIZLLL);
        sb.append(", minLoadingTimeMs=");
        sb.append(this.LJ);
        sb.append(", c2TabIdList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C1BUC() {
        this(false, 0, "下拉刷新{tab_name}频道", 30000L, 500L, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hangout", "homepage_square"}));
    }

    public C1BUC(boolean z, int i, String str, long j, long j2, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = list;
    }
}
