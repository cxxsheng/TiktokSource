package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134310fVy {

    @SerializedName("bubble_type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1134380fW5 LIZIZ;

    @SerializedName("sub_title")
    public final C1134380fW5 LIZJ;

    @SerializedName("background")
    public final C1134270fVu LIZLLL;

    @SerializedName("frequency_control")
    public final C1126140fIn LJ;

    @SerializedName("biz_type")
    public final String LJFF;

    @SerializedName("priority")
    public Integer LJI;

    @SerializedName("click_event")
    public final C1134330fW0 LJII;

    @SerializedName("start_time")
    public Integer LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIIZ;

    @SerializedName("pendant_animate")
    public final C1133050fTw LJIIJ;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134310fVy)) {
            return false;
        }
        C1134310fVy c1134310fVy = (C1134310fVy) obj;
        return Intrinsics.areEqual(this.LIZ, c1134310fVy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134310fVy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134310fVy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134310fVy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134310fVy.LJ) && Intrinsics.areEqual(this.LJFF, c1134310fVy.LJFF) && Intrinsics.areEqual(this.LJI, c1134310fVy.LJI) && Intrinsics.areEqual(this.LJII, c1134310fVy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1134310fVy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1134310fVy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1134310fVy.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1134310fVy.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1134380fW5 c1134380fW5 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1134380fW5 == null ? 0 : c1134380fW5.hashCode())) * 31;
        C1134380fW5 c1134380fW52 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134380fW52 == null ? 0 : c1134380fW52.hashCode())) * 31;
        C1134270fVu c1134270fVu = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134270fVu == null ? 0 : c1134270fVu.hashCode())) * 31;
        C1126140fIn c1126140fIn = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1126140fIn == null ? 0 : c1126140fIn.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        C1134330fW0 c1134330fW0 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1134330fW0 == null ? 0 : c1134330fW0.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1133050fTw c1133050fTw = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c1133050fTw == null ? 0 : c1133050fTw.hashCode())) * 31;
        Map<String, String> map = this.LJIIJJI;
        return iHashCode11 + (map != null ? map.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final C1134330fW0 LIZIZ() {
        return this.LJII;
    }

    public final C1126140fIn LIZJ() {
        return this.LJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJIIJJI;
    }

    public final C1133050fTw LJ() {
        return this.LJIIJ;
    }

    public final Integer LJFF() {
        return this.LJI;
    }

    public final Integer LJI() {
        return this.LJIIIIZZ;
    }

    public final C1134380fW5 LJII() {
        return this.LIZJ;
    }

    public final C1134380fW5 LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C1134310fVy() {
        this(null, null, null, null, null, null, null, null, 0, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantBubble(bubbleType=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyControl=");
        sb.append(this.LJ);
        sb.append(", bizType=");
        sb.append(this.LJFF);
        sb.append(", priority=");
        sb.append(this.LJI);
        sb.append(", clickEvent=");
        sb.append(this.LJII);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(", logExtra=");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134310fVy(String str, C1134380fW5 c1134380fW5, C1134380fW5 c1134380fW52, C1134270fVu c1134270fVu, C1126140fIn c1126140fIn, String str2, Integer num, C1134330fW0 c1134330fW0, Integer num2, String str3, C1133050fTw c1133050fTw, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = c1134380fW5;
        this.LIZJ = c1134380fW52;
        this.LIZLLL = c1134270fVu;
        this.LJ = c1126140fIn;
        this.LJFF = str2;
        this.LJI = num;
        this.LJII = c1134330fW0;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = str3;
        this.LJIIJ = c1133050fTw;
        this.LJIIJJI = map;
    }
}
