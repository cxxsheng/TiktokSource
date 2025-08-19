package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.resolution.newresolution.interceptor.LocalSaveInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWL, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWL {
    public static boolean LIZ() {
        boolean z;
        InterfaceC912590ZkM featureManager;
        Object feature;
        InterfaceC912590ZkM featureManager2;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null && ((Number) featureManager2.getFeature("is_game_live", 0)).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        Object obj = "";
        if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null && (feature = featureManager.getFeature("publish_point", "")) != null) {
            obj = feature;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, "thirdgame");
        if ((!z && !zAreEqual) || !LocalSaveInterceptor.LJFF.getValue().booleanValue()) {
            return false;
        }
        return true;
    }
}
