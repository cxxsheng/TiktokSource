package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C265350ALi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventureCardInfo__ProtoDecoder implements IProtoDecoder<AdventureCardInfo> {
    public static final C265350ALi Companion;
    public static final InterfaceC21248117ym<AdventureCardInfo> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_card_id;
    public static final InterfaceC21252217zR meta_card_unique_id;
    public static final InterfaceC21252217zR meta_card_unique_id_str;
    public static final InterfaceC21252217zR meta_from_stage_id;
    public static final InterfaceC21252217zR meta_pair_id;
    public static final InterfaceC21252217zR meta_paired_user_nickname_color;
    public static final InterfaceC21252217zR meta_timestamp;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265350ALi c265350ALi = new C265350ALi();
        Companion = c265350ALi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_id", 1, c0a2z, null);
        meta_card_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("card_unique_id", 8, c0a2z, null);
        meta_card_unique_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("card_unique_id_str", 11, c260390A2g, null);
        meta_card_unique_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("from_stage_id", 2, c0a2z, null);
        meta_from_stage_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(857));
        meta_background = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pair_id", 5, c0a2z, null);
        meta_pair_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 7, new C21247617yh("webcast.data.AdventurFont"), AFLambdaS301S0000000_5.get$arr$(859));
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("timestamp", 9, new C21247617yh("webcast.data.AdventurFont"), AFLambdaS301S0000000_5.get$arr$(858));
        meta_timestamp = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("paired_user_nickname_color", 10, c260390A2g, null);
        meta_paired_user_nickname_color = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk8};
        AdventureCardInfo__ProtoDecoder$Companion$META$1 adventureCardInfo__ProtoDecoder$Companion$META$1 = new AdventureCardInfo__ProtoDecoder$Companion$META$1(c265350ALi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventureCardInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(AdventureCardInfo.class, c21247617yh, arrayList, arrayList2, adventureCardInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureCardInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265350ALi.LIZ(flexDataNode);
    }
}
