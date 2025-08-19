package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C956660atR;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShopHeaderInfo__ProtoDecoder implements IProtoDecoder<ShopHeaderInfo> {
    public static final C956660atR Companion;
    public static final InterfaceC21248117ym<ShopHeaderInfo> META;
    public static final InterfaceC21252217zR meta_brand_tag;
    public static final InterfaceC21252217zR meta_heart_diamond_info;
    public static final InterfaceC21252217zR meta_icon_show_type;
    public static final InterfaceC21252217zR meta_jump_guide_info;
    public static final InterfaceC21252217zR meta_shop_header_icon_list;
    public static final InterfaceC21252217zR meta_shop_name;
    public static final InterfaceC21252217zR meta_shop_reputation;
    public static final InterfaceC21252217zR meta_store_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956660atR c956660atR = new C956660atR();
        Companion = c956660atR;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("shop_name", 1, c260390A2g, null);
        meta_shop_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("brand_tag", 2, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(285));
        meta_brand_tag = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("shop_header_icon_list", 3, new C1607280rop(new C21247617yh("webcast.api.user.ShopHeaderIcon")), AFLambdaS320S0000000_22.get$arr$(288));
        meta_shop_header_icon_list = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("shop_reputation", 4, new C21247617yh("webcast.api.user.AuthorReputation"), AFLambdaS320S0000000_22.get$arr$(289));
        meta_shop_reputation = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("store_url", 5, c260390A2g, null);
        meta_store_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("icon_show_type", 6, C260330A2a.LIZJ, null);
        meta_icon_show_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("heart_diamond_info", 7, new C21247617yh("webcast.api.user.HeartDiamondInfo"), AFLambdaS320S0000000_22.get$arr$(286));
        meta_heart_diamond_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("jump_guide_info", 8, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(287));
        meta_jump_guide_info = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk8, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk5};
        ShopHeaderInfo__ProtoDecoder$Companion$META$1 shopHeaderInfo__ProtoDecoder$Companion$META$1 = new ShopHeaderInfo__ProtoDecoder$Companion$META$1(c956660atR);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ShopHeaderInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(ShopHeaderInfo.class, c21247617yh, arrayList, shopHeaderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShopHeaderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956660atR.LIZ(flexDataNode);
    }
}
