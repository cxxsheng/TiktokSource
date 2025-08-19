package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Sl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734630Sl0 {
    public final Context LIZ;
    public String LIZIZ;
    public final Lazy LIZJ;
    public List<String> LIZLLL;
    public final float LJ;
    public final float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public RectF[] LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public boolean LJIILLIIL;
    public float LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;

    public final TextPaint LIZ() {
        return (TextPaint) this.LJIILJJIL.getValue();
    }

    public C734630Sl0(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(15));
        this.LIZLLL = new ArrayList();
        float fDip2Px = UIUtils.dip2Px(context, 8.0f);
        this.LJ = fDip2Px;
        float fDip2Px2 = UIUtils.dip2Px(context, 6.0f);
        this.LJFF = fDip2Px2;
        this.LJIIIIZZ = fDip2Px;
        this.LJIIIZ = fDip2Px2;
        this.LJIIJ = fDip2Px2;
        this.LJIIJJI = fDip2Px2;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(18));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(16));
        this.LJIIZILJ = UIUtils.dip2Px(context, 4.0f);
        this.LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(17));
    }

    public final void LIZIZ(float f, float f2, C734170SkG model) {
        boolean z;
        boolean z2;
        boolean z3;
        float f3;
        float f4;
        float fDip2Px;
        int iCeil;
        int iArgb;
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        TextPaint textPaintLIZ = LIZ();
        if (model.LIZJ == 4 && !model.LJ) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILLIIL = z;
        textPaintLIZ.setTypeface(model.LJI);
        textPaintLIZ.setTextSize(TypedValue.applyDimension(2, model.LJII, this.LIZ.getResources().getDisplayMetrics()) * model.LIZIZ);
        int iLIZLLL = -1;
        if (model.LJ) {
            textPaintLIZ.setShadowLayer(UIUtils.dip2Px(this.LIZ, 4.0f), 0.0f, 0.0f, model.LIZLLL);
            textPaintLIZ.setColor(-1);
        } else {
            if (model.LIZJ == 1) {
                textPaintLIZ.setShadowLayer(UIUtils.dip2Px(this.LIZ, 2.0f), 0.0f, UIUtils.dip2Px(this.LIZ, 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
            } else {
                textPaintLIZ.setShadowLayer(0.0f, 0.0f, 0.0f, model.LIZLLL);
            }
            int i2 = model.LIZJ;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        iLIZLLL = model.LIZLLL;
                    } else {
                        iLIZLLL = C734650Sl2.LIZLLL(model.LIZLLL);
                    }
                }
            } else {
                iLIZLLL = C734650Sl2.LIZLLL(model.LIZLLL);
            }
            textPaintLIZ.setColor(iLIZLLL);
            this.LJIIZILJ = UIUtils.dip2Px(this.LIZ, model.LJIIIIZZ) * model.LIZIZ;
            textPaintLIZ.setAlpha(MathKt__MathJVMKt.roundToInt(model.LJIIIZ * 255));
        }
        Paint paint = (Paint) this.LJIILL.getValue();
        if (!model.LJ && (i = model.LIZJ) != 1 && i != 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIJ = z2;
        if (z2) {
            int i3 = model.LIZJ;
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        iArgb = 0;
                    } else {
                        iArgb = model.LIZLLL;
                    }
                } else {
                    int i4 = model.LIZLLL;
                    iArgb = Color.argb(153, Color.red(i4), Color.green(i4), Color.blue(i4));
                }
            } else {
                iArgb = model.LIZLLL;
            }
            paint.setColor(iArgb);
            int i5 = model.LIZJ;
            if (i5 != 2 && i5 != 3) {
                paint.setPathEffect(null);
            } else {
                paint.setPathEffect(new CornerPathEffect(((model.LJII * model.LIZIZ) / 28.0f) * ((int) UIUtils.dip2Px(this.LIZ, 5.0f))));
            }
        }
        this.LJI = f;
        this.LJII = f2;
        if (this.LIZLLL.size() != 0) {
            float f5 = model.LJII / 28.0f;
            float fDip2Px2 = UIUtils.dip2Px(this.LIZ, model.LJIIJJI) * f5;
            float f6 = model.LIZIZ;
            this.LJIIL = (int) (fDip2Px2 * f6);
            this.LJIIIZ = this.LJFF * f5 * RangesKt___RangesKt.coerceAtMost(1.0f, f6);
            float f7 = 2;
            float fDip2Px3 = this.LJIIIZ + (UIUtils.dip2Px(this.LIZ, model.LJIIJ) / f7);
            this.LJIIJ = fDip2Px3;
            this.LJIIJJI = fDip2Px3;
            if (model.LIZJ == 5) {
                fDip2Px = UIUtils.dip2Px(this.LIZ, 6.0f);
            } else {
                fDip2Px = 0.0f;
            }
            float f8 = this.LJIIJ + this.LJIIJJI + fDip2Px;
            List<String> list = this.LIZLLL;
            float f9 = this.LJI;
            float f10 = this.LJII;
            int i6 = model.LJFF;
            TextPaint textPaintLIZ2 = LIZ();
            int size = list.size();
            RectF[] rectFArr = new RectF[size];
            for (int i7 = 0; i7 < size; i7++) {
                rectFArr[i7] = new RectF();
            }
            int[] iArr = new int[size];
            Paint.FontMetrics fontMetrics = textPaintLIZ2.getFontMetrics();
            int iCeil2 = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            int i8 = size - 1;
            float f11 = f10 - (((iCeil2 * size) + (i8 * f8)) / f7);
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                RectF rectF = rectFArr[i9];
                rectF.top = f11;
                float f12 = f11 + iCeil2;
                rectF.bottom = f12;
                f11 = f12 + f8;
                int length = str.length();
                if (str.length() != 0 && length <= str.length() && length > 0) {
                    String strSubstring = str.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strTrimEnd = StringsKt__StringsKt.trimEnd(strSubstring, '\n');
                    int length2 = strTrimEnd.length();
                    textPaintLIZ2.getTextWidths(strTrimEnd, new float[length2]);
                    iCeil = 0;
                    for (int i13 = 0; i13 < length2; i13++) {
                        iCeil += (int) Math.ceil(r12[i13]);
                    }
                } else {
                    iCeil = 0;
                }
                iArr[i9] = iCeil;
                if (iCeil > i10) {
                    i10 = iCeil;
                    i11 = i9;
                }
                if (i6 == 2) {
                    float f13 = iCeil / 2.0f;
                    RectF rectF2 = rectFArr[i9];
                    rectF2.left = f9 - f13;
                    rectF2.right = f13 + f9;
                }
                i9 = i12;
            }
            if (i6 != 1) {
                if (i6 == 3) {
                    float f14 = f9 + (i10 / 2.0f);
                    for (int i14 = 0; i14 < size; i14++) {
                        RectF rectF3 = rectFArr[i14];
                        rectF3.left = f14 - iArr[i14];
                        rectF3.right = f14;
                    }
                }
            } else {
                float f15 = f9 - (i10 / 2.0f);
                for (int i15 = 0; i15 < size; i15++) {
                    RectF rectF4 = rectFArr[i15];
                    rectF4.left = f15;
                    rectF4.right = iArr[i15] + f15;
                }
            }
            RectF rectF5 = rectFArr[i11];
            Pair pair = new Pair(rectFArr, new RectF(rectF5.left, rectFArr[0].top, rectF5.right, rectFArr[i8].bottom + f8));
            this.LJIILIIL = (RectF[]) pair.getFirst();
            this.LJIIIIZZ = this.LJ * f5 * RangesKt___RangesKt.coerceAtMost(1.0f, model.LIZIZ);
            RectF rectF6 = (RectF) pair.getSecond();
            float f16 = rectF6.left;
            float f17 = this.LJIIIIZZ;
            ((RectF) this.LIZJ.getValue()).set(f16 - f17, rectF6.top - this.LJIIJ, rectF6.right + f17, rectF6.bottom + this.LJIIJJI);
        }
        RectF[] rectFArr2 = this.LJIILIIL;
        if (rectFArr2 != null && rectFArr2.length != 0 && this.LJIJ) {
            int length3 = rectFArr2.length;
            RectF[] rectFArr3 = new RectF[length3];
            for (int i16 = 0; i16 < length3; i16++) {
                rectFArr3[i16] = new RectF();
            }
            float textSize = LIZ().getTextSize() / 4;
            int length4 = rectFArr2.length;
            int i17 = 0;
            int i18 = 0;
            float f18 = 0.0f;
            while (i17 < length4) {
                RectF rectF7 = rectFArr2[i17];
                int i19 = i18 + 1;
                float fWidth = rectF7.width();
                if (fWidth == 0.0f) {
                    f4 = 0.0f;
                    f3 = 0.0f;
                } else {
                    float f19 = rectF7.left;
                    float f20 = this.LJIIIIZZ;
                    f3 = f19 - f20;
                    f4 = rectF7.right + f20;
                    if (i18 > 0 && Math.abs(fWidth - f18) < textSize) {
                        RectF rectF8 = rectFArr3[i18 - 1];
                        f3 = rectF8.left;
                        f4 = rectF8.right;
                    }
                }
                RectF rectF9 = rectFArr3[i18];
                rectF9.left = f3;
                rectF9.right = f4;
                rectF9.top = rectF7.top - this.LJIIJ;
                rectF9.bottom = rectF7.bottom + this.LJIIJJI;
                i17++;
                i18 = i19;
                f18 = fWidth;
            }
            ((Path) this.LJIJI.getValue()).reset();
            Path path = (Path) this.LJIJI.getValue();
            if (model.LIZJ == 5) {
                z3 = true;
            } else {
                z3 = false;
            }
            C744300T1l.LIZ(path, rectFArr3, z3);
        }
    }
}
