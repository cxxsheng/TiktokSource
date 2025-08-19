package X;

import com.bytedance.android.livesdk.message.model.CarSeriesInfoMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2462709eA {
    public static InterfaceC21248117ym LIZIZ() {
        return CarSeriesInfoMessage__ProtoDecoder.META;
    }

    public static C2462809eB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2462809eB c2462809eB = new C2462809eB();
        CarSeriesInfoMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CarSeriesInfoMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2462809eB.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CarSeriesInfoMessage__ProtoDecoder.meta_series_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2462809eB.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CarSeriesInfoMessage__ProtoDecoder.meta_series_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2462809eB.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CarSeriesInfoMessage__ProtoDecoder.meta_official_price;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2462809eB.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CarSeriesInfoMessage__ProtoDecoder.meta_image_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2462809eB.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CarSeriesInfoMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2462809eB.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2462809eB;
    }
}
