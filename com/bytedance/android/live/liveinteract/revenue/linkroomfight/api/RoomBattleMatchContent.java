package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560009tr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleMatchContent extends FlexModelBase<IRoomBattleMatchContent> implements IRoomBattleMatchContent, InterfaceC2508409lX, C07WH {
    public static final C2560009tr Companion = new Object() { // from class: X.09tr
    };
    public static final InterfaceC21248117ym<RoomBattleMatchContent> META;
    public static final InterfaceC21252217zR meta_matching_content;
    public static final InterfaceC21252217zR meta_reservation_content;

    @SerializedName("matching_content")
    public RoomBattleRandomMatchMatchingContent matchingContent;
    public NullableCachedModelProperty<RoomBattleRandomMatchMatchingContent> matchingContentDelegate;

    @SerializedName("reservation_content")
    public RoomBattleRandomMatchReservationContent reservationContent;
    public NullableCachedModelProperty<RoomBattleRandomMatchReservationContent> reservationContentDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchContent
    public RoomBattleRandomMatchMatchingContent getMatchingContent() {
        return this.matchingContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchContent
    public RoomBattleRandomMatchReservationContent getReservationContent() {
        return this.reservationContentDelegate.getValue();
    }

    public void setMatchingContent(RoomBattleRandomMatchMatchingContent roomBattleRandomMatchMatchingContent) {
        this.matchingContentDelegate.setValue(roomBattleRandomMatchMatchingContent);
    }

    public void setReservationContent(RoomBattleRandomMatchReservationContent roomBattleRandomMatchReservationContent) {
        this.reservationContentDelegate.setValue(roomBattleRandomMatchReservationContent);
    }

    public RoomBattleMatchContent() {
        super(IRoomBattleMatchContent.class);
        this.reservationContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_reservation_content, null);
        this.matchingContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_matching_content, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tr] */
    static {
        C21247917yk c21247917yk = new C21247917yk("reservation_content", 2, new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchReservationContent"), AFLambdaS301S0000000_5.get$arr$(648));
        meta_reservation_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("matching_content", 3, new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchMatchingContent"), AFLambdaS301S0000000_5.get$arr$(647));
        meta_matching_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMatchContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RoomBattleMatchContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMatchContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.reservationContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_reservation_content, null);
        this.matchingContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_matching_content, null);
        getDataNode().initWith(reader, META);
    }
}
