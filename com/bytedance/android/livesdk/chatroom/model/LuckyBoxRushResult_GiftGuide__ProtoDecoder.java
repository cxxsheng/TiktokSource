package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ASY;
import X.C0ASZ;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LuckyBoxRushResult_GiftGuide__ProtoDecoder implements IProtoDecoder<C0ASZ> {
    public static final C0ASY Companion;
    public static final InterfaceC21248117ym<C0ASZ> META;
    public static final InterfaceC21252217zR meta_coin_animation;
    public static final InterfaceC21252217zR meta_gift_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_image;
    public static final InterfaceC21252217zR meta_gift_name;
    public static final InterfaceC21252217zR meta_prop_def_id;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASY c0asy = new C0ASY();
        Companion = c0asy;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("prop_def_id", 6, c0a2z, null);
        meta_prop_def_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_count", 2, c0a2z, null);
        meta_gift_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_id", 1, c0a2z, null);
        meta_gift_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(841));
        meta_gift_image = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("coin_animation", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(840));
        meta_coin_animation = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gift_name", 4, C260390A2g.LIZJ, null);
        meta_gift_name = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2};
        LuckyBoxRushResult_GiftGuide__ProtoDecoder$Companion$META$1 luckyBoxRushResult_GiftGuide__ProtoDecoder$Companion$META$1 = new LuckyBoxRushResult_GiftGuide__ProtoDecoder$Companion$META$1(c0asy);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushLuckyBoxResponse.GiftGuide");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0ASZ.class, c21247617yh, arrayList, luckyBoxRushResult_GiftGuide__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASZ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASY.LIZ(flexDataNode);
    }
}
