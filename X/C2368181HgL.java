package X;

import com.bytedance.lottie.LottieComposition;
import com.bytedance.lottie.LottieDrawable;

/* renamed from: X.1HgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368181HgL implements InterfaceC2368271HgU {
    public final /* synthetic */ float LIZ;
    public final /* synthetic */ LottieDrawable LIZIZ;

    @Override // X.InterfaceC2368271HgU
    public final void run() {
        LottieDrawable lottieDrawable = this.LIZIZ;
        float f = this.LIZ;
        LottieComposition lottieComposition = lottieDrawable.b;
        if (lottieComposition == null) {
            lottieDrawable.e.add(new C2368181HgL(lottieDrawable, f));
        } else {
            float f2 = lottieComposition.LJIIIZ;
            lottieDrawable.LJII((int) (f2 + (f * (lottieComposition.LJIIJ - f2))));
        }
    }

    public C2368181HgL(LottieDrawable lottieDrawable, float f) {
        this.LIZIZ = lottieDrawable;
        this.LIZ = f;
    }
}
