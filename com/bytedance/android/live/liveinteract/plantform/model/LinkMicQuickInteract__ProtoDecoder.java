package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C0AD6;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public final class LinkMicQuickInteract__ProtoDecoder implements IProtoDecoder<LinkMicQuickInteract> {
    public static final C0AD6 Companion;
    public static final InterfaceC21248117ym<LinkMicQuickInteract> META;
    public static final InterfaceC21252217zR meta_interact_type;
    public static final InterfaceC21252217zR meta_receive_gift_user_id;
    public static final InterfaceC21252217zR meta_receive_gift_user_open_id;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_send_gift_user;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_thanks_carousel_duration;
    public static final InterfaceC21252217zR meta_thanks_content;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AD6 c0ad6 = new C0AD6();
        Companion = c0ad6;
        C21247917yk c21247917yk = new C21247917yk("text", 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(618));
        meta_text = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("thanks_carousel_duration", 2, c0a2z, null);
        meta_thanks_carousel_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("send_gift_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(617));
        meta_send_gift_user = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("receive_gift_user_open_id", 5000, c260390A2g, null);
        meta_receive_gift_user_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("schema", 7, c260390A2g, null);
        meta_schema = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("receive_gift_user_id", 4, c0a2z, null);
        meta_receive_gift_user_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("interact_type", 5, C260330A2a.LIZJ, null);
        meta_interact_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("thanks_content", 3, c260390A2g, null);
        meta_thanks_content = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk2};
        LinkMicQuickInteract__ProtoDecoder$Companion$META$1 linkMicQuickInteract__ProtoDecoder$Companion$META$1 = new LinkMicQuickInteract__ProtoDecoder$Companion$META$1(c0ad6);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicQuickInteract");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkMicQuickInteract.class, c21247617yh, arrayList, arrayList2, linkMicQuickInteract__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicQuickInteract decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AD6.LIZ(flexDataNode);
    }
}
