package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1103404Dd extends RelativeLayout {
    public final float a;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final RectF e;
    public final RectF f;
    public Function1<? super HashMap<String, Object>, Unit> g;
    public int h;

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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.variant.VariantClipView", "com_ss_android_ad_splash_button_variant_VariantClipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1103404Dd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        float fLIZIZ = C0X7D.LIZIZ(1.5f, this);
        this.a = fLIZIZ;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-2130706433);
        paint.setStrokeWidth(fLIZIZ);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.c = paint2;
        this.d = new Path();
        this.e = new RectF();
        this.f = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.e.set(0.0f, 0.0f, getWidth(), getHeight());
        float f = 2;
        float fHeight = this.e.height() / f;
        this.d.addRoundRect(this.e, fHeight, fHeight, Path.Direction.CW);
        canvas.clipPath(this.d);
        canvas.drawRoundRect(this.e, fHeight, fHeight, this.c);
        RectF rectF = this.f;
        float f2 = this.a;
        rectF.set(f2 / f, f2 / f, getWidth() - (this.a / f), getHeight() - (this.a / f));
        canvas.drawRoundRect(this.f, fHeight, fHeight, this.b);
    }
}
