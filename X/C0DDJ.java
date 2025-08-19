package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDJ {

    @SerializedName("tag_type")
    public Integer LIZ;

    @SerializedName("text")
    public String LIZIZ;

    @SerializedName("ui_config")
    public C338980DAn LIZJ;

    @SerializedName("tag_icon")
    public ECUrlModel LIZLLL;

    @SerializedName("prefix_icon")
    public ECUrlModel LJ;

    @SerializedName("suffix_icon")
    public ECUrlModel LJFF;

    @SerializedName("jump_url")
    public String LJI;

    @SerializedName("track_param")
    public Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDJ)) {
            return false;
        }
        C0DDJ c0ddj = (C0DDJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ddj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ddj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ddj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ddj.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ddj.LJ) && Intrinsics.areEqual(this.LJFF, c0ddj.LJFF) && Intrinsics.areEqual(this.LJI, c0ddj.LJI) && Intrinsics.areEqual(this.LJII, c0ddj.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C338980DAn c338980DAn = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c338980DAn == null ? 0 : c338980DAn.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RitTag(tagType=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZJ);
        sb.append(", tagIcon=");
        sb.append(this.LIZLLL);
        sb.append(", prefixIcon=");
        sb.append(this.LJ);
        sb.append(", suffixIcon=");
        sb.append(this.LJFF);
        sb.append(", jumpUrl=");
        sb.append(this.LJI);
        sb.append(", trackParam=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final ECUrlModel LIZIZ() {
        return this.LJ;
    }

    public final ECUrlModel LIZJ() {
        return this.LJFF;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final C338980DAn LJI() {
        return this.LIZJ;
    }

    public C0DDJ() {
        this(null, null, null, null, null, null, null, null);
    }

    public C0DDJ(Integer num, String str, C338980DAn c338980DAn, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, ECUrlModel eCUrlModel3, String str2, Map<String, String> map) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c338980DAn;
        this.LIZLLL = eCUrlModel;
        this.LJ = eCUrlModel2;
        this.LJFF = eCUrlModel3;
        this.LJI = str2;
        this.LJII = map;
    }
}
