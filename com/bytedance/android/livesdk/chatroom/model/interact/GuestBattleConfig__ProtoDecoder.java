package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0APF;
import X.C1607280rop;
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
public final class GuestBattleConfig__ProtoDecoder implements IProtoDecoder<GuestBattleConfig> {
    public static final C0APF Companion;
    public static final InterfaceC21248117ym<GuestBattleConfig> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_duration_list;
    public static final InterfaceC21252217zR meta_recommend_score_type;
    public static final InterfaceC21252217zR meta_score_list;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0APF c0apf = new C0APF();
        Companion = c0apf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("recommend_score_type", 4, c0a2z, null);
        meta_recommend_score_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score_list", 3, new C1607280rop(new C21247617yh("webcast.data.GuestBattleScoreInfo")), AFLambdaS301S0000000_5.get$arr$(894));
        meta_score_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dress_id", 2, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration_list", 1, new C1607280rop(c0a2z), null);
        meta_duration_list = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        GuestBattleConfig__ProtoDecoder$Companion$META$1 guestBattleConfig__ProtoDecoder$Companion$META$1 = new GuestBattleConfig__ProtoDecoder$Companion$META$1(c0apf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetGuestBattleConfResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GuestBattleConfig.class, c21247617yh, arrayList, arrayList2, guestBattleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APF.LIZ(flexDataNode);
    }
}
