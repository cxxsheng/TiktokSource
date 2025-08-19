package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.IOpenForGoodNativeService;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.p031native.service.OpenForGoodNativeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349110l6Q {
    public static final /* synthetic */ C1349110l6Q LIZ = new C1349110l6Q();

    public static IOpenForGoodNativeService LIZ() {
        IOpenForGoodNativeService iOpenForGoodNativeServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenForGoodNativeService.class, false);
        if (serviceFromMap != null) {
            iOpenForGoodNativeServiceLIZIZ = (IOpenForGoodNativeService) serviceFromMap;
        } else {
            iOpenForGoodNativeServiceLIZIZ = OpenForGoodNativeServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iOpenForGoodNativeServiceLIZIZ, "getService(...)");
        return iOpenForGoodNativeServiceLIZIZ;
    }
}
