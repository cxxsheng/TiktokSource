package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ASW;
import X.C0ASX;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class LuckyBoxRushResult__ProtoDecoder implements IProtoDecoder<C0ASX> {
    public static final C0ASW Companion;
    public static final InterfaceC21248117ym<C0ASX> META;
    public static final InterfaceC21252217zR meta_box_type;
    public static final InterfaceC21252217zR meta_cash_count;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_expired;
    public static final InterfaceC21252217zR meta_gift_guide;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_name;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_succeed;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASW c0asw = new C0ASW();
        Companion = c0asw;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 7, c260390A2g, null);
        meta_text = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("expired", 2, c260360A2d, null);
        meta_expired = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_guide", 15, new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.GiftGuide"), AFLambdaS301S0000000_5.get$arr$(842));
        meta_gift_guide = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("succeed", 1, c260360A2d, null);
        meta_succeed = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("cash_count", 11, c0a2z, null);
        meta_cash_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gift_name", 12, c260390A2g, null);
        meta_gift_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gift_id", 10, c0a2z, null);
        meta_gift_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("diamond_count", 3, c0a2z, null);
        meta_diamond_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("image", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(843));
        meta_image = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("box_type", 5, C260330A2a.LIZJ, null);
        meta_box_type = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk2, c21247917yk10, c21247917yk5, c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk8};
        LuckyBoxRushResult__ProtoDecoder$Companion$META$1 luckyBoxRushResult__ProtoDecoder$Companion$META$1 = new LuckyBoxRushResult__ProtoDecoder$Companion$META$1(c0asw);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C0ASX.class, c21247617yh, arrayList, luckyBoxRushResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASX decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASW.LIZ(flexDataNode);
    }
}
