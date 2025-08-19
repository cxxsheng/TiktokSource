package com.bytedance.android.live.effect.sticker.api.model;

import X.C09VN;
import X.C09VU;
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
public final class ListMultiAnchorEffectResponse__ProtoDecoder implements IProtoDecoder<C09VU> {
    public static final C09VN Companion;
    public static final InterfaceC21248117ym<C09VU> META;
    public static final InterfaceC21252217zR meta_multi_anchor_effects;
    public final long __Kcp__timeStamp = 1754645415820L;

    static {
        C09VN c09vn = new C09VN();
        Companion = c09vn;
        C21247917yk c21247917yk = new C21247917yk("multi_anchor_effects", 1, new C1607280rop(new C21247617yh("webcast.api.room.MultiAnchorEffect")), AFLambdaS301S0000000_5.get$arr$(483));
        meta_multi_anchor_effects = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ListMultiAnchorEffectResponse__ProtoDecoder$Companion$META$1 listMultiAnchorEffectResponse__ProtoDecoder$Companion$META$1 = new ListMultiAnchorEffectResponse__ProtoDecoder$Companion$META$1(c09vn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ListMultiAnchorEffectResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C09VU.class, c21247617yh, arrayList, listMultiAnchorEffectResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09VU decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VN.LIZ(flexDataNode);
    }
}
