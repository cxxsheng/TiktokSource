package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19B2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19B2 implements InterfaceC938890aQm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("fast_anim_factor")
    public final float LIZJ;

    @SerializedName("slow_anim_factor")
    public final float LIZLLL;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C19B2() {
        this(false, null, 0.95f, 1.05f);
    }

    public C19B2(boolean z, String str, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
