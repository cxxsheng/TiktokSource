package com.bytedance.android.live.base.model;

import X.C0AG0;
import X.C0AG1;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CateCell__ProtoDecoder implements IProtoDecoder<C0AG1> {
    public static final C0AG0 Companion;
    public static final InterfaceC21248117ym<C0AG1> META;
    public static final InterfaceC21252217zR meta_category;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG0 c0ag0 = new C0AG0();
        Companion = c0ag0;
        C21247917yk c21247917yk = new C21247917yk("category", 1, new C1607280rop(new C21247617yh("webcast.api.feed.Category")), AFLambdaS301S0000000_5.get$arr$(163));
        meta_category = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        CateCell__ProtoDecoder$Companion$META$1 cateCell__ProtoDecoder$Companion$META$1 = new CateCell__ProtoDecoder$Companion$META$1(c0ag0);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.CateCell");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AG1.class, c21247617yh, arrayList, cateCell__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AG1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG0.LIZ(flexDataNode);
    }
}
