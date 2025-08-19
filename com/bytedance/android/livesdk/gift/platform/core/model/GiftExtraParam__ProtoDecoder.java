package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1607300ror;
import X.C1643810slk;
import X.C1644510sms;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftExtraParam__ProtoDecoder implements IProtoDecoder<C1643810slk> {
    public static final C1644510sms Companion;
    public static final InterfaceC21248117ym<C1643810slk> META;
    public static final InterfaceC21252217zR meta_predict_dict;
    public final long __Kcp__timeStamp = 1754540382548L;

    static {
        C1644510sms c1644510sms = new C1644510sms();
        Companion = c1644510sms;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("predict_dict", 1, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_predict_dict = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GiftExtraParam__ProtoDecoder$Companion$META$1 giftExtraParam__ProtoDecoder$Companion$META$1 = new GiftExtraParam__ProtoDecoder$Companion$META$1(c1644510sms);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExtraParams");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1643810slk.class, c21247617yh, arrayList, giftExtraParam__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1643810slk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1644510sms.LIZ(flexDataNode);
    }
}
