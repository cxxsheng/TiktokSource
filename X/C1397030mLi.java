package X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.storytab.logic.banner.StoryTabMomentMigrateBannerConfig;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* renamed from: X.0mLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1397030mLi {
    public static SoftReference<Bitmap> LIZ;

    public static void LIZ(DuxImageView duxImageView) {
        String strLIZ;
        Bitmap bitmap;
        C1397040mLj c1397040mLj = StoryTabMomentMigrateBannerConfig.LIZ;
        if (TiktokSkinHelper.isNightMode()) {
            strLIZ = ((C1397040mLj) StoryTabMomentMigrateBannerConfig.LIZIZ.getValue()).LIZIZ();
        } else {
            strLIZ = ((C1397040mLj) StoryTabMomentMigrateBannerConfig.LIZIZ.getValue()).LIZ();
        }
        final ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26((ImageView) duxImageView, 690);
        SoftReference<Bitmap> softReference = LIZ;
        if (softReference != null && (bitmap = softReference.get()) != null) {
            aLambdaS910S0100000_26.invoke(bitmap);
        } else if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
            Lighten.load((Object) strLIZ).loadBitmap(new ImageLoadListener() { // from class: X.0mLh
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    Function1<Bitmap, Unit> function1 = aLambdaS910S0100000_26;
                    if (function1 != null) {
                        function1.invoke(null);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    C1275970jCS.LIZ(bitmap2);
                    C1397030mLi.LIZ = new SoftReference<>(bitmap2);
                    Function1<Bitmap, Unit> function1 = aLambdaS910S0100000_26;
                    if (function1 != null) {
                        function1.invoke(bitmap2);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailed, error = ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    socialLog.LIZIZ("StoryTabBannerIconManager", StringBuilderCache.release(sb));
                    Function1<Bitmap, Unit> function1 = aLambdaS910S0100000_26;
                    if (function1 != null) {
                        function1.invoke(null);
                    }
                }
            });
        } else {
            aLambdaS910S0100000_26.invoke(null);
        }
    }
}
