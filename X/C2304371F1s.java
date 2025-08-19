package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304371F1s extends LazyDataBase {

    @SerializedName("exposure_repeatedly")
    public boolean LIZLLL;

    @SerializedName("model")
    public String LIZ = "shopping";

    @SerializedName("biz")
    public String LIZIZ = "ecommerce";

    @SerializedName("events")
    public final C2304381F1t LIZJ = new C2304381F1t();

    @SerializedName("exposure_scale")
    public float LJ = 0.25f;

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "biz", this, this.LIZIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZIZ;
        }
        this.LIZIZ = str;
        return str;
    }

    public final boolean LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "exposure_repeatedly", this, Boolean.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZLLL;
        this.LIZLLL = zBooleanValue;
        return zBooleanValue;
    }

    public final float LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Float.TYPE, "exposure_scale", this, Float.valueOf(this.LJ));
        if (!(objLIZIZ instanceof Float)) {
            objLIZIZ = null;
        }
        Float f = (Float) objLIZIZ;
        float fFloatValue = f != null ? f.floatValue() : this.LJ;
        this.LJ = fFloatValue;
        return fFloatValue;
    }

    public final String LJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "model", this, this.LIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZ;
        }
        this.LIZ = str;
        return str;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final C2304381F1t LIZIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LIZJ, "events");
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BstModelConfig(model='");
        sb.append(this.LIZ);
        sb.append("', biz='");
        sb.append(this.LIZIZ);
        sb.append("', ");
        sb.append(" events=");
        sb.append(this.LIZJ);
        sb.append(", exposureRepeatedly=");
        sb.append(this.LIZLLL);
        sb.append(", exposureScale=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(boolean z) {
        this.LIZLLL = z;
        C2304121F0t.LIZJ(this, "exposure_repeatedly");
    }

    public final void LJI(float f) {
        this.LJ = f;
        C2304121F0t.LIZJ(this, "exposure_scale");
    }

    public final void LJII(String str) {
        this.LIZ = str;
        C2304121F0t.LIZJ(this, "model");
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2304371F1s)) {
            return false;
        }
        C2304371F1s c2304371F1s = (C2304371F1s) obj;
        if (!Intrinsics.areEqual(this.LIZ, c2304371F1s.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c2304371F1s.LIZIZ)) {
            return false;
        }
        return true;
    }
}
