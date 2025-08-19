package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABL {
    public static EpisodeVideoModelContainer LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeVideoModelContainer episodeVideoModelContainer = new EpisodeVideoModelContainer();
        ((ReflectiveFlexDataNode) episodeVideoModelContainer.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeVideoModelContainer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeVideoModelContainer__ProtoDecoder.meta_json;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeVideoModelContainer.json = (String) dataNode.get(interfaceC21252217zR);
        }
        return episodeVideoModelContainer;
    }
}
