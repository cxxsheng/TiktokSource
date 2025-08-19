package X;

import com.bytedance.lottie.Cancellable;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.OnCompositionLoadedListener;

/* renamed from: X.0zRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900240zRL implements C0HV8<LottieComposition>, Cancellable {
    public final OnCompositionLoadedListener LIZ;

    public C1900240zRL(OnCompositionLoadedListener onCompositionLoadedListener) {
        this.LIZ = onCompositionLoadedListener;
    }

    @Override // X.C0HV8
    public final void onResult(LottieComposition lottieComposition) {
        this.LIZ.onCompositionLoaded(lottieComposition);
    }
}
