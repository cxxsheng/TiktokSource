package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730400SeB {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public C730420SeD LJFF;
    public float LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public TextStickerEditText.FillMode LJIIJ;

    public C730400SeB() {
        this(null, 2047);
    }

    public C730400SeB(String textStr, int i) {
        int i2;
        int i3;
        C730420SeD font;
        float f;
        TextStickerEditText.FillMode fillMode;
        if ((i & 1) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        textStr = (i & 4) != 0 ? "" : textStr;
        String textListStr = (i & 8) == 0 ? null : "";
        int i4 = (i & 16) == 0 ? 0 : -1;
        if ((i & 32) != 0) {
            font = new C730420SeD(null);
        } else {
            font = null;
        }
        if ((i & 64) != 0) {
            f = -1.0f;
        } else {
            f = 0.0f;
        }
        if ((i & 1024) != 0) {
            fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        } else {
            fillMode = null;
        }
        Intrinsics.checkNotNullParameter(textStr, "textStr");
        Intrinsics.checkNotNullParameter(textListStr, "textListStr");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(fillMode, "fillMode");
        this.LIZ = i2;
        this.LIZIZ = i3;
        this.LIZJ = textStr;
        this.LIZLLL = textListStr;
        this.LJ = i4;
        this.LJFF = font;
        this.LJI = f;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = fillMode;
    }
}
