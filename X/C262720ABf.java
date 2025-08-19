package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePreviewBottom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePreviewBottom__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262720ABf {
    public static EpisodePreviewBottom LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodePreviewBottom episodePreviewBottom = new EpisodePreviewBottom();
        ((ReflectiveFlexDataNode) episodePreviewBottom.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodePreviewBottom__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodePreviewBottom__ProtoDecoder.meta_latest_period_str;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodePreviewBottom.latestPeriodStr = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodePreviewBottom__ProtoDecoder.meta_watch_period_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodePreviewBottom.watchPeriodStr = (String) dataNode.get(interfaceC21252217zR2);
        }
        return episodePreviewBottom;
    }
}
