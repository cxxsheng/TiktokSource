package com.bytedance.android.livesdk.gameguess.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2516709ms;
import X.C2516809mt;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IsGameRoomByMergeTagResult__ProtoDecoder implements IProtoDecoder<C2516809mt> {
    public static final C2516709ms Companion;
    public static final InterfaceC21248117ym<C2516809mt> META;
    public static final InterfaceC21252217zR meta_has_processing_quiz;
    public static final InterfaceC21252217zR meta_is_game_room;
    public final long __Kcp__timeStamp = 1754645484829L;

    static {
        C2516709ms c2516709ms = new C2516709ms();
        Companion = c2516709ms;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("has_processing_quiz", 2, c260360A2d, null);
        meta_has_processing_quiz = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_game_room", 1, c260360A2d, null);
        meta_is_game_room = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        IsGameRoomByMergeTagResult__ProtoDecoder$Companion$META$1 isGameRoomByMergeTagResult__ProtoDecoder$Companion$META$1 = new IsGameRoomByMergeTagResult__ProtoDecoder$Companion$META$1(c2516709ms);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.quiz.GameRoomResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2516809mt.class, c21247617yh, arrayList, isGameRoomByMergeTagResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2516809mt decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2516709ms.LIZ(flexDataNode);
    }
}
