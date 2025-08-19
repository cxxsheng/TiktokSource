package com.bytedance.android.ec.adapter.api.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260200A1n;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder implements IProtoDecoder<UpdatedCartInfo.RoomCartStateHorizontal> {
    public static final C260200A1n Companion;
    public static final InterfaceC21248117ym<UpdatedCartInfo.RoomCartStateHorizontal> META;
    public static final InterfaceC21252217zR meta_allow_show_cart;
    public final long __Kcp__timeStamp = 1754307777814L;

    static {
        C260200A1n c260200A1n = new C260200A1n();
        Companion = c260200A1n;
        C21247917yk c21247917yk = new C21247917yk("allow_show_cart", 1, C260360A2d.LIZJ, null);
        meta_allow_show_cart = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1 updatedCartInfo_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1 = new UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1(c260200A1n);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CartHorizontal");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(UpdatedCartInfo.RoomCartStateHorizontal.class, c21247617yh, arrayList, updatedCartInfo_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdatedCartInfo.RoomCartStateHorizontal decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260200A1n.LIZ(flexDataNode);
    }
}
