package com.bytedance.android.ec.adapter.api.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260190A1m;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UpdatedCartInfo__ProtoDecoder implements IProtoDecoder<UpdatedCartInfo> {
    public static final C260190A1m Companion;
    public static final InterfaceC21248117ym<UpdatedCartInfo> META;
    public static final InterfaceC21252217zR meta_global_custom_icons;
    public static final InterfaceC21252217zR meta_horizontal;
    public static final InterfaceC21252217zR meta_vertical;
    public final long __Kcp__timeStamp = 1754307777814L;

    static {
        C260190A1m c260190A1m = new C260190A1m();
        Companion = c260190A1m;
        C21247917yk c21247917yk = new C21247917yk("vertical", 1, new C21247617yh("webcast.data.CartVertical"), AFLambdaS301S0000000_5.get$arr$(3));
        meta_vertical = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("horizontal", 2, new C21247617yh("webcast.data.CartHorizontal"), AFLambdaS301S0000000_5.get$arr$(2));
        meta_horizontal = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("global_custom_icons", 3, new C21247617yh("webcast.data.GlobalCustomIcons"), AFLambdaS301S0000000_5.get$arr$(1));
        meta_global_custom_icons = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        UpdatedCartInfo__ProtoDecoder$Companion$META$1 updatedCartInfo__ProtoDecoder$Companion$META$1 = new UpdatedCartInfo__ProtoDecoder$Companion$META$1(c260190A1m);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UpdatedCartInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(UpdatedCartInfo.class, c21247617yh, arrayList, updatedCartInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UpdatedCartInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260190A1m.LIZ(flexDataNode);
    }
}
