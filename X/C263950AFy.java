package X;

import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl_PlaySetting__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263950AFy {
    public static InterfaceC21248117ym LIZIZ() {
        return StreamUrl_PlaySetting__ProtoDecoder.META;
    }

    public static StreamUrl.PlaySetting LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        StreamUrl.PlaySetting playSetting = new StreamUrl.PlaySetting();
        ((ReflectiveFlexDataNode) playSetting.getDataNode()).setupFieldValueMapFrom(dataNode);
        StreamUrl_PlaySetting__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StreamUrl_PlaySetting__ProtoDecoder.meta_horizontal;
        if (dataNode.contains(interfaceC21252217zR)) {
            playSetting.horizontal = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = StreamUrl_PlaySetting__ProtoDecoder.meta_vertical;
        if (dataNode.contains(interfaceC21252217zR2)) {
            playSetting.vertical = (String) dataNode.get(interfaceC21252217zR2);
        }
        return playSetting;
    }
}
