package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AM0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AM0 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder.META;
    }

    public static C265520ALz LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265520ALz c265520ALz = new C265520ALz();
        LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265520ALz.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder.meta_fan_ticket;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265520ALz.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c265520ALz;
    }
}
