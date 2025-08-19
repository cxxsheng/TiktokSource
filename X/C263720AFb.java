package X;

import com.bytedance.android.live.base.model.user.AnchorInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263720AFb {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorInfo__ProtoDecoder.META;
    }

    public static C263780AFh LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263780AFh c263780AFh = new C263780AFh();
        AnchorInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263780AFh.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return c263780AFh;
    }
}
