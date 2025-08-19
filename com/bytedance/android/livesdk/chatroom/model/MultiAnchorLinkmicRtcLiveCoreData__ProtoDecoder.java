package com.bytedance.android.livesdk.chatroom.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265100AKj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder implements IProtoDecoder<MultiAnchorLinkmicRtcLiveCoreData> {
    public static final C265100AKj Companion;
    public static final InterfaceC21248117ym<MultiAnchorLinkmicRtcLiveCoreData> META;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265100AKj c265100AKj = new C265100AKj();
        Companion = c265100AKj;
        C21247917yk c21247917yk = new C21247917yk("multi_rtc_info", 1, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(845));
        meta_multi_rtc_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("multi_live_core_info", 2, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(844));
        meta_multi_live_core_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder$Companion$META$1 multiAnchorLinkmicRtcLiveCoreData__ProtoDecoder$Companion$META$1 = new MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder$Companion$META$1(c265100AKj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.JoinChannelResponse.MultiAnchorLinkmicRtcLiveCoreData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MultiAnchorLinkmicRtcLiveCoreData.class, c21247617yh, arrayList, arrayList2, multiAnchorLinkmicRtcLiveCoreData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiAnchorLinkmicRtcLiveCoreData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265100AKj.LIZ(flexDataNode);
    }
}
