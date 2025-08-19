package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.VSFreeViewRange;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSFreeViewRange__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AB7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AB7 {
    public static VSFreeViewRange LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSFreeViewRange vSFreeViewRange = new VSFreeViewRange();
        ((ReflectiveFlexDataNode) vSFreeViewRange.getDataNode()).setupFieldValueMapFrom(dataNode);
        VSFreeViewRange__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSFreeViewRange__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSFreeViewRange.endTime = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSFreeViewRange__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSFreeViewRange.startTime = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return vSFreeViewRange;
    }
}
