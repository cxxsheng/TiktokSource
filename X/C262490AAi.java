package X;

import com.bytedance.android.livesdkapi.depend.model.live.MatchInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262490AAi {
    public static C262500AAj LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C262500AAj c262500AAj = new C262500AAj();
        MatchInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MatchInfo__ProtoDecoder.meta_skin;
        if (dataNode.contains(interfaceC21252217zR)) {
            c262500AAj.LIZ = (C0AC6) dataNode.get(interfaceC21252217zR);
        }
        return c262500AAj;
    }
}
