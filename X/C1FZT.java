package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1FZT, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZT {

    @SerializedName("maximum_backoff_s")
    public final int LIZ;

    @SerializedName("popup_allow_duration_s")
    public final int LIZIZ;

    @SerializedName("complete_pop_allow_in_s")
    public final int LIZJ;

    @SerializedName("task_pop_opt")
    public final boolean LIZLLL;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C1FZT() {
        this(4, 10, 60, true);
    }

    public C1FZT(int i, int i2, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
    }
}
