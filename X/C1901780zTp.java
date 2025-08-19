package X;

import android.graphics.Bitmap;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901780zTp {
    public static final void LIZ(LottieAnimationView lottieAnimationView, long j, final Pair data, final Function0 callback) {
        LottieComposition value;
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LottieResult<LottieComposition> lottieResultFromJsonStringSync = LottieCompositionFactory.fromJsonStringSync((String) data.getFirst(), null);
        if (lottieResultFromJsonStringSync != null && (value = lottieResultFromJsonStringSync.getValue()) != null) {
            lottieAnimationView.setComposition(value);
        }
        lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fez
            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                Map<String, Bitmap> second = data.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/images/");
                sb.append(lottieImageAsset.getFileName());
                return second.get(StringBuilderCache.release(sb));
            }
        });
        lottieAnimationView.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: X.0zTq
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                callback.invoke();
            }
        });
    }
}
