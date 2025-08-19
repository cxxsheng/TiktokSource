package X;

import android.graphics.Bitmap;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074A, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074A implements C074B, C07VH {
    public final C074B a;

    @Override // X.C074B
    public final boolean LIZ(LottieAnimationView lottieView, String key) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.LIZ(lottieView, key);
    }

    @Override // X.C074B
    public final String LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.C074B
    public final void LIZJ(IImageModel iImageModel, Function1<? super Bitmap, Unit> onNewResultImpl) {
        Intrinsics.checkNotNullParameter(onNewResultImpl, "onNewResultImpl");
        this.a.LIZJ(iImageModel, onNewResultImpl);
    }

    @Override // X.C074B
    public final void LIZLLL(HSImageView hSImageView, String str) {
        this.a.LIZLLL(hSImageView, str);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C074A(C074B replayImageService) {
        Intrinsics.checkNotNullParameter(replayImageService, "replayImageService");
        this.a = replayImageService;
    }
}
