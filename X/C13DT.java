package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.13DT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DT implements InterfaceC938890aQm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C13DT() {
        this(false, "aweme_android_commerce_ctr_model");
    }

    public C13DT(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
