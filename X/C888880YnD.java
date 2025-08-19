package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888880YnD {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("size")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("text_color")
    public final String LIZLLL;

    @SerializedName("dark_text_color")
    public final String LJ;

    @SerializedName("bg_color")
    public final String LJFF;

    @SerializedName("dark_bg_color")
    public final String LJI;

    @SerializedName("border_color")
    public final String LJII;

    @SerializedName("dark_border_color")
    public final String LJIIIIZZ;

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C888880YnD() {
        this("", "", "", "", "", "", "", "", "");
    }

    public C888880YnD(String text, String size, String type, String textColor, String darkTextColor, String bgColor, String darkBgColor, String borderColor, String darkBorderColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(darkTextColor, "darkTextColor");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(darkBgColor, "darkBgColor");
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        Intrinsics.checkNotNullParameter(darkBorderColor, "darkBorderColor");
        this.LIZ = text;
        this.LIZIZ = size;
        this.LIZJ = type;
        this.LIZLLL = textColor;
        this.LJ = darkTextColor;
        this.LJFF = bgColor;
        this.LJI = darkBgColor;
        this.LJII = borderColor;
        this.LJIIIIZZ = darkBorderColor;
    }
}
