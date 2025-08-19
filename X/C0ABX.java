package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeUserStatistics;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeUserStatistics__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABX {
    public static EpisodeUserStatistics LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeUserStatistics episodeUserStatistics = new EpisodeUserStatistics();
        ((ReflectiveFlexDataNode) episodeUserStatistics.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeUserStatistics__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeUserStatistics__ProtoDecoder.meta_watch_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeUserStatistics.watchDuration = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeUserStatistics__ProtoDecoder.meta_watch_ratio;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeUserStatistics.watchRatio = ((Float) dataNode.get(interfaceC21252217zR2)).floatValue();
        }
        return episodeUserStatistics;
    }
}
