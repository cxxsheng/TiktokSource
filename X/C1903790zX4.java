package X;

import android.graphics.Bitmap;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0zX4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1903790zX4 implements InterfaceC1903780zX3<Bitmap> {
    public final /* synthetic */ LottieImageAsset LIZ;
    public final /* synthetic */ AtomicInteger LIZIZ;
    public final /* synthetic */ LottieComposition LIZJ;
    public final /* synthetic */ InterfaceC1903800zX5 LIZLLL;

    @Override // X.InterfaceC1903780zX3
    public final void onFailed() {
        this.LIZJ.setBitmapReady(false);
        this.LIZLLL.LIZ("");
    }

    @Override // X.InterfaceC1903780zX3
    public final void onSuccess(Bitmap bitmap) {
        this.LIZ.setBitmap(bitmap);
        if (this.LIZIZ.decrementAndGet() == 0) {
            this.LIZJ.setBitmapReady(true);
            this.LIZLLL.LIZIZ(this.LIZJ);
        }
    }

    public C1903790zX4(LottieImageAsset lottieImageAsset, AtomicInteger atomicInteger, LottieComposition lottieComposition, InterfaceC1903800zX5 interfaceC1903800zX5) {
        this.LIZ = lottieImageAsset;
        this.LIZIZ = atomicInteger;
        this.LIZJ = lottieComposition;
        this.LIZLLL = interfaceC1903800zX5;
    }
}
