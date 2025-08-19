package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeDefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeDefinitionInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABT {
    public static EpisodeDefinitionInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeDefinitionInfo episodeDefinitionInfo = new EpisodeDefinitionInfo();
        ((ReflectiveFlexDataNode) episodeDefinitionInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeDefinitionInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeDefinitionInfo__ProtoDecoder.meta_fps;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeDefinitionInfo.fps = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeDefinitionInfo__ProtoDecoder.meta_definition;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeDefinitionInfo.definition = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeDefinitionInfo__ProtoDecoder.meta_disable;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeDefinitionInfo.disable = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return episodeDefinitionInfo;
    }
}
