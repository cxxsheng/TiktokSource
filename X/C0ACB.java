package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACB {
    public static EpisodeHighLight LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeHighLight episodeHighLight = new EpisodeHighLight();
        ((ReflectiveFlexDataNode) episodeHighLight.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeHighLight__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeHighLight__ProtoDecoder.meta_pid;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeHighLight.pid = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeHighLight__ProtoDecoder.meta_small_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeHighLight.smallImage = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeHighLight__ProtoDecoder.meta_hot;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeHighLight.hot = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EpisodeHighLight__ProtoDecoder.meta_location_end;
        if (dataNode.contains(interfaceC21252217zR4)) {
            episodeHighLight.locationEnd = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EpisodeHighLight__ProtoDecoder.meta_collection_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            episodeHighLight.collectionId = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = EpisodeHighLight__ProtoDecoder.meta_location;
        if (dataNode.contains(interfaceC21252217zR6)) {
            episodeHighLight.location = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = EpisodeHighLight__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR7)) {
            episodeHighLight.description = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = EpisodeHighLight__ProtoDecoder.meta_image;
        if (dataNode.contains(interfaceC21252217zR8)) {
            episodeHighLight.image = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        return episodeHighLight;
    }
}
