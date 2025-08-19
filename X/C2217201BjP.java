package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217201BjP {

    @SerializedName("catalogUrl")
    public final String LIZ;

    @SerializedName("nextUrl")
    public final String LIZIZ;

    @SerializedName("preUrl")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2217201BjP)) {
            return false;
        }
        C2217201BjP c2217201BjP = (C2217201BjP) obj;
        return Intrinsics.areEqual(this.LIZ, c2217201BjP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2217201BjP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2217201BjP.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C2217201BjP() {
        this("", "", "");
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C2217201BjP(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
