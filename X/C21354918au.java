package X;

import android.content.Context;
import android.graphics.Region;
import com.ss.android.ad.splash.parallax.SplashParallaxHitProxy;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21354918au extends SplashParallaxHitProxy {
    public final /* synthetic */ SplashParallaxStyleView g;

    @Override // com.ss.android.ad.splash.parallax.SplashParallaxHitProxy
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ad.splash.parallax.SplashParallaxHitProxy
    public final void LIZ() {
        this.g.LJIIJJI(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21354918au(Region region, SplashParallaxStyleView splashParallaxStyleView, Context context, C21355518b0 c21355518b0) {
        super(context, region, c21355518b0);
        this.g = splashParallaxStyleView;
        Intrinsics.checkNotNullExpressionValue(context, "context");
    }
}
