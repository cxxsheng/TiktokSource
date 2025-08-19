package X;

import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* renamed from: X.1HeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366921HeJ extends AbstractC2367251Heq<Integer, Integer> {
    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<Integer, Integer> LIZ() {
        final List<C2367121Hed<V>> list = this.LIZ;
        return new AbstractC2367091Hea<Integer>(list) { // from class: X.1HeN
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367111Hec
            public final Object LJII(C2367121Hed c2367121Hed, float f) {
                T t2 = c2367121Hed.LIZIZ;
                if (t2 != 0 && c2367121Hed.LIZJ != 0) {
                    LottieValueCallback<A> lottieValueCallback = this.LJFF;
                    if (lottieValueCallback != 0) {
                        return lottieValueCallback.getValueInternal(c2367121Hed.LJ, c2367121Hed.LJFF.floatValue(), c2367121Hed.LIZIZ, c2367121Hed.LIZJ, f, LJ(), this.LJ);
                    }
                    return Integer.valueOf((int) (((Integer) t2).intValue() + (f * (((Integer) c2367121Hed.LIZJ).intValue() - r2))));
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2366921HeJ() {
        super(100);
    }

    public C2366921HeJ(List<C2367121Hed<Integer>> list) {
        super((List) list);
    }
}
