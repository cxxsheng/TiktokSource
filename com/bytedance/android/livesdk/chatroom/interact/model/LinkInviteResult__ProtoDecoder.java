package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0AOQ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkInviteResult__ProtoDecoder implements IProtoDecoder<LinkInviteResult> {
    public static final C0AOQ Companion;
    public static final InterfaceC21248117ym<LinkInviteResult> META;
    public static final InterfaceC21252217zR meta_can_not_pass_anchor_ids;
    public static final InterfaceC21252217zR meta_can_not_pass_anchor_open_ids;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_invitee_with_audience;
    public static final InterfaceC21252217zR meta_scene;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AOQ c0aoq = new C0AOQ();
        Companion = c0aoq;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("can_not_pass_anchor_ids", 20, new C1607280rop(c0a2z), null);
        meta_can_not_pass_anchor_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("can_not_pass_anchor_open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null);
        meta_can_not_pass_anchor_open_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("channel_id", 1, c0a2z, null);
        meta_channel_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 4, c0a2z, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invitee_with_audience", 18, C260360A2d.LIZJ, null);
        meta_invitee_with_audience = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk4};
        LinkInviteResult__ProtoDecoder$Companion$META$1 linkInviteResult__ProtoDecoder$Companion$META$1 = new LinkInviteResult__ProtoDecoder$Companion$META$1(c0aoq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.InviteResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkInviteResult.class, c21247617yh, arrayList, arrayList2, linkInviteResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkInviteResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOQ.LIZ(flexDataNode);
    }
}
