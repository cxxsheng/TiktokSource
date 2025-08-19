package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304351F1q extends LazyDataBase {

    @SerializedName("exposure_repeatedly")
    public boolean LIZJ;

    @SerializedName("rule_key")
    public String LIZ = "shopping";

    @SerializedName("events")
    public final C2304361F1r LIZIZ = new C2304361F1r();

    @SerializedName("exposure_scale")
    public float LIZLLL = 0.25f;

    public final boolean LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Boolean.TYPE, "exposure_repeatedly", this, Boolean.valueOf(this.LIZJ));
        if (!(objLIZIZ instanceof Boolean)) {
            objLIZIZ = null;
        }
        Boolean bool = (Boolean) objLIZIZ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.LIZJ;
        this.LIZJ = zBooleanValue;
        return zBooleanValue;
    }

    public final float LIZJ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(Float.TYPE, "exposure_scale", this, Float.valueOf(this.LIZLLL));
        if (!(objLIZIZ instanceof Float)) {
            objLIZIZ = null;
        }
        Float f = (Float) objLIZIZ;
        float fFloatValue = f != null ? f.floatValue() : this.LIZLLL;
        this.LIZLLL = fFloatValue;
        return fFloatValue;
    }

    public final String LIZLLL() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "rule_key", this, this.LIZ);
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

    public final C2304361F1r LIZ() {
        C2304121F0t.LIZLLL(getLazyDataRootKey(), getLazyDataKey(), this.LIZIZ, "events");
        return this.LIZIZ;
    }

    public final int hashCode() {
        int i;
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((iHashCode + i) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2304351F1q.class, cls)) {
            return false;
        }
        if (obj != null) {
            C2304351F1q c2304351F1q = (C2304351F1q) obj;
            if (!(!Intrinsics.areEqual(this.LIZ, c2304351F1q.LIZ)) && !(!Intrinsics.areEqual(this.LIZIZ, c2304351F1q.LIZIZ)) && this.LIZJ == c2304351F1q.LIZJ && this.LIZLLL == c2304351F1q.LIZLLL) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bst.api.config.BstModelConfigV2");
    }
}
