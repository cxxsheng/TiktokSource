package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.player.entity.PoiVideoStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XE {

    @SerializedName("scene_type")
    public final int LIZ;

    @SerializedName("video_style")
    public final int LIZIZ;

    @SerializedName("track_data")
    public final JsonObject LIZJ;

    @SerializedName("extra_params")
    public final JsonObject LIZLLL;

    @SerializedName("page_data")
    public final C15XF LJ;

    @SerializedName("media_id")
    public final String LJFF;

    @SerializedName("index")
    public final int LJI;

    @SerializedName("should_show_page_indicator")
    public final boolean LJII;

    @SerializedName("should_show_scroll_guide")
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15XE)) {
            return false;
        }
        C15XE c15xe = (C15XE) obj;
        return this.LIZ == c15xe.LIZ && this.LIZIZ == c15xe.LIZIZ && Intrinsics.areEqual(this.LIZJ, c15xe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15xe.LIZLLL) && Intrinsics.areEqual(this.LJ, c15xe.LJ) && Intrinsics.areEqual(this.LJFF, c15xe.LJFF) && this.LJI == c15xe.LJI && this.LJII == c15xe.LJII && this.LJIIIIZZ == c15xe.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        JsonObject jsonObject = this.LIZJ;
        int iHashCode = (i + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        C15XF c15xf = this.LJ;
        int iHashCode3 = (iHashCode2 + (c15xf == null ? 0 : c15xf.hashCode())) * 31;
        String str = this.LJFF;
        return ((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenMediaData(sceneType=");
        sb.append(this.LIZ);
        sb.append(", videoStyle=");
        sb.append(this.LIZIZ);
        sb.append(", trackData=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(", pageData=");
        sb.append(this.LJ);
        sb.append(", mediaId=");
        sb.append(this.LJFF);
        sb.append(", index=");
        sb.append(this.LJI);
        sb.append(", shouldShowPageIndicator=");
        sb.append(this.LJII);
        sb.append(", shouldShowScrollGuide=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final C15XF LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final JsonObject LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C15XE() {
        this(-1, PoiVideoStyle.VIDEO_STYLE_LYNX.getStyle(), null, null, null, null, 0, true, true);
    }

    public C15XE(int i, int i2, JsonObject jsonObject, JsonObject jsonObject2, C15XF c15xf, String str, int i3, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = jsonObject;
        this.LIZLLL = jsonObject2;
        this.LJ = c15xf;
        this.LJFF = str;
        this.LJI = i3;
        this.LJII = z;
        this.LJIIIIZZ = z2;
    }
}
