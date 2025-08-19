package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeStartHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeStartHighLight__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262830ABq {
    public static EpisodeStartHighLight LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeStartHighLight episodeStartHighLight = new EpisodeStartHighLight();
        ((ReflectiveFlexDataNode) episodeStartHighLight.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeStartHighLight__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeStartHighLight__ProtoDecoder.meta_standard;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeStartHighLight.standard = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeStartHighLight__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeStartHighLight.description = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeStartHighLight__ProtoDecoder.meta_location;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeStartHighLight.location = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return episodeStartHighLight;
    }
}
