package X;

import com.bytedance.android.livesdkapi.depend.model.live.ReplayInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ReplayInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262910ABy {
    public static ReplayInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ReplayInfo replayInfo = new ReplayInfo();
        ((ReflectiveFlexDataNode) replayInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        ReplayInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ReplayInfo__ProtoDecoder.meta_replay_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            replayInfo.replayDuration = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ReplayInfo__ProtoDecoder.meta_replay_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            replayInfo.replayUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ReplayInfo__ProtoDecoder.meta_content_uniq_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            replayInfo.contentUniqId = (String) dataNode.get(interfaceC21252217zR3);
        }
        return replayInfo;
    }
}
