package X;

import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* renamed from: X.1Heh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367161Heh<K, A> extends AbstractC2367111Hec<K, A> {
    @Override // X.AbstractC2367111Hec
    public final float LIZJ() {
        return 1.0f;
    }

    @Override // X.AbstractC2367111Hec
    public final void LJIIIIZZ() {
        if (this.LJFF != null) {
            super.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC2367111Hec
    public final A LJI() {
        LottieValueCallback<A> lottieValueCallback = this.LJFF;
        float f = this.LJ;
        return lottieValueCallback.getValueInternal(0.0f, 0.0f, null, null, f, f, f);
    }

    public C2367161Heh(LottieValueCallback<A> lottieValueCallback) {
        super(Collections.emptyList());
        new LottieFrameInfo();
        LJIIJ(lottieValueCallback);
    }

    @Override // X.AbstractC2367111Hec
    public final A LJII(C2367121Hed<K> c2367121Hed, float f) {
        return LJI();
    }
}
