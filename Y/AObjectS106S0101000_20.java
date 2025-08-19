package Y;

import X.C1621630sBy;
import X.C834950WiQ;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes14.dex */
public class AObjectS106S0101000_20 implements Function3 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS106S0101000_20(int i, C834950WiQ c834950WiQ, int i2) {
        this.$t = i2;
        this.l0 = c834950WiQ;
        this.i1 = i;
    }

    public static final Object invoke$1(AObjectS106S0101000_20 aObjectS106S0101000_20, Object obj, Object obj2, Object obj3) {
        int width;
        View view = (View) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        if (view == null) {
            return Unit.INSTANCE;
        }
        if (view.getWidth() > 0) {
            width = view.getWidth();
        } else {
            width = ((C834950WiQ) aObjectS106S0101000_20.l0).h;
        }
        int i = width / 2;
        if (aObjectS106S0101000_20.i1 >= 1) {
            canvas.drawCircle((-r3) + (width * 0.3846f), i, ((C834950WiQ) aObjectS106S0101000_20.l0).i + i, paint);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS106S0101000_20 aObjectS106S0101000_20, Object obj, Object obj2, Object obj3) {
        int iLIZJ;
        View view = (View) obj;
        Canvas canvas = (Canvas) obj2;
        Paint paint = (Paint) obj3;
        if (view == null) {
            return Unit.INSTANCE;
        }
        if (view.getWidth() > 0) {
            iLIZJ = view.getWidth();
        } else {
            iLIZJ = C1621630sBy.LIZJ(24.0f);
        }
        int i = iLIZJ / 2;
        C834950WiQ c834950WiQ = (C834950WiQ) aObjectS106S0101000_20.l0;
        if (c834950WiQ.g == null) {
            c834950WiQ.g = new Paint(1);
            ((C834950WiQ) aObjectS106S0101000_20.l0).g.setStyle(Paint.Style.STROKE);
            ((C834950WiQ) aObjectS106S0101000_20.l0).g.setStrokeWidth(C1621630sBy.LIZJ(0.5f));
            ((C834950WiQ) aObjectS106S0101000_20.l0).g.setColor(504764451);
        }
        float f = i;
        canvas.drawCircle(f, f, f, ((C834950WiQ) aObjectS106S0101000_20.l0).g);
        if (aObjectS106S0101000_20.i1 >= 1) {
            canvas.drawCircle((-r4) + (iLIZJ * 0.375f), f, i + ((C834950WiQ) aObjectS106S0101000_20.l0).i, paint);
        }
        return Unit.INSTANCE;
    }
}
