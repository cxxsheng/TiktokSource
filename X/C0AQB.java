package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FraternityInfo;
import com.bytedance.android.live.base.model.user.FraternityInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQB {
    public static InterfaceC21248117ym LIZIZ() {
        return FraternityInfo__ProtoDecoder.META;
    }

    public static FraternityInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FraternityInfo fraternityInfo = new FraternityInfo();
        FraternityInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FraternityInfo__ProtoDecoder.meta_background;
        if (dataNode.contains(interfaceC21252217zR)) {
            fraternityInfo.background = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FraternityInfo__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            fraternityInfo.fontColor = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FraternityInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            fraternityInfo.level = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FraternityInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            fraternityInfo.name = (String) dataNode.get(interfaceC21252217zR4);
        }
        return fraternityInfo;
    }
}
