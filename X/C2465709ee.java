package X;

import com.bytedance.android.livesdk.message.model.PSFeaturedSettingMessage;
import com.bytedance.android.livesdk.message.model.PSFeaturedSettingMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465709ee {
    public static InterfaceC21248117ym LIZIZ() {
        return PSFeaturedSettingMessage__ProtoDecoder.META;
    }

    public static PSFeaturedSettingMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PSFeaturedSettingMessage pSFeaturedSettingMessage = new PSFeaturedSettingMessage();
        ((ReflectiveFlexDataNode) pSFeaturedSettingMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        PSFeaturedSettingMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PSFeaturedSettingMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            pSFeaturedSettingMessage.status = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PSFeaturedSettingMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            pSFeaturedSettingMessage.toast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PSFeaturedSettingMessage__ProtoDecoder.meta_mode;
        if (dataNode.contains(interfaceC21252217zR3)) {
            pSFeaturedSettingMessage.mode = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PSFeaturedSettingMessage__ProtoDecoder.meta_inner_tips;
        if (dataNode.contains(interfaceC21252217zR4)) {
            pSFeaturedSettingMessage.innerTips = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PSFeaturedSettingMessage__ProtoDecoder.meta_setting_source;
        if (dataNode.contains(interfaceC21252217zR5)) {
            pSFeaturedSettingMessage.settingSource = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PSFeaturedSettingMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            pSFeaturedSettingMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return pSFeaturedSettingMessage;
    }
}
