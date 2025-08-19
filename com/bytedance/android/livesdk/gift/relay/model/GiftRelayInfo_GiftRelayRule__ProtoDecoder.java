package com.bytedance.android.livesdk.gift.relay.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C267130ASe;
import X.C267140ASf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftRelayInfo_GiftRelayRule__ProtoDecoder implements IProtoDecoder<C267140ASf> {
    public static final C267130ASe Companion;
    public static final InterfaceC21248117ym<C267140ASf> META;
    public static final InterfaceC21252217zR meta_desc_icon;
    public static final InterfaceC21252217zR meta_gap_desc;
    public static final InterfaceC21252217zR meta_gift_label_icon;
    public static final InterfaceC21252217zR meta_group;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_image;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267130ASe c267130ASe = new C267130ASe();
        Companion = c267130ASe;
        C21247917yk c21247917yk = new C21247917yk("desc_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1062));
        meta_desc_icon = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("group", 5, c0a2z, null);
        meta_group = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1064));
        meta_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_label_icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1063));
        meta_gift_label_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gap_desc", 3, C260390A2g.LIZJ, null);
        meta_gap_desc = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk2};
        GiftRelayInfo_GiftRelayRule__ProtoDecoder$Companion$META$1 giftRelayInfo_GiftRelayRule__ProtoDecoder$Companion$META$1 = new GiftRelayInfo_GiftRelayRule__ProtoDecoder$Companion$META$1(c267130ASe);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.FreeCellRuleItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C267140ASf.class, c21247617yh, arrayList, giftRelayInfo_GiftRelayRule__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C267140ASf decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267130ASe.LIZ(flexDataNode);
    }
}
