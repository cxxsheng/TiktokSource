package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegmentScope__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABU {
    public static EpisodeOnlyTaSegmentScope LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeOnlyTaSegmentScope episodeOnlyTaSegmentScope = new EpisodeOnlyTaSegmentScope();
        EpisodeOnlyTaSegmentScope__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeOnlyTaSegmentScope__ProtoDecoder.meta_start_offset;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeOnlyTaSegmentScope.startOffset = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeOnlyTaSegmentScope__ProtoDecoder.meta_stop_offset;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeOnlyTaSegmentScope.stopOffset = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return episodeOnlyTaSegmentScope;
    }
}
