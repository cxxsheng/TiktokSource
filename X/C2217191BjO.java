package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217191BjO {

    @SerializedName("method")
    public final String LIZ;

    @SerializedName("result")
    public final C2217211BjQ LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("data_type")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217191BjO)) {
            return false;
        }
        C2217191BjO c2217191BjO = (C2217191BjO) obj;
        return Intrinsics.areEqual(this.LIZ, c2217191BjO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217191BjO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2217191BjO.LIZJ) && this.LIZLLL == c2217191BjO.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2217211BjQ c2217211BjQ = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2217211BjQ == null ? 0 : c2217211BjQ.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C2217211BjQ LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C2217191BjO() {
        this("", new C2217211BjQ("", new C2217221BjR("", "", "", "", "", "", "", "", "", "", ""), "", null, null, "", "", "", "", "", "", new C2217201BjP("", "", ""), null, "", "", "", Boolean.FALSE, 0, "", "", 0), "", 0);
    }

    public final void LJ(int i) {
        this.LIZLLL = i;
    }

    public C2217191BjO(String str, C2217211BjQ c2217211BjQ, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = c2217211BjQ;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
