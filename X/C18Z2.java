package X;

import android.content.Context;
import android.widget.RelativeLayout;
import com.ss.android.ad.splash.core.ui.compliance.button.normal.SplashAdWaveButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Z2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Z2 {
    public final Context LIZ;
    public final C18YD LIZIZ;
    public final RelativeLayout LIZJ;
    public final C18YV LIZLLL;
    public SplashAdWaveButton LJ;

    public C18Z2(Context context, C18YD splashAd, RelativeLayout styleViewContainer, C18YV viewEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        Intrinsics.checkNotNullParameter(styleViewContainer, "styleViewContainer");
        Intrinsics.checkNotNullParameter(viewEventCallback, "viewEventCallback");
        this.LIZ = context;
        this.LIZIZ = splashAd;
        this.LIZJ = styleViewContainer;
        this.LIZLLL = viewEventCallback;
    }
}
