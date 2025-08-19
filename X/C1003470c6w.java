package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0c6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003470c6w {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("enable_image_async_load")
    public final Boolean LIZIZ;

    @SerializedName("enable_lynx_image_opt")
    public final Boolean LIZJ;

    @SerializedName("lynx_image_opt_config")
    public final String LIZLLL;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1003470c6w() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "");
    }

    public C1003470c6w(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = str;
    }
}
