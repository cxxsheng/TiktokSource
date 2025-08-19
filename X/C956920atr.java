package X;

import com.bytedance.android.live.base.model.user.CarouselItem;
import com.bytedance.android.live.base.model.user.CarouselItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956920atr {
    public static CarouselItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CarouselItem carouselItem = new CarouselItem();
        CarouselItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CarouselItem__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            carouselItem.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CarouselItem__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR2)) {
            carouselItem.scene = (String) dataNode.get(interfaceC21252217zR2);
        }
        return carouselItem;
    }
}
