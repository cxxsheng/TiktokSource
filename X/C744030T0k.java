package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C744030T0k extends FrameLayout {
    public static final int l = C740940SvB.LIZ;
    public float a;
    public float b;
    public boolean c;
    public final C744130T0u d;
    public boolean e;
    public List<TextStickerTextWrap> f;
    public TextStickerEditText.FillMode g;
    public int h;
    public String i;
    public final C744040T0l j;
    public TextStickerData k;

    public int getCurColor() {
        return this.h;
    }

    public String getCurFontType() {
        return this.i;
    }

    public TextStickerEditText.FillMode getCurMode() {
        return this.g;
    }

    public int getEditFontSize() {
        TextStickerData textStickerData = this.k;
        if (textStickerData == null) {
            return l;
        }
        return textStickerData.getFontSize();
    }

    public List<TextStickerTextWrap> getTextWrapList() {
        List<TextStickerTextWrap> list = this.f;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public void LJIIIZ() {
        TextStickerData textStickerData = this.k;
        if (textStickerData != null && textStickerData.hasPositionData()) {
            if (!this.k.isCreateTimeSticker()) {
                this.a = this.k.getX();
                this.c = this.k.isLeftAxis();
            }
            this.b = this.k.getY();
            return;
        }
        C744130T0u c744130T0u = this.d;
        c744130T0u.LIZIZ = 0.0f;
        c744130T0u.LIZ = 1.0f;
    }

    public int getFontSize() {
        int fontSize;
        C744130T0u c744130T0u = this.d;
        if (c744130T0u.LJ < 0) {
            Context context = getContext();
            TextStickerData textStickerData = this.k;
            if (textStickerData == null) {
                fontSize = l;
            } else {
                fontSize = textStickerData.getFontSize();
            }
            c744130T0u.LJ = (int) C04AB.LIZIZ(context, fontSize);
        }
        return this.d.LJ;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        LIZ(canvas);
    }

    public void LIZLLL(TextStickerData textStickerData) {
        this.j.LJI(getFontSize());
        this.j.LJ(this.k.getFontType(), this.k.getUseDefaultFontBackup(), this.k.getColor(), this.k.getBgFillMode());
        LJIIJ(textStickerData.getEffectTextLayoutConfig(), textStickerData.getTextWrapList());
        LJIIIZ();
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.OnlyRenderTextStickerView", "com_ss_android_ugc_aweme_editSticker_text_view_OnlyRenderTextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFontSize(int i) {
        TextStickerData textStickerData = this.k;
        if (textStickerData != null) {
            textStickerData.setFontSize(i);
        }
        this.d.LJ = (int) C04AB.LIZIZ(getContext(), i);
        this.j.LJI(this.d.LJ);
        invalidate();
    }

    public void LIZ(Canvas canvas) {
        char c;
        Object next;
        List<InteractTextStructWrap> arrayList;
        float f;
        Pair pair;
        boolean z;
        float f2;
        C744130T0u c744130T0u = this.d;
        float f3 = this.a;
        float f4 = this.b;
        boolean z2 = this.c;
        PointF pointF = c744130T0u.LIZJ;
        pointF.x = f3;
        pointF.y = f4;
        c744130T0u.LJIIIZ = z2;
        getFontSize();
        C744040T0l c744040T0l = this.j;
        C744130T0u c744130T0u2 = this.d;
        TextStickerData textStickerData = this.k;
        c744040T0l.getClass();
        PointF pointF2 = c744130T0u2.LIZJ;
        c744040T0l.LJJIIZ = pointF2.x;
        c744040T0l.LJJIIZI = pointF2.y;
        c744040T0l.LJJIJ = c744130T0u2.LJIIIZ;
        float f5 = c744130T0u2.LJ;
        c744040T0l.LJIIJ = f5;
        c744040T0l.LJJ.setTextSize(f5 * c744130T0u2.LIZ);
        c744040T0l.LJJIJL = C675000QSx.LIZ(c744040T0l.LJJ.getTextSize(), c744040T0l.LIZ);
        c744040T0l.LJJIJIIJIL = c744130T0u2.LIZIZ;
        TextStickerString[] textStickerStringArr = c744040T0l.LJIIIZ;
        if (textStickerStringArr != null && textStickerStringArr.length != 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                TextStickerString[] textStickerStringArr2 = c744040T0l.LJIIIZ;
                if (i >= textStickerStringArr2.length) {
                    break;
                }
                int iLJIIJ = C744300T1l.LJIIJ(c744040T0l.LJJ, textStickerStringArr2[i].getStr(), 0, c744040T0l.LJIIIZ[i].getStr().length());
                if (iLJIIJ > i2) {
                    i2 = iLJIIJ;
                }
                i++;
            }
            int i3 = c744130T0u2.LJIIIIZZ;
            if (i3 > 0 && i2 > i3) {
                c744130T0u2.LJ = (c744130T0u2.LJ * i3) / i2;
                textStickerData.setFontSize((textStickerData.getFontSize() * c744130T0u2.LJIIIIZZ) / i2);
                c744130T0u2.LJIIIIZZ = -1;
                c744040T0l.LJJIIJZLJL.invalidate();
                return;
            }
            float f6 = c744040T0l.LJJIIZ;
            float f7 = c744040T0l.LJJIIZI;
            boolean z3 = c744040T0l.LJJIJ;
            float fontSize = textStickerData.getFontSize() / 28.0f;
            TextStickerString[] textStickerStringArr3 = c744040T0l.LJIIIZ;
            if (textStickerStringArr3 != null && textStickerStringArr3.length != 0) {
                c744040T0l.LJIIJJI = (int) (c744040T0l.LJIIL * Math.min(1.0f, c744130T0u2.LIZ));
                int iMin = (int) (c744040T0l.LJIILIIL * Math.min(1.0f, c744130T0u2.LIZ));
                c744040T0l.LJIILLIIL = (int) (c744040T0l.LJIILL * fontSize * c744130T0u2.LIZ);
                int i4 = (c744040T0l.LJIILJJIL / 2) + iMin;
                c744040T0l.LJIIZILJ = i4;
                c744040T0l.LJIJ = i4;
                if (c744130T0u2.LJFF == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                    f = c744040T0l.LJJII;
                } else {
                    f = 0.0f;
                }
                float f8 = i4 + i4 + f;
                ArrayList arrayList2 = new ArrayList(c744040T0l.LJIIIZ.length);
                for (TextStickerString textStickerString : c744040T0l.LJIIIZ) {
                    arrayList2.add(textStickerString.getStr());
                }
                int i5 = c744130T0u2.LIZLLL;
                TextPaint textPaint = c744040T0l.LJJ;
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                int size = arrayList2.size();
                RectF[] rectFArr = new RectF[size];
                for (int i6 = 0; i6 < size; i6++) {
                    rectFArr[i6] = new RectF();
                }
                int[] iArr = new int[size];
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
                int i7 = size - 1;
                float f9 = f7 - (((iCeil * size) + (i7 * f8)) / 2);
                Iterator it = arrayList2.iterator();
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (it.hasNext()) {
                    Object next2 = it.next();
                    int i11 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) next2;
                    RectF rectF = rectFArr[i8];
                    rectF.top = f9;
                    float f10 = f9 + iCeil;
                    rectF.bottom = f10;
                    f9 = f10 + f8;
                    int iLJ = C734650Sl2.LJ(textPaint, str, 0, str.length());
                    iArr[i8] = iLJ;
                    if (iLJ > i9) {
                        i9 = iLJ;
                        i10 = i8;
                    }
                    if (!z3) {
                        if (i5 == 2) {
                            float f11 = iLJ / 2.0f;
                            RectF rectF2 = rectFArr[i8];
                            rectF2.left = f6 - f11;
                            rectF2.right = f11 + f6;
                        }
                    } else if (i5 == 1) {
                        RectF rectF3 = rectFArr[i8];
                        rectF3.left = f6;
                        rectF3.right = iLJ + f6;
                    }
                    i8 = i11;
                }
                if (!z3) {
                    if (i5 != 1) {
                        if (i5 == 3) {
                            float f12 = (i9 / 2.0f) + f6;
                            for (int i12 = 0; i12 < size; i12++) {
                                RectF rectF4 = rectFArr[i12];
                                rectF4.left = f12 - iArr[i12];
                                rectF4.right = f12;
                            }
                        }
                    } else {
                        float f13 = f6 - (i9 / 2.0f);
                        for (int i13 = 0; i13 < size; i13++) {
                            RectF rectF5 = rectFArr[i13];
                            rectF5.left = f13;
                            rectF5.right = iArr[i13] + f13;
                        }
                    }
                } else if (i5 != 2) {
                    if (i5 == 3) {
                        float f14 = i9 + f6;
                        for (int i14 = 0; i14 < size; i14++) {
                            RectF rectF6 = rectFArr[i14];
                            rectF6.left = f14 - iArr[i14];
                            rectF6.right = f14;
                        }
                    }
                } else {
                    float f15 = 2.0f;
                    float f16 = (i9 / 2.0f) + f6;
                    int i15 = 0;
                    while (i15 < size) {
                        float f17 = iArr[i15] / f15;
                        RectF rectF7 = rectFArr[i15];
                        rectF7.left = f16 - f17;
                        rectF7.right = f17 + f16;
                        i15++;
                        f15 = 2.0f;
                    }
                }
                if (size == 0) {
                    pair = TuplesKt.to(rectFArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
                } else {
                    RectF rectF8 = rectFArr[i10];
                    pair = new Pair(rectFArr, new RectF(rectF8.left, rectFArr[0].top, rectF8.right, rectFArr[i7].bottom));
                }
                c744040T0l.LJJIJLIJ = (RectF[]) pair.getFirst();
                c744040T0l.LIZIZ.left = ((RectF) pair.getSecond()).left - c744040T0l.LJIIJJI;
                c744040T0l.LIZIZ.top = ((RectF) pair.getSecond()).top - c744040T0l.LJIIZILJ;
                c744040T0l.LIZIZ.right = ((RectF) pair.getSecond()).right + c744040T0l.LJIIJJI;
                c744040T0l.LIZIZ.bottom = ((RectF) pair.getSecond()).bottom + c744040T0l.LJIJ;
                RectF rectF9 = c744040T0l.LIZJ;
                RectF rectF10 = c744040T0l.LIZIZ;
                float f18 = rectF10.left;
                float f19 = c744040T0l.LJIJI;
                rectF9.set(f18 - f19, rectF10.top - f19, rectF10.right + f19, rectF10.bottom + f19);
                TextStickerEditText.FillMode mode = c744130T0u2.LJFF;
                Intrinsics.checkNotNullParameter(mode, "mode");
                if (ArraysKt___ArraysKt.contains(new TextStickerEditText.FillMode[]{TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR}, mode) && !c744040T0l.LJJIJIIJI) {
                    RectF[] rectFArr2 = new RectF[c744040T0l.LJJIJLIJ.length];
                    float textSize = c744040T0l.LJJ.getTextSize() / 4.0f;
                    float f20 = 0.0f;
                    int i16 = 0;
                    while (i16 < c744040T0l.LJJIJLIJ.length) {
                        rectFArr2[i16] = new RectF();
                        RectF rectF11 = c744040T0l.LJJIJLIJ[i16];
                        float fWidth = rectF11.width();
                        float f21 = 0.0f;
                        if (fWidth != 0.0f) {
                            float f22 = rectF11.left;
                            float f23 = c744040T0l.LJIIJJI;
                            f21 = f22 - f23;
                            f2 = f23 + rectF11.right;
                            if (i16 > 0 && Math.abs(fWidth - f20) < textSize) {
                                RectF rectF12 = rectFArr2[i16 - 1];
                                f21 = rectF12.left;
                                f2 = rectF12.right;
                            }
                        } else {
                            f2 = 0.0f;
                        }
                        RectF rectF13 = rectFArr2[i16];
                        rectF13.left = f21;
                        rectF13.right = f2;
                        rectF13.top = rectF11.top - c744040T0l.LJIIZILJ;
                        rectF13.bottom = rectF11.bottom + c744040T0l.LJIJ;
                        i16++;
                        f20 = fWidth;
                    }
                    c744040T0l.LJJIIJ.reset();
                    Path path = c744040T0l.LJJIIJ;
                    if (c744130T0u2.LJFF == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C744300T1l.LIZ(path, rectFArr2, z);
                }
            }
            float f24 = c744130T0u2.LIZIZ;
            if (c744130T0u2.LJI) {
                canvas.save();
                canvas.rotate(f24, c744040T0l.LIZJ.centerX(), c744040T0l.LIZJ.centerY());
                c744040T0l.LJJI.setColor(-1);
                RectF rectF14 = c744040T0l.LIZJ;
                float f25 = c744040T0l.LJIJJ;
                canvas.drawRoundRect(rectF14, f25, f25, c744040T0l.LJJI);
                canvas.restore();
            }
            float f26 = c744130T0u2.LIZIZ;
            float f27 = c744130T0u2.LIZ;
            int i17 = c744130T0u2.LIZLLL;
            TextStickerString[] textStickerStringArr4 = c744040T0l.LJIIIZ;
            if (textStickerStringArr4 != null && textStickerStringArr4.length != 0) {
                float f28 = c744040T0l.LJJ.getFontMetrics().descent;
                int length = c744040T0l.LJIIIZ.length;
                canvas.save();
                canvas.rotate(f26, c744040T0l.LIZJ.centerX(), c744040T0l.LIZJ.centerY());
                float f29 = c744040T0l.LJIIJ * 0.7f;
                c744040T0l.LJ.set(0.0f, 0.0f, f29, f29);
                C733580SjJ.LIZLLL(f27, c744040T0l.LJ);
                for (int i18 = 0; i18 < length; i18++) {
                    String str2 = c744040T0l.LJIIIZ[i18].getStr();
                    List<TextStickerTextWrap> list = c744040T0l.LJIIIIZZ;
                    TextStickerString str3 = c744040T0l.LJIIIZ[i18];
                    Intrinsics.checkNotNullParameter(str3, "str");
                    if (list == null) {
                        arrayList = new ArrayList<>();
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((TextStickerTextWrap) it2.next()).getStrMap().entrySet());
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (Intrinsics.areEqual(((Map.Entry) next).getKey(), str3)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            arrayList = (List) entry.getValue();
                        } else {
                            arrayList = new ArrayList<>();
                        }
                    }
                    int iLJIIJ2 = 0;
                    int iLJIIJ3 = C744300T1l.LJIIJ(c744040T0l.LJJ, str2, 0, str2.length());
                    if (C744300T1l.LJIILIIL(str2.length(), arrayList)) {
                        for (int i19 = 0; i19 < arrayList.size(); i19++) {
                            InteractTextStructWrap interactTextStructWrap = arrayList.get(i19);
                            if (interactTextStructWrap.getRange().isValid(str2.length())) {
                                int start = interactTextStructWrap.getRange().getStart();
                                if (start < str2.length() && str2.charAt(start) == ' ') {
                                    start++;
                                }
                                if (start < str2.length() && str2.charAt(start) == '_') {
                                    iLJIIJ2 = (int) ((iLJIIJ2 - C744300T1l.LJIIJ(c744040T0l.LJJ, str2, start, start + 1)) + c744040T0l.LJ.width() + c744040T0l.LJIL);
                                }
                            }
                        }
                    }
                    int i20 = iLJIIJ3 + iLJIIJ2;
                    if (i17 == 2) {
                        RectF rectF15 = c744040T0l.LJJIJLIJ[i18];
                        c744040T0l.LIZIZ(canvas, arrayList, str2, ((rectF15.right + rectF15.left) / 2.0f) - (i20 / 2), (rectF15.bottom - f28) + c744040T0l.LJIILLIIL);
                    } else if (i17 == 1) {
                        RectF rectF16 = c744040T0l.LJJIJLIJ[i18];
                        c744040T0l.LIZIZ(canvas, arrayList, str2, rectF16.left, (rectF16.bottom - f28) + c744040T0l.LJIILLIIL);
                    } else if (i17 == 3) {
                        RectF rectF17 = c744040T0l.LJJIJLIJ[i18];
                        c744040T0l.LIZIZ(canvas, arrayList, str2, rectF17.right - i20, (rectF17.bottom - f28) + c744040T0l.LJIILLIIL);
                    }
                }
                c = 1;
                canvas.restore();
            } else {
                c = 1;
            }
            float f30 = c744130T0u2.LIZIZ;
            TextStickerEditText.FillMode mode2 = c744130T0u2.LJFF;
            if (!c744040T0l.LJJIJIIJI) {
                Intrinsics.checkNotNullParameter(mode2, "mode");
                TextStickerEditText.FillMode[] fillModeArr = new TextStickerEditText.FillMode[3];
                fillModeArr[0] = TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR;
                fillModeArr[c] = TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR;
                TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR;
                fillModeArr[2] = fillMode;
                if (ArraysKt___ArraysKt.contains(fillModeArr, mode2)) {
                    if (mode2 == fillMode) {
                        c744040T0l.LJI.setPathEffect(null);
                    } else {
                        c744040T0l.LJI.setPathEffect(new CornerPathEffect(c744040T0l.LJIJJLI));
                    }
                    canvas.save();
                    canvas.rotate(f30, c744040T0l.LIZJ.centerX(), c744040T0l.LIZJ.centerY());
                    c744040T0l.LJI.setColor(c744040T0l.LJII);
                    canvas.drawPath(c744040T0l.LJJIIJ, c744040T0l.LJI);
                    canvas.restore();
                }
            }
        }
    }

    public void LJIIJ(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, List list) {
        this.f = list;
        this.j.LJFF(list);
    }

    public final void LJI(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, List list) {
        TextStickerData textStickerData = this.k;
        if (textStickerData != null) {
            textStickerData.setTextWrapList(list);
        }
        LJIIJ(innerEffectTextLayoutConfig, list);
        invalidate();
    }

    public C744030T0k(Context context, TextStickerData textStickerData) {
        super(context);
        this.e = true;
        this.g = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        this.h = -1;
        this.i = "default";
        setWillNotDraw(false);
        C744040T0l c744040T0l = new C744040T0l();
        this.j = c744040T0l;
        c744040T0l.LIZ = context;
        c744040T0l.LJJIIJZLJL = this;
        setLayerType(2, null);
        c744040T0l.LJIIL = (int) C04AB.LIZ(context, 8.0f);
        int iLIZ = (int) C04AB.LIZ(context, 3.0f);
        c744040T0l.LJIILIIL = iLIZ;
        c744040T0l.LJIIJJI = c744040T0l.LJIIL;
        c744040T0l.LJIIZILJ = iLIZ;
        c744040T0l.LJIJ = iLIZ;
        c744040T0l.LJIIJ = C04AB.LIZIZ(context, C740940SvB.LIZ);
        c744040T0l.LJJII = C04AB.LIZ(context, 6.0f);
        c744040T0l.LJIJI = (int) C04AB.LIZ(context, 12.0f);
        c744040T0l.LJIJJ = (int) C04AB.LIZ(context, 2.0f);
        c744040T0l.LJIJJLI = (int) C04AB.LIZ(context, 5.0f);
        Intrinsics.checkNotNullParameter(context, "context");
        c744040T0l.LJIL = UIUtils.dip2Px(context, 4.0f);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f083156);
        c744040T0l.LJFF = bitmapDecodeResource;
        c744040T0l.LIZLLL.set(0, 0, bitmapDecodeResource.getWidth(), c744040T0l.LJFF.getHeight());
        c744040T0l.LJJ.setColor(-1);
        c744040T0l.LJJ.setTypeface(Typeface.DEFAULT_BOLD);
        c744040T0l.LJJ.setTextSize(C04AB.LIZIZ(context, 28.0f));
        c744040T0l.LJJ.setAntiAlias(true);
        new Paint(c744040T0l.LJJ).setColor(-16737912);
        c744040T0l.LJJI.setColor(-2130706433);
        c744040T0l.LJJI.setStyle(Paint.Style.STROKE);
        c744040T0l.LJJI.setAntiAlias(true);
        c744040T0l.LJJI.setStrokeWidth(2.0f);
        Paint paint = new Paint();
        c744040T0l.LJI = paint;
        paint.setStyle(Paint.Style.FILL);
        c744040T0l.LJI.setAntiAlias(true);
        c744040T0l.LJI.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        c744040T0l.LJJIIJ = new Path();
        Intrinsics.checkNotNullParameter(textStickerData, "<this>");
        C744130T0u c744130T0u = new C744130T0u();
        c744130T0u.LIZ = textStickerData.getScale();
        c744130T0u.LIZIZ = textStickerData.getRotation();
        c744130T0u.LIZJ = new PointF(textStickerData.getX(), textStickerData.getY());
        c744130T0u.LJIIIZ = textStickerData.isLeftAxis();
        c744130T0u.LIZLLL = textStickerData.getAlign();
        c744130T0u.LJFF = textStickerData.getBgFillMode();
        c744130T0u.LJIIIIZZ = textStickerData.getMaxWidth();
        textStickerData.getAlpha();
        this.d = c744130T0u;
        this.k = textStickerData;
        this.g = textStickerData.getBgFillMode();
        this.h = this.k.getColor();
        this.i = this.k.getFontType();
        this.a = this.k.getX();
        this.c = this.k.isLeftAxis();
        this.b = this.k.getY();
        this.f = this.k.getTextWrapList();
    }

    public final void LJ(TextStickerEditText.FillMode fillMode, int i, int i2, String str) {
        boolean useDefaultFontBackup;
        TextStickerData textStickerData = this.k;
        if (textStickerData != null) {
            textStickerData.setBgMode(fillMode.getFlag());
            this.k.setColor(i);
            this.k.setFontType(str);
            this.k.setAlign(i2);
            useDefaultFontBackup = this.k.getUseDefaultFontBackup();
        } else {
            useDefaultFontBackup = false;
        }
        this.g = fillMode;
        this.h = i;
        this.i = str;
        C744130T0u c744130T0u = this.d;
        c744130T0u.LJFF = fillMode;
        c744130T0u.LIZLLL = i2;
        this.j.LJ(str, useDefaultFontBackup, i, fillMode);
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e) {
            this.e = false;
            if (this.a == 0.0f) {
                this.a = getMeasuredWidth() / 2.0f;
                this.c = false;
            }
            if (this.b == 0.0f) {
                this.b = (getMeasuredHeight() / 2.0f) - (this.d.LJ / 2);
            }
            LIZLLL(this.k);
        }
    }
}
