package X;

import Y.AComparatorS55S0000000_1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerDrawHandler;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.tools.sticker.ab.FixNewTextTemplateBug;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734700Sl7 extends View implements InterfaceC735000Slb, InterfaceC734740SlB {
    public final C732290ShE a;
    public final C734710Sl8 b;
    public final Lazy c;

    public final C734710Sl8 getCoordinateTransformer() {
        return this.b;
    }

    public final C732290ShE getModel() {
        return this.a;
    }

    public final void LJIIL() {
        getDrawHandler().LJIIL = false;
    }

    public final void LJIILIIL() {
        getDrawHandler().LJIIJ = true;
    }

    public final void LJIIZILJ() {
        getDrawHandler().LJIIJ = false;
    }

    @Override // X.InterfaceC735000Slb
    public float getHelpBoxDefaultPadding() {
        return getDrawHandler().LJFF;
    }

    private final TextTemplateStickerDrawHandler getDrawHandler() {
        return (TextTemplateStickerDrawHandler) this.c.getValue();
    }

    @Override // X.InterfaceC735000Slb
    public final void LIZ() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.LJIIIZ = false;
        drawHandler.LJIIIIZZ = true;
        invalidate();
    }

    @Override // X.InterfaceC734740SlB
    public final boolean LIZLLL() {
        return this.a.LIZIZ.getInPixelTemplate();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJ() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (drawHandler.LJIILJJIL && drawHandler.LJIIIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC735000Slb
    public final void LJI() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.LJJIJIIJIL = "点击调整模板素材";
        drawHandler.LJIIIZ = true;
        invalidate();
    }

    public final void LJIILL() {
        getDrawHandler().LJIIJJI = false;
        invalidate();
    }

    public final void LJIILLIIL() {
        getDrawHandler().LJIIL = true;
        invalidate();
    }

    public final void LJIJI() {
        getDrawHandler().LJIIJJI = true;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public Pair<Float, Float> getHelpBoxBtnSize() {
        return getDrawHandler().LJ();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJFF() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (!drawHandler.LJIIIIZZ && !drawHandler.LJIILL && !drawHandler.LJIILLIIL && !drawHandler.LJIIZILJ) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.LJIIIIZZ = false;
        drawHandler.LJIILL = false;
        drawHandler.LJIILLIIL = false;
        drawHandler.LJIIZILJ = false;
        drawHandler.LJIIIZ = false;
        drawHandler.LJIIJ = false;
        drawHandler.LJIILIIL = false;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public final void LJJIJLIJ() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.LJIIIIZZ = false;
        drawHandler.LJIIIZ = false;
        drawHandler.LJIILL = false;
        drawHandler.LJIILLIIL = false;
        drawHandler.LJIIZILJ = false;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public RectF getHelpBoxRectF() {
        RectF rectFLJII = getDrawHandler().LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 getHelpBoxRectF: ");
        sb.append(rectFLJII);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return rectFLJII;
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LIZIZ() {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (drawHandler.LJII().width() > drawHandler.LJ().getFirst().floatValue() && drawHandler.LJII().height() > drawHandler.LJ().getSecond().floatValue()) {
            return false;
        }
        return true;
    }

    public final void LJIJJ() {
        float fFloatValue;
        Float fValueOf = Float.valueOf(this.a.LIZ.LJIIJ);
        if (fValueOf.floatValue() > 0.0f) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.4f;
        }
        C735010Slc.LIZ(this, fFloatValue);
        getDrawHandler().LJIIJJI(this.a.LIZIZ);
        invalidate();
    }

    public final float getNormalizedHeight() {
        ViewGroup viewGroup;
        if (C0S4R.LIZ()) {
            return this.b.LJIIL(getHelpBoxRectF().height());
        }
        float fHeight = getHelpBoxRectF().height();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        return C734770SlE.LJ(fHeight, viewGroup);
    }

    public final float getNormalizedWidth() {
        ViewGroup viewGroup;
        if (C0S4R.LIZ()) {
            return this.b.LJIILJJIL(getHelpBoxRectF().width());
        }
        float fWidth = getHelpBoxRectF().width();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        return C734770SlE.LIZIZ(fWidth, viewGroup);
    }

    @Override // X.InterfaceC735000Slb
    public final RectF LIZJ(float f) {
        return getDrawHandler().LJFF(this.a.LIZIZ, f, true);
    }

    @Override // X.InterfaceC735000Slb
    public void setGuideHelpBoxVisibility(boolean z) {
        getDrawHandler().LJIILJJIL = z;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public void setHelpBoxPadding(float f) {
        boolean z;
        TextTemplateStickerModel textTemplateStickerModel = getDrawHandler().LIZIZ;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        textTemplateStickerModel.setNeedExtraBoundingBoxPadding(Boolean.valueOf(z));
        getDrawHandler().LJI = f;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.tem.v2.ui.TextTemplateStickerViewV2", "com_ss_android_ugc_aweme_editSticker_text_template_v2_ui_TextTemplateStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paintLJI;
        C733290Siq c733290Siq;
        int length;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        TextTemplateStickerModel model = getDrawHandler().LIZIZ;
        drawHandler.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        if (C734750SlC.LIZ) {
            canvas.save();
            canvas.rotate(-model.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
            canvas.drawRect(drawHandler.LJII(), drawHandler.LIZLLL());
            canvas.restore();
        }
        if (drawHandler.LJIIIZ && drawHandler.LJIILJJIL) {
            canvas.save();
            canvas.rotate(-model.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
            canvas.drawRect(drawHandler.LJII(), (Paint) drawHandler.LJJIJIIJI.getValue());
            String str = drawHandler.LJJIJIIJIL;
            if (str != null && !TextUtils.isEmpty(str)) {
                Paint paint = (Paint) drawHandler.LJJIJL.getValue();
                String str2 = drawHandler.LJJIJIIJIL;
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                paint.getTextBounds(str2, 0, length, drawHandler.LJJIJIL);
                String str3 = drawHandler.LJJIJIIJIL;
                Intrinsics.checkNotNull(str3);
                canvas.drawText(str3, (((drawHandler.LJII().right - drawHandler.LJII().left) - drawHandler.LJJIJIL.width()) / 2) + drawHandler.LJII().left, drawHandler.LJII().bottom + drawHandler.LJJIJIL.height() + UIUtils.dip2Px(2.0f), (Paint) drawHandler.LJJIJL.getValue());
            }
            canvas.restore();
            return;
        }
        if (C0S4R.LIZ()) {
            if (!drawHandler.LJIIJJI) {
                return;
            }
            drawHandler.LIZJ(canvas, model);
            return;
        }
        if (!drawHandler.LJIIIIZZ && !drawHandler.LJIILL && !drawHandler.LJIILLIIL && !drawHandler.LJIIZILJ) {
            return;
        }
        if (drawHandler.LJIIJJI) {
            drawHandler.LIZJ(canvas, model);
        }
        if (drawHandler.LJIIL && drawHandler.LJJIL.size() > 1) {
            return;
        }
        if (drawHandler.LJIIL) {
            paintLJI = (Paint) drawHandler.LJJIIZI.getValue();
        } else {
            paintLJI = drawHandler.LJI();
        }
        drawHandler.LJIIJJI(model);
        canvas.save();
        canvas.rotate(-model.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
        RectF rectFLJII = drawHandler.LJII();
        float f = drawHandler.LJ;
        canvas.drawRoundRect(rectFLJII, f, f, paintLJI);
        canvas.restore();
        if (drawHandler.LJIILL && !drawHandler.LJIIL) {
            drawHandler.LIZ(canvas, model);
        }
        if (drawHandler.LJIILLIIL && !drawHandler.LJIIL) {
            String subtitlesId = model.getSubtitlesId();
            if (subtitlesId == null || subtitlesId.length() == 0 || ((c733290Siq = drawHandler.LIZJ) != null && c733290Siq.LJJIIJ)) {
                canvas.save();
                PointF pointFLJIIIZ = TextTemplateStickerDrawHandler.LJIIIZ(drawHandler.LJII().right, drawHandler.LJII().bottom, -model.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(drawHandler.LIZ.getResources(), R.drawable.__res_0x7f085c96);
                Intrinsics.checkNotNull(bitmapDecodeResource);
                Bitmap bitmapLJIIIIZZ = TextTemplateStickerDrawHandler.LJIIIIZZ(bitmapDecodeResource, -model.getRotation());
                float f2 = BaseSticker.I / 2;
                float width = (bitmapLJIIIIZZ.getWidth() / bitmapDecodeResource.getWidth()) * f2;
                Rect rect = drawHandler.LJJI;
                float f3 = pointFLJIIIZ.x;
                float f4 = pointFLJIIIZ.y;
                rect.set((int) (f3 - f2), (int) (f4 - f2), (int) (f3 + f2), (int) (f4 + f2));
                Rect rect2 = drawHandler.LJJIFFI;
                float f5 = pointFLJIIIZ.x;
                float f6 = pointFLJIIIZ.y;
                rect2.set((int) (f5 - width), (int) (f6 - width), (int) (f5 + width), (int) (f6 + width));
                canvas.drawBitmap(bitmapLJIIIIZZ, (Rect) null, drawHandler.LJJIFFI, drawHandler.LJI());
                drawHandler.LJIIJ(drawHandler.LJJI, drawHandler.LJJII);
                if (C734750SlC.LIZ) {
                    drawHandler.LIZLLL().setColor(-65536);
                    canvas.drawRect(drawHandler.LJJII, drawHandler.LIZLLL());
                }
                canvas.restore();
            }
            if (!drawHandler.LJIIJ && !C733590SjK.LIZJ(model)) {
                drawHandler.LIZIZ(canvas, model);
            }
        }
        if (!drawHandler.LJIIZILJ) {
            return;
        }
        drawHandler.LIZ(canvas, model);
        if (!drawHandler.LJIIJ) {
            drawHandler.LIZIZ(canvas, model);
        }
        if (!drawHandler.LJIILIIL) {
            return;
        }
        canvas.save();
        PointF pointFLJIIIZ2 = TextTemplateStickerDrawHandler.LJIIIZ(drawHandler.LJII().left, drawHandler.LJII().bottom, -model.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(drawHandler.LIZ.getResources(), R.drawable.__res_0x7f085c91);
        Intrinsics.checkNotNull(bitmapDecodeResource2);
        Bitmap bitmapLJIIIIZZ2 = TextTemplateStickerDrawHandler.LJIIIIZZ(bitmapDecodeResource2, -model.getRotation());
        float f7 = BaseSticker.I / 2;
        float width2 = (bitmapLJIIIIZZ2.getWidth() / bitmapDecodeResource2.getWidth()) * f7;
        Rect rect3 = drawHandler.LJJIII;
        float f8 = pointFLJIIIZ2.x;
        float f9 = pointFLJIIIZ2.y;
        rect3.set((int) (f8 - f7), (int) (f9 - f7), (int) (f8 + f7), (int) (f9 + f7));
        Rect rect4 = drawHandler.LJJIIJ;
        float f10 = pointFLJIIIZ2.x;
        float f11 = pointFLJIIIZ2.y;
        rect4.set((int) (f10 - width2), (int) (f11 - width2), (int) (f10 + width2), (int) (f11 + width2));
        canvas.drawBitmap(bitmapLJIIIIZZ2, (Rect) null, drawHandler.LJJIIJ, drawHandler.LJI());
        drawHandler.LJIIJ(drawHandler.LJJIII, drawHandler.LJJIIJZLJL);
        canvas.restore();
    }

    public final boolean LJII(float f, float f2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (!drawHandler.LJIILIIL) {
            return false;
        }
        RectF rectF = drawHandler.LJJIIJZLJL;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    public final boolean LJIIIIZZ(float f, float f2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.getClass();
        RectF rectF = drawHandler.LJIJJ;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    public final void LJIJJLI(TextTemplateStickerModel model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.getClass();
        drawHandler.LIZIZ = model;
        getDrawHandler().LJIIJJI(model);
        if (z) {
            invalidate();
        }
    }

    public final boolean LJIIIZ(float f, float f2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (!drawHandler.LIZIZ.getEditable() || drawHandler.LJIIJ) {
            return false;
        }
        RectF rectF = drawHandler.LJJ;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    public final boolean LJIIJ(float f, float f2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.getClass();
        RectF rectF = drawHandler.LJJII;
        if (!new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2)) {
            return false;
        }
        if (!drawHandler.LJIIIIZZ && !drawHandler.LJIILL && !drawHandler.LJIILLIIL && !drawHandler.LJIIZILJ) {
            return false;
        }
        return true;
    }

    public final int LJIIJJI(float f, float f2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        if (drawHandler.LJIIJJI) {
            PointF pointFLJIIIZ = TextTemplateStickerDrawHandler.LJIIIZ(f, f2, drawHandler.LIZIZ.getRotation(), drawHandler.LJII().centerX(), drawHandler.LJII().centerY());
            int i = 0;
            if (FixNewTextTemplateBug.LIZ()) {
                for (Object obj : CollectionsKt___CollectionsKt.sortedWith(drawHandler.LJJIL, new AComparatorS55S0000000_1(15))) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RectF rectF = (RectF) obj;
                    if (rectF.contains(pointFLJIIIZ.x, pointFLJIIIZ.y)) {
                        return drawHandler.LJJIL.indexOf(rectF);
                    }
                    i = i2;
                }
                return -1;
            }
            for (Object obj2 : CollectionsKt___CollectionsKt.reversed(drawHandler.LJJIL)) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF2 = (RectF) obj2;
                if (rectF2.contains(pointFLJIIIZ.x, pointFLJIIIZ.y)) {
                    return drawHandler.LJJIL.indexOf(rectF2);
                }
                i = i3;
            }
            return -1;
        }
        return -1;
    }

    public final void LJIJ(boolean z, boolean z2) {
        TextTemplateStickerDrawHandler drawHandler = getDrawHandler();
        drawHandler.LJIIIZ = false;
        drawHandler.LJIILL = true;
        drawHandler.LJIILIIL = false;
        if (!z && this.a.LIZ.LJJII) {
            TextTemplateStickerDrawHandler drawHandler2 = getDrawHandler();
            drawHandler2.LJIIIZ = false;
            drawHandler2.LJIILLIIL = true;
            drawHandler2.LJIILIIL = false;
        }
        C732290ShE c732290ShE = this.a;
        if (c732290ShE.LIZ.LJJIJLIJ) {
            if (z2) {
                getDrawHandler().LJIIJ = true;
            } else if (C733590SjK.LIZJ(c732290ShE.LIZIZ)) {
                TextTemplateStickerDrawHandler drawHandler3 = getDrawHandler();
                drawHandler3.LJIIIIZZ = false;
                drawHandler3.LJIIIZ = false;
                drawHandler3.LJIILL = false;
                drawHandler3.LJIILLIIL = false;
                drawHandler3.LJIIZILJ = false;
            } else if (C733590SjK.LIZ(this.a.LIZIZ)) {
                getDrawHandler().LJIILIIL = false;
            } else {
                getDrawHandler().LJIILIIL = true;
                getDrawHandler().LJIIJ = false;
                TextTemplateStickerDrawHandler drawHandler4 = getDrawHandler();
                drawHandler4.LJIIIZ = false;
                drawHandler4.LJIIZILJ = true;
            }
        }
        if (!this.a.LIZIZ.getEditable()) {
            getDrawHandler().LJIIJ = true;
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C734700Sl7(Context context, C732290ShE model, C734710Sl8 coordinateTransformer) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.a = model;
        this.b = coordinateTransformer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(context, this, 10));
    }
}
