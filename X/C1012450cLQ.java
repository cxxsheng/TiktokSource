package X;

import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012450cLQ {
    public final String LIZ;
    public final String LIZIZ;
    public final LottieAnimationView LIZJ;
    public final InterfaceC1012470cLS LIZLLL;
    public final GeckoResourceLoader LJ;
    public InterfaceC1148280fsV LJFF;
    public InterfaceC1903800zX5 LJI;
    public boolean LJII;

    public C1012450cLQ(String jsonPath, String imagePath, LottieAnimationView mLottieView, InterfaceC1012470cLS mListener, GeckoResourceLoader mGeckoLoader) {
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(mLottieView, "mLottieView");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mGeckoLoader, "mGeckoLoader");
        this.LIZ = jsonPath;
        this.LIZIZ = imagePath;
        this.LIZJ = mLottieView;
        this.LIZLLL = mListener;
        this.LJ = mGeckoLoader;
    }
}
