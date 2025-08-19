package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905580zZx {

    @SerializedName("thread_opt")
    public final boolean LIZ;

    @SerializedName("thread_priority")
    public final Integer LIZIZ;

    @SerializedName("boost_duration_when_load")
    public final Long LIZJ;

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C1905580zZx() {
        this(false, null, null);
    }

    public C1905580zZx(boolean z, Integer num, Long l) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = l;
    }
}
