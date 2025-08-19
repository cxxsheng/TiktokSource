package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV8 {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("text_size")
    public Integer LIZIZ;

    @SerializedName("text_color")
    public String LIZJ;

    @SerializedName("bg_img")
    public ECUrlModel LIZLLL;

    @SerializedName("font_weight")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NV8)) {
            return false;
        }
        C0NV8 c0nv8 = (C0NV8) obj;
        return Intrinsics.areEqual(this.LIZ, c0nv8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nv8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nv8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nv8.LIZLLL) && this.LJ == c0nv8.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        return ((iHashCode3 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextLabelItem(text=");
        sb.append(this.LIZ);
        sb.append(", textSize=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", image=");
        sb.append(this.LIZLLL);
        sb.append(", textFont=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C0NV8() {
        this(null, null, null, null, 400);
    }

    public C0NV8(String str, Integer num, String str2, ECUrlModel eCUrlModel, int i) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = eCUrlModel;
        this.LJ = i;
    }
}
