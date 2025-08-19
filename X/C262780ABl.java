package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeWatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeWatchInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262780ABl {
    public static EpisodeWatchInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeWatchInfo episodeWatchInfo = new EpisodeWatchInfo();
        ((ReflectiveFlexDataNode) episodeWatchInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeWatchInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeWatchInfo__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeWatchInfo.count = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeWatchInfo__ProtoDecoder.meta_count_with_backup;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeWatchInfo.countWithBackup = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeWatchInfo__ProtoDecoder.meta_desc;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeWatchInfo.desc = (String) dataNode.get(interfaceC21252217zR3);
        }
        return episodeWatchInfo;
    }
}
