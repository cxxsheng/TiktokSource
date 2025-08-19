package com.bytedance.android.livesdk.interactivity.comment.share.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2581309xI;
import X.C2581409xJ;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ItemShareListResponseData_ShareData__ProtoDecoder implements IProtoDecoder<C2581409xJ> {
    public static final C2581309xI Companion;
    public static final InterfaceC21248117ym<C2581409xJ> META;
    public static final InterfaceC21252217zR meta_item_list;
    public static final InterfaceC21252217zR meta_item_type;
    public final long __Kcp__timeStamp = 1754645393543L;

    static {
        C2581309xI c2581309xI = new C2581309xI();
        Companion = c2581309xI;
        C21247917yk c21247917yk = new C21247917yk("item_list", 2, new C1607280rop(new C21247617yh("webcast.api.interaction.ItemShareListResponse.ItemInfo")), AFLambdaS301S0000000_5.get$arr$(1107));
        meta_item_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_type", 1, C260390A2g.LIZJ, null);
        meta_item_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ItemShareListResponseData_ShareData__ProtoDecoder$Companion$META$1 itemShareListResponseData_ShareData__ProtoDecoder$Companion$META$1 = new ItemShareListResponseData_ShareData__ProtoDecoder$Companion$META$1(c2581309xI);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.ItemShareListResponse.ShareData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2581409xJ.class, c21247617yh, arrayList, itemShareListResponseData_ShareData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2581409xJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2581309xI.LIZ(flexDataNode);
    }
}
