package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120020f8v {
    public static final C1120020f8v LJII = new C1120020f8v("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/widget_guide.mp4", "widget_guide.mp4", "", "", 800, 450, 19000);

    @SerializedName("videoPath")
    public final String LIZ;

    @SerializedName("videoName")
    public final String LIZIZ;

    @SerializedName("brands")
    public final String LIZJ;

    @SerializedName("models")
    public final String LIZLLL;

    @SerializedName("width")
    public final int LJ;

    @SerializedName("height")
    public final int LJFF;

    @SerializedName("duration")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1120020f8v)) {
            return false;
        }
        C1120020f8v c1120020f8v = (C1120020f8v) obj;
        return Intrinsics.areEqual(this.LIZ, c1120020f8v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1120020f8v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1120020f8v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1120020f8v.LIZLLL) && this.LJ == c1120020f8v.LJ && this.LJFF == c1120020f8v.LJFF && this.LJI == c1120020f8v.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatGuideVideoModel(videoPath=");
        sb.append(this.LIZ);
        sb.append(", videoName=");
        sb.append(this.LIZIZ);
        sb.append(", brands=");
        sb.append(this.LIZJ);
        sb.append(", models=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", duration=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public C1120020f8v() {
        this(null, null, null, null, 0, 0, 0L);
    }

    public C1120020f8v(String str, String str2, String str3, String str4, int i, int i2, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = j;
    }
}
