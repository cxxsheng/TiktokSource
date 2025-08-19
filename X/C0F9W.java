package X;

import Y.AObjectS0S1200100_8;
import Y.AObjectS299S0100000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeGet$$inlined$kmpNetworkGet$default$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeChangeObserverManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeGetResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* renamed from: X.0F9W, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9W implements ICommonSubscribeService {
    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final boolean LJII(boolean z) {
        return CommonSubscribeManager.LIZIZ(z);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJ(C389870FAg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommonSubscribeChangeObserverManager.LIZ.getClass();
        CommonSubscribeChangeObserverManager.LIZ(listener);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJIZ(C389870FAg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CommonSubscribeChangeObserverManager.LIZ.getClass();
        CommonSubscribeChangeObserverManager.LIZJ(listener);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final boolean LIZIZ(boolean z) {
        if (!CommonSubscribeManager.LIZIZ(z) || !((Boolean) C384800Ew7.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    @Deprecated(message = "use requestSubscribeSet()")
    public final Deferred LJJLIIIJLLLLLLLZ(SubscribeSetRequest request, C389790F9y c389790F9y) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C0F9T.LIZ(request, c389790F9y);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribeService
    public final void LJJL(String str, InterfaceC389700F9p<SubscribeGetResponse> interfaceC389700F9p) {
        if (!CommonSubscribeManager.LIZIZ(true)) {
            interfaceC389700F9p.onFailure(new Throwable("no_permission"));
            return;
        }
        Lazy lazy = C0F9T.LIZ;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jLIZIZ = C1F8P.LIZ().LIZIZ();
        C0F9U c0f9u = (C0F9U) C0F9T.LIZ.getValue();
        AObjectS0S1200100_8 aObjectS0S1200100_8 = new AObjectS0S1200100_8(jLIZIZ, interfaceC389700F9p, str, booleanRef, 1);
        AObjectS0S1200100_8 aObjectS0S1200100_82 = new AObjectS0S1200100_8(jLIZIZ, interfaceC389700F9p, str, booleanRef, 2);
        c0f9u.getClass();
        HashMap map = new HashMap();
        if (str != null) {
            map.put("service_account_id", str);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) c0f9u.LIZ.getValue(), null, null, new CommonSubscribeRequestApi$subscribeGet$$inlined$kmpNetworkGet$default$1(map, "https://aweme.snssdk.com/aweme/v1/common/subscribe/get/", objectRef, null, aObjectS0S1200100_8, aObjectS0S1200100_82, null), 3, null).invokeOnCompletion(new AObjectS299S0100000_8(objectRef, 14));
    }
}
