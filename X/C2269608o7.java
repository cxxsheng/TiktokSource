package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2269608o7 extends AppCompatTextView {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public List<C2269808o9> b;
    public final List<C2269808o9> c;
    public Paint d;
    public final Set<C2269808o9> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2269608o7(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = new LinkedHashSet();
        new ArrayList();
        Paint paint = new Paint();
        this.d = paint;
        paint.setColor(-16711681);
        Paint paint2 = this.d;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRectPaint");
        }
        paint2.setStyle(Paint.Style.FILL);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.fmp.co.FmpDebugInfoTextView", "com_bytedance_ies_ugc_aweme_fmp_core_FmpDebugInfoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime());
            Paint paint = new Paint();
            paint.setTextSize(100.0f);
            paint.setColor(-16711936);
            canvas.drawText(strValueOf, 100.0f, 200.0f, paint);
            invalidate();
        }
        for (C2269808o9 c2269808o9 : this.b) {
            Paint paint2 = this.d;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRectPaint");
            }
            paint2.setColor(c2269808o9.LIZ);
            Rect rect = c2269808o9.LIZIZ;
            Paint paint3 = this.d;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRectPaint");
            }
            canvas.drawRect(rect, paint3);
        }
        super.onDraw(canvas);
    }
}
