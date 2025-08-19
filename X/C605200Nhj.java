package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605200Nhj {

    @SerializedName("video_cover")
    public final ECUrlModel LIZ;

    @SerializedName("video_play_addr")
    public final ECUrlModel LIZIZ;

    @SerializedName("max_play_duration")
    public final Integer LIZJ;

    @SerializedName("player_icon")
    public final C0A4N LIZLLL;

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
        if (!(obj instanceof C605200Nhj)) {
            return false;
        }
        C605200Nhj c605200Nhj = (C605200Nhj) obj;
        return Intrinsics.areEqual(this.LIZ, c605200Nhj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c605200Nhj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c605200Nhj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c605200Nhj.LIZLLL) && Intrinsics.areEqual(this.LJ, c605200Nhj.LJ) && Intrinsics.areEqual(this.LJFF, c605200Nhj.LJFF) && this.LJI == c605200Nhj.LJI;
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C0A4N c0a4n = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0a4n == null ? 0 : c0a4n.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LJFF;
        return ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowVideoDto(videoCover=");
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

    public final String LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public C605200Nhj() {
        this(null, null, -1, null, null, null, false);
    }

    public C605200Nhj(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Integer num, C0A4N c0a4n, Integer num2, String str, boolean z) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = num;
        this.LIZLLL = c0a4n;
        this.LJ = num2;
        this.LJFF = str;
        this.LJI = z;
    }
}
