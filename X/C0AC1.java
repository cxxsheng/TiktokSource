package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeShare;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeShare__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC1 {
    public static EpisodeShare LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeShare episodeShare = new EpisodeShare();
        EpisodeShare__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeShare__ProtoDecoder.meta_anchor_share_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeShare.anchorShareText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeShare__ProtoDecoder.meta_share_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeShare.shareUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeShare__ProtoDecoder.meta_user_share_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeShare.userShareText = (String) dataNode.get(interfaceC21252217zR3);
        }
        return episodeShare;
    }
}
