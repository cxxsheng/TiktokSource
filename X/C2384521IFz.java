package X;

import com.bytedance.android.livesdkapi.depend.model.live.audio.AudioSpeakingImageList;
import com.bytedance.android.livesdkapi.depend.model.live.audio.AudioSpeakingImageList__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.audio.SpeakingImage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384521IFz {
    public static InterfaceC21248117ym LIZIZ() {
        return AudioSpeakingImageList__ProtoDecoder.META;
    }

    public static AudioSpeakingImageList LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AudioSpeakingImageList audioSpeakingImageList = new AudioSpeakingImageList();
        ((ReflectiveFlexDataNode) audioSpeakingImageList.getDataNode()).setupFieldValueMapFrom(dataNode);
        AudioSpeakingImageList__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudioSpeakingImageList__ProtoDecoder.meta_audio_stage_speaking_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            audioSpeakingImageList.audioStageSpeakingImage = (SpeakingImage) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AudioSpeakingImageList__ProtoDecoder.meta_unknown_speaking_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            audioSpeakingImageList.unknownImage = (SpeakingImage) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AudioSpeakingImageList__ProtoDecoder.meta_male_speaking_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            audioSpeakingImageList.maleImage = (SpeakingImage) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AudioSpeakingImageList__ProtoDecoder.meta_female_speaking_image;
        if (dataNode.contains(interfaceC21252217zR4)) {
            audioSpeakingImageList.femaleImage = (SpeakingImage) dataNode.get(interfaceC21252217zR4);
        }
        return audioSpeakingImageList;
    }
}
