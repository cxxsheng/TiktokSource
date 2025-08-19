package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579160r5T;
import X.C1579810r6W;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelSecretCreateMessage__ProtoDecoder implements IProtoDecoder<C1579160r5T> {
    public static final C1579810r6W Companion;
    public static final InterfaceC21248117ym<C1579160r5T> META;
    public static final InterfaceC21252217zR meta_channel_info;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579810r6W c1579810r6W = new C1579810r6W();
        Companion = c1579810r6W;
        C21247917yk c21247917yk = new C21247917yk("channel_info", 2, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS330S0000000_32.get$arr$(224));
        meta_channel_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(225));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomChannelSecretCreateMessage__ProtoDecoder$Companion$META$1 roomChannelSecretCreateMessage__ProtoDecoder$Companion$META$1 = new RoomChannelSecretCreateMessage__ProtoDecoder$Companion$META$1(c1579810r6W);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomSecretCreateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1579160r5T.class, c21247617yh, arrayList, roomChannelSecretCreateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579160r5T decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579810r6W.LIZ(flexDataNode);
    }
}
