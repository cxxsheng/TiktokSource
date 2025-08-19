package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AN2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN2 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkmicInfo__ProtoDecoder.META;
    }

    public static LinkmicInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkmicInfo linkmicInfo = new LinkmicInfo();
        ((ReflectiveFlexDataNode) linkmicInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkmicInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkmicInfo__ProtoDecoder.meta_link_mic_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkmicInfo.mInteractId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkmicInfo__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkmicInfo.mRtcInfo = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkmicInfo__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkmicInfo.mInteractIdStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkmicInfo__ProtoDecoder.meta_access_key;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkmicInfo.mAccessKey = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkmicInfo__ProtoDecoder.meta_joinable;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkmicInfo.isJoinable = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkmicInfo__ProtoDecoder.meta_confluence_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkmicInfo.mConfluenceType = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkmicInfo__ProtoDecoder.meta_rtc_app_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkmicInfo.mAppId = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkmicInfo__ProtoDecoder.meta_rtc_app_sign;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkmicInfo.mAppSign = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkmicInfo__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkmicInfo.mVendor = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        return linkmicInfo;
    }
}
