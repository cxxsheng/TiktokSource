package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.view.RadiusLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769470U0g extends RelativeLayout {
    public static final float g = TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float h = TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float i = TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final RectF a;
    public final float b;
    public boolean c;
    public final Path d;
    public final Paint e;
    public final AppCompatImageView f;

    private final float getOneThumbHeight() {
        return h;
    }

    public final boolean getMShowStroke() {
        return this.c;
    }

    public final float getOneThumbWidth() {
        return g;
    }

    public final AppCompatImageView getVideoCoverView() {
        return this.f;
    }

    public final void setMShowStroke(boolean z) {
        this.c = z;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.c) {
            this.d.reset();
            Path path = this.d;
            RectF rectF = this.a;
            float f = this.b;
            path.addRoundRect(rectF, f, f, Path.Direction.CCW);
            canvas.drawPath(this.d, this.e);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.RecommendCoverElementView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_RecommendCoverElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C769470U0g(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.d = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        paint.setStrokeWidth(i);
        this.e = paint;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f = appCompatImageView;
        RadiusLayout radiusLayout = new RadiusLayout(context, null, 0);
        radiusLayout.setRoundDp(4.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) g, (int) h);
        layoutParams.addRule(13);
        addView(radiusLayout, layoutParams);
        radiusLayout.addView(appCompatImageView, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void setVideoCoverFrameView(Bitmap bitmap) {
        int iWidth;
        int iHeight;
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            Rect rectLIZ = LIZ(bitmap.getWidth(), bitmap.getHeight());
            if (rectLIZ.width() <= 0) {
                iWidth = (int) getOneThumbWidth();
            } else {
                iWidth = rectLIZ.width();
            }
            if (rectLIZ.height() <= 0) {
                iHeight = (int) getOneThumbHeight();
            } else {
                iHeight = rectLIZ.height();
            }
            if (iWidth > 0 && iHeight > 0) {
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iWidth, iHeight, true));
                Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
                roundedBitmapDrawableCreate.setCornerRadius(this.b);
                this.f.setImageDrawable(roundedBitmapDrawableCreate);
            }
        }
    }

    public final void setVideoCoverFrameViewWithPath(RecommendCoverElementBean elementBean) {
        int oneThumbWidth;
        float oneThumbHeight;
        int iHeight;
        Intrinsics.checkNotNullParameter(elementBean, "elementBean");
        String thumbBitmapPath = elementBean.getThumbBitmapPath();
        if (thumbBitmapPath != null && thumbBitmapPath.length() > 0) {
            if (elementBean.getThumbBitmapWidth() > 0 && elementBean.getThumbBitmapHeight() > 0) {
                Rect rectLIZ = LIZ(elementBean.getThumbBitmapWidth(), elementBean.getThumbBitmapHeight());
                if (rectLIZ.width() <= 0) {
                    oneThumbWidth = (int) getOneThumbWidth();
                } else {
                    oneThumbWidth = rectLIZ.width();
                }
                if (rectLIZ.height() <= 0) {
                    oneThumbHeight = getOneThumbHeight();
                } else {
                    iHeight = rectLIZ.height();
                    if (oneThumbWidth <= 0 && iHeight > 0) {
                        String thumbBitmapPath2 = elementBean.getThumbBitmapPath();
                        Intrinsics.checkNotNull(thumbBitmapPath2);
                        this.f.setImageBitmap(C540660L2f.LIZ(thumbBitmapPath2, new int[]{oneThumbWidth, iHeight}));
                        return;
                    }
                }
            } else {
                oneThumbWidth = (int) getOneThumbWidth();
                oneThumbHeight = getOneThumbHeight();
            }
            iHeight = (int) oneThumbHeight;
            if (oneThumbWidth <= 0) {
            }
        }
    }

    public final Rect LIZ(int i2, int i3) {
        int i4;
        int i5;
        float oneThumbWidth = getOneThumbWidth();
        float oneThumbHeight = getOneThumbHeight();
        if (i3 * oneThumbWidth > i2 * oneThumbHeight) {
            i4 = (int) oneThumbHeight;
            i5 = (i2 * i4) / i3;
        } else {
            int i6 = (int) oneThumbWidth;
            i4 = (i3 * i6) / i2;
            i5 = i6;
        }
        return new Rect(0, 0, i5, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        RectF rectF = this.a;
        float f = i;
        rectF.set(f / 2.0f, f / 2.0f, i2 - (f / 2.0f), i3 - (f / 2.0f));
    }
}
