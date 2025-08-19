package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Kit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C529480Kit extends C02QB {

    @SerializedName("custom_archives")
    public C529900KjZ LIZJ;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public C526470Ke2 LIZLLL;

    @SerializedName("archives")
    public C529610Kj6 LJ;

    public final C529610Kj6 LIZIZ() {
        return this.LJ;
    }

    public final C529900KjZ LIZJ() {
        return this.LIZJ;
    }

    public final C526470Ke2 LJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        long jLongValue;
        C529580Kj3 c529580Kj3LIZJ;
        Long lLIZIZ;
        C529580Kj3 c529580Kj3LIZJ2;
        Long lLIZIZ2;
        C526470Ke2 c526470Ke2 = this.LIZLLL;
        long jLongValue2 = 0;
        if (c526470Ke2 != null && (c529580Kj3LIZJ2 = c526470Ke2.LIZJ()) != null && (lLIZIZ2 = c529580Kj3LIZJ2.LIZIZ()) != null) {
            jLongValue = lLIZIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        C529610Kj6 c529610Kj6 = this.LJ;
        if (c529610Kj6 != null && (c529580Kj3LIZJ = c529610Kj6.LIZJ()) != null && (lLIZIZ = c529580Kj3LIZJ.LIZIZ()) != null) {
            jLongValue2 = lLIZIZ.longValue();
        }
        return Long.valueOf(Math.min(jLongValue, jLongValue2));
    }

    public final void LJFF(C529610Kj6 c529610Kj6) {
        this.LJ = c529610Kj6;
    }

    public final void LJI(C529900KjZ c529900KjZ) {
        this.LIZJ = c529900KjZ;
    }

    public final void LJII(C526470Ke2 c526470Ke2) {
        this.LIZLLL = c526470Ke2;
    }
}
