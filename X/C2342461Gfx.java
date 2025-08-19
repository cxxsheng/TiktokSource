package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342461Gfx {

    @SerializedName("atmosphere_type")
    public final Integer LIZ;

    @SerializedName("num")
    public final Integer LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("component_id")
    public final String LIZLLL;

    @SerializedName("card_id")
    public final String LJ;

    @SerializedName("available_ab")
    public final List<Integer> LJFF;

    @SerializedName("image_info")
    public final UrlModel LJI;

    @SerializedName("need_delete")
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2342461Gfx)) {
            return false;
        }
        C2342461Gfx c2342461Gfx = (C2342461Gfx) obj;
        return Intrinsics.areEqual(this.LIZ, c2342461Gfx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2342461Gfx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2342461Gfx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2342461Gfx.LIZLLL) && Intrinsics.areEqual(this.LJ, c2342461Gfx.LJ) && Intrinsics.areEqual(this.LJFF, c2342461Gfx.LJFF) && Intrinsics.areEqual(this.LJI, c2342461Gfx.LJI) && Intrinsics.areEqual(this.LJII, c2342461Gfx.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        UrlModel urlModel = this.LJI;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereInfo(atmosphereType=");
        sb.append(this.LIZ);
        sb.append(", num=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", componentId=");
        sb.append(this.LIZLLL);
        sb.append(", cardId=");
        sb.append(this.LJ);
        sb.append(", availableAb=");
        sb.append(this.LJFF);
        sb.append(", imageInfo=");
        sb.append(this.LJI);
        sb.append(", needDelete=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final UrlModel LIZLLL() {
        return this.LJI;
    }

    public final Boolean LJ() {
        return this.LJII;
    }

    public final Integer LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C2342461Gfx(Integer num, Integer num2, String str, String str2, String str3, List<Integer> list, UrlModel urlModel, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = list;
        this.LJI = urlModel;
        this.LJII = bool;
    }
}
