package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeCorrelationSeasonInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeCorrelationSeasonInfo__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.episode.SeasonBriefInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowCenterShowInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262530AAm {
    public static EpisodeCorrelationSeasonInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeCorrelationSeasonInfo episodeCorrelationSeasonInfo = new EpisodeCorrelationSeasonInfo();
        EpisodeCorrelationSeasonInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeCorrelationSeasonInfo__ProtoDecoder.meta_show_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeCorrelationSeasonInfo.showInfo = (ShowCenterShowInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeCorrelationSeasonInfo__ProtoDecoder.meta_season_brief_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeCorrelationSeasonInfo.seasonBriefInfo = (SeasonBriefInfo) dataNode.get(interfaceC21252217zR2);
        }
        return episodeCorrelationSeasonInfo;
    }
}
