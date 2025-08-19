package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264030AGg {
    public static InterfaceC21248117ym LIZIZ() {
        return IMIndustryServiceInfo__ProtoDecoder.META;
    }

    public static IMIndustryServiceInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        IMIndustryServiceInfo iMIndustryServiceInfo = new IMIndustryServiceInfo();
        IMIndustryServiceInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IMIndustryServiceInfo__ProtoDecoder.meta_icon_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            iMIndustryServiceInfo.icon = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IMIndustryServiceInfo__ProtoDecoder.meta_consult_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            iMIndustryServiceInfo.consultInfo = (ConsultInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = IMIndustryServiceInfo__ProtoDecoder.meta_entrance_open;
        if (dataNode.contains(interfaceC21252217zR3)) {
            iMIndustryServiceInfo.isEntranceOpen = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return iMIndustryServiceInfo;
    }
}
