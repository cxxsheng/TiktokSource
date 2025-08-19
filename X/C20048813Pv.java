package X;

import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* renamed from: X.13Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20048813Pv {
    public static IVideoPreloadConfig LIZ;

    public static IVideoPreloadConfig LIZ() {
        IVideoPreloadConfig iVideoPreloadConfig = LIZ;
        if (iVideoPreloadConfig == null) {
            return (IVideoPreloadConfig) InjectedConfigManager.getConfig(IVideoPreloadConfig.class);
        }
        return iVideoPreloadConfig;
    }
}
