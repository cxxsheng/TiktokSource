package X;

import com.bytedance.android.livesdk.message.model.ag.AGMatchInfo;
import com.bytedance.android.livesdk.message.model.ag.Match;
import com.bytedance.android.livesdk.message.model.ag.MatchLive;
import com.bytedance.android.livesdk.message.model.ag.Match__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2430709Xq {
    public static InterfaceC21248117ym LIZIZ() {
        return Match__ProtoDecoder.META;
    }

    public static Match LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Match match = new Match();
        Match__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Match__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            match.title = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Match__ProtoDecoder.meta_start_time_ms;
        if (dataNode.contains(interfaceC21252217zR2)) {
            match.start_time_ms = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Match__ProtoDecoder.meta_focus;
        if (dataNode.contains(interfaceC21252217zR3)) {
            match.focus = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Match__ProtoDecoder.meta_tag_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            match.tag_type = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Match__ProtoDecoder.meta_ag_match_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            match.ag_match_info = (AGMatchInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Match__ProtoDecoder.meta_match_live;
        if (dataNode.contains(interfaceC21252217zR6)) {
            match.match_live = (MatchLive) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = Match__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            match.unique_id = (String) dataNode.get(interfaceC21252217zR7);
        }
        return match;
    }
}
