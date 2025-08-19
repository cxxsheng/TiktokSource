package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABN {
    public static PaidLiveData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PaidLiveData paidLiveData = new PaidLiveData();
        ((ReflectiveFlexDataNode) paidLiveData.getDataNode()).setupFieldValueMapFrom(dataNode);
        PaidLiveData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PaidLiveData__ProtoDecoder.meta_paid_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            paidLiveData.paidType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PaidLiveData__ProtoDecoder.meta_view_right;
        if (dataNode.contains(interfaceC21252217zR2)) {
            paidLiveData.viewRight = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return paidLiveData;
    }
}
