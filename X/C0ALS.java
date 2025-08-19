package X;

import com.bytedance.android.livesdkapi.message.OfficialCommentConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALS {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialCommentConfig__ProtoDecoder.META;
    }

    public static C0A6Y LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A6Y c0a6y = new C0A6Y();
        OfficialCommentConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialCommentConfig__ProtoDecoder.meta_background_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a6y.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c0a6y;
    }
}
