package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201400hGB {

    @SerializedName("gid")
    public final String LIZ;

    @SerializedName("media_type")
    public final String LIZIZ;

    @SerializedName("video_timestamp")
    public final Integer LIZJ;

    @SerializedName("video_cover")
    public final UrlModel LIZLLL;

    @SerializedName("image_url")
    public final UrlModel LJ;

    @SerializedName("pause_index")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1201400hGB)) {
            return false;
        }
        C1201400hGB c1201400hGB = (C1201400hGB) obj;
        return Intrinsics.areEqual(this.LIZ, c1201400hGB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1201400hGB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1201400hGB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1201400hGB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1201400hGB.LJ) && Intrinsics.areEqual(this.LJFF, c1201400hGB.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPauseFeedInfo(gid=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(", videoTimestamp=");
        sb.append(this.LIZJ);
        sb.append(", videoCoverInfo=");
        sb.append(this.LIZLLL);
        sb.append(", imageUrl=");
        sb.append(this.LJ);
        sb.append(", pauseIndex=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1201400hGB() {
        this(null, null, null, null, null, null);
    }

    public C1201400hGB(String str, String str2, Integer num, UrlModel urlModel, UrlModel urlModel2, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = urlModel;
        this.LJ = urlModel2;
        this.LJFF = num2;
    }
}
