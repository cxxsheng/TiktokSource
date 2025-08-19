package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217181BjN {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("number")
    public final Integer LIZIZ;

    @SerializedName("url")
    public String LIZJ;
    public transient boolean LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C2217181BjN() {
        this("", 0, "");
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        Integer num = this.LIZIZ;
        if (num != null) {
            iHashCode = num.intValue();
        } else {
            iHashCode = super.hashCode();
        }
        int i = iHashCode * 31;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2217181BjN) {
            C2217181BjN c2217181BjN = (C2217181BjN) obj;
            if (Intrinsics.areEqual(this.LIZ, c2217181BjN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217181BjN.LIZIZ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public C2217181BjN(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
