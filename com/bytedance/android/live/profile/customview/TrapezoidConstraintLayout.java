package com.bytedance.android.live.profile.customview;

import X.C0XNL;
import X.C1108430eqE;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TrapezoidConstraintLayout extends ConstraintLayout {
    public boolean a;
    public float b;
    public int c;
    public GradientDrawable.Orientation d;
    public int e;
    public float f;
    public float g;
    public float h;
    public int[] i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6041m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public final float getAcuteAngleDegree() {
        return this.f;
    }

    public final int getAcuteAnglePosition() {
        return this.e;
    }

    public final int[] getColors() {
        return this.i;
    }

    public final GradientDrawable.Orientation getGradientOrientation() {
        return this.d;
    }

    public final float getLeftCornerRadius() {
        return this.g;
    }

    public final float getRightCornerRadius() {
        return this.h;
    }

    public final int getStrokeColor() {
        return this.c;
    }

    public final float getStrokeWidth() {
        return this.b;
    }

    public final void D1() {
        this.a = true;
        setWillNotDraw(false);
    }

    private final RectF getDrawRect() {
        return (RectF) this.l.getValue();
    }

    private final Paint getFillPaint() {
        return (Paint) this.j.getValue();
    }

    private final Path getRoundPath() {
        return (Path) this.f6041m.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.k.getValue();
    }

    private final Path getTempAcuteAnglePath() {
        return (Path) this.q.getValue();
    }

    private final Path getTempAcuteAnglePathRaw() {
        return (Path) this.p.getValue();
    }

    private final Paint getTempAnglePaint() {
        return (Paint) this.o.getValue();
    }

    private final Path getTempRoundRectPath() {
        return (Path) this.n.getValue();
    }

    public final void reset() {
        setStrokeWidth(0.0f);
        setStrokeColor(0);
        setGradientOrientation(GradientDrawable.Orientation.TL_BR);
        setAcuteAnglePosition(1);
        setAcuteAngleDegree(90.0f);
        setLeftCornerRadius(0.0f);
        setRightCornerRadius(0.0f);
        setColors(null);
    }

    public final void setAcuteAnglePosition(int i) {
        D1();
        this.e = i;
    }

    public final void setColors(int[] iArr) {
        D1();
        this.i = iArr;
    }

    public final void setLeftCornerRadius(float f) {
        D1();
        this.g = f;
    }

    public final void setRightCornerRadius(float f) {
        D1();
        this.h = f;
    }

    public final void setStrokeColor(int i) {
        D1();
        this.c = i;
    }

    public final void setStrokeWidth(float f) {
        D1();
        this.b = f;
    }

    public final void setAcuteAngleDegree(float f) {
        D1();
        if (f >= 90.0f) {
            f = 90.0f;
        }
        this.f = f;
    }

    public final void setGradientOrientation(GradientDrawable.Orientation value) {
        Intrinsics.checkNotNullParameter(value, "value");
        D1();
        this.d = value;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.cus12.TrapezoidConstraintLayout", "com_bytedance_android_live_profile_customview_TrapezoidConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        CornerPathEffect cornerPathEffect;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            this.a = false;
            getDrawRect().set(0.0f, 0.0f, getWidth(), getHeight());
            int[] iArr = this.i;
            if (iArr == null) {
                iArr = new int[]{0, 0};
            }
            RectF drawRect = getDrawRect();
            switch (C1108430eqE.LIZ[this.d.ordinal()]) {
                case 1:
                    f3 = drawRect.left;
                    f4 = drawRect.top;
                    f2 = drawRect.bottom;
                    f = f3;
                    break;
                case 2:
                    f = drawRect.right;
                    f4 = drawRect.top;
                    f3 = drawRect.left;
                    f2 = drawRect.bottom;
                    break;
                case 3:
                    f = drawRect.right;
                    f2 = drawRect.top;
                    f3 = drawRect.left;
                    f4 = f2;
                    break;
                case 4:
                    f = drawRect.right;
                    f4 = drawRect.bottom;
                    f3 = drawRect.left;
                    f2 = drawRect.top;
                    break;
                case 5:
                    f3 = drawRect.left;
                    f4 = drawRect.bottom;
                    f2 = drawRect.top;
                    f = f3;
                    break;
                case 6:
                    f = drawRect.left;
                    f4 = drawRect.bottom;
                    f3 = drawRect.right;
                    f2 = drawRect.top;
                    break;
                case 7:
                    f = drawRect.left;
                    f2 = drawRect.top;
                    f3 = drawRect.right;
                    f4 = f2;
                    break;
                default:
                    f = drawRect.left;
                    f4 = drawRect.top;
                    f3 = drawRect.right;
                    f2 = drawRect.bottom;
                    break;
            }
            getFillPaint().setShader(new LinearGradient(f, f4, f3, f2, iArr, (float[]) null, Shader.TileMode.CLAMP));
            getStrokePaint().setStrokeWidth(this.b * 2);
            getStrokePaint().setColor(this.c);
            int i = this.e;
            if (i != 0 && i != 3) {
                z = false;
            } else {
                z = true;
            }
            Path tempRoundRectPath = getTempRoundRectPath();
            tempRoundRectPath.reset();
            float f5 = this.g;
            float f6 = this.h;
            float[] fArr = {f5, f5, f6, f6, f6, f6, f5, f5};
            if (z) {
                tempRoundRectPath.addRoundRect(getDrawRect().right * 0.4f, getDrawRect().top, getDrawRect().right, getDrawRect().bottom, fArr, Path.Direction.CW);
            } else {
                tempRoundRectPath.addRoundRect(getDrawRect().left, getDrawRect().top, getDrawRect().right * 0.6f, getDrawRect().bottom, fArr, Path.Direction.CW);
            }
            tempRoundRectPath.close();
            Paint tempAnglePaint = getTempAnglePaint();
            if (z) {
                cornerPathEffect = new CornerPathEffect(this.g);
            } else {
                cornerPathEffect = new CornerPathEffect(this.h);
            }
            tempAnglePaint.setPathEffect(cornerPathEffect);
            Path tempAcuteAnglePathRaw = getTempAcuteAnglePathRaw();
            tempAcuteAnglePathRaw.reset();
            float fHeight = (float) (getDrawRect().height() * Math.tan(Math.toRadians(90 - this.f)));
            int i2 = this.e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            tempAcuteAnglePathRaw.moveTo(fHeight, getDrawRect().top);
                            tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.6f, getDrawRect().top);
                            tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.6f, getDrawRect().bottom);
                            tempAcuteAnglePathRaw.lineTo(getDrawRect().left, getDrawRect().bottom);
                            tempAcuteAnglePathRaw.close();
                        }
                    } else {
                        tempAcuteAnglePathRaw.moveTo(getDrawRect().right * 0.4f, getDrawRect().top);
                        tempAcuteAnglePathRaw.lineTo(getDrawRect().right - fHeight, getDrawRect().top);
                        tempAcuteAnglePathRaw.lineTo(getDrawRect().right, getDrawRect().bottom);
                        tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.4f, getDrawRect().bottom);
                        tempAcuteAnglePathRaw.close();
                    }
                } else {
                    tempAcuteAnglePathRaw.moveTo(getDrawRect().right * 0.4f, getDrawRect().top);
                    tempAcuteAnglePathRaw.lineTo(getDrawRect().right, getDrawRect().top);
                    tempAcuteAnglePathRaw.lineTo(getDrawRect().right - fHeight, getDrawRect().bottom);
                    tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.4f, getDrawRect().bottom);
                    tempAcuteAnglePathRaw.close();
                }
            } else {
                tempAcuteAnglePathRaw.moveTo(getDrawRect().left, getDrawRect().top);
                tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.6f, getDrawRect().top);
                tempAcuteAnglePathRaw.lineTo(getDrawRect().right * 0.6f, getDrawRect().bottom);
                tempAcuteAnglePathRaw.lineTo(fHeight, getDrawRect().bottom);
                tempAcuteAnglePathRaw.close();
            }
            Path tempAcuteAnglePath = getTempAcuteAnglePath();
            tempAnglePaint.getFillPath(tempAcuteAnglePathRaw, tempAcuteAnglePath);
            getRoundPath().op(tempRoundRectPath, tempAcuteAnglePath, Path.Op.UNION);
        }
        canvas.save();
        canvas.clipPath(getRoundPath());
        canvas.drawPath(getRoundPath(), getFillPaint());
        super.draw(canvas);
        if (getStrokePaint().getStrokeWidth() > 0.0f) {
            canvas.drawPath(getRoundPath(), getStrokePaint());
        }
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrapezoidConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrapezoidConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = GradientDrawable.Orientation.TL_BR;
        this.e = 1;
        this.f = 90.0f;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(21));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(23));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(20));
        this.f6041m = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(22));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(27));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(26));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(25));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(24));
    }
}
