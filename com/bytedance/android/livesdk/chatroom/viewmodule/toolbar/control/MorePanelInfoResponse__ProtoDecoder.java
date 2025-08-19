package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2516909mu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MorePanelInfoResponse__ProtoDecoder implements IProtoDecoder<MorePanelInfoResponse> {
    public static final C2516909mu Companion;
    public static final InterfaceC21248117ym<MorePanelInfoResponse> META;
    public static final InterfaceC21252217zR meta_data;
    public final long __Kcp__timeStamp = 1754645484829L;

    static {
        C2516909mu c2516909mu = new C2516909mu();
        Companion = c2516909mu;
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C21247617yh("webcast.api.room.MorePanelInfoData"), AFLambdaS301S0000000_5.get$arr$(998));
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MorePanelInfoResponse__ProtoDecoder$Companion$META$1 morePanelInfoResponse__ProtoDecoder$Companion$META$1 = new MorePanelInfoResponse__ProtoDecoder$Companion$META$1(c2516909mu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.MorePanelInfoResponse");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(MorePanelInfoResponse.class, c21247617yh, arrayList, morePanelInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MorePanelInfoResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2516909mu.LIZ(flexDataNode);
    }
}
