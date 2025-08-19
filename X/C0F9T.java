package X;

import Y.AObjectS0S0300100_8;
import Y.AObjectS17S0000000_8;
import Y.AObjectS299S0100000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribeSet$$inlined$kmpNetworkPost$default$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.serialization.json.Json;

/* renamed from: X.0F9T, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F9T {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(7));

    public static Deferred LIZ(SubscribeSetRequest request, InterfaceC389700F9p interfaceC389700F9p) {
        Intrinsics.checkNotNullParameter(request, "request");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jLIZIZ = C1F8P.LIZ().LIZIZ();
        C0F9U c0f9u = (C0F9U) LIZ.getValue();
        AObjectS0S0300100_8 aObjectS0S0300100_8 = new AObjectS0S0300100_8(jLIZIZ, interfaceC389700F9p, request, booleanRef, 0);
        AObjectS0S0300100_8 aObjectS0S0300100_82 = new AObjectS0S0300100_8(jLIZIZ, interfaceC389700F9p, request, booleanRef, 1);
        c0f9u.getClass();
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        String strEncodeToString = r1.encodeToString(SubscribeSetRequest.Companion.serializer(), request);
        Intrinsics.checkNotNullParameter(strEncodeToString, "<this>");
        byte[] bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray(strEncodeToString);
        C0FCU c0fcu = new C0FCU(bArrEncodeToByteArray.length, bArrEncodeToByteArray, "application/json; charset=UTF-8", 0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) c0f9u.LIZ.getValue(), null, null, new CommonSubscribeRequestApi$subscribeSet$$inlined$kmpNetworkPost$default$1(objectRef, "https://aweme.snssdk.com/aweme/v1/common/subscribe/set/", null, c0fcu, aObjectS0S0300100_8, aObjectS0S0300100_82, null), 3, null);
        deferredAsync$default.invokeOnCompletion(new AObjectS299S0100000_8(objectRef, 15));
        return deferredAsync$default;
    }
}
