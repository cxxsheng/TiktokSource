package X;

import com.bytedance.android.livesdk.message.linker.MultiAnchorExtra;
import com.bytedance.android.livesdk.message.linker.SwitchSceneData;
import com.bytedance.android.livesdk.message.linker.SwitchSceneData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XM {
    public static InterfaceC21248117ym LIZIZ() {
        return SwitchSceneData__ProtoDecoder.META;
    }

    public static SwitchSceneData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SwitchSceneData switchSceneData = new SwitchSceneData();
        ((ReflectiveFlexDataNode) switchSceneData.getDataNode()).setupFieldValueMapFrom(dataNode);
        SwitchSceneData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SwitchSceneData__ProtoDecoder.meta_to_linker_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchSceneData.mToLinkerId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SwitchSceneData__ProtoDecoder.meta_inviter_from_scene;
        if (dataNode.contains(interfaceC21252217zR2)) {
            switchSceneData.mInviterFromScene = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SwitchSceneData__ProtoDecoder.meta_multi_anchor_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            switchSceneData.mMultiAnchorExtra = (MultiAnchorExtra) dataNode.get(interfaceC21252217zR3);
        }
        return switchSceneData;
    }
}
