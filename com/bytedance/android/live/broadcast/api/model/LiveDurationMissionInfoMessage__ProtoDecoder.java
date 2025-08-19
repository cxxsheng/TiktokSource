package com.bytedance.android.live.broadcast.api.model;

import X.C1463700o5F;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveDurationMissionInfoMessage__ProtoDecoder implements IProtoDecoder<LiveDurationMissionInfoMessage> {
    public static final C1463700o5F Companion;
    public static final InterfaceC21248117ym<LiveDurationMissionInfoMessage> META;
    public static final InterfaceC21252217zR meta_live_duration_mission_diamond;
    public static final InterfaceC21252217zR meta_live_duration_mission_value;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463700o5F c1463700o5F = new C1463700o5F();
        Companion = c1463700o5F;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_duration_mission_value", 1, c260330A2a, null);
        meta_live_duration_mission_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_duration_mission_diamond", 2, c260330A2a, null);
        meta_live_duration_mission_diamond = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LiveDurationMissionInfoMessage__ProtoDecoder$Companion$META$1 liveDurationMissionInfoMessage__ProtoDecoder$Companion$META$1 = new LiveDurationMissionInfoMessage__ProtoDecoder$Companion$META$1(c1463700o5F);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RoomEndingCounteractInfoResponse.LiveDurationMissionInfoMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LiveDurationMissionInfoMessage.class, c21247617yh, arrayList, liveDurationMissionInfoMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveDurationMissionInfoMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463700o5F.LIZ(flexDataNode);
    }
}
