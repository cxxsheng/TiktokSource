package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.1DDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256461DDl {

    @SerializedName("disable_video")
    public final boolean LIZ;

    @SerializedName("android_refresh")
    public final boolean LIZIZ;

    @SerializedName("enable_download")
    public final boolean LIZJ;

    @SerializedName("android_mango_im_tools_default")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C2256461DDl() {
        this(false, true, false, false);
    }

    public C2256461DDl(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
