package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.04D3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04D3 extends View {
    public static final /* synthetic */ int h = 0;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Map<String, C04D4> d;
    public Map<Object, ? extends Object> e;
    public final float f;
    public final float g;

    private final int getRandomSaturatedColor() {
        int iNextInt;
        int iNextInt2;
        Random.Default r7 = Random.Default;
        int iNextInt3 = r7.nextInt(3);
        int iNextInt4 = 255;
        if (iNextInt3 == 0) {
            iNextInt = 255;
        } else {
            iNextInt = r7.nextInt(128, 256);
            if (iNextInt3 == 1) {
                iNextInt2 = 255;
            }
            iNextInt4 = r7.nextInt(128, 256);
            return Color.rgb(iNextInt, iNextInt2, iNextInt4);
        }
        iNextInt2 = r7.nextInt(128, 256);
        if (iNextInt3 != 2) {
            iNextInt4 = r7.nextInt(128, 256);
        }
        return Color.rgb(iNextInt, iNextInt2, iNextInt4);
    }

    public final float LIZJ(float f) {
        return f * getResources().getDisplayMetrics().density;
    }

    public final void setLogText(Map<Object, ? extends Object> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        this.e = logMap;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.lan.LandscapePositionDebugView", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_landscape_LandscapePositionDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04D3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint paint3 = new Paint();
        this.c = paint3;
        this.d = new LinkedHashMap();
        this.e = MapsKt__MapsKt.emptyMap();
        this.f = LIZJ(64.0f);
        this.g = LIZJ(16.0f);
        paint.setStrokeWidth(LIZJ(0.5f));
        paint.setStyle(Paint.Style.STROKE);
        paint2.setTextSize(LIZJ(10.0f));
        paint3.setTextSize(LIZJ(12.0f));
        paint3.setColor(Color.rgb(10, 255, 10));
        paint3.setTextAlign(Paint.Align.RIGHT);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            C04D4 c04d4 = (C04D4) ((Map.Entry) it.next()).getValue();
            int randomSaturatedColor = getRandomSaturatedColor();
            this.a.setColor(randomSaturatedColor);
            this.b.setColor(randomSaturatedColor);
            this.b.setTextAlign(c04d4.LIZJ);
            canvas.drawLine(0.0f, c04d4.LIZ, getWidth(), c04d4.LIZ, this.a);
            int i = C04D5.LIZ[c04d4.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    width = getWidth() / 2;
                } else {
                    width = getWidth();
                }
            } else {
                width = 0.0f;
            }
            canvas.drawText(c04d4.LIZIZ, width, c04d4.LIZ - this.b.getFontMetrics().bottom, this.b);
        }
        if (!this.e.isEmpty()) {
            float f = this.f;
            for (Map.Entry<Object, ? extends Object> entry : this.e.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(key);
                sb.append(": ");
                sb.append(value);
                canvas.drawText(StringBuilderCache.release(sb), getWidth() - this.g, f, this.c);
                f += this.c.getFontMetrics().bottom - this.c.getFontMetrics().top;
            }
        }
    }

    public final void LIZIZ(float f, String text, Paint.Align textAlign) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textAlign, "textAlign");
        this.d.put(text, new C04D4(f, text, textAlign));
        invalidate();
    }

    public static void LIZ(C04D3 c04d3, float f, String text) {
        Paint.Align textAlign = Paint.Align.LEFT;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textAlign, "textAlign");
        if (0.0f <= f && f <= 100.0f) {
            c04d3.d.put(text, new C04D4(c04d3.getHeight() * (f / 100), text, textAlign));
            c04d3.invalidate();
        }
    }
}
