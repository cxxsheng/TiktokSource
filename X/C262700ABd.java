package X;

import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessBarrageConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessScreenBarConfigure;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262700ABd {
    public static BusinessResourceConfigure LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BusinessResourceConfigure businessResourceConfigure = new BusinessResourceConfigure();
        BusinessResourceConfigure__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BusinessResourceConfigure__ProtoDecoder.meta_ResourceID;
        if (dataNode.contains(interfaceC21252217zR)) {
            businessResourceConfigure.resourceId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BusinessResourceConfigure__ProtoDecoder.meta_BarrageConf;
        if (dataNode.contains(interfaceC21252217zR2)) {
            businessResourceConfigure.barrageConfig = (BusinessBarrageConfigure) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BusinessResourceConfigure__ProtoDecoder.meta_ScreenBarConf;
        if (dataNode.contains(interfaceC21252217zR3)) {
            businessResourceConfigure.screenBarConfigure = (BusinessScreenBarConfigure) dataNode.get(interfaceC21252217zR3);
        }
        return businessResourceConfigure;
    }
}
