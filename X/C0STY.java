package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STY extends View {
    public final Paint a;
    public final TextPaint b;
    public final float c;
    public final Drawable d;
    public float e;
    public float f;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0STY(Context context) {
        int iLIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        TextPaint textPaint = new TextPaint();
        this.b = textPaint;
        Integer numLJII = ThemeStore.LJII();
        if (numLJII != null) {
            iLIZ = numLJII.intValue();
        } else {
            iLIZ = C0SW1.LIZ(1.0f);
        }
        this.c = iLIZ;
        this.d = context.getDrawable(R.drawable.__res_0x7f0829ca);
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#202020"));
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(C0SW1.LIZLLL(10.0f));
        textPaint.setStrokeWidth(C0SW1.LIZ(1.0f));
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent != null) {
            float f = this.e;
            float f2 = this.f;
            float x = motionEvent.getX();
            zOnTouchEvent = true;
            if (f <= x && x <= f2) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
            } else {
                zOnTouchEvent = false;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.au.NullAudioItemView", "com_ss_ugc_android_editor_track_fuctiontrack_audio_NullAudioItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
