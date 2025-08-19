package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265360ALj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder implements IProtoDecoder<GuestBattleInfo.GuestBattleGradeItem> {
    public static final C265360ALj Companion;
    public static final InterfaceC21248117ym<GuestBattleInfo.GuestBattleGradeItem> META;
    public static final InterfaceC21252217zR meta_is_full_level;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_level_str;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_score_str;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265360ALj c265360ALj = new C265360ALj();
        Companion = c265360ALj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("level", 1, c0a2z, null);
        meta_level = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("level_str", 2, c260390A2g, null);
        meta_level_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score", 3, c0a2z, null);
        meta_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score_str", 4, c260390A2g, null);
        meta_score_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_full_level", 5, C260360A2d.LIZJ, null);
        meta_is_full_level = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4};
        GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder$Companion$META$1 guestBattleInfo_GuestBattleGradeItem__ProtoDecoder$Companion$META$1 = new GuestBattleInfo_GuestBattleGradeItem__ProtoDecoder$Companion$META$1(c265360ALj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleGradeItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GuestBattleInfo.GuestBattleGradeItem.class, c21247617yh, arrayList, arrayList2, guestBattleInfo_GuestBattleGradeItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfo.GuestBattleGradeItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265360ALj.LIZ(flexDataNode);
    }
}
