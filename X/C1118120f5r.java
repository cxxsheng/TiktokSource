package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118120f5r {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("icon_name")
    public String LIZIZ;

    @SerializedName("icon_image_file_name")
    public String LIZJ;

    @SerializedName("icon_preview_image_file_name")
    public String LIZLLL;

    @SerializedName("show_time")
    public int LJ;

    @SerializedName("max_install_widget_count")
    public int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118120f5r)) {
            return false;
        }
        C1118120f5r c1118120f5r = (C1118120f5r) obj;
        return Intrinsics.areEqual(this.LIZ, c1118120f5r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118120f5r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118120f5r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1118120f5r.LIZLLL) && this.LJ == c1118120f5r.LJ && this.LJFF == c1118120f5r.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleFakeIconModel(schema=");
        sb.append(this.LIZ);
        sb.append(", iconName=");
        sb.append(this.LIZIZ);
        sb.append(", iconImageFileName=");
        sb.append(this.LIZJ);
        sb.append(", iconPreviewImageFileName=");
        sb.append(this.LIZLLL);
        sb.append(", showTime=");
        sb.append(this.LJ);
        sb.append(", maxInstallWidgetCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C1118120f5r() {
        this("", "", "", "", -1, 0);
    }

    public C1118120f5r(String str, String str2, String str3, String str4, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
    }
}
