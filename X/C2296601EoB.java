package X;

import android.content.Context;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.OnCompositionLoadedListener;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1EoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296601EoB extends LottieDrawable {
    public static final Map<String, WeakReference<LottieComposition>> c = new HashMap();
    public C2295211Elw a;
    public float b;

    @Override // com.airbnb.lottie.LottieDrawable, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return isAnimating();
    }

    @Override // com.airbnb.lottie.LottieDrawable, android.graphics.drawable.Animatable
    public final void start() {
        stop();
        playAnimation();
    }

    @Override // com.airbnb.lottie.LottieDrawable, android.graphics.drawable.Animatable
    public final void stop() {
        cancelAnimation();
        removeAnimatorListener(this.a);
    }

    public C2296601EoB(Context context) {
        LottieComposition lottieComposition;
        loop(true);
        HashMap map = (HashMap) c;
        if (map.get("nestedswiperefreshlayout_loading.json") != null && (lottieComposition = (LottieComposition) ((Reference) map.get("nestedswiperefreshlayout_loading.json")).get()) != null) {
            setComposition(lottieComposition);
        } else {
            try {
                LottieComposition.Factory.fromAssetFileName(context, "nestedswiperefreshlayout_loading.json", new OnCompositionLoadedListener() { // from class: X.1EoC
                    @Override // com.airbnb.lottie.OnCompositionLoadedListener
                    public final void onCompositionLoaded(LottieComposition lottieComposition2) {
                        if (lottieComposition2 == null) {
                            return;
                        }
                        ((HashMap) C2296601EoB.c).put("nestedswiperefreshlayout_loading.json", new WeakReference(lottieComposition2));
                        this.LIZ.setComposition(lottieComposition2);
                    }
                });
            } catch (Throwable unused) {
            }
        }
        C2295211Elw c2295211Elw = new C2295211Elw(this);
        this.a = c2295211Elw;
        addAnimatorListener(c2295211Elw);
    }
}
