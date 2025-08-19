package X;

import com.bytedance.android.live.base.model.user.UserExtraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263930AFw {
    public static InterfaceC21248117ym LIZIZ() {
        return UserExtraInfo__ProtoDecoder.META;
    }

    public static C263940AFx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C263940AFx c263940AFx = new C263940AFx();
        UserExtraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserExtraInfo__ProtoDecoder.meta_is_contract;
        if (dataNode.contains(interfaceC21252217zR)) {
            c263940AFx.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c263940AFx;
    }
}
