package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134300fVx {

    @SerializedName("extend_type")
    public final String LIZ;

    @SerializedName("text_margin")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1134380fW5 LIZJ;

    @SerializedName("sub_title")
    public final C1134380fW5 LIZLLL;

    @SerializedName("frequency_control")
    public final C1126140fIn LJ;

    @SerializedName("pendant_animate")
    public final C1133050fTw LJFF;

    @SerializedName("click_event")
    public final C1134330fW0 LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    @SerializedName("text_end_margin")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134300fVx)) {
            return false;
        }
        C1134300fVx c1134300fVx = (C1134300fVx) obj;
        return Intrinsics.areEqual(this.LIZ, c1134300fVx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134300fVx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134300fVx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134300fVx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134300fVx.LJ) && Intrinsics.areEqual(this.LJFF, c1134300fVx.LJFF) && Intrinsics.areEqual(this.LJI, c1134300fVx.LJI) && Intrinsics.areEqual(this.LJII, c1134300fVx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1134300fVx.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C1134380fW5 c1134380fW5 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134380fW5 == null ? 0 : c1134380fW5.hashCode())) * 31;
        C1134380fW5 c1134380fW52 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134380fW52 == null ? 0 : c1134380fW52.hashCode())) * 31;
        C1126140fIn c1126140fIn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1126140fIn == null ? 0 : c1126140fIn.hashCode())) * 31;
        C1133050fTw c1133050fTw = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1133050fTw == null ? 0 : c1133050fTw.hashCode())) * 31;
        C1134330fW0 c1134330fW0 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1134330fW0 == null ? 0 : c1134330fW0.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final C1134330fW0 LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C1126140fIn LIZJ() {
        return this.LJ;
    }

    public final C1133050fTw LIZLLL() {
        return this.LJFF;
    }

    public final C1134380fW5 LJ() {
        return this.LIZLLL;
    }

    public final C1134380fW5 LJFF() {
        return this.LIZJ;
    }

    public C1134300fVx() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantExtendArea(extendType=");
        sb.append(this.LIZ);
        sb.append(", textMargin=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyControl=");
        sb.append(this.LJ);
        sb.append(", pendantAnimate=");
        sb.append(this.LJFF);
        sb.append(", clickEvent=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134300fVx(String str, Integer num, C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, C1126140fIn c1126140fIn, C1133050fTw c1133050fTw, C1134330fW0 c1134330fW0, String str2, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = c1134380fW5;
        this.LIZLLL = c1134380fW52;
        this.LJ = c1126140fIn;
        this.LJFF = c1133050fTw;
        this.LJI = c1134330fW0;
        this.LJII = str2;
        this.LJIIIIZZ = num2;
    }
}
