package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611330Nrc {

    @SerializedName("video_play_addr")
    public final ECUrlModel LIZ;

    @SerializedName("video_cover")
    public final ECUrlModel LIZIZ;

    @SerializedName("video_duration")
    public final Long LIZJ;

    @SerializedName("content_title")
    public final String LIZLLL;

    @SerializedName("cutting_ratio")
    public final Double LJ;

    @SerializedName("max_play_duration")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611330Nrc)) {
            return false;
        }
        C611330Nrc c611330Nrc = (C611330Nrc) obj;
        return Intrinsics.areEqual(this.LIZ, c611330Nrc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611330Nrc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c611330Nrc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c611330Nrc.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c611330Nrc.LJ) && Intrinsics.areEqual(this.LJFF, c611330Nrc.LJFF);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.LJ;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Long l2 = this.LJFF;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfoDTO(url=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", desc=");
        sb.append(this.LIZLLL);
        sb.append(", cuttingRatio=");
        sb.append(this.LJ);
        sb.append(", maxPlayDurationMs=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZIZ;
    }

    public final Double LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public final Long LJ() {
        return this.LJFF;
    }

    public final ECUrlModel LJFF() {
        return this.LIZ;
    }

    public C611330Nrc(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, Long l, String str, Double d, Long l2) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = l;
        this.LIZLLL = str;
        this.LJ = d;
        this.LJFF = l2;
    }
}
