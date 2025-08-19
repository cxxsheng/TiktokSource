package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo_StartLocation__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABO {
    public static EpisodeVideo.StartLocation LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EpisodeVideo.StartLocation startLocation = new EpisodeVideo.StartLocation();
        ((ReflectiveFlexDataNode) startLocation.getDataNode()).setupFieldValueMapFrom(dataNode);
        EpisodeVideo_StartLocation__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EpisodeVideo_StartLocation__ProtoDecoder.meta_loc;
        if (dataNode.contains(interfaceC21252217zR)) {
            startLocation.loc = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EpisodeVideo_StartLocation__ProtoDecoder.meta_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            startLocation.time = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return startLocation;
    }
}
