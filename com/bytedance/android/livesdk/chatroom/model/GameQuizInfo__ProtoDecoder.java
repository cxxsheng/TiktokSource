package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2476109gK;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameQuizInfo__ProtoDecoder implements IProtoDecoder<GameQuizInfo> {
    public static final C2476109gK Companion;
    public static final InterfaceC21248117ym<GameQuizInfo> META;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2476109gK c2476109gK = new C2476109gK();
        Companion = c2476109gK;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c0a2z, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, c0a2z, null);
        meta_status = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        GameQuizInfo__ProtoDecoder$Companion$META$1 gameQuizInfo__ProtoDecoder$Companion$META$1 = new GameQuizInfo__ProtoDecoder$Companion$META$1(c2476109gK);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GamblingStatusChangedMessage.GameQuizInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(GameQuizInfo.class, c21247617yh, arrayList, gameQuizInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GameQuizInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2476109gK.LIZ(flexDataNode);
    }
}
