package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0AS0;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C267080ARz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRivalTab__ProtoDecoder implements IProtoDecoder<C0AS0> {
    public static final C267080ARz Companion;
    public static final InterfaceC21248117ym<C0AS0> META;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267080ARz c267080ARz = new C267080ARz();
        Companion = c267080ARz;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        BattleRivalTab__ProtoDecoder$Companion$META$1 battleRivalTab__ProtoDecoder$Companion$META$1 = new BattleRivalTab__ProtoDecoder$Companion$META$1(c267080ARz);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.Tab");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AS0.class, c21247617yh, arrayList, battleRivalTab__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AS0 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267080ARz.LIZ(flexDataNode);
    }
}
