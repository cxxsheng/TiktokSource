package X;

import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKT {
    public static InterfaceC21248117ym LIZIZ() {
        return MicDress__ProtoDecoder.META;
    }

    public static MicDress LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MicDress micDress = new MicDress();
        ((ReflectiveFlexDataNode) micDress.getDataNode()).setupFieldValueMapFrom(dataNode);
        MicDress__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MicDress__ProtoDecoder.meta_customized_random_emoji;
        if (dataNode.contains(interfaceC21252217zR)) {
            micDress.linkmicCustomizedRandomEmoji = (C0ANY) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MicDress__ProtoDecoder.meta_badge;
        if (dataNode.contains(interfaceC21252217zR2)) {
            micDress.badge = (MicDress.LinkmicBadge) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MicDress__ProtoDecoder.meta_voice_wave;
        if (dataNode.contains(interfaceC21252217zR3)) {
            micDress.voiceWave = (MicDress.VoiceWave) dataNode.get(interfaceC21252217zR3);
        }
        return micDress;
    }
}
