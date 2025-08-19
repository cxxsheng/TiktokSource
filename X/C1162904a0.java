package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1162904a0 {
    public static Object LIZ(String chName) {
        Object feature;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(chName, "chName");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null || (feature = featureManager.getFeature(chName, null)) == null) {
            feature = null;
        }
        if (Intrinsics.areEqual(chName, "device_score") && Intrinsics.areEqual(feature, (Object) 0)) {
            return null;
        }
        return feature;
    }
}
