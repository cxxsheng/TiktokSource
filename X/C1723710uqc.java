package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723710uqc {

    @SerializedName("radius")
    public final int LIZ;

    @SerializedName("emoji_radius")
    public final int LIZIZ;

    @SerializedName("chat_bg_color")
    public final C1722400uoV LIZJ;

    @SerializedName("title_bg_color")
    public final C1722400uoV LIZLLL;

    @SerializedName("plus_panel_color")
    public final C1722400uoV LJ;

    @SerializedName("emoji_panel_color")
    public final C1722400uoV LJFF;

    @SerializedName("emoji_divider_color")
    public final C1722400uoV LJI;

    @SerializedName("plus_panel_icon_color")
    public final C1722400uoV LJII;

    @SerializedName("acb_bg_color")
    public final C1722400uoV LJIIIIZZ;

    @SerializedName("input_bg_color")
    public final C1722400uoV LJIIIZ;

    @SerializedName("message_bg_color")
    public final C1722400uoV LJIIJ;

    @SerializedName("quote_cover_radius")
    public final int LJIIJJI;

    public C1723710uqc() {
        this(0, 0, null, null, null, null, null, null, null, null, null, 0, 4095, null);
    }

    public final C1722400uoV LIZ() {
        return this.LJIIIIZZ;
    }

    public final C1722400uoV LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final C1722400uoV LIZLLL() {
        return this.LJIIIZ;
    }

    public final C1722400uoV LJ() {
        return this.LJIIJ;
    }

    public final C1722400uoV LJFF() {
        return this.LJ;
    }

    public final C1722400uoV LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final C1722400uoV LJIIIZ() {
        return this.LIZLLL;
    }

    public C1723710uqc(int i, int i2, C1722400uoV chatBgColor, C1722400uoV titleBgColor, C1722400uoV plusPanelColor, C1722400uoV emojiPanelColor, C1722400uoV emojiDividerColor, C1722400uoV plusPanelIconColor, C1722400uoV acbBgColor, C1722400uoV inputBgColor, C1722400uoV messageBgColor, int i3) {
        Intrinsics.checkNotNullParameter(chatBgColor, "chatBgColor");
        Intrinsics.checkNotNullParameter(titleBgColor, "titleBgColor");
        Intrinsics.checkNotNullParameter(plusPanelColor, "plusPanelColor");
        Intrinsics.checkNotNullParameter(emojiPanelColor, "emojiPanelColor");
        Intrinsics.checkNotNullParameter(emojiDividerColor, "emojiDividerColor");
        Intrinsics.checkNotNullParameter(plusPanelIconColor, "plusPanelIconColor");
        Intrinsics.checkNotNullParameter(acbBgColor, "acbBgColor");
        Intrinsics.checkNotNullParameter(inputBgColor, "inputBgColor");
        Intrinsics.checkNotNullParameter(messageBgColor, "messageBgColor");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = chatBgColor;
        this.LIZLLL = titleBgColor;
        this.LJ = plusPanelColor;
        this.LJFF = emojiPanelColor;
        this.LJI = emojiDividerColor;
        this.LJII = plusPanelIconColor;
        this.LJIIIIZZ = acbBgColor;
        this.LJIIIZ = inputBgColor;
        this.LJIIJ = messageBgColor;
        this.LJIIJJI = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1723710uqc(int i, int i2, C1722400uoV c1722400uoV, C1722400uoV c1722400uoV2, C1722400uoV c1722400uoV3, C1722400uoV c1722400uoV4, C1722400uoV c1722400uoV5, C1722400uoV c1722400uoV6, C1722400uoV c1722400uoV7, C1722400uoV c1722400uoV8, C1722400uoV c1722400uoV9, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i4 & 1) != 0 ? 8 : i;
        i2 = (i4 & 2) != 0 ? 0 : i2;
        if ((i4 & 4) != 0) {
            C1722400uoV c1722400uoV10 = C1722400uoV.LIZJ;
            c1722400uoV = C1722400uoV.LIZJ;
        }
        if ((i4 & 8) != 0) {
            C1722400uoV c1722400uoV11 = C1722400uoV.LIZJ;
            c1722400uoV2 = C1722400uoV.LIZJ;
        }
        if ((i4 & 16) != 0) {
            C1722400uoV c1722400uoV12 = C1722400uoV.LIZJ;
            c1722400uoV3 = C1722400uoV.LIZJ;
        }
        if ((i4 & 32) != 0) {
            C1722400uoV c1722400uoV13 = C1722400uoV.LIZJ;
            c1722400uoV4 = C1722400uoV.LIZJ;
        }
        if ((i4 & 64) != 0) {
            C1722400uoV c1722400uoV14 = C1722400uoV.LIZJ;
            c1722400uoV5 = C1722400uoV.LIZJ;
        }
        if ((i4 & 128) != 0) {
            C1722400uoV c1722400uoV15 = C1722400uoV.LIZJ;
            c1722400uoV6 = C1722400uoV.LIZLLL;
        }
        if ((i4 & 256) != 0) {
            C1722400uoV c1722400uoV16 = C1722400uoV.LIZJ;
            c1722400uoV7 = C1722400uoV.LIZLLL;
        }
        if ((i4 & 512) != 0) {
            C1722400uoV c1722400uoV17 = C1722400uoV.LIZJ;
            c1722400uoV8 = C1722400uoV.LIZLLL;
        }
        if ((i4 & 1024) != 0) {
            C1722400uoV c1722400uoV18 = C1722400uoV.LIZJ;
            c1722400uoV9 = C1722400uoV.LIZLLL;
        }
        this(i, i2, c1722400uoV, c1722400uoV2, c1722400uoV3, c1722400uoV4, c1722400uoV5, c1722400uoV6, c1722400uoV7, c1722400uoV8, c1722400uoV9, (i4 & 2048) != 0 ? 6 : i3);
    }
}
