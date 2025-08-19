package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134290fVw {

    @SerializedName("show_scene")
    public final String LIZ;

    @SerializedName("pendant_animate")
    public final C1133050fTw LIZIZ;

    @SerializedName(alternate = {"pendant_extend_area"}, value = "pendant_extendArea")
    public final C1134300fVx LIZJ;

    @SerializedName("background")
    public final C1134270fVu LIZLLL;

    @SerializedName("biz_type")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    @SerializedName("log_extra")
    public final Map<String, String> LJI;

    @SerializedName("start_time")
    public Integer LJII;

    @SerializedName("priority")
    public Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134290fVw)) {
            return false;
        }
        C1134290fVw c1134290fVw = (C1134290fVw) obj;
        return Intrinsics.areEqual(this.LIZ, c1134290fVw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134290fVw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1134290fVw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1134290fVw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1134290fVw.LJ) && Intrinsics.areEqual(this.LJFF, c1134290fVw.LJFF) && Intrinsics.areEqual(this.LJI, c1134290fVw.LJI) && Intrinsics.areEqual(this.LJII, c1134290fVw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1134290fVw.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1133050fTw c1133050fTw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1133050fTw == null ? 0 : c1133050fTw.hashCode())) * 31;
        C1134300fVx c1134300fVx = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1134300fVx == null ? 0 : c1134300fVx.hashCode())) * 31;
        C1134270fVu c1134270fVu = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1134270fVu == null ? 0 : c1134270fVu.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final C1134270fVu LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1134300fVx LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Integer LJ() {
        return this.LJII;
    }

    public C1134290fVw() {
        this(null, null, null, null, null, null, null, 0, 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantRightArea(pendantAnimate=");
        sb.append(this.LIZIZ);
        sb.append(", pendantExtendArea=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", logExtra=");
        sb.append(this.LJI);
        sb.append(", startTime=");
        sb.append(this.LJII);
        sb.append(", priority=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134290fVw(String str, C1133050fTw c1133050fTw, C1134300fVx c1134300fVx, C1134270fVu c1134270fVu, String str2, String str3, Map<String, String> map, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = c1133050fTw;
        this.LIZJ = c1134300fVx;
        this.LIZLLL = c1134270fVu;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = map;
        this.LJII = num;
        this.LJIIIIZZ = num2;
    }
}
