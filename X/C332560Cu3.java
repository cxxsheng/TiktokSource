package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332560Cu3 extends FrameLayout {
    public final Paint a;
    public final RectF b;
    public final TextView c;
    public final ECDraweeView d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.MoreVideoItemView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_MoreVideoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (isSelected()) {
            float dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(12.0f));
            this.b.set(0.0f, 0.0f, getWidth(), getHeight());
            float dpFloat2 = DimensUtilKt.getDpFloat(Float.valueOf(2.0f));
            float f = dpFloat2 / 2.0f;
            this.b.inset(f, f);
            this.a.setColor(-1);
            this.a.setStrokeWidth(dpFloat2);
            canvas.drawRoundRect(this.b, dpFloat, dpFloat, this.a);
            this.b.set(0.0f, 0.0f, getWidth(), getHeight());
            float dpFloat3 = DimensUtilKt.getDpFloat(Float.valueOf(1.0f));
            float f2 = dpFloat3 / 2.0f;
            this.b.inset(f2, f2);
            this.a.setColor(-52412);
            this.a.setStrokeWidth(dpFloat3);
            canvas.drawRoundRect(this.b, dpFloat, dpFloat, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C332560Cu3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.a = paint;
        this.b = new RectF();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 10.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, false);
        backgroundDrawable.setBgColor(-2011817949);
        backgroundDrawable.setCornerRadiusBR(C357840Dtj.LIZ(18) / 2.0f);
        backgroundDrawable.invalidate();
        textView.setBackground(backgroundDrawable);
        this.c = textView;
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        this.d = eCDraweeView;
        addView(eCDraweeView, new FrameLayout.LayoutParams(C357840Dtj.LIZ(64), C357840Dtj.LIZ(64)));
        addView(textView, new FrameLayout.LayoutParams(C357840Dtj.LIZ(52), C357840Dtj.LIZ(18)));
        C337470D4s.LJI(this, true, 12.0f, 12.0f, 12.0f, 12.0f);
        setBackgroundColor(-1);
    }
}
