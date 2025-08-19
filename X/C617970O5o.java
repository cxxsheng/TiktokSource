package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0O5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617970O5o extends AbstractC2287641EZj implements InterfaceC564930Lyy {
    public InterfaceC617980O5p d;

    public C617970O5o(Context context) {
        super(context, null, 0);
    }

    @Override // X.AbstractC2287641EZj, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int iLIZJ = InterpolatorC2287511EYw.LIZJ(5.0f);
            Context context = getContext();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-858993460);
            paint.setStrokeWidth(InterpolatorC2287511EYw.LIZJ(1.0f));
            float f = iLIZJ;
            paint.setPathEffect(new DashPathEffect(new float[]{f, f, f, f}, 1.0f));
            canvas.drawRect(f, f, getWidth() - iLIZJ, getBottom() - iLIZJ, paint);
            TextView textView = new TextView(context);
            textView.setText(context.getString(R.string.__res_0x7f118522, C617970O5o.class.getSimpleName(), Float.valueOf(getHeight() / InterpolatorC2287511EYw.LIZIZ)));
            textView.setTextColor(-858993460);
            textView.setGravity(17);
            textView.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            textView.layout(0, 0, getWidth(), getHeight());
            textView.draw(canvas);
        }
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi c2287631EZi, int i, int i2) {
        this.d = c2287631EZi;
    }

    @Override // X.AbstractC2287641EZj, X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        InterfaceC617980O5p interfaceC617980O5p = this.d;
        if (interfaceC617980O5p != null) {
            ((C2287631EZi) interfaceC617980O5p).LIZJ(RefreshState.None);
            ((C2287631EZi) this.d).LIZJ(RefreshState.RefreshFinish);
        }
    }
}
