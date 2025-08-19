package X;

import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656670PiY extends View {
    public final ScrollLyricConfigV2 a;
    public final AObjectS153S0100000_15 b;
    public boolean c;
    public final float d;
    public int e;
    public final RectF f;
    public String g;
    public float h;
    public float i;
    public final Rect j;
    public final float k;
    public boolean l;

    public final ScrollLyricConfigV2 getConfig() {
        return this.a;
    }

    public final float getDBaseLine() {
        return this.d;
    }

    public final boolean getInSweeping() {
        return this.c;
    }

    public final float getMHeight() {
        return this.i;
    }

    public final float getMWidth() {
        return this.h;
    }

    public final boolean getNeedHighLight() {
        return this.l;
    }

    public final int getPos() {
        return this.e;
    }

    public final void setMHeight(float f) {
        this.i = f;
    }

    public final void setMWidth(float f) {
        this.h = f;
    }

    public final void setNeedHighLight(boolean z) {
        this.l = z;
    }

    public final void setPos(int i) {
        this.e = i;
    }

    public final void setInSweeping(boolean z) {
        this.c = z;
        if (z) {
            this.a.LJIIIZ.observeForever(this.b, true);
        } else {
            this.a.LJIIIZ.removeObserver(this.b);
        }
        invalidate();
    }

    public final void setLyricLine(C652880PcR lyricLine) {
        Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
        String str = lyricLine.LIZLLL;
        if (str == null) {
            str = "";
        }
        this.g = str;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyricv2.v.SingleLineLyricViewV2", "com_bytedance_android_livesdk_ktvimpl_base_lyricv2_view_SingleLineLyricViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.h = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.i = measuredHeight;
        String str = this.g;
        if (this.c) {
            float f = 2;
            canvas.drawText(str, this.h / f, (measuredHeight / f) + this.d, this.a.LIZJ);
            canvas.save();
            canvas.clipRect(this.f);
            canvas.drawText(str, this.h / f, (this.i / f) + this.d, this.a.LIZIZ);
            canvas.restore();
            return;
        }
        if (this.l) {
            this.a.LIZJ.getTextBounds(str, 0, str.length(), this.j);
            int iWidth = this.j.width();
            Shader shader = this.a.LIZJ.getShader();
            if (iWidth > (getWidth() / 5) * 3) {
                float height = getHeight() / 2.0f;
                float f2 = this.k;
                Float fValueOf = Float.valueOf(getWidth() - this.k);
                if (fValueOf.floatValue() > 0.0f) {
                    width = fValueOf.floatValue();
                } else {
                    width = getWidth();
                }
                this.a.LIZJ.setShader(new LinearGradient(f2, height, width, height, new int[]{0, -1, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            }
            float f3 = 2;
            canvas.drawText(str, this.h / f3, (this.i / f3) + this.d, this.a.LIZJ);
            this.a.LIZJ.setShader(shader);
            return;
        }
        float f4 = 2;
        canvas.drawText(str, this.h / f4, (measuredHeight / f4) + this.d, this.a.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C656670PiY(Context context, ScrollLyricConfigV2 config) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = new AObjectS153S0100000_15(this, 124);
        Paint.FontMetrics fontMetrics = config.LIZJ.getFontMetrics();
        Intrinsics.checkNotNullExpressionValue(fontMetrics, "getFontMetrics(...)");
        float f = fontMetrics.descent;
        this.d = ((f - fontMetrics.ascent) / 2) - f;
        this.e = -1;
        this.f = new RectF();
        this.g = "";
        this.j = new Rect();
        this.k = UtilityKotlinExtentionsKt.LJIIIZ(38);
    }
}
