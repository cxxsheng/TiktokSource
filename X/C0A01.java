package X;

import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoContent;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoMessage;
import com.bytedance.android.livesdk.message.model.KtvAtmosphereVideoMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A01, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A01 {
    public static InterfaceC21248117ym LIZIZ() {
        return KtvAtmosphereVideoMessage__ProtoDecoder.META;
    }

    public static KtvAtmosphereVideoMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        KtvAtmosphereVideoMessage ktvAtmosphereVideoMessage = new KtvAtmosphereVideoMessage();
        ((ReflectiveFlexDataNode) ktvAtmosphereVideoMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        KtvAtmosphereVideoMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = KtvAtmosphereVideoMessage__ProtoDecoder.meta_ktv_atmosphere_video_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            ktvAtmosphereVideoMessage.videoContent = (KtvAtmosphereVideoContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = KtvAtmosphereVideoMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ktvAtmosphereVideoMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return ktvAtmosphereVideoMessage;
    }
}
