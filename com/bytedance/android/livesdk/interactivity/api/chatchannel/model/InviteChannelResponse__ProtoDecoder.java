package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C0A2Z;
import X.C1580060r6v;
import X.C1580070r6w;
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
public final class InviteChannelResponse__ProtoDecoder implements IProtoDecoder<C1580070r6w> {
    public static final C1580060r6v Companion;
    public static final InterfaceC21248117ym<C1580070r6w> META;
    public static final InterfaceC21252217zR meta_invite_id;
    public static final InterfaceC21252217zR meta_room_type;
    public static final InterfaceC21252217zR meta_share_text;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580060r6v c1580060r6v = new C1580060r6v();
        Companion = c1580060r6v;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_type", 3, c0a2z, null);
        meta_room_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("share_text", 2, C260390A2g.LIZJ, null);
        meta_share_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_id", 1, c0a2z, null);
        meta_invite_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        InviteChannelResponse__ProtoDecoder$Companion$META$1 inviteChannelResponse__ProtoDecoder$Companion$META$1 = new InviteChannelResponse__ProtoDecoder$Companion$META$1(c1580060r6v);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.ChannelInviteResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1580070r6w.class, c21247617yh, arrayList, inviteChannelResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580070r6w decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580060r6v.LIZ(flexDataNode);
    }
}
