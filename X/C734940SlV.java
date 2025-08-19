package X;

import android.content.Context;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.sticker.info.InfoStickerView;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0SlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734940SlV extends VEStickerRender<C733480Sj9> {
    public final InterfaceC735020Sld LJFF;
    public final int LJI;
    public final String LJII;
    public final C733480Sj9 LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public final InfoStickerView LJIILL;

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final BaseSticker LJJIII() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final int LJJIIJ() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final String LJJIIJZLJL() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final InfoStickerView LJJIIZ() {
        return this.LJIILL;
    }

    public final boolean LJJIJIIJI(float f, float f2) {
        if (C0S4R.LIZ()) {
            return false;
        }
        StickerHelpBoxView helpBoxView = this.LJIILL.getHelpBoxView();
        if (!helpBoxView.x) {
            return false;
        }
        RectF rectF = helpBoxView.n;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C734940SlV(Context context, C0SFO model, C733480Sj9 pip, InterfaceC735020Sld pixelTemplateResourceSlotEditor) {
        super(model.LIZ, pixelTemplateResourceSlotEditor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(pip, "pip");
        Intrinsics.checkNotNullParameter(pixelTemplateResourceSlotEditor, "pixelTemplateResourceSlotEditor");
        this.LJFF = pixelTemplateResourceSlotEditor;
        int index = model.LIZIZ.getIndex();
        this.LJI = index;
        String stickerUuid = model.LIZIZ.getStickerUuid();
        this.LJII = stickerUuid;
        this.LJIIIIZZ = pip;
        this.LJIILL = new InfoStickerView(context, model.LIZ, pip, index, stickerUuid, this.LIZIZ);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.AbstractC733370Siy
    public final void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        C733290Siq c733290Siq = this.LIZ;
        float f7 = 0.0f;
        if (!c733290Siq.LJJIIJZLJL) {
            f = 0.0f;
        }
        if (c733290Siq.LJJIIZ) {
            f7 = f2;
        }
        this.LJFF.LIZLLL().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJI), this.LJII, Float.valueOf(this.LJIILL.getInnerCenterX() + f), Float.valueOf(this.LJIILL.getInnerCenterY() + f7), Float.valueOf(f), Float.valueOf(f7), Float.valueOf(this.LJFF.LJIIJ(this.LJIIIIZZ.j, this.LJII) + f5), Float.valueOf(this.LJFF.LJIIJJI(this.LJIIIIZZ.j, this.LJII) * f6), Boolean.valueOf(z), this.LJIIIIZZ.j);
        this.LJIIIIZZ.G = !z;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.AbstractC733370Siy
    public final void LJIJJ(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        Pair pair;
        float fFloatValue;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f7 = f;
        float f8 = f2;
        float f9 = 360;
        float fFloatValue2 = 0.0f;
        boolean z7 = false;
        if ((this.LJFF.LJIIJ(this.LJIIIIZZ.j, this.LJII) + f5) % f9 == 0.0f && this.LJIIIIZZ.LJJJJLI() % f9 == 0.0f) {
            RectF rectFInvoke = this.LJFF.LJI().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJI), this.LJII, this.LJIIIIZZ.j);
            RectF rectFLJ = this.LJFF.LJ(this.LJIIIIZZ.j, this.LJII);
            if (f7 != 0.0f && f3 != 0.0f) {
                float fRoundToInt = (f7 / f3) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJFF.LJIIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float fAbs = Math.abs(rectFInvoke.left - rectFLJ.left);
                float fAbs2 = Math.abs(rectFInvoke.right - rectFLJ.right);
                if (fAbs < fRoundToInt && Math.abs(this.LJIILIIL) < fRoundToInt) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (fAbs2 < fRoundToInt && Math.abs(this.LJIILIIL) < fRoundToInt) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z5) {
                    if (this.LJIIIZ) {
                        this.LJIILIIL += f7;
                        f7 = 0.0f;
                    } else {
                        f7 = rectFInvoke.left - rectFLJ.left;
                        this.LJIILIIL = 0.0f;
                        this.LJIIIZ = true;
                        this.LJIIJ = false;
                    }
                } else if (z6) {
                    if (this.LJIIJ) {
                        this.LJIILIIL += f7;
                        f7 = 0.0f;
                    } else {
                        f7 = rectFInvoke.right - rectFLJ.right;
                        this.LJIILIIL = 0.0f;
                        this.LJIIJ = true;
                        this.LJIIIZ = false;
                    }
                } else {
                    this.LJIIIZ = false;
                    this.LJIIJ = false;
                    f7 += this.LJIILIIL;
                    this.LJIILIIL = 0.0f;
                }
            }
            if (f8 != 0.0f && f4 != 0.0f) {
                float fRoundToInt2 = (f8 / f4) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.LJFF.LJIIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float fAbs3 = Math.abs(rectFInvoke.top - rectFLJ.top);
                float fAbs4 = Math.abs(rectFInvoke.bottom - rectFLJ.bottom);
                if (fAbs3 < fRoundToInt2 && Math.abs(this.LJIILJJIL) < fRoundToInt2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (fAbs4 < fRoundToInt2 && Math.abs(this.LJIILJJIL) < fRoundToInt2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3) {
                    if (this.LJIIJJI) {
                        this.LJIILJJIL += f8;
                        f8 = 0.0f;
                    } else {
                        f8 = rectFInvoke.top - rectFLJ.top;
                        this.LJIILJJIL = 0.0f;
                        this.LJIIJJI = true;
                        this.LJIIL = false;
                    }
                } else if (z4) {
                    if (this.LJIIL) {
                        this.LJIILJJIL += f8;
                        f8 = 0.0f;
                    } else {
                        f8 = rectFInvoke.bottom - rectFLJ.bottom;
                        this.LJIILJJIL = 0.0f;
                        this.LJIIL = true;
                        this.LJIIJJI = false;
                    }
                } else {
                    this.LJIIL = false;
                    this.LJIIJJI = false;
                    f8 += this.LJIILJJIL;
                    this.LJIILJJIL = 0.0f;
                }
            }
            if (z) {
                this.LJIIIZ = false;
                this.LJIIJ = false;
                this.LJIIJJI = false;
                this.LJIIL = false;
                this.LJIILIIL = 0.0f;
                this.LJIILJJIL = 0.0f;
            }
            pair = TuplesKt.to(Float.valueOf(f7), Float.valueOf(f8));
        } else {
            if (z) {
                this.LJIIIZ = false;
                this.LJIIJ = false;
                this.LJIIJJI = false;
                this.LJIIL = false;
                this.LJIILIIL = 0.0f;
                this.LJIILJJIL = 0.0f;
            }
            pair = TuplesKt.to(Float.valueOf(f7), Float.valueOf(f8));
        }
        if (this.LIZ.LJJIIJZLJL && z2) {
            fFloatValue = ((Number) pair.getFirst()).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (this.LIZ.LJJIIZ) {
            if (z2) {
                fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                this.LJFF.LJIJ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJI), this.LJII, Float.valueOf(this.LJIILL.getInnerCenterX() + fFloatValue), Float.valueOf(this.LJIILL.getInnerCenterY() + fFloatValue2), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(this.LJFF.LJIIJ(this.LJIIIIZZ.j, this.LJII) + f5), Float.valueOf(this.LJFF.LJIIJJI(this.LJIIIIZZ.j, this.LJII) * f6), Boolean.valueOf(z), this.LJIIIIZZ.j);
            }
        } else if (z2) {
            this.LJFF.LJIJ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJI), this.LJII, Float.valueOf(this.LJIILL.getInnerCenterX() + fFloatValue), Float.valueOf(this.LJIILL.getInnerCenterY() + fFloatValue2), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(this.LJFF.LJIIJ(this.LJIIIIZZ.j, this.LJII) + f5), Float.valueOf(this.LJFF.LJIIJJI(this.LJIIIIZZ.j, this.LJII) * f6), Boolean.valueOf(z), this.LJIIIIZZ.j);
        }
        C733480Sj9 c733480Sj9 = this.LJIIIIZZ;
        if (!z) {
            z7 = true;
        }
        c733480Sj9.G = z7;
    }
}
