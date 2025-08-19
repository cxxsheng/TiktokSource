package X;

import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262840ABr {
    public static BusinessConfigure LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BusinessConfigure businessConfigure = new BusinessConfigure();
        BusinessConfigure__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BusinessConfigure__ProtoDecoder.meta_BusinessID;
        if (dataNode.contains(interfaceC21252217zR)) {
            businessConfigure.businessId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BusinessConfigure__ProtoDecoder.meta_DelType;
        if (dataNode.contains(interfaceC21252217zR2)) {
            businessConfigure.deliveryType = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BusinessConfigure__ProtoDecoder.meta_PreciseTime;
        if (dataNode.contains(interfaceC21252217zR3)) {
            businessConfigure.preciseTime = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BusinessConfigure__ProtoDecoder.meta_BusType;
        if (dataNode.contains(interfaceC21252217zR4)) {
            businessConfigure.businessType = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BusinessConfigure__ProtoDecoder.meta_DisplaySecond;
        if (dataNode.contains(interfaceC21252217zR5)) {
            businessConfigure.displaySecond = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BusinessConfigure__ProtoDecoder.meta_DelaySecond;
        if (dataNode.contains(interfaceC21252217zR6)) {
            businessConfigure.delaySecond = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BusinessConfigure__ProtoDecoder.meta_ResConfig;
        if (dataNode.contains(interfaceC21252217zR7)) {
            businessConfigure.resourceConfig = (BusinessResourceConfigure) dataNode.get(interfaceC21252217zR7);
        }
        return businessConfigure;
    }
}
