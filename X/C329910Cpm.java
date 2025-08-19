package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Cpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329910Cpm extends RoundedFrameLayout {
    public final InterfaceC329980Cpt a;
    public final Paint b;
    public final RectF c;
    public TextView d;
    public View e;
    public FrameLayout f;
    public ECDraweeView g;
    public boolean h;
    public C10937049k i;

    public final ECDraweeView getIvCover() {
        return this.g;
    }

    public final TextView getTvBottomLeft() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvBottomLeft");
        return null;
    }

    public final FrameLayout getVideoContainer() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
        return null;
    }

    public final void setIvCover(ECDraweeView eCDraweeView) {
        this.g = eCDraweeView;
    }

    public final void setTvBottomLeft(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
    }

    public final void setVideoContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.f = frameLayout;
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(this.c, getBorderRadius(), getBorderRadius(), this.b);
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.float.VideoViewWrapper", "com_bytedance_android_shopping_anchorv4_video_float_VideoViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iIntValue;
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        if (!this.a.getParams().LJ.LIZJ) {
            super.onMeasure(i, i2);
            return;
        }
        C329630CpK c329630CpK = this.a.getParams().LIZLLL.LJ;
        Integer numLJIIIZ = c329630CpK.LJIIIZ();
        int iIntValue2 = 0;
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZJ = c329630CpK.LIZJ();
        if (numLIZJ != null) {
            iIntValue2 = numLIZJ.intValue();
        }
        if (iIntValue > 0 && iIntValue2 > 0) {
            if (iIntValue > iIntValue2) {
                int i3 = C329870Cpi.f;
                iCoerceAtLeast2 = C329870Cpi.f;
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((iIntValue2 / iIntValue) * iCoerceAtLeast2), C329870Cpi.g);
            } else {
                int i4 = C329870Cpi.f;
                iCoerceAtLeast = C329870Cpi.f;
                iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((iIntValue / iIntValue2) * iCoerceAtLeast), C329870Cpi.g);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast2, 1073741824), View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, 1073741824));
            return;
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C329910Cpm(Context context, InterfaceC329980Cpt ability) {
        C326560CkN c326560CkN;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.a = ability;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStrokeWidth(C357840Dtj.LIZ(Double.valueOf(1.5d)));
        paint.setStyle(Paint.Style.STROKE);
        this.b = paint;
        this.c = new RectF();
        FrameLayout frameLayout = new FrameLayout(getContext());
        setVideoContainer(frameLayout);
        addView(frameLayout, -1, -1);
        String str = ability.getParams().LJ.LJ;
        if (str != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
            this.g = eCDraweeView;
            GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            ECFrescoHelper.bindImage(eCDraweeView, str);
            addView(eCDraweeView, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(new View(getContext()) { // from class: X.049k
            public final Paint a;
            public final RectF b;
            public final Paint c;

            @Override // android.view.View
            public final void dispatchDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.dispatchDraw(canvas);
                canvas.drawRect(this.b, this.a);
                if (this.d.h) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
                }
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.float.VideoViewWrapper$initView$3", "com_bytedance_android_shopping_anchorv4_video_float_VideoViewWrapper$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                this.d.i = this;
                Paint paint2 = new Paint();
                paint2.setStyle(Paint.Style.FILL);
                this.a = paint2;
                this.b = new RectF();
                Paint paint3 = new Paint();
                paint3.setStyle(Paint.Style.FILL);
                paint3.setColor(504764451);
                this.c = paint3;
            }

            @Override // android.view.View
            public final void onSizeChanged(int i, int i2, int i3, int i4) {
                super.onSizeChanged(i, i2, i3, i4);
                this.b.set(0.0f, i2 - C357840Dtj.LIZ(26), i, i2);
                Paint paint2 = this.a;
                RectF rectF = this.b;
                paint2.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, 0, 1711276032, Shader.TileMode.CLAMP));
            }
        }, -1, -1);
        TextView textView = new TextView(getContext());
        setTvBottomLeft(textView);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        C337470D4s.LJIIIIZZ(12, textView);
        textView.setShadowLayer(DimensUtilKt.getDpFloat(2), DimensUtilKt.getDpFloat(1), DimensUtilKt.getDpFloat(1), 872415232);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = C357840Dtj.LIZ(6);
        C329710CpS params = ability.getParams();
        if (params != null && (c326560CkN = params.LJII) != null && !c326560CkN.LIZLLL) {
            layoutParams.leftMargin = C357840Dtj.LIZ(6);
            layoutParams.gravity = 83;
        } else {
            layoutParams.gravity = 81;
            layoutParams.leftMargin = 0;
        }
        addView(textView, layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.__res_0x7f08042f);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e = imageView;
        imageView.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(imageView, layoutParams2);
    }
}
