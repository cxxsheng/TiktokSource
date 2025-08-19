package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeStatistics;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeStatistics__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC0 {
    public static EpisodeStatistics LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeStatistics episodeStatistics = new EpisodeStatistics();
        ((ReflectiveFlexDataNode) episodeStatistics.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeStatistics__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeStatistics__ProtoDecoder.meta_download_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeStatistics.downloadCount = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeStatistics__ProtoDecoder.meta_comment_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeStatistics.commentCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeStatistics__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeStatistics.id = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EpisodeStatistics__ProtoDecoder.meta_play_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            episodeStatistics.playCount = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EpisodeStatistics__ProtoDecoder.meta_lose_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            episodeStatistics.loseCount = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = EpisodeStatistics__ProtoDecoder.meta_share_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            episodeStatistics.shareSount = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = EpisodeStatistics__ProtoDecoder.meta_digg_count;
        if (dataNode.contains(interfaceC21252217zR7)) {
            episodeStatistics.diggCount = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = EpisodeStatistics__ProtoDecoder.meta_forward_count;
        if (dataNode.contains(interfaceC21252217zR8)) {
            episodeStatistics.forwardCount = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = EpisodeStatistics__ProtoDecoder.meta_lose_comment_count;
        if (dataNode.contains(interfaceC21252217zR9)) {
            episodeStatistics.loseCommentCount = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        return episodeStatistics;
    }
}
