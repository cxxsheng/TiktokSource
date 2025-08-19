package X;

import com.bytedance.android.livesdk.message.model.UnionLiveAnchorMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2444109bA {
    public static InterfaceC21248117ym LIZIZ() {
        return UnionLiveAnchorMessage__ProtoDecoder.META;
    }

    public static C07LZ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07LZ c07lz = new C07LZ();
        UnionLiveAnchorMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UnionLiveAnchorMessage__ProtoDecoder.meta_union_live_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07lz.a = (UnionLiveInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UnionLiveAnchorMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07lz.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c07lz;
    }
}
