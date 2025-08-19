package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400730mRg {
    public static final List<String> LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final C1400730mRg LJIIJJI;

    @SerializedName("video_key")
    public final String LIZ;

    @SerializedName("video_type")
    public final String LIZIZ;

    @SerializedName("video_url")
    public final String LIZJ;

    @SerializedName("video_cover")
    public final String LIZLLL;

    @SerializedName("video_position")
    public final Integer LJ;

    @SerializedName("author")
    public final C266150AOk LJFF;

    @SerializedName("button_config")
    public final C964770b6W LJI;

    @SerializedName("exit_config")
    public final C959850aya LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1400730mRg)) {
            return false;
        }
        C1400730mRg c1400730mRg = (C1400730mRg) obj;
        return Intrinsics.areEqual(this.LIZ, c1400730mRg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1400730mRg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1400730mRg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1400730mRg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1400730mRg.LJ) && Intrinsics.areEqual(this.LJFF, c1400730mRg.LJFF) && Intrinsics.areEqual(this.LJI, c1400730mRg.LJI) && Intrinsics.areEqual(this.LJII, c1400730mRg.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        C266150AOk c266150AOk = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c266150AOk == null ? 0 : c266150AOk.hashCode())) * 31;
        C964770b6W c964770b6W = this.LJI;
        int iHashCode7 = (iHashCode6 + (c964770b6W == null ? 0 : c964770b6W.hashCode())) * 31;
        C959850aya c959850aya = this.LJII;
        return iHashCode7 + (c959850aya != null ? c959850aya.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentVideoTutorialConfig(videoKey=");
        sb.append(this.LIZ);
        sb.append(", videoType=");
        sb.append(this.LIZIZ);
        sb.append(", videoUrl=");
        sb.append(this.LIZJ);
        sb.append(", videoCover=");
        sb.append(this.LIZLLL);
        sb.append(", videoPosition=");
        sb.append(this.LJ);
        sb.append(", author=");
        sb.append(this.LJFF);
        sb.append(", buttonConfig=");
        sb.append(this.LJI);
        sb.append(", exitConfig=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C266150AOk LIZ() {
        return this.LJFF;
    }

    public final C964770b6W LIZIZ() {
        return this.LJI;
    }

    public final C959850aya LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public C1400730mRg() {
        this(null, null, null, null, null, null, null, null);
    }

    static {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("");
        LJIIIIZZ = listMutableListOf;
        LJIIIZ = "去添加密友";
        LJIIJ = "";
        LJIIJJI = new C1400730mRg("new_moment_video_tutorial_add", "video_tutorial_add", "", "", -999, new C266150AOk("791265051943359", "抖音朋友", new C0AD0(listMutableListOf)), new C964770b6W(1, "去添加密友", ""), new C959850aya(3, 2));
    }

    public C1400730mRg(String str, String str2, String str3, String str4, Integer num, C266150AOk c266150AOk, C964770b6W c964770b6W, C959850aya c959850aya) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = c266150AOk;
        this.LJI = c964770b6W;
        this.LJII = c959850aya;
    }
}
