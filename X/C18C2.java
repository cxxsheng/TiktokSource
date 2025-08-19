package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.18C2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("disable_on_android_7")
    public final boolean LIZIZ;

    @SerializedName("try_fix_render_on_android_pad_7")
    public final boolean LIZJ;

    @SerializedName("queue_move_to_lego")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C18C2() {
        this(false, false, false, false);
    }

    public C18C2(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
