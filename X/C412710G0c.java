package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412710G0c {

    @SerializedName("action_type")
    public final int LIZ;

    @SerializedName("image_uris")
    public final List<String> LIZIZ;

    @SerializedName("audio_uri")
    public final String LIZJ;

    @SerializedName("token")
    public final String LIZLLL;

    @SerializedName("submit_time")
    public final Long LJ;

    @SerializedName("video_duration")
    public final Long LJFF;

    @SerializedName("skip_ocr")
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412710G0c)) {
            return false;
        }
        C412710G0c c412710G0c = (C412710G0c) obj;
        return this.LIZ == c412710G0c.LIZ && Intrinsics.areEqual(this.LIZIZ, c412710G0c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412710G0c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412710G0c.LIZLLL) && Intrinsics.areEqual(this.LJ, c412710G0c.LJ) && Intrinsics.areEqual(this.LJFF, c412710G0c.LJFF) && this.LJI == c412710G0c.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        return ((iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadData(actionType=");
        sb.append(this.LIZ);
        sb.append(", imageUris=");
        sb.append(this.LIZIZ);
        sb.append(", audioUri=");
        sb.append(this.LIZJ);
        sb.append(", token=");
        sb.append(this.LIZLLL);
        sb.append(", submitTime=");
        sb.append(this.LJ);
        sb.append(", videoDuration=");
        sb.append(this.LJFF);
        sb.append(", skipOcr=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412710G0c() {
        this(0, null, null, null, null, null, false);
    }

    public C412710G0c(int i, List<String> list, String str, String str2, Long l, Long l2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = z;
    }
}
