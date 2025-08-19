package X;

import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* renamed from: X.1HeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367011HeS extends AbstractC2367251Heq<Integer, Integer> {
    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<Integer, Integer> LIZ() {
        final List<C2367121Hed<V>> list = this.LIZ;
        return new AbstractC2367091Hea<Integer>(list) { // from class: X.1HeR
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367111Hec
            public final Object LJII(C2367121Hed c2367121Hed, float f) {
                T t2 = c2367121Hed.LIZIZ;
                if (t2 != 0 && c2367121Hed.LIZJ != 0) {
                    int iIntValue = ((Integer) t2).intValue();
                    int iIntValue2 = ((Integer) c2367121Hed.LIZJ).intValue();
                    LottieValueCallback<A> lottieValueCallback = this.LJFF;
                    if (lottieValueCallback != 0) {
                        return lottieValueCallback.getValueInternal(c2367121Hed.LJ, c2367121Hed.LJFF.floatValue(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), f, LJ(), this.LJ);
                    }
                    return Integer.valueOf(C1905020zZ3.LIZJ(f, iIntValue, iIntValue2));
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2367011HeS(List<C2367121Hed<Integer>> list) {
        super((List) list);
    }
}
