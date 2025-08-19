package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XF {

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZ;

    @SerializedName("video_style")
    public final int LIZIZ;

    @SerializedName("data")
    public final String LIZJ;

    @SerializedName("header_container")
    public final C0G00 LIZLLL;

    @SerializedName("footer_container")
    public final C0G00 LJ;

    @SerializedName("items")
    public List<C15X9> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15XF)) {
            return false;
        }
        C15XF c15xf = (C15XF) obj;
        return this.LIZ == c15xf.LIZ && this.LIZIZ == c15xf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c15xf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15xf.LIZLLL) && Intrinsics.areEqual(this.LJ, c15xf.LJ) && Intrinsics.areEqual(this.LJFF, c15xf.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C0G00 c0g00 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c0g00 == null ? 0 : c0g00.hashCode())) * 31;
        C0G00 c0g002 = this.LJ;
        int iHashCode3 = (iHashCode2 + (c0g002 == null ? 0 : c0g002.hashCode())) * 31;
        List<C15X9> list = this.LJFF;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPlayerPageData(scene=");
        sb.append(this.LIZ);
        sb.append(", videoStyle=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", headerContainer=");
        sb.append(this.LIZLLL);
        sb.append(", footerContainer=");
        sb.append(this.LJ);
        sb.append(", playItems=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final C0G00 LIZIZ() {
        return this.LJ;
    }

    public final C0G00 LIZJ() {
        return this.LIZLLL;
    }

    public final List<C15X9> LIZLLL() {
        return this.LJFF;
    }

    public C15XF() {
        this(-1, 1, null, null, null, null);
    }

    public final void LJ(List<C15X9> list) {
        this.LJFF = list;
    }

    public C15XF(int i, int i2, String str, C0G00 c0g00, C0G00 c0g002, List<C15X9> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = c0g00;
        this.LJ = c0g002;
        this.LJFF = list;
    }
}
