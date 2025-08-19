package com.bytedance.android.ec.adapter.api.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260220A1p;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder implements IProtoDecoder<UpdatedCartInfo.RoomCartIconsMsg> {
    public static final C260220A1p Companion;
    public static final InterfaceC21248117ym<UpdatedCartInfo.RoomCartIconsMsg> META;
    public static final InterfaceC21252217zR meta_animated_common_icon_url;
    public static final InterfaceC21252217zR meta_animated_icon_url;
    public static final InterfaceC21252217zR meta_static_icon_url;
    public final long __Kcp__timeStamp = 1754307777814L;

    static {
        C260220A1p c260220A1p = new C260220A1p();
        Companion = c260220A1p;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("static_icon_url", 1, c260390A2g, null);
        meta_static_icon_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("animated_icon_url", 2, c260390A2g, null);
        meta_animated_icon_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("animated_common_icon_url", 3, c260390A2g, null);
        meta_animated_common_icon_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder$Companion$META$1 updatedCartInfo_RoomCartIconsMsg__ProtoDecoder$Companion$META$1 = new UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder$Companion$META$1(c260220A1p);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GlobalCustomIcons");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(UpdatedCartInfo.RoomCartIconsMsg.class, c21247617yh, arrayList, updatedCartInfo_RoomCartIconsMsg__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdatedCartInfo.RoomCartIconsMsg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260220A1p.LIZ(flexDataNode);
    }
}
