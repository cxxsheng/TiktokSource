package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0KjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529880KjX extends C02QB {

    @SerializedName("custom_archives")
    public C529800KjP LIZJ;

    @SerializedName("archives")
    public C529870KjW LIZLLL;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public C529860KjV LJ;

    public final C529870KjW LIZIZ() {
        return this.LIZLLL;
    }

    public final C529800KjP LIZJ() {
        return this.LIZJ;
    }

    public final C529860KjV LIZLLL() {
        return this.LJ;
    }

    public final void LJ(C529870KjW c529870KjW) {
        this.LIZLLL = c529870KjW;
    }

    public final void LJFF(C529800KjP c529800KjP) {
        this.LIZJ = c529800KjP;
    }

    public final void LJI(C529860KjV c529860KjV) {
        this.LJ = c529860KjV;
    }
}
