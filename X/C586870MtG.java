package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586870MtG {

    @SerializedName("preload_enable")
    public final boolean LIZ;

    @SerializedName("preload_cache_size")
    public final long LIZIZ;

    @SerializedName("preload_count")
    public final int LIZJ;

    @SerializedName("scroll_cancel_preload")
    public final boolean LIZLLL;

    @SerializedName("just_video_card_playing")
    public final boolean LJ;

    @SerializedName("mall_video_preload_config")
    public final ArrayList<Integer> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586870MtG)) {
            return false;
        }
        C586870MtG c586870MtG = (C586870MtG) obj;
        return this.LIZ == c586870MtG.LIZ && this.LIZIZ == c586870MtG.LIZIZ && this.LIZJ == c586870MtG.LIZJ && this.LIZLLL == c586870MtG.LIZLLL && this.LJ == c586870MtG.LJ && Intrinsics.areEqual(this.LJFF, c586870MtG.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((((((((i * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        ArrayList<Integer> arrayList = this.LJFF;
        return i2 + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallVideoPreloadConfig(preloadEnable=");
        sb.append(this.LIZ);
        sb.append(", preloadCacheSize=");
        sb.append(this.LIZIZ);
        sb.append(", preloadCount=");
        sb.append(this.LIZJ);
        sb.append(", scrollCancelPreload=");
        sb.append(this.LIZLLL);
        sb.append(", justVideoCardPlaying=");
        sb.append(this.LJ);
        sb.append(", mallVideoPreloadConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<Integer> LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C586870MtG() {
        this(false, 0L, 0, false, false, CollectionsKt__CollectionsKt.arrayListOf(51044));
    }

    public C586870MtG(boolean z, long j, int i, boolean z2, boolean z3, ArrayList<Integer> arrayList) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = arrayList;
    }
}
