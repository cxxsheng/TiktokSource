package X;

import android.graphics.PointF;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744130T0u {
    public float LIZ;
    public float LIZIZ;
    public PointF LIZJ;
    public int LIZLLL;
    public int LJ;
    public TextStickerEditText.FillMode LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;

    public C744130T0u() {
        PointF pointF = new PointF();
        TextStickerEditText.FillMode fillBgMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        Intrinsics.checkNotNullParameter(fillBgMode, "fillBgMode");
        this.LIZ = 1.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = pointF;
        this.LIZLLL = 2;
        this.LJ = -1;
        this.LJFF = fillBgMode;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = false;
    }
}
