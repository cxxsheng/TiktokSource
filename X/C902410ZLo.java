package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: X.0ZLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902410ZLo {

    @SerializedName("crop_x")
    public int LIZ;

    @SerializedName("crop_y")
    public int LIZIZ;

    @SerializedName("crop_w")
    public int LIZJ;

    @SerializedName("crop_h")
    public int LIZLLL;

    @SerializedName("stride_w")
    public int LJ;

    @SerializedName("stride_h")
    public int LJFF;

    public final boolean LIZ() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.LIZLLL;
        if (i6 <= 0 || (i = this.LIZJ) <= 0 || (i2 = this.LJ) <= 0 || (i3 = this.LJFF) <= 0 || (i4 = this.LIZ) < 0 || i4 > i2 || (i5 = this.LIZIZ) < 0 || i5 > i3 || i > i2 || i6 > i3) {
            return false;
        }
        if (i6 >= i3 && i >= i2) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF});
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CropSeiData{cropX=");
        sb.append(this.LIZ);
        sb.append(", cropY=");
        sb.append(this.LIZIZ);
        sb.append(", cropW=");
        sb.append(this.LIZJ);
        sb.append(", cropH=");
        sb.append(this.LIZLLL);
        sb.append(", strideW=");
        sb.append(this.LJ);
        sb.append(", strideH=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C902410ZLo.class != obj.getClass()) {
            return false;
        }
        C902410ZLo c902410ZLo = (C902410ZLo) obj;
        if (this.LIZ == c902410ZLo.LIZ && this.LIZIZ == c902410ZLo.LIZIZ && this.LIZJ == c902410ZLo.LIZJ && this.LIZLLL == c902410ZLo.LIZLLL && this.LJ == c902410ZLo.LJ && this.LJFF == c902410ZLo.LJFF) {
            return true;
        }
        return false;
    }

    public static C902410ZLo LIZIZ(JSONObject jSONObject) {
        if (jSONObject != null) {
            C902410ZLo c902410ZLo = new C902410ZLo();
            if (jSONObject.has("crop_x")) {
                c902410ZLo.LIZ = jSONObject.optInt("crop_x");
                if (jSONObject.has("crop_y")) {
                    c902410ZLo.LIZIZ = jSONObject.optInt("crop_y");
                    if (jSONObject.has("crop_w")) {
                        c902410ZLo.LIZJ = jSONObject.optInt("crop_w");
                        if (jSONObject.has("crop_h")) {
                            c902410ZLo.LIZLLL = jSONObject.optInt("crop_h");
                            if (jSONObject.has("stride_w")) {
                                c902410ZLo.LJ = jSONObject.optInt("stride_w");
                                if (jSONObject.has("stride_h")) {
                                    c902410ZLo.LJFF = jSONObject.optInt("stride_h");
                                    return c902410ZLo;
                                }
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
