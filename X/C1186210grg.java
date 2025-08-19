package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0grg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186210grg {

    @SerializedName("search_ad_har_service_data_collection")
    public final boolean LIZ;

    @SerializedName("search_ad_har_service_battery_enable")
    public final boolean LIZIZ;

    @SerializedName("search_ad_har_service_sensor_data_enable")
    public final boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    static {
        new C1186210grg(false, false, false);
    }

    public C1186210grg() {
        this(false, false, false);
    }

    public C1186210grg(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
