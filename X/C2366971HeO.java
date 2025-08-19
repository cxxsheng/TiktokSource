package X;

import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* renamed from: X.1HeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366971HeO extends AbstractC2367091Hea<Float> {
    public final float LJIIJJI() {
        Float f;
        C2367121Hed<Float> c2367121HedLIZIZ = LIZIZ();
        float fLIZLLL = LIZLLL();
        if (c2367121HedLIZIZ.LIZIZ != null && c2367121HedLIZIZ.LIZJ != null) {
            LottieValueCallback<A> lottieValueCallback = this.LJFF;
            if (lottieValueCallback != 0 && (f = (Float) lottieValueCallback.getValueInternal(c2367121HedLIZIZ.LJ, c2367121HedLIZIZ.LJFF.floatValue(), c2367121HedLIZIZ.LIZIZ, c2367121HedLIZIZ.LIZJ, fLIZLLL, LJ(), this.LJ)) != null) {
                return f.floatValue();
            }
            if (c2367121HedLIZIZ.LJI == -3987645.8f) {
                c2367121HedLIZIZ.LJI = c2367121HedLIZIZ.LIZIZ.floatValue();
            }
            float f2 = c2367121HedLIZIZ.LJI;
            if (c2367121HedLIZIZ.LJII == -3987645.8f) {
                c2367121HedLIZIZ.LJII = c2367121HedLIZIZ.LIZJ.floatValue();
            }
            return f2 + (fLIZLLL * (c2367121HedLIZIZ.LJII - f2));
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    public C2366971HeO(List<C2367121Hed<Float>> list) {
        super(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2367111Hec
    public final Object LJII(C2367121Hed c2367121Hed, float f) {
        T t2 = c2367121Hed.LIZIZ;
        if (t2 != 0 && c2367121Hed.LIZJ != 0) {
            LottieValueCallback<A> lottieValueCallback = this.LJFF;
            if (lottieValueCallback != 0) {
                return lottieValueCallback.getValueInternal(c2367121Hed.LJ, c2367121Hed.LJFF.floatValue(), c2367121Hed.LIZIZ, c2367121Hed.LIZJ, f, LJ(), this.LJ);
            }
            float fFloatValue = ((Float) t2).floatValue();
            return Float.valueOf(fFloatValue + (f * (((Float) c2367121Hed.LIZJ).floatValue() - fFloatValue)));
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
