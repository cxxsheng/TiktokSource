package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.SpeakingImage;
import com.bytedance.android.livesdkapi.depend.model.live.audio.SpeakingImage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384511IFy {
    public static InterfaceC21248117ym LIZIZ() {
        return SpeakingImage__ProtoDecoder.META;
    }

    public static SpeakingImage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SpeakingImage speakingImage = new SpeakingImage();
        ((ReflectiveFlexDataNode) speakingImage.getDataNode()).setupFieldValueMapFrom(dataNode);
        SpeakingImage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SpeakingImage__ProtoDecoder.meta_speaking_high_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            speakingImage.high = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SpeakingImage__ProtoDecoder.meta_speaking_default_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            speakingImage.medium = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SpeakingImage__ProtoDecoder.meta_speaking_low_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            speakingImage.low = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        return speakingImage;
    }
}
