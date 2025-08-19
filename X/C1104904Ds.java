package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;

/* renamed from: X.04Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1104904Ds extends View {
    public int a;
    public C1105004Dt b;

    private int getSuggestedMinWidth() {
        throw null;
    }

    public C1105004Dt getIndexViewConfig() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setCurrentIndex(String str) {
        throw null;
    }

    public void setIndexLetters(List<String> list) {
        throw null;
    }

    public void setCurrentIndex(int i) {
        this.a = i;
        invalidate();
    }

    public void setIndexViewConfig(C1105004Dt c1105004Dt) {
        if (c1105004Dt == null) {
            return;
        }
        this.b = c1105004Dt;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.b.getClass();
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.IndexViewNew", "com_ss_android_ugc_aweme_im_sdk_relations_IndexViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Paint paint;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int suggestedMinWidth = getSuggestedMinWidth();
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(suggestedMinWidth, size);
            } else {
                size = suggestedMinWidth;
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (this.a == -1) {
            C1105004Dt c1105004Dt = this.b;
            if (c1105004Dt.LIZJ == null) {
                Paint paint2 = new Paint(1);
                c1105004Dt.LIZJ = paint2;
                paint2.setTextSize(UIUtils.dip2Px(c1105004Dt.LIZ, 11.0f));
                c1105004Dt.LIZJ.setTextAlign(Paint.Align.CENTER);
                c1105004Dt.LIZJ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1105004Dt.LIZ.getResources(), R.color.TextPrimary));
            }
            paint = c1105004Dt.LIZJ;
        } else {
            C1105004Dt c1105004Dt2 = this.b;
            if (c1105004Dt2.LIZIZ == null) {
                Paint paint3 = new Paint(1);
                c1105004Dt2.LIZIZ = paint3;
                paint3.setTextSize(UIUtils.dip2Px(c1105004Dt2.LIZ, 11.0f));
                c1105004Dt2.LIZIZ.setTextAlign(Paint.Align.CENTER);
                c1105004Dt2.LIZIZ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1105004Dt2.LIZ.getResources(), R.color.__res_0x7f060187));
            }
            paint = c1105004Dt2.LIZIZ;
        }
        paint.getFontMetrics();
        throw null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
