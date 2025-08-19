package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217213wt {

    @SerializedName("ignore_live_dot")
    public boolean LIZ;

    @SerializedName("live_in_advance")
    public boolean LIZIZ;

    @SerializedName("live_label_config")
    public C20217313wu LIZJ;

    @SerializedName("cache_expire_time_in_days")
    public float LIZLLL;

    public final float LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final C20217313wu LIZLLL() {
        return this.LIZJ;
    }

    public C20217213wt() {
        this(false, false, new C20217313wu(true, true, true, false, false), 1.0f);
    }

    public C20217213wt(boolean z, boolean z2, C20217313wu c20217313wu, float f) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c20217313wu;
        this.LIZLLL = f;
    }
}
