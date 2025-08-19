package X;

import com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier;
import com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplierKt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* renamed from: X.13Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20050813Qp {
    public static final /* synthetic */ C20050813Qp LIZ = new C20050813Qp();

    public static IVideoFeatureSupplier LIZ() {
        if (PlayerSettingCenter.getEnableVideoFeatureSupplier()) {
            IVideoFeatureSupplier iVideoFeatureSupplier = (IVideoFeatureSupplier) InjectedConfigManager.getConfig(IVideoFeatureSupplier.class);
            if (iVideoFeatureSupplier == null) {
                return (IVideoFeatureSupplier) IVideoFeatureSupplierKt.LIZ.getValue();
            }
            return iVideoFeatureSupplier;
        }
        return (IVideoFeatureSupplier) IVideoFeatureSupplierKt.LIZ.getValue();
    }
}
