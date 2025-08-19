package X;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use TextStickerViewV2 instead")
/* renamed from: X.0SkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734260SkP extends View {
    public TextStickerModel a;
    public boolean b;
    public float c;
    public float d;
    public boolean e;
    public float f;

    private final C497930JXw getMAnimateHandler() {
        throw null;
    }

    private final C734270SkQ getMTextDrawConfig() {
        throw null;
    }

    public C734280SkR getMDrawHandler() {
        throw null;
    }

    public final TextStickerModel getTextModel() {
        return this.a;
    }

    public final float getTextSize() {
        return getMTextDrawConfig().LJIIIIZZ;
    }

    public final RectF getHelpBoxRect() {
        return getMDrawHandler().LIZ();
    }

    public final int getTextNumbers() {
        return getMTextDrawConfig().LIZJ.size();
    }

    public final float getNormalizedHeight() {
        float width = getWidth() * getMTextDrawConfig().LIZIZ;
        C736350Snm.LIZ.getClass();
        return width / C736350Snm.LJII(null);
    }

    public final float getNormalizedWidth() {
        float height = getHeight() * getMTextDrawConfig().LIZIZ;
        C736350Snm.LIZ.getClass();
        return height / C736350Snm.LJII(null);
    }

    public final int getMaxTextLength() {
        int length = 0;
        for (String str : getMTextDrawConfig().LIZJ) {
            if (str.length() > length) {
                length = str.length();
            }
        }
        return length;
    }

    public final void setCenterX(float f) {
        this.c = f;
    }

    public final void setCenterY(float f) {
        this.d = f;
    }

    public final void setIsLeftAxis(boolean z) {
        this.e = z;
    }

    public final void setMaxTBPadding(float f) {
        this.f = f;
    }

    public final void setDrawRotation(float f) {
        getMTextDrawConfig().LIZ = f;
    }

    public final void setDrawScale(float f) {
        getMTextDrawConfig().LIZIZ = f;
    }

    public final void setTextModel(TextStickerModel textStickerModel) {
        Intrinsics.checkNotNullParameter(textStickerModel, "<set-?>");
        this.a = textStickerModel;
    }

    public final void setShowHelpBox(boolean z) {
        getMDrawHandler().LJIIIIZZ = z;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.tex.TextStickerContentView", "com_ss_android_ugc_tools_sticker_text_TextStickerContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getMDrawHandler().LIZ = this.e;
        if (this.f > 0.0f) {
            getMDrawHandler().LIZIZ = this.f;
        }
        C734280SkR mDrawHandler = getMDrawHandler();
        C734270SkQ model = getMTextDrawConfig();
        mDrawHandler.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        TextPaint textPaintLIZIZ = mDrawHandler.LIZIZ();
        boolean z = true;
        if (model.LIZLLL != 4 || model.LJFF) {
            z = false;
        }
        mDrawHandler.LJII = z;
        textPaintLIZIZ.setTypeface(model.LJII);
        mDrawHandler.getClass();
        Intrinsics.throwUninitializedPropertyAccessException("context");
        throw null;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b) {
            this.b = false;
            if (this.a.isInitPosition()) {
                this.c = getMeasuredWidth() / 2.0f;
                this.d = (getMeasuredHeight() - this.a.getFontSize()) / 2.0f;
                this.a.setCenterX(this.c);
                this.a.setCenterY(this.d);
            }
            getMAnimateHandler().getClass();
            throw null;
        }
    }
}
