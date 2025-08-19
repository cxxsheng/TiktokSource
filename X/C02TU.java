package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02TU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TU {

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("from")
    public final Integer LIZJ;

    @SerializedName("to")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02TU)) {
            return false;
        }
        C02TU c02tu = (C02TU) obj;
        return Intrinsics.areEqual(this.LIZ, c02tu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02tu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02tu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02tu.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C02TU() {
        this("", "", 0, 0);
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C02TU(String str, String str2, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
