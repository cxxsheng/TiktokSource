package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262420AAb {
    public static AsyncAuthData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AsyncAuthData asyncAuthData = new AsyncAuthData();
        AsyncAuthData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AsyncAuthData__ProtoDecoder.meta_async_authentication_operate;
        if (dataNode.contains(interfaceC21252217zR)) {
            asyncAuthData.needRefreshStream = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AsyncAuthData__ProtoDecoder.meta_async_authentication_ab_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            asyncAuthData.asyncAuthAB = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AsyncAuthData__ProtoDecoder.meta_keep_alive_time_stamp;
        if (dataNode.contains(interfaceC21252217zR3)) {
            asyncAuthData.keepAliveTime = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AsyncAuthData__ProtoDecoder.meta_buffer;
        if (dataNode.contains(interfaceC21252217zR4)) {
            asyncAuthData.tempWatchBuffer = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return asyncAuthData;
    }
}
