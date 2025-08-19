package X;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.CeremonyEffect__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493409j7 {
    public static InterfaceC21248117ym LIZIZ() {
        return CeremonyEffect__ProtoDecoder.META;
    }

    public static C2493509j8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2493509j8 c2493509j8 = new C2493509j8();
        CeremonyEffect__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CeremonyEffect__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2493509j8.LIZ = (FlexImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CeremonyEffect__ProtoDecoder.meta_avatar_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2493509j8.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CeremonyEffect__ProtoDecoder.meta_background_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2493509j8.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c2493509j8;
    }
}
