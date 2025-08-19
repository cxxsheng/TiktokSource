package com.bytedance.android.gamecp.common.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CornerHoleHSImageView extends HSImageView {
    public RectF a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public float e;
    public int f;
    public int g;
    public float h;
    public float i;
    public final Lazy j;

    public final int getDirection() {
        return this.f;
    }

    public final float getRadius() {
        return this.e;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes28.dex */
    public static final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction BOTTOM_LEFT;
        public static final Direction BOTTOM_RIGHT;
        public static final Direction NONE;
        public static final Direction TOP_LEFT;
        public static final Direction TOP_RIGHT;

        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        static {
            Direction direction = new Direction("NONE", 0);
            NONE = direction;
            Direction direction2 = new Direction("TOP_LEFT", 1);
            TOP_LEFT = direction2;
            Direction direction3 = new Direction("TOP_RIGHT", 2);
            TOP_RIGHT = direction3;
            Direction direction4 = new Direction("BOTTOM_LEFT", 3);
            BOTTOM_LEFT = direction4;
            Direction direction5 = new Direction("BOTTOM_RIGHT", 4);
            BOTTOM_RIGHT = direction5;
            Direction[] directionArr = {direction, direction2, direction3, direction4, direction5};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public Direction(String str, int i) {
        }
    }

    private final Path getDstPath() {
        return (Path) this.b.getValue();
    }

    private final Paint getPathPaint() {
        return (Paint) this.d.getValue();
    }

    private final Path getSrcPath() {
        return (Path) this.c.getValue();
    }

    private final PorterDuffXfermode getXFerMode() {
        return (PorterDuffXfermode) this.j.getValue();
    }

    public final void LJIIL() {
        setRadius(0.0f);
        setDirection(Direction.NONE.ordinal());
        postInvalidate();
    }

    public final void setRadius(float f) {
        this.e = f;
        LJI(getMeasuredWidth(), getMeasuredHeight());
        postInvalidate();
    }

    @Override // com.bytedance.android.gamecp.common.ui.HSImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.CornerHoleHSImageView", "com_bytedance_android_gamecp_common_ui_CornerHoleHSImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDirection(int i) {
        if (i >= Direction.NONE.ordinal() && i <= Direction.BOTTOM_RIGHT.ordinal()) {
            this.f = i;
            LJI(getMeasuredWidth(), getMeasuredHeight());
            postInvalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f != Direction.NONE.ordinal() && this.e != 0.0f) {
            RectF rectF = this.a;
            if (rectF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rectF");
                rectF = null;
            }
            int iSaveLayer = canvas.saveLayer(rectF, getPathPaint());
            super.onDraw(canvas);
            getPathPaint().setXfermode(getXFerMode());
            getSrcPath().op(getDstPath(), Path.Op.INTERSECT);
            canvas.drawPath(getSrcPath(), getPathPaint());
            getPathPaint().setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CornerHoleHSImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(73));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(74));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(10));
        Direction direction = Direction.NONE;
        this.f = direction.ordinal();
        this.g = 0;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(33));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040116, R.attr.__res_0x7f04065a, R.attr.__res_0x7f04065b, R.attr.__res_0x7f04065c, R.attr.__res_0x7f04065d});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setDirection(typedArrayObtainStyledAttributes.getInt(3, direction.ordinal()));
            this.g = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.h = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.i = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            setRadius(typedArrayObtainStyledAttributes.getDimension(4, 0.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void LJI(int i, int i2) {
        float f;
        float f2;
        float f3;
        if (this.e != 0.0f && this.f != Direction.NONE.ordinal()) {
            int i3 = this.g;
            int i4 = this.f;
            if (i4 == Direction.TOP_LEFT.ordinal()) {
                if ((i3 & 2) > 0) {
                    f = this.e + 0.0f;
                } else {
                    f = 0.0f;
                }
                if ((i3 & 1) > 0) {
                    f3 = this.e;
                    f2 = f3 + 0.0f;
                }
                f2 = 0.0f;
            } else if (i4 == Direction.TOP_RIGHT.ordinal()) {
                f2 = i;
                if ((i3 & 2) > 0) {
                    f = this.e + 0.0f;
                } else {
                    f = 0.0f;
                }
                if ((i3 & 4) > 0) {
                    f2 -= this.e;
                }
            } else if (i4 == Direction.BOTTOM_LEFT.ordinal()) {
                f = i2;
                if ((i3 & 8) > 0) {
                    f -= this.e;
                }
                if ((i3 & 1) > 0) {
                    f3 = this.e;
                    f2 = f3 + 0.0f;
                }
                f2 = 0.0f;
            } else if (i4 == Direction.BOTTOM_RIGHT.ordinal()) {
                f2 = i;
                f = i2;
                if ((i3 & 8) > 0) {
                    f -= this.e;
                }
                if ((i3 & 4) > 0) {
                    f2 -= this.e;
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            float f4 = this.h;
            if (f4 != 0.0f) {
                f2 += f4;
            }
            float f5 = this.i;
            if (f5 != 0.0f) {
                f += f5;
            }
            getDstPath().addCircle(f2, f, this.e, Path.Direction.CW);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a = new RectF(0.0f, 0.0f, i, i2);
        getDstPath().reset();
        LJI(i, i2);
        getSrcPath().reset();
        Path srcPath = getSrcPath();
        RectF rectF = this.a;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rectF");
            rectF = null;
        }
        srcPath.addRect(rectF, Path.Direction.CW);
    }
}
