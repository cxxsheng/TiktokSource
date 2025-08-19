package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.19B3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19B3 implements InterfaceC938890aQm {
    public static final C19B3 LJ = new C19B3(false, -1, false, "ad_component_show_seconds");

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("target_show_seconds")
    public final int LIZIZ;

    @SerializedName("only_qc_ad")
    public final boolean LIZJ;

    @SerializedName("business_name")
    public final String LIZLLL;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C19B3() {
        this(false, -1, false, "ad_component_show_seconds");
    }

    public C19B3(boolean z, int i, boolean z2, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = str;
    }
}
