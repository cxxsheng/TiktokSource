package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671560QFr extends AvatarImageView {
    public int A;
    public final Paint B;
    public final Paint C;
    public final Path r;
    public final Path s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2014t;
    public float u;
    public float v;
    public float w;
    public String x;
    public float y;
    public int z;

    public final Paint getMPaint() {
        return this.B;
    }

    public final Paint getTextPaint() {
        return this.C;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public C671560QFr(Context context) {
        super(context);
        this.r = new Path();
        this.s = new Path();
        this.x = "";
        Paint paint = new Paint(1);
        this.B = paint;
        this.C = new Paint(1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageView, com.ss.android.ugc.aweme.base.ui.CircleImageView, com.ss.android.ugc.aweme.base.ui.AnimatedImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.SupportTransparentAvatarImageView", "com_ss_android_ugc_aweme_im_widget_SupportTransparentAvatarImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CircleImageView, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f2014t) {
            this.r.reset();
            this.s.reset();
            this.r.addRect(0.0f, 0.0f, getWidth(), getHeight(), Path.Direction.CW);
            this.s.addCircle((getWidth() / 2) + this.u, (getHeight() / 2) + this.v, this.w, Path.Direction.CW);
            this.r.op(this.s, Path.Op.DIFFERENCE);
            canvas.clipPath(this.r);
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.x)) {
            return;
        }
        this.C.reset();
        this.C.setColor(this.A);
        canvas.drawCircle(getWidth() * 0.5f, getWidth() * 0.5f, getWidth() * 0.5f, this.C);
        this.C.reset();
        this.C.setTextSize(this.y);
        this.C.setColor(this.z);
        this.C.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        float fMeasureText = this.C.measureText(this.x);
        Paint.FontMetrics fontMetrics = this.C.getFontMetrics();
        float f = 2;
        float f2 = fontMetrics.descent;
        canvas.drawText(this.x, (getWidth() - fMeasureText) / f, ((getHeight() / f) + ((f2 - fontMetrics.ascent) / f)) - f2, this.C);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
