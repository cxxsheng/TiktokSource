package X;

import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141070fgs<T> implements ObservableOnSubscribe {
    public final /* synthetic */ LottiePendant LIZ;
    public final /* synthetic */ ImageAssetDelegate LIZIZ;
    public final /* synthetic */ InputStream LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ boolean LJ;

    public C1141070fgs(LottiePendant lottiePendant, C1141030fgo c1141030fgo, InputStream inputStream, String str, boolean z) {
        this.LIZ = lottiePendant;
        this.LIZIZ = c1141030fgo;
        this.LIZJ = inputStream;
        this.LIZLLL = str;
        this.LJ = z;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(final ObservableEmitter<String> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final LottiePendant lottiePendant = this.LIZ;
        final LottieAnimationView lottieAnimationView = lottiePendant.C;
        ImageAssetDelegate imageAssetDelegate = this.LIZIZ;
        InputStream inputStream = this.LIZJ;
        String str = this.LIZLLL;
        boolean z = this.LJ;
        lottieAnimationView.setRepeatCount(lottiePendant.D);
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setImageAssetDelegate(imageAssetDelegate);
        LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStream, lottiePendant.LJIILL(str, z));
        lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.0fgr
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                LottiePendant lottiePendant2 = lottiePendant;
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                Intrinsics.checkNotNull(lottieComposition);
                lottiePendant2.getClass();
                LottiePendant.LJIJ(lottieAnimationView2, lottieComposition);
                emitter.onNext(ProfileManager.VERSION);
            }
        });
        lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0L5C
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                emitter.tryOnError((Throwable) obj);
            }
        });
    }
}
