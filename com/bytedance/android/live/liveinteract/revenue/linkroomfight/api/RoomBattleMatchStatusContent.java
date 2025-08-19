package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2558309ta;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchStatusContent;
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
public final class RoomBattleMatchStatusContent extends FlexModelBase<IRoomBattleMatchStatusContent> implements IRoomBattleMatchStatusContent, InterfaceC2508409lX, C07WH {
    public static final C2558309ta Companion = new Object() { // from class: X.09ta
    };
    public static final InterfaceC21248117ym<RoomBattleMatchStatusContent> META;
    public static final InterfaceC21252217zR meta_no_expected_time_left_content;

    @SerializedName("no_expected_time_left_content")
    public RoomBattleRandomMatchNoExTimeLeftContent noExpectedTimeLeftContent;
    public NullableCachedModelProperty<RoomBattleRandomMatchNoExTimeLeftContent> noExpectedTimeLeftContentDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleMatchStatusContent
    public RoomBattleRandomMatchNoExTimeLeftContent getNoExpectedTimeLeftContent() {
        return this.noExpectedTimeLeftContentDelegate.getValue();
    }

    public void setNoExpectedTimeLeftContent(RoomBattleRandomMatchNoExTimeLeftContent roomBattleRandomMatchNoExTimeLeftContent) {
        this.noExpectedTimeLeftContentDelegate.setValue(roomBattleRandomMatchNoExTimeLeftContent);
    }

    public RoomBattleMatchStatusContent() {
        super(IRoomBattleMatchStatusContent.class);
        this.noExpectedTimeLeftContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_no_expected_time_left_content, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ta] */
    static {
        C21247917yk c21247917yk = new C21247917yk("no_expected_time_left_content", 2, new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchNoExTimeLeftContent"), AFLambdaS301S0000000_5.get$arr$(650));
        meta_no_expected_time_left_content = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleMatchStatusContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleMatchStatusContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomBattleMatchStatusContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleMatchStatusContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.noExpectedTimeLeftContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_no_expected_time_left_content, null);
        getDataNode().initWith(reader, META);
    }
}
