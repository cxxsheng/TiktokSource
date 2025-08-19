package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2558209tZ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchNoExTimeLeftContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleRandomMatchNoExTimeLeftContent extends FlexModelBase<IRoomBattleRandomMatchNoExTimeLeftContent> implements IRoomBattleRandomMatchNoExTimeLeftContent, InterfaceC2508409lX, C07WH {
    public static final C2558209tZ Companion = new Object() { // from class: X.09tZ
    };
    public static final InterfaceC21248117ym<RoomBattleRandomMatchNoExTimeLeftContent> META;
    public static final InterfaceC21252217zR meta_waiting_sec;

    @SerializedName("waiting_sec")
    public Long waitingSec;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleRandomMatchNoExTimeLeftContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchNoExTimeLeftContent
    public Long getWaitingSec() {
        return (Long) getDataNode().get(meta_waiting_sec, 0L);
    }

    public void setWaitingSec(Long l) {
        getDataNode().set(meta_waiting_sec, l);
    }

    public RoomBattleRandomMatchNoExTimeLeftContent() {
        super(IRoomBattleRandomMatchNoExTimeLeftContent.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tZ] */
    static {
        C21247917yk c21247917yk = new C21247917yk("waiting_sec", 1, C0A2Z.LIZJ, null);
        meta_waiting_sec = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleRandomMatchNoExTimeLeftContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchNoExTimeLeftContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomBattleRandomMatchNoExTimeLeftContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
