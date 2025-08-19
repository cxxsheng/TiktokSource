package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919880zx1 {

    @SerializedName("enable_push_safe_check")
    public Boolean LIZ;

    @SerializedName("enable_frequency_control")
    public Boolean LIZIZ;

    @SerializedName("enable_sbc_log")
    public Boolean LIZJ;

    @SerializedName("frequency_control_time")
    public Double LIZLLL;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Double LIZJ() {
        return this.LIZLLL;
    }

    public C1919880zx1() {
        Boolean bool = Boolean.TRUE;
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LIZJ = bool;
        this.LIZLLL = Double.valueOf(0.0d);
    }
}
