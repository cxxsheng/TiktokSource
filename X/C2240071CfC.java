package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1CfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240071CfC {
    public final Map<String, LottieComposition> LIZ = new WeakHashMap();

    public final void LIZ(final C1775590wCI c1775590wCI, final LottieAnimationView lottieAnimationView, final boolean z) {
        if (c1775590wCI != null && c1775590wCI.LIZIZ != null && c1775590wCI.LIZJ != null && lottieAnimationView != null) {
            UIUtils.setViewVisibility(lottieAnimationView, 0);
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setProgress(0.0f);
            final HashMap<String, Bitmap> map = c1775590wCI.LJ;
            if (map != null) {
                lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fey
                    @Override // com.airbnb.lottie.ImageAssetDelegate
                    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                        Bitmap bitmap;
                        if (lottieImageAsset == null) {
                            return null;
                        }
                        String fileName = lottieImageAsset.getFileName();
                        if (TextUtils.isEmpty(fileName) || !map.containsKey(fileName) || (bitmap = (Bitmap) map.get(fileName)) == null || bitmap.isRecycled()) {
                            return null;
                        }
                        return bitmap;
                    }
                });
            }
            LottieComposition lottieComposition = (LottieComposition) ((WeakHashMap) this.LIZ).get(c1775590wCI.LIZIZ);
            try {
                if (lottieComposition == null) {
                    ((AbstractC2240091CfE) C2240101CfF.LIZ(AbstractC2240091CfE.class)).fromJson(lottieAnimationView.getContext(), c1775590wCI.LIZLLL, new OnCompositionLoadedListener() { // from class: X.1CfD
                        @Override // com.airbnb.lottie.OnCompositionLoadedListener
                        public final void onCompositionLoaded(LottieComposition lottieComposition2) {
                            if (lottieComposition2 == null) {
                                return;
                            }
                            try {
                                ((WeakHashMap) this.LIZLLL.LIZ).put(c1775590wCI.LIZIZ, lottieComposition2);
                                lottieAnimationView.setComposition(lottieComposition2);
                                if (z) {
                                    lottieAnimationView.playAnimation();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.LiveLottieHelper$1", "onCompositionLoaded", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                }
                lottieAnimationView.setComposition(lottieComposition);
                if (z) {
                    lottieAnimationView.playAnimation();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv62.liv156", "stlot1fuani", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
