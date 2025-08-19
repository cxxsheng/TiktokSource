package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BanUser__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AO6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO6 {
    public static InterfaceC21248117ym LIZIZ() {
        return BanUser__ProtoDecoder.META;
    }

    public static BanUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BanUser banUser = new BanUser();
        ((ReflectiveFlexDataNode) banUser.getDataNode()).setupFieldValueMapFrom(dataNode);
        BanUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BanUser__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            banUser.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BanUser__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            banUser.openUserId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BanUser__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR3)) {
            banUser.reason = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BanUser__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            banUser.url = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BanUser__ProtoDecoder.meta_anchor_explain;
        if (dataNode.contains(interfaceC21252217zR5)) {
            banUser.anchorExplain = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BanUser__ProtoDecoder.meta_audience_explain;
        if (dataNode.contains(interfaceC21252217zR6)) {
            banUser.audienceExplain = (String) dataNode.get(interfaceC21252217zR6);
        }
        return banUser;
    }
}
