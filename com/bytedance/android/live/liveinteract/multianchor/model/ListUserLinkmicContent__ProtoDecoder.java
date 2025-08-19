package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265890ANk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListUserLinkmicContent__ProtoDecoder implements IProtoDecoder<ListUserLinkmicContent> {
    public static final C265890ANk Companion;
    public static final InterfaceC21248117ym<ListUserLinkmicContent> META;
    public static final InterfaceC21252217zR meta_anchor_auth_role;
    public static final InterfaceC21252217zR meta_anchor_linkmic_id_info;
    public static final InterfaceC21252217zR meta_game_name;
    public static final InterfaceC21252217zR meta_pk_user_role;
    public static final InterfaceC21252217zR meta_resource_id;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_anchor_linkmic_id_info$_anonymous_() {
        AnchorLinkMicIdInfo__ProtoDecoder.Companion.getClass();
        return AnchorLinkMicIdInfo__ProtoDecoder.META;
    }

    static {
        C265890ANk c265890ANk = new C265890ANk();
        Companion = c265890ANk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pk_user_role", 3, c260330A2a, null);
        meta_pk_user_role = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("resource_id", 1, C0A2Z.LIZJ, null);
        meta_resource_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_name", 4, C260390A2g.LIZJ, null);
        meta_game_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_linkmic_id_info", 7, new C21247617yh("webcast.data.AnchorLinkmicIDInfo"), new AObjectS15S0000000_5(25));
        meta_anchor_linkmic_id_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_auth_role", 8, c260330A2a, null);
        meta_anchor_auth_role = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5};
        ListUserLinkmicContent__ProtoDecoder$Companion$META$1 listUserLinkmicContent__ProtoDecoder$Companion$META$1 = new ListUserLinkmicContent__ProtoDecoder$Companion$META$1(c265890ANk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserLinkmicContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(ListUserLinkmicContent.class, c21247617yh, arrayList, arrayList2, listUserLinkmicContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListUserLinkmicContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265890ANk.LIZ(flexDataNode);
    }
}
