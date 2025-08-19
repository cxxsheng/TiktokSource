package X;

import com.bytedance.android.livesdk.message.model.VoiceLiveThemeMessage;
import com.bytedance.android.livesdk.message.model.VoiceLiveThemeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A0Y, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0Y {
    public static InterfaceC21248117ym LIZIZ() {
        return VoiceLiveThemeMessage__ProtoDecoder.META;
    }

    public static VoiceLiveThemeMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VoiceLiveThemeMessage voiceLiveThemeMessage = new VoiceLiveThemeMessage();
        ((ReflectiveFlexDataNode) voiceLiveThemeMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        VoiceLiveThemeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VoiceLiveThemeMessage__ProtoDecoder.meta_bg_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            voiceLiveThemeMessage.voiceLiveTheme = (VoiceLiveTheme) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VoiceLiveThemeMessage__ProtoDecoder.meta_ReviewPass;
        if (dataNode.contains(interfaceC21252217zR2)) {
            voiceLiveThemeMessage.reviewPassed = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VoiceLiveThemeMessage__ProtoDecoder.meta_bg_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            voiceLiveThemeMessage.bgType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VoiceLiveThemeMessage__ProtoDecoder.meta_show_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            voiceLiveThemeMessage.toastText = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VoiceLiveThemeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            voiceLiveThemeMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return voiceLiveThemeMessage;
    }
}
