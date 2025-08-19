package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewTreeObserverOnDrawListenerC2268908o0 extends View implements ViewTreeObserver.OnDrawListener {
    public final boolean a;
    public final float b;
    public final Paint c;
    public final Paint d;
    public final Paint e;

    private final String getBgColor() {
        if (this.a) {
            return "#30000000";
        }
        return "#03161823";
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        String str;
        String str2;
        if (this.a) {
            str = "#FFCD93";
            str2 = "#FFA846";
        } else {
            str = "#FFA843";
            str2 = "#FF9114";
        }
        float width = getWidth() / 2.0f;
        this.c.setShader(new LinearGradient(width * 1.5f, width * 0.13f, width * 0.5f, width * 1.87f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), Shader.TileMode.CLAMP));
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            TimonTransmit.android_view_View_post(this, new Runnable(viewTreeObserver, this) { // from class: X.08o1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        canvas.drawCircle(width, width, width, this.e);
        canvas.drawCircle(width, width, width - 20.0f, this.d);
        canvas.drawArc(20.0f, 20.0f, getWidth() - 20.0f, getHeight() - 20.0f, -90.0f, (this.b * 360.0f) / 100.0f, false, this.c);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceChallengeProgressViewV2", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceChallengeProgressViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTreeObserverOnDrawListenerC2268908o0(boolean z, float f, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(getViewTreeObserver(), this);
        Paint paint = new Paint(1);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBA825"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(15.0f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.c = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DEBA825"));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(15.0f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(getBgColor()));
        paint3.setStyle(Paint.Style.FILL);
        this.e = paint3;
    }
}
