package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACA {
    public static EpisodePreviewImage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodePreviewImage episodePreviewImage = new EpisodePreviewImage();
        ((ReflectiveFlexDataNode) episodePreviewImage.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodePreviewImage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodePreviewImage__ProtoDecoder.meta_preview_uri_down;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodePreviewImage.previewImageDown = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodePreviewImage__ProtoDecoder.meta_preview_word_down;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodePreviewImage.previewWordDown = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodePreviewImage__ProtoDecoder.meta_preview_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodePreviewImage.previewType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EpisodePreviewImage__ProtoDecoder.meta_preview_uri_up;
        if (dataNode.contains(interfaceC21252217zR4)) {
            episodePreviewImage.previewImageUp = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EpisodePreviewImage__ProtoDecoder.meta_preview_word_up;
        if (dataNode.contains(interfaceC21252217zR5)) {
            episodePreviewImage.previewWordUp = (String) dataNode.get(interfaceC21252217zR5);
        }
        return episodePreviewImage;
    }
}
