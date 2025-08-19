package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262850ABs {
    public static EpisodeMod LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeMod episodeMod = new EpisodeMod();
        ((ReflectiveFlexDataNode) episodeMod.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeMod__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeMod__ProtoDecoder.meta_episode_stage;
        if (dataNode.contains(interfaceC21252217zR)) {
            episodeMod.episodeStage = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeMod__ProtoDecoder.meta_episode_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            episodeMod.episodeType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EpisodeMod__ProtoDecoder.meta_episode_sub_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            episodeMod.episodeSubType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EpisodeMod__ProtoDecoder.meta_episode_record_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            episodeMod.episodeRecordType = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return episodeMod;
    }
}
