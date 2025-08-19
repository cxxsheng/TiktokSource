package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847520X6l extends RelativeLayout {
    public final int a;
    public final Path b;
    public final Region c;
    public final Paint d;
    public final Paint e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2427m;
    public final float n;
    public final float o;
    public final int p;
    public final int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public AnimatorSet f2428t;
    public boolean u;
    public final long v;
    public final C21348218Zp w;
    public final ImageView x;

    public final ImageView getImageView() {
        return this.x;
    }

    public final C21348218Zp getImageViewWrapper() {
        return this.w;
    }

    public Region getTouchRegionInView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f2428t;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.u = false;
        this.f = this.h;
        this.i = this.j;
        invalidate();
    }

    public final void LIZ() {
        this.e.setShader(new LinearGradient(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight() * 0.41f, this.r, this.s, Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f - this.i, this.d);
        this.e.setStrokeWidth(this.i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f - (this.i / 2), this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L48
            int r0 = r7.getAction()
            if (r0 == 0) goto L31
            r3 = 1
            if (r0 == r3) goto L1a
            boolean r3 = super.onTouchEvent(r7)
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L6e
            boolean r5 = r0.booleanValue()
            goto L4a
        L1a:
            android.graphics.Region r2 = r6.c
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto Lf
            boolean r3 = super.onTouchEvent(r7)
            goto Lf
        L31:
            android.graphics.Region r2 = r6.c
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto L48
            boolean r3 = super.onTouchEvent(r7)
            goto Lf
        L48:
            r3 = 0
            goto Lf
        L4a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L61
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L61
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L61
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L61
            return r5
        L61:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ad.spl.parallax.ParallaxRippleCircleButton"
            java.lang.String r0 = "com_ss_android_ad_splash_parallax_ParallaxRippleCircleButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6d:
            return r5
        L6e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C847520X6l.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public C847520X6l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
        this.a = C0X7D.LIZLLL(324, this);
        this.b = new Path();
        this.c = new Region();
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2BFFFFFF");
        this.f2427m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF");
        this.n = 0.5f;
        this.o = 1.0f;
        this.p = 255;
        this.q = 26;
        this.r = Color.argb(255, 255, 255, 255);
        this.s = Color.argb(26, 255, 255, 255);
        this.v = 1000L;
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext()");
        C21348218Zp c21348218Zp = new C21348218Zp(context2);
        ImageView imageViewLIZ = c21348218Zp.LIZ(null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(78, imageViewLIZ), C0X7D.LIZLLL(78, imageViewLIZ));
        layoutParams.setMargins(0, 0, 0, C0X7D.LIZLLL(12, imageViewLIZ));
        layoutParams.addRule(2, R.id.yti);
        layoutParams.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams);
        imageViewLIZ.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.x = imageViewLIZ;
        this.w = c21348218Zp;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(this.a, View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i2)));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        setTranslationY(0.25f * f);
        float fMin = Math.min(i, i2) / 2;
        this.g = fMin;
        this.h = 0.89f * fMin;
        this.j = C0X7D.LIZIZ(15.0f, this);
        this.k = C0X7D.LIZIZ(2.0f, this);
        this.f = this.h;
        this.i = this.j;
        this.b.reset();
        this.b.addCircle(i / 2.0f, f / 2.0f, fMin, Path.Direction.CW);
        this.c.setPath(this.b, new Region(0, 0, i, i2));
        this.d.setShader(new LinearGradient(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight() * 0.62f, this.l, this.f2427m, Shader.TileMode.CLAMP));
        LIZ();
    }
}
