package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C0A2Z;
import X.C1580100r6z;
import X.C1580110r70;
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
public final class RoomChannelAssetMessage__ProtoDecoder implements IProtoDecoder<C1580100r6z> {
    public static final C1580110r70 Companion;
    public static final InterfaceC21248117ym<C1580100r6z> META;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580110r70 c1580110r70 = new C1580110r70();
        Companion = c1580110r70;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, C0A2Z.LIZJ, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(215));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomChannelAssetMessage__ProtoDecoder$Companion$META$1 roomChannelAssetMessage__ProtoDecoder$Companion$META$1 = new RoomChannelAssetMessage__ProtoDecoder$Companion$META$1(c1580110r70);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelAssetMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1580100r6z.class, c21247617yh, arrayList, roomChannelAssetMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580100r6z decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580110r70.LIZ(flexDataNode);
    }
}
