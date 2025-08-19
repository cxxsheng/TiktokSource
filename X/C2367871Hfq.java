package X;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.RenamedSparseArrayCompat;
import java.lang.ref.WeakReference;

/* renamed from: X.1Hfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367871Hfq {
    public static final Interpolator LIZ = new LinearInterpolator();
    public static RenamedSparseArrayCompat<WeakReference<Interpolator>> LIZIZ;

    public static void LIZIZ(int i, WeakReference<Interpolator> weakReference) {
        synchronized (C2367871Hfq.class) {
            LIZIZ.put(i, weakReference);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0024. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> X.C2367121Hed<T> LIZ(android.util.JsonReader r15, com.airbnb.lottie.LottieComposition r16, float r17, X.InterfaceC2368101HgD<T> r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2367871Hfq.LIZ(android.util.JsonReader, com.airbnb.lottie.LottieComposition, float, X.1HgD, boolean):X.1Hed");
    }
}
