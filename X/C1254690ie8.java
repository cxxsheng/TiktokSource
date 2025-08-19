package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ie8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254690ie8 {
    public static final C1254690ie8 LJ = new C1254690ie8(true, true, true, true);

    @SerializedName("enable_split_timeout_result")
    public final boolean LIZ;

    @SerializedName("enable_use_real_timestamp")
    public final boolean LIZIZ;

    @SerializedName("miss_match_rule_as_success")
    public final boolean LIZJ;

    @SerializedName("enable_refactor_get_rule_method")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1254690ie8() {
        this(true, true, true, true);
    }

    public C1254690ie8(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
