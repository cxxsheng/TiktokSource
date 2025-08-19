package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadResultListener;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;

/* renamed from: X.136B, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136B {
    public static boolean LIZ;
    public static final C136A LIZIZ = new ISmartFeedPreloadResultListener() { // from class: X.136A
        @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadResultListener
        public final void onSmartFeedPreloadResult(String str, String str2, float f) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && f >= 0.0f) {
                C13U1.LIZ().LJJIIZ(str2);
                if (C136D.LIZIZ != null) {
                    C13U1.LIZ().LJJJIL(str2);
                }
            }
        }
    };

    public static PreloadStrategyConfig LIZ() {
        PreloadStrategyConfig preloadStrategyConfig;
        try {
            preloadStrategyConfig = (PreloadStrategyConfig) ABManager.getInstance().getValue(true, "preload_strategy_hp", 31744, PreloadStrategyConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee88", "gprehpstr3con", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (preloadStrategyConfig == null) {
            return LIZIZ();
        }
        return preloadStrategyConfig;
    }

    public static PreloadStrategyConfig LIZIZ() {
        PreloadStrategyConfig preloadStrategyConfig;
        try {
            preloadStrategyConfig = (PreloadStrategyConfig) ABManager.getInstance().getValue(true, "preload_strategy", 31744, PreloadStrategyConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee88", "gprestr3con", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (preloadStrategyConfig == null) {
            return PreloadStrategyConfig.convertOldConfig(ABManager.getInstance().getIntValue(true, "video_preload_number", 31744, 5), ABManager.getInstance().getIntValue(true, "video_preload_size", 31744, 800));
        }
        return preloadStrategyConfig;
    }
}
