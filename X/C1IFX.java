package X;

import com.bytedance.android.gamecp.common.model.feed.FeedExtra_LogPb__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFX {
    public static C1IFY LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1IFY c1ify = new C1IFY();
        FeedExtra_LogPb__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FeedExtra_LogPb__ProtoDecoder.meta_impr_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1ify.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1ify;
    }
}
