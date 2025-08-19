package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZ4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZ4 {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("footnote")
    public final String LIZIZ;

    @SerializedName("floating")
    public final C0MZ5 LIZJ;

    @SerializedName("guide_info")
    public final C0MZ6 LIZLLL;

    @SerializedName("video_cover_info")
    public final C319880CZb LJ;

    @SerializedName("show_card_style")
    public final boolean LJFF;

    @SerializedName("video_tail_name")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MZ4)) {
            return false;
        }
        C0MZ4 c0mz4 = (C0MZ4) obj;
        return this.LIZ == c0mz4.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mz4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mz4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mz4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mz4.LJ) && this.LJFF == c0mz4.LJFF && Intrinsics.areEqual(this.LJI, c0mz4.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C0MZ5 c0mz5 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0mz5 == null ? 0 : c0mz5.hashCode())) * 31;
        C0MZ6 c0mz6 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c0mz6 == null ? 0 : c0mz6.hashCode())) * 31;
        C319880CZb c319880CZb = this.LJ;
        int iHashCode4 = (((iHashCode3 + (c319880CZb == null ? 0 : c319880CZb.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str2 = this.LJI;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgVideoConfig(msgType=");
        sb.append(this.LIZ);
        sb.append(", footNote=");
        sb.append(this.LIZIZ);
        sb.append(", floatTipsInfo=");
        sb.append(this.LIZJ);
        sb.append(", guideInfo=");
        sb.append(this.LIZLLL);
        sb.append(", videoCoverInfo=");
        sb.append(this.LJ);
        sb.append(", isShowCardStyle=");
        sb.append(this.LJFF);
        sb.append(", videoTailPath=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0MZ5 LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final C319880CZb LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public C0MZ4() {
        this(0, "", null, null, null, false, null);
    }

    public C0MZ4(int i, String str, C0MZ5 c0mz5, C0MZ6 c0mz6, C319880CZb c319880CZb, boolean z, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c0mz5;
        this.LIZLLL = c0mz6;
        this.LJ = c319880CZb;
        this.LJFF = z;
        this.LJI = str2;
    }
}
