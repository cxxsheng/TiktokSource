package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerGuestExitCastScreenContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALQ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerGuestExitCastScreenContent__ProtoDecoder.META;
    }

    public static C0A6M LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A6M c0a6m = new C0A6M();
        LinkerGuestExitCastScreenContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerGuestExitCastScreenContent__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a6m.LIZ = (Long) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerGuestExitCastScreenContent__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a6m.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c0a6m;
    }
}
