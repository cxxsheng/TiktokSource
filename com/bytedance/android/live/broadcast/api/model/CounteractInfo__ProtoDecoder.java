package com.bytedance.android.live.broadcast.api.model;

import X.C1463690o5E;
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
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CounteractInfo__ProtoDecoder implements IProtoDecoder<CounteractInfo> {
    public static final C1463690o5E Companion;
    public static final InterfaceC21248117ym<CounteractInfo> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_live_duration_mission_info;
    public static final InterfaceC21252217zR meta_popup_strategy;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463690o5E c1463690o5E = new C1463690o5E();
        Companion = c1463690o5E;
        C21247917yk c21247917yk = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(73));
        meta_display_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_duration_mission_info", 3, new C21247617yh("webcast.api.room.RoomEndingCounteractInfoResponse.LiveDurationMissionInfoMessage"), AFLambdaS328S0000000_30.get$arr$(29));
        meta_live_duration_mission_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("popup_strategy", 2, C260390A2g.LIZJ, null);
        meta_popup_strategy = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        CounteractInfo__ProtoDecoder$Companion$META$1 counteractInfo__ProtoDecoder$Companion$META$1 = new CounteractInfo__ProtoDecoder$Companion$META$1(c1463690o5E);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RoomEndingCounteractInfoResponse.CounteractInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(CounteractInfo.class, c21247617yh, arrayList, counteractInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CounteractInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463690o5E.LIZ(flexDataNode);
    }
}
