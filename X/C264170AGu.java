package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.TopFanTicket__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264170AGu {
    public static InterfaceC21248117ym LIZIZ() {
        return TopFanTicket__ProtoDecoder.META;
    }

    public static C264180AGv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264180AGv c264180AGv = new C264180AGv();
        TopFanTicket__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TopFanTicket__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264180AGv.LIZIZ = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TopFanTicket__ProtoDecoder.meta_fan_ticket;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264180AGv.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c264180AGv;
    }
}
