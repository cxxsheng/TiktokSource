package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1ALk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182091ALk extends C2182101ALl<TextStickerEditText> implements C0T28 {
    public Float LJIIIIZZ;
    public float LJIIIZ;

    @Override // X.C2182101ALl
    public final float LIZJ() {
        return ((TextStickerEditText) this.LIZ).getEditFontSize();
    }

    @Override // X.C2182101ALl
    public final void LIZLLL() {
        super.LIZLLL();
        ((TextStickerEditText) this.LIZ).setFontTypeChangedListener(this);
    }

    @Override // X.C2182101ALl
    public final void LJ() {
        super.LJ();
        ((TextStickerEditText) this.LIZ).setFontTypeChangedListener(null);
    }

    @Override // X.C2182101ALl
    public final float LIZIZ() {
        Float f = this.LJIIIIZZ;
        if (f != null && f.floatValue() > 0.0f) {
            return f.floatValue();
        }
        Float fValueOf = Float.valueOf(this.LJIIIZ);
        if (fValueOf.floatValue() > 0.0f) {
            return fValueOf.floatValue();
        }
        return this.LIZLLL;
    }

    @Override // X.C2182101ALl
    public final void LJII() {
        String fontType = ((TextStickerEditText) this.LIZ).getFontType();
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        if (fontType == null) {
            fontType = "";
        }
        c0t36LJIIIIZZ.getClass();
        this.LJIIIIZZ = Float.valueOf(C0T36.LJII(fontType));
        super.LJII();
    }

    @Override // X.C2182101ALl
    public final void LJFF(float f) {
        this.LJIIIZ = f;
    }

    @Override // X.C0T28
    public final void LIZ(String str) {
        C2182111ALm c2182111ALm = this.LIZIZ;
        float fLIZ = c2182111ALm.LIZ(c2182111ALm.LIZ.getProgress());
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        if (str == null) {
            str = "";
        }
        c0t36LJIIIIZZ.getClass();
        this.LJIIIIZZ = Float.valueOf(C0T36.LJII(str));
        if (LIZJ() / LIZIZ() != fLIZ) {
            LJI(LIZIZ() * fLIZ);
        }
    }

    @Override // X.C2182101ALl
    public final void LJI(float f) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f);
        List<InterfaceC2182151ALq> list = this.LJFF;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<InterfaceC2182151ALq> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(iRoundToInt)) {
                    return;
                }
            }
        }
        if (iRoundToInt != ((TextStickerEditText) this.LIZ).getEditFontSize()) {
            ((TextStickerEditText) this.LIZ).setFontSize(iRoundToInt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2182091ALk(TextStickerEditText view, C2182111ALm sizeHelper, Function1<? super Float, Unit> textScaleListener) {
        super(view, sizeHelper, textScaleListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        Intrinsics.checkNotNullParameter(textScaleListener, "textScaleListener");
    }
}
