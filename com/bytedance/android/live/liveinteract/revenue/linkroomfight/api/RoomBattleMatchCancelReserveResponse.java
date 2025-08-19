package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C2559909tq;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchCancelReserveResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleMatchCancelReserveResponse extends FlexModelBase<IRoomBattleMatchCancelReserveResponse> implements IRoomBattleMatchCancelReserveResponse, InterfaceC2508409lX, C07WH {
    public static final C2559909tq Companion = new Object() { // from class: X.09tq
    };
    public static final InterfaceC21248117ym<RoomBattleMatchCancelReserveResponse> META = new C21247817yj(RoomBattleMatchCancelReserveResponse.class, new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchCancelReserveResponse.ResponseData"), new ArrayList(), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMatchCancelReserveResponse.class)));

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMatchCancelReserveResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public RoomBattleMatchCancelReserveResponse() {
        super(IRoomBattleMatchCancelReserveResponse.class);
    }
}
