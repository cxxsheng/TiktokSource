package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegments;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegments__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABW {
    public static EpisodeOnlyTaSegments LIZ(FlexDataNode dataNode) {
        List<EpisodeOnlyTaSegmentScope> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeOnlyTaSegments episodeOnlyTaSegments = new EpisodeOnlyTaSegments();
        EpisodeOnlyTaSegments__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeOnlyTaSegments__ProtoDecoder.meta_ta_nick_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeOnlyTaSegments.taNickname = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeOnlyTaSegments__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeOnlyTaSegments.avatar = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeOnlyTaSegments__ProtoDecoder.meta_ta_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeOnlyTaSegments.taId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EpisodeOnlyTaSegments__ProtoDecoder.meta_segments;
        if (dataNode.contains(interfaceC21252217zR4)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR4);
        } else {
            if (episodeOnlyTaSegments.scopes == null) {
                arrayList = new ArrayList<>();
            }
            return episodeOnlyTaSegments;
        }
        episodeOnlyTaSegments.scopes = arrayList;
        return episodeOnlyTaSegments;
    }
}
