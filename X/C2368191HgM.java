package X;

import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.LottieDrawable;

/* renamed from: X.1HgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368191HgM implements InterfaceC2368271HgU {
    public final /* synthetic */ float LIZ;
    public final /* synthetic */ LottieDrawable LIZIZ;

    @Override // X.InterfaceC2368271HgU
    public final void run() {
        LottieDrawable lottieDrawable = this.LIZIZ;
        float f = this.LIZ;
        LottieComposition lottieComposition = lottieDrawable.b;
        if (lottieComposition == null) {
            lottieDrawable.e.add(new C2368191HgM(lottieDrawable, f));
        } else {
            float f2 = lottieComposition.LJIIIZ;
            lottieDrawable.LJI((int) (f2 + (f * (lottieComposition.LJIIJ - f2))));
        }
    }

    public C2368191HgM(LottieDrawable lottieDrawable, float f) {
        this.LIZIZ = lottieDrawable;
        this.LIZ = f;
    }
}
