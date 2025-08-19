package com.bytedance.android.live.anchorlink.network.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C262190A9e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiChannelData__ProtoDecoder implements IProtoDecoder<MultiChannelData> {
    public static final C262190A9e Companion;
    public static final InterfaceC21248117ym<MultiChannelData> META;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C262190A9e c262190A9e = new C262190A9e();
        Companion = c262190A9e;
        C21247917yk c21247917yk = new C21247917yk("multi_channel_info", 1, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(161));
        meta_multi_channel_info = c21247917yk;
        MultiChannelData__ProtoDecoder$Companion$META$1 multiChannelData__ProtoDecoder$Companion$META$1 = new MultiChannelData__ProtoDecoder$Companion$META$1(c262190A9e);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.GetCrossRoomRTCInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(MultiChannelData.class, c21247617yh, arrayList, arrayList2, multiChannelData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiChannelData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262190A9e.LIZ(flexDataNode);
    }
}
