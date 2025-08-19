package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126150fIo {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("reward_text_item")
    public final C1132940fTl LIZIZ;

    @SerializedName("reward_desc_item")
    public final C1132940fTl LIZJ;

    @SerializedName("reward_text")
    public final String LIZLLL;

    @SerializedName("reward_desc")
    public final String LJ;

    @SerializedName("icon_width")
    public final float LJFF;

    @SerializedName("icon_height")
    public final float LJI;

    @SerializedName("show_second")
    public final int LJII;

    @SerializedName("log_extra")
    public Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126150fIo)) {
            return false;
        }
        C1126150fIo c1126150fIo = (C1126150fIo) obj;
        return Intrinsics.areEqual(this.LIZ, c1126150fIo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126150fIo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1126150fIo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1126150fIo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1126150fIo.LJ) && Float.compare(this.LJFF, c1126150fIo.LJFF) == 0 && Float.compare(this.LJI, c1126150fIo.LJI) == 0 && this.LJII == c1126150fIo.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1126150fIo.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1132940fTl c1132940fTl = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1132940fTl == null ? 0 : c1132940fTl.hashCode())) * 31;
        C1132940fTl c1132940fTl2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1132940fTl2 == null ? 0 : c1132940fTl2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (((((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + this.LJII) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinToast(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", rewardTextItem=");
        sb.append(this.LIZIZ);
        sb.append(", rewardDescItem=");
        sb.append(this.LIZJ);
        sb.append(", rewardText=");
        sb.append(this.LIZLLL);
        sb.append(", rewardDesc=");
        sb.append(this.LJ);
        sb.append(", iconWidth=");
        sb.append(this.LJFF);
        sb.append(", iconHeight=");
        sb.append(this.LJI);
        sb.append(", showSecond=");
        sb.append(this.LJII);
        sb.append(", logExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1126150fIo() {
        this(null, null, null, null, null, -1.0f, -1.0f, 0, null);
    }

    public C1126150fIo(String str, C1132940fTl c1132940fTl, C1132940fTl c1132940fTl2, String str2, String str3, float f, float f2, int i, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = c1132940fTl;
        this.LIZJ = c1132940fTl2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = i;
        this.LJIIIIZZ = map;
    }
}
