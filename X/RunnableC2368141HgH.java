package X;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1HgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class RunnableC2368141HgH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LottieComposition a;
    public final /* synthetic */ C1HXN b;
    public final /* synthetic */ LottieDrawable c;

    @Override // java.lang.Runnable
    public final void run() {
        final C2366711Hdy c2366711Hdy;
        if (this.c.checkCompositionChanged(this.a)) {
            return;
        }
        try {
            c2366711Hdy = new C2366711Hdy(this.c, C2367741Hfd.LIZIZ(this.a), this.a.getLayers(), this.a);
        } catch (Throwable unused) {
            boolean z = C2368421Hgj.LIZ;
            c2366711Hdy = null;
        }
        if (this.c.checkCompositionChanged(this.a)) {
            return;
        }
        C2367371Hf2.LIZ.post(new Runnable() { // from class: X.1HgI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1HXN c1hxn = this.b.b;
                C2366711Hdy c2366711Hdy2 = c2366711Hdy;
                C1HXS c1hxs = (C1HXS) c1hxn;
                if (!c1hxs.LIZJ.checkCompositionChanged(c1hxs.LIZ)) {
                    c1hxs.LIZJ.invalidateSelf();
                    if (c2366711Hdy2 != null) {
                        LottieDrawable lottieDrawable = c1hxs.LIZJ;
                        lottieDrawable.compositionLayer = c2366711Hdy2;
                        if (C2368421Hgj.LIZJ.LIZ) {
                            lottieDrawable.checkLottieSize();
                        }
                        c1hxs.LIZJ.lottieInfoIdentify();
                    } else {
                        c1hxs.LIZJ.buildCompositionLayer();
                    }
                    c1hxs.LIZJ.setCompositionCompositionLayerAfter();
                    C1HXR c1hxr = c1hxs.LIZIZ;
                    if (c1hxr != null) {
                        ((C2368161HgJ) c1hxr).LIZ.setCompositionAfter(true);
                    }
                }
            }
        });
    }

    public RunnableC2368141HgH(LottieDrawable lottieDrawable, LottieComposition lottieComposition, C1HXN c1hxn) {
        this.c = lottieDrawable;
        this.a = lottieComposition;
        this.b = c1hxn;
    }
}
