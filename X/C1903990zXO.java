package X;

import com.airbnb.lottie.Cancellable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.OnCompositionLoadedListener;

/* renamed from: X.0zXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903990zXO implements LottieListener<LottieComposition>, Cancellable {
    public final OnCompositionLoadedListener LIZ;

    public C1903990zXO(OnCompositionLoadedListener onCompositionLoadedListener) {
        this.LIZ = onCompositionLoadedListener;
    }

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(LottieComposition lottieComposition) {
        this.LIZ.onCompositionLoaded(lottieComposition);
    }
}
