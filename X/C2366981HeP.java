package X;

import android.graphics.PointF;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* renamed from: X.1HeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366981HeP extends AbstractC2367091Hea<PointF> {
    public final PointF LJIIJ;

    public C2366981HeP(List<C2367121Hed<PointF>> list) {
        super(list);
        this.LJIIJ = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2367111Hec
    public final Object LJII(C2367121Hed c2367121Hed, float f) {
        T t2;
        T t3 = c2367121Hed.LIZIZ;
        if (t3 != 0 && (t2 = c2367121Hed.LIZJ) != 0) {
            PointF pointF = (PointF) t3;
            PointF pointF2 = (PointF) t2;
            LottieValueCallback<A> lottieValueCallback = this.LJFF;
            if (lottieValueCallback != 0) {
                return lottieValueCallback.getValueInternal(c2367121Hed.LJ, c2367121Hed.LJFF.floatValue(), pointF, pointF2, f, LJ(), this.LJ);
            }
            PointF pointF3 = this.LJIIJ;
            float f2 = pointF.x;
            float f3 = f2 + ((pointF2.x - f2) * f);
            float f4 = pointF.y;
            pointF3.set(f3, f4 + (f * (pointF2.y - f4)));
            return this.LJIIJ;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
