package com.bytedance.android.live.base.model.gift;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266230AOs;
import X.C266240AOt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ExhibitionGiftStruct__ProtoDecoder implements IProtoDecoder<C266240AOt> {
    public static final C266230AOs Companion;
    public static final InterfaceC21248117ym<C266240AOt> META;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_unlighted_image;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266230AOs c266230AOs = new C266230AOs();
        Companion = c266230AOs;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(224));
        meta_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diamond_count", 4, C260330A2a.LIZJ, null);
        meta_diamond_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("unlighted_image", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(225));
        meta_unlighted_image = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk4};
        ExhibitionGiftStruct__ProtoDecoder$Companion$META$1 exhibitionGiftStruct__ProtoDecoder$Companion$META$1 = new ExhibitionGiftStruct__ProtoDecoder$Companion$META$1(c266230AOs);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExhibitionGiftStruct");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C266240AOt.class, c21247617yh, arrayList, exhibitionGiftStruct__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266240AOt decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266230AOs.LIZ(flexDataNode);
    }
}
