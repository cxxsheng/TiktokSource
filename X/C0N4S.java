package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4S, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4S {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("item_id")
    public final String LIZIZ;

    @SerializedName("seconds")
    public final Double LIZJ;

    @SerializedName("cover")
    public final UrlModel LIZLLL;

    @SerializedName("addr")
    public final VideoUrlModel LJ;

    @SerializedName("addr_h265")
    public final VideoUrlModel LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N4S)) {
            return false;
        }
        C0N4S c0n4s = (C0N4S) obj;
        return Intrinsics.areEqual(this.LIZ, c0n4s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n4s.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c0n4s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0n4s.LIZLLL) && Intrinsics.areEqual(this.LJ, c0n4s.LJ) && Intrinsics.areEqual(this.LJFF, c0n4s.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        VideoUrlModel videoUrlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (videoUrlModel == null ? 0 : videoUrlModel.hashCode())) * 31;
        VideoUrlModel videoUrlModel2 = this.LJFF;
        return iHashCode5 + (videoUrlModel2 != null ? videoUrlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallVideoData(id=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", seconds=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", addr=");
        sb.append(this.LJ);
        sb.append(", addrH265=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoUrlModel LIZ() {
        return this.LJ;
    }

    public final VideoUrlModel LIZIZ() {
        return this.LJFF;
    }

    public final UrlModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0N4S() {
        this(null, null, null, null, null, null);
    }

    public C0N4S(String str, String str2, Double d, UrlModel urlModel, VideoUrlModel videoUrlModel, VideoUrlModel videoUrlModel2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = d;
        this.LIZLLL = urlModel;
        this.LJ = videoUrlModel;
        this.LJFF = videoUrlModel2;
    }
}
