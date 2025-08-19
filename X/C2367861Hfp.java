package X;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.RenamedSparseArrayCompat;
import java.lang.ref.WeakReference;

/* renamed from: X.1Hfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367861Hfp {
    public static final Interpolator LIZ = new LinearInterpolator();
    public static RenamedSparseArrayCompat<WeakReference<Interpolator>> LIZIZ;

    public static void LIZIZ(int i, WeakReference<Interpolator> weakReference) {
        synchronized (C2367861Hfp.class) {
            LIZIZ.put(i, weakReference);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0023. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> X.C2367131Hee<T> LIZ(android.util.JsonReader r15, com.bytedance.lottie.LottieComposition r16, float r17, X.InterfaceC2368111HgE<T> r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2367861Hfp.LIZ(android.util.JsonReader, com.bytedance.lottie.LottieComposition, float, X.1HgE, boolean):X.1Hee");
    }
}
