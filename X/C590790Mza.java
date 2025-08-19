package X;

import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590790Mza {
    public final LottieAnimationView LIZ;
    public final FrameLayout.LayoutParams LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public int LJFF;

    public C590790Mza(LottieAnimationView lottie, FrameLayout.LayoutParams lottieLP, String lottieUrl, String containerID) {
        Intrinsics.checkNotNullParameter(lottie, "lottie");
        Intrinsics.checkNotNullParameter(lottieLP, "lottieLP");
        Intrinsics.checkNotNullParameter(lottieUrl, "lottieUrl");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LIZ = lottie;
        this.LIZIZ = lottieLP;
        this.LIZJ = lottieUrl;
        this.LIZLLL = containerID;
        this.LJ = "";
        this.LJFF = -1;
    }
}
