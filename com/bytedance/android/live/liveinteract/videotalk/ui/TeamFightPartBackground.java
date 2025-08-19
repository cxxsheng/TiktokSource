package com.bytedance.android.live.liveinteract.videotalk.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeamFightPartBackground extends View {
    public final Paint a;
    public final float b;
    public final int c;
    public final int d;
    public final float e;
    public final boolean f;
    public Shader g;
    public RectF h;
    public Path i;

    private final Shader getShader() {
        if (this.g == null) {
            this.g = new LinearGradient(0.0f, 0.0f, 1.0f * getWidth(), 0.0f, this.c, this.d, Shader.TileMode.CLAMP);
        }
        Shader shader = this.g;
        Intrinsics.checkNotNull(shader, "null cannot be cast to non-null type android.graphics.Shader");
        return shader;
    }

    private final RectF getRoundRect() {
        if (this.h == null) {
            float f = 2;
            float f2 = (this.b * f) + this.e;
            if (this.f) {
                this.h = new RectF((-1) * f2, 0.0f, (getWidth() * 1.0f) - (this.e / f), (getHeight() * 1.0f) - this.e);
            } else {
                this.h = new RectF(this.e / f, 0.0f, (getWidth() * 1.0f) + f2, (getHeight() * 1.0f) - this.e);
            }
        }
        RectF rectF = this.h;
        Intrinsics.checkNotNull(rectF, "null cannot be cast to non-null type android.graphics.RectF");
        return rectF;
    }

    private final Path getRoundRectPath() {
        float fLIZIZ = C1621630sBy.LIZIZ(this.b);
        if (this.i == null) {
            Path path = new Path();
            this.i = path;
            if (this.f) {
                path.addRoundRect(getRoundRect(), new float[]{0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ, 0.0f, 0.0f}, Path.Direction.CW);
            } else {
                path.addRoundRect(getRoundRect(), new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ}, Path.Direction.CW);
            }
        }
        Path path2 = this.i;
        Intrinsics.checkNotNull(path2, "null cannot be cast to non-null type android.graphics.Path");
        return path2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.a;
        if (paint != null) {
            canvas.drawPath(getRoundRectPath(), paint);
        }
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ui.TeamFightPartBackground", "com_bytedance_android_live_liveinteract_videotalk_ui_TeamFightPartBackground_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightPartBackground(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f = true;
        Paint paint = new Paint();
        this.a = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.__res_0x7f0401f2, R.attr.__res_0x7f04058e, R.attr.__res_0x7f040826, R.attr.__res_0x7f040cf3, R.attr.__res_0x7f040d14});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        this.c = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        this.d = color2;
        this.b = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f = z;
        float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.e = dimension;
        if (z) {
            paint.setColor(color2);
        } else {
            paint.setColor(color);
        }
        paint.setStrokeWidth(dimension);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Paint paint;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (paint = this.a) != null) {
            paint.setShader(getShader());
        }
    }
}
