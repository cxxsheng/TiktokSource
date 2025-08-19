package X;

import com.bytedance.android.live.liveinteract.plantform.model.PairUser;
import com.bytedance.android.live.liveinteract.plantform.model.PairUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265440ALr {
    public static InterfaceC21248117ym LIZIZ() {
        return PairUser__ProtoDecoder.META;
    }

    public static PairUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PairUser pairUser = new PairUser();
        ((ReflectiveFlexDataNode) pairUser.getDataNode()).setupFieldValueMapFrom(dataNode);
        PairUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PairUser__ProtoDecoder.meta_guest;
        if (dataNode.contains(interfaceC21252217zR)) {
            pairUser.guest = (C265450ALs) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PairUser__ProtoDecoder.meta_investor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            pairUser.investor = (C265450ALs) dataNode.get(interfaceC21252217zR2);
        }
        return pairUser;
    }
}
