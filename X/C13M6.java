package X;

import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeatureKt;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* renamed from: X.13M6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13M6 {
    public static final /* synthetic */ C13M6 LIZ = new C13M6();

    public static ISmartFeature LIZ() {
        ISmartFeature iSmartFeature = (ISmartFeature) InjectedConfigManager.getConfig(ISmartFeature.class);
        if (iSmartFeature == null) {
            return (ISmartFeature) ISmartFeatureKt.LIZ.getValue();
        }
        return iSmartFeature;
    }
}
