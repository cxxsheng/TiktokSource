package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0AM7;
import X.C21247617yh;
import X.C21247817yj;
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
public final class LinkedUserInfo__ProtoDecoder implements IProtoDecoder<LinkedUserInfo> {
    public static final C0AM7 Companion;
    public static final InterfaceC21248117ym<LinkedUserInfo> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM7 c0am7 = new C0AM7();
        Companion = c0am7;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 2, c260390A2g, null);
        meta_nick_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(737));
        meta_avatar_thumb = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        LinkedUserInfo__ProtoDecoder$Companion$META$1 linkedUserInfo__ProtoDecoder$Companion$META$1 = new LinkedUserInfo__ProtoDecoder$Companion$META$1(c0am7);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RivalExtraInfo.LinkerInfo.UserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkedUserInfo.class, c21247617yh, arrayList, arrayList2, linkedUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkedUserInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM7.LIZ(flexDataNode);
    }
}
