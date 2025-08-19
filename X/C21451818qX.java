package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.model.StyleTemplate;

/* renamed from: X.18qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21451818qX {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("business_code")
    public final int LIZJ;

    @SerializedName("draw_extra_style_template")
    public final StyleTemplate LIZLLL;

    @SerializedName("preload_token")
    public final String LJ;

    @SerializedName("one_stage_amount")
    public final int LJFF;

    @SerializedName("post_done_extra")
    public final String LJI;

    @SerializedName("shoot_reward_one_stage")
    public final int LJII;

    @SerializedName("draw_context_info")
    public final C412470Fze LJIIIIZZ;

    public final C412470Fze LIZ() {
        return this.LJIIIIZZ;
    }

    public final StyleTemplate LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public C21451818qX() {
        this(0, null, 0, null, null, 0, null, 0, null);
    }

    public C21451818qX(int i, String str, int i2, StyleTemplate styleTemplate, String str2, int i3, String str3, int i4, C412470Fze c412470Fze) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = styleTemplate;
        this.LJ = str2;
        this.LJFF = i3;
        this.LJI = str3;
        this.LJII = i4;
        this.LJIIIIZZ = c412470Fze;
    }
}
