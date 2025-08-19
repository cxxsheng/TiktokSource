package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19651511nq {

    @SerializedName("enable_lynx_preload_room_idle")
    public final int LIZ;

    @SerializedName("enable_lynx_preload")
    public final int LIZIZ;

    @SerializedName("lynx_preload_list")
    public final List<String> LIZJ;

    @SerializedName("game_promote_tools_update_data_min_version")
    public final long LIZLLL;

    @SerializedName("lynx_lazy_render_list")
    public final List<String> LJ;

    @SerializedName("opt_lynx_init_params")
    public final int LJFF;

    @SerializedName("lynx_cache_in_context")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19651511nq)) {
            return false;
        }
        C19651511nq c19651511nq = (C19651511nq) obj;
        return this.LIZ == c19651511nq.LIZ && this.LIZIZ == c19651511nq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19651511nq.LIZJ) && this.LIZLLL == c19651511nq.LIZLLL && Intrinsics.areEqual(this.LJ, c19651511nq.LJ) && this.LJFF == c19651511nq.LJFF && this.LJI == c19651511nq.LJI;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZLLL;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list2 = this.LJ;
        return ((((i2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailLynxPreloadConfig(enableLynxPreloadWhenLiveRoomIdle=");
        sb.append(this.LIZ);
        sb.append(", enableLynxPreload=");
        sb.append(this.LIZIZ);
        sb.append(", lynxPreloadList=");
        sb.append(this.LIZJ);
        sb.append(", minLynxGeckoResVersion=");
        sb.append(this.LIZLLL);
        sb.append(", lynxLazyRenderList=");
        sb.append(this.LJ);
        sb.append(", optLynxInitParams=");
        sb.append(this.LJFF);
        sb.append(", lynxCacheInContext=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public C19651511nq() {
        this(0, 0, null, 0L, null, 1, 0);
    }

    public C19651511nq(int i, int i2, List<String> list, long j, List<String> list2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = list2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
