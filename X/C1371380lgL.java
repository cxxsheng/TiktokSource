package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0lgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371380lgL {

    @SerializedName("font_name")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("enable_bg_color")
    public int LIZJ;

    @SerializedName("enable_maskblur_light_color")
    public int LIZLLL;

    @SerializedName("font_file_name")
    public String LJ;

    @SerializedName("default_font_size")
    public int LJFF;

    @SerializedName("font_md5")
    public String LJI;

    @SerializedName("line_spacing_android")
    public int LJII;

    @SerializedName("y_offset_android")
    public int LJIIIIZZ;

    @SerializedName("display_icon_url")
    public String LJIIIZ;
    public String LJIIJJI;
    public Effect LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIIJ = true;
    public int LJIIL = 2;

    public final boolean LIZ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        Effect effect;
        if (this.LJIIL == 1 && (effect = this.LJIILIIL) != null && FileUtils.LIZJ(effect.getUnzipPath())) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextFontStyleData{fontName:");
        sb.append(this.LIZ);
        sb.append(", title:");
        sb.append(this.LIZIZ);
        sb.append(", localPath:");
        sb.append(this.LJIIJJI);
        sb.append(", fontSize:");
        sb.append(this.LJFF);
        sb.append(", fontCheckSuccess:");
        sb.append(this.LJIIJ);
        sb.append(", downloadStatus:");
        sb.append(this.LJIIL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
