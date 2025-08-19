package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0ARA;
import X.C0ARB;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRivalInviteButton__ProtoDecoder implements IProtoDecoder<C0ARB> {
    public static final C0ARA Companion;
    public static final InterfaceC21248117ym<C0ARB> META;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_forbidden;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARA c0ara = new C0ARA();
        Companion = c0ara;
        C21247917yk c21247917yk = new C21247917yk("forbidden", 2, C260360A2d.LIZJ, null);
        meta_forbidden = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 3, C0A2Z.LIZJ, null);
        meta_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_DESC, 1, C260390A2g.LIZJ, null);
        meta_description = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        BattleRivalInviteButton__ProtoDecoder$Companion$META$1 battleRivalInviteButton__ProtoDecoder$Companion$META$1 = new BattleRivalInviteButton__ProtoDecoder$Companion$META$1(c0ara);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleRival.InviteButton");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ARB.class, c21247617yh, arrayList, battleRivalInviteButton__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARA.LIZ(flexDataNode);
    }
}
