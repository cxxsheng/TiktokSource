package com.bytedance.android.livesdk.chatroom.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261310A5u;
import X.C261320A5v;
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
public final class RoomModeItem__ProtoDecoder implements IProtoDecoder<C261320A5v> {
    public static final C261310A5u Companion;
    public static final InterfaceC21248117ym<C261320A5v> META;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_interact_type;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540347605L;

    static {
        C261310A5u c261310A5u = new C261310A5u();
        Companion = c261310A5u;
        C21247917yk c21247917yk = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(851));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interact_type", 1, C260330A2a.LIZJ, null);
        meta_interact_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("desc", 3, c260390A2g, null);
        meta_desc = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
        RoomModeItem__ProtoDecoder$Companion$META$1 roomModeItem__ProtoDecoder$Companion$META$1 = new RoomModeItem__ProtoDecoder$Companion$META$1(c261310A5u);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.RoomModeItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C261320A5v.class, c21247617yh, arrayList, roomModeItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C261320A5v decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261310A5u.LIZ(flexDataNode);
    }
}
