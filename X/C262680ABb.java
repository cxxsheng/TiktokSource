package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ABb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262680ABb {

    @SerializedName("selected_image")
    public final IImageModel LIZ;

    @SerializedName("background_top")
    public final IImageModel LIZIZ;

    @SerializedName("background_bottom")
    public final IImageModel LIZJ;

    @SerializedName("top_title")
    public final IImageModel LIZLLL;

    public C262680ABb() {
        this(null, null, null, null);
    }

    public C262680ABb(IImageModel iImageModel, IImageModel iImageModel2, IImageModel iImageModel3, IImageModel iImageModel4) {
        this.LIZ = iImageModel;
        this.LIZIZ = iImageModel2;
        this.LIZJ = iImageModel3;
        this.LIZLLL = iImageModel4;
    }
}
