package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkMicAudienceEnterMessageExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265510ALy {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAudienceEnterMessageExtra__ProtoDecoder.META;
    }

    public static C265500ALx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265500ALx c265500ALx = new C265500ALx();
        LinkMicAudienceEnterMessageExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAudienceEnterMessageExtra__ProtoDecoder.meta_enter_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265500ALx.LIZ = (C265520ALz) dataNode.get(interfaceC21252217zR);
        }
        return c265500ALx;
    }
}
