package com.bytedance.android.livesdk.chatroom.model;

import X.C0ALN;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorJoinChannelResult__ProtoDecoder implements IProtoDecoder<AnchorJoinChannelResult> {
    public static final C0ALN Companion;
    public static final InterfaceC21248117ym<AnchorJoinChannelResult> META;
    public static final InterfaceC21252217zR meta_anchor_ui_layout;
    public static final InterfaceC21252217zR meta_layout_info;
    public static final InterfaceC21252217zR meta_rtc_live_core_data;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALN c0aln = new C0ALN();
        Companion = c0aln;
        C21247917yk c21247917yk = new C21247917yk("rtc_live_core_data", 1, new C21247617yh("webcast.api.linkmic.JoinChannelResponse.MultiAnchorLinkmicRtcLiveCoreData"), AFLambdaS301S0000000_5.get$arr$(775));
        meta_rtc_live_core_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_ui_layout", 2, C260330A2a.LIZJ, null);
        meta_anchor_ui_layout = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("layout_info", 3, new C21247617yh("webcast.data.AnchorLayoutInfo"), AFLambdaS301S0000000_5.get$arr$(774));
        meta_layout_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AnchorJoinChannelResult__ProtoDecoder$Companion$META$1 anchorJoinChannelResult__ProtoDecoder$Companion$META$1 = new AnchorJoinChannelResult__ProtoDecoder$Companion$META$1(c0aln);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.JoinChannelResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnchorJoinChannelResult.class, c21247617yh, arrayList, arrayList2, anchorJoinChannelResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorJoinChannelResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALN.LIZ(flexDataNode);
    }
}
