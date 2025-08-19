package X;

import com.bytedance.android.live.base.model.ShortTouchBigCard__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266330APc {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchBigCard__ProtoDecoder.META;
    }

    public static C266340APd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266340APd c266340APd = new C266340APd();
        ShortTouchBigCard__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchBigCard__ProtoDecoder.meta_big_card_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266340APd.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTouchBigCard__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266340APd.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTouchBigCard__ProtoDecoder.meta_container_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266340APd.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShortTouchBigCard__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266340APd.LJ = ((Integer) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShortTouchBigCard__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266340APd.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        return c266340APd;
    }
}
