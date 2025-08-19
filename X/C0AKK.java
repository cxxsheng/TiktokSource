package X;

import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress_LinkmicBadge__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKK {
    public static InterfaceC21248117ym LIZIZ() {
        return MicDress_LinkmicBadge__ProtoDecoder.META;
    }

    public static MicDress.LinkmicBadge LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MicDress.LinkmicBadge linkmicBadge = new MicDress.LinkmicBadge();
        ((ReflectiveFlexDataNode) linkmicBadge.getDataNode()).setupFieldValueMapFrom(dataNode);
        MicDress_LinkmicBadge__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MicDress_LinkmicBadge__ProtoDecoder.meta_dress_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkmicBadge.dressId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MicDress_LinkmicBadge__ProtoDecoder.meta_show_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkmicBadge.showType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return linkmicBadge;
    }
}
