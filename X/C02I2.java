package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02I2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I2 {

    @SerializedName("theme_id")
    public final String LIZ;

    @SerializedName("version")
    public final int LIZIZ;

    @SerializedName("login_button")
    public final C02I1 LIZJ;

    @SerializedName("feed_button")
    public final C01X5 LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02I2)) {
            return false;
        }
        C02I2 c02i2 = (C02I2) obj;
        return Intrinsics.areEqual(this.LIZ, c02i2.LIZ) && this.LIZIZ == c02i2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c02i2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02i2.LIZLLL) && this.LJ == c02i2.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        C02I1 c02i1 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c02i1 == null ? 0 : c02i1.hashCode())) * 31;
        C01X5 c01x5 = this.LIZLLL;
        return ((iHashCode2 + (c01x5 != null ? c01x5.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginPanelPreData(themeId=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", loginButton=");
        sb.append(this.LIZJ);
        sb.append(", feedButton=");
        sb.append(this.LIZLLL);
        sb.append(", fNotLoginPanelFreq=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C02I2() {
        this("", 0, null, null, 0);
    }

    public C02I2(String str, int i, C02I1 c02i1, C01X5 c01x5, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = c02i1;
        this.LIZLLL = c01x5;
        this.LJ = i2;
    }
}
