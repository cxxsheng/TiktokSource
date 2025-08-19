package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333010Cum extends LinearLayout {
    public static final int e = C357840Dtj.LIZ(20);
    public final InterfaceC333270CvC a;
    public final Paint b;
    public final RectF c;
    public boolean d;

    public final AbstractC333320CvH getLayerItem() {
        final C333310CvG c333310CvG = new C333310CvG(true, 1, true, true, false, 48);
        return new AbstractC333320CvH(c333310CvG) { // from class: X.0Cup
            @Override // X.AbstractC333320CvH
            public final boolean LIZ(int i) {
                return this.LIZJ.a.isFindSimilarVisible("bottom_left_find_same", Integer.valueOf(i));
            }

            @Override // X.AbstractC333320CvH
            public final void LIZIZ(RectF rectF) {
                if (rectF != null) {
                    C333010Cum c333010Cum = this.LIZJ;
                    c333010Cum.d = true;
                    int childCount = c333010Cum.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        c333010Cum.getChildAt(i).setAlpha(1.0f);
                    }
                    this.LIZJ.invalidate();
                    if (rectF.height() > 0.0f) {
                        this.LIZJ.setTranslationY(Float.valueOf((rectF.bottom - C333010Cum.e) - C357840Dtj.LIZ(12)).floatValue());
                    }
                }
            }
        };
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.hea13.gal.w.FindSimilarLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_FindSimilarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d) {
            this.b.setColor(1461065763);
            float height = getHeight() / 2.0f;
            float dpFloat = DimensUtilKt.getDpFloat(Double.valueOf(0.5d));
            this.b.setStyle(Paint.Style.FILL);
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            this.c.inset(dpFloat, dpFloat);
            canvas.drawRoundRect(this.c, height, height, this.b);
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.setStrokeWidth(dpFloat);
            this.b.setStyle(Paint.Style.STROKE);
            this.b.setColor(536870911);
            canvas.drawRoundRect(this.c, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C333010Cum(FragmentActivity context, InterfaceC333270CvC callback) {
        float f;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        Paint paint = new Paint(1);
        paint.setColor(1461065763);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = new RectF();
        setOrientation(0);
        setGravity(17);
        int iLIZ = C357840Dtj.LIZ(10);
        setPadding(iLIZ, 0, iLIZ, 0);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.__res_0x7f080430);
        addView(imageView, new LinearLayout.LayoutParams(C357840Dtj.LIZ(12), C357840Dtj.LIZ(12)));
        TextView textView = new TextView(context);
        textView.setText("找同款");
        textView.setTextColor(-1);
        textView.setTextSize(1, 10.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(2);
        addView(textView, layoutParams);
        if (this.d) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setAlpha(f);
        }
    }
}
