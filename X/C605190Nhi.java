package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605190Nhi {

    @SerializedName("video_cover")
    public final ECUrlModel LIZ;

    @SerializedName("video_play_addr")
    public final ECUrlModel LIZIZ;

    @SerializedName("max_play_duration")
    public final Integer LIZJ;

    @SerializedName("player_icon")
    public final C0A4O LIZLLL;

    @SerializedName("video_type")
    public final Integer LJ;

    @SerializedName("video_id")
    public final String LJFF;

    @SerializedName("need_static_show_player_icon")
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C605190Nhi)) {
            return false;
        }
        C605190Nhi c605190Nhi = (C605190Nhi) obj;
        return Intrinsics.areEqual(this.LIZ, c605190Nhi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c605190Nhi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c605190Nhi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c605190Nhi.LIZLLL) && Intrinsics.areEqual(this.LJ, c605190Nhi.LJ) && Intrinsics.areEqual(this.LJFF, c605190Nhi.LJFF) && this.LJI == c605190Nhi.LJI;
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C0A4O c0a4o = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0a4o == null ? 0 : c0a4o.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LJFF;
        return ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreVideoDto(videoCover=");
        sb.append(this.LIZ);
        sb.append(", videoPlayAddr=");
        sb.append(this.LIZIZ);
        sb.append(", maxPlayDuration=");
        sb.append(this.LIZJ);
        sb.append(", PlayerIcon=");
        sb.append(this.LIZLLL);
        sb.append(", videoType=");
        sb.append(this.LJ);
        sb.append(", videoId=");
        sb.append(this.LJFF);
        sb.append(", showInStatic=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final C0A4O LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final ECUrlModel LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public C605190Nhi() {
        this(null, null, -1, null, null, null, false);
    }

    public C605190Nhi(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Integer num, C0A4O c0a4o, Integer num2, String str, boolean z) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = num;
        this.LIZLLL = c0a4o;
        this.LJ = num2;
        this.LJFF = str;
        this.LJI = z;
    }
}
