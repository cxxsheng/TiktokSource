package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress_VoiceWave__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQN {
    public static InterfaceC21248117ym LIZIZ() {
        return MicDress_VoiceWave__ProtoDecoder.META;
    }

    public static MicDress.VoiceWave LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MicDress.VoiceWave voiceWave = new MicDress.VoiceWave();
        ((ReflectiveFlexDataNode) voiceWave.getDataNode()).setupFieldValueMapFrom(dataNode);
        MicDress_VoiceWave__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MicDress_VoiceWave__ProtoDecoder.meta_medium_img;
        if (dataNode.contains(interfaceC21252217zR)) {
            voiceWave.mediumImg = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MicDress_VoiceWave__ProtoDecoder.meta_low_img;
        if (dataNode.contains(interfaceC21252217zR2)) {
            voiceWave.lowImg = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MicDress_VoiceWave__ProtoDecoder.meta_dress_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            voiceWave.dressId = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MicDress_VoiceWave__ProtoDecoder.meta_high_img;
        if (dataNode.contains(interfaceC21252217zR4)) {
            voiceWave.highImg = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return voiceWave;
    }
}
