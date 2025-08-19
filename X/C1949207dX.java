package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1949207dX {

    @SerializedName("game_id")
    public final Long LIZ;

    @SerializedName("show_duration")
    public final Long LIZIZ;

    @SerializedName("show_time")
    public final Long LIZJ;

    @SerializedName("guide_text")
    public final String LIZLLL;

    @SerializedName("support_live_mode")
    public final List<Integer> LJ;

    @SerializedName("support_live_entrance")
    public final long LJFF;

    @SerializedName("guide_type")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1949207dX)) {
            return false;
        }
        C1949207dX c1949207dX = (C1949207dX) obj;
        return Intrinsics.areEqual(this.LIZ, c1949207dX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1949207dX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1949207dX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1949207dX.LIZLLL) && Intrinsics.areEqual(this.LJ, c1949207dX.LJ) && this.LJFF == c1949207dX.LJFF && this.LJI == c1949207dX.LJI;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (l3 != null ? l3.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        return ((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameGuideExtra(gameId=");
        sb.append(this.LIZ);
        sb.append(", showDuration=");
        sb.append(this.LIZIZ);
        sb.append(", showTime=");
        sb.append(this.LIZJ);
        sb.append(", guideText=");
        sb.append(this.LIZLLL);
        sb.append(", supportLiveMode=");
        sb.append(this.LJ);
        sb.append(", supportLiveEntrance=");
        sb.append(this.LJFF);
        sb.append(", guideType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final Long LIZLLL() {
        return this.LIZIZ;
    }

    public final Long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LJFF;
    }

    public final List<Integer> LJI() {
        return this.LJ;
    }

    public C1949207dX(Long l, Long l2, Long l3, String guideText, List<Integer> supportLiveMode, long j, int i) {
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        Intrinsics.checkNotNullParameter(supportLiveMode, "supportLiveMode");
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = guideText;
        this.LJ = supportLiveMode;
        this.LJFF = j;
        this.LJI = i;
    }
}
