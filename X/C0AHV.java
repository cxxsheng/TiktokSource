package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BaseUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHV {
    public static InterfaceC21248117ym LIZIZ() {
        return BaseUserInfo__ProtoDecoder.META;
    }

    public static C0AHW LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AHW c0ahw = new C0AHW();
        BaseUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BaseUserInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ahw.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BaseUserInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ahw.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BaseUserInfo__ProtoDecoder.meta_gender;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ahw.LJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BaseUserInfo__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ahw.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BaseUserInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ahw.LIZIZ = (String) dataNode.get(interfaceC21252217zR5);
        }
        return c0ahw;
    }
}
