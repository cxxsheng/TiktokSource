package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21224417ux {

    @SerializedName("index")
    public int LIZ;

    @SerializedName("show_image")
    public IImageModel LIZIZ;

    @SerializedName("locked")
    public Boolean LIZJ;

    @SerializedName("bottom_text")
    public String LIZLLL;

    public C21224417ux() {
        this(-1, null, Boolean.FALSE, null);
    }

    public C21224417ux(int i, IImageModel iImageModel, Boolean bool, String str) {
        this.LIZ = i;
        this.LIZIZ = iImageModel;
        this.LIZJ = bool;
        this.LIZLLL = str;
    }
}
