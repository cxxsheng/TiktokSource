package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.LivePingExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262430AAc {
    public static C07J0 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07J0 c07j0 = new C07J0();
        LivePingExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LivePingExtra__ProtoDecoder.meta_ping_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07j0.a = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return c07j0;
    }
}
