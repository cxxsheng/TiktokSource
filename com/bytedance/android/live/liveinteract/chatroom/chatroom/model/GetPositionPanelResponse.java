package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2559109ti;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IGetPositionPanelResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetPositionPanelResponse extends FlexModelBase<IGetPositionPanelResponse> implements IGetPositionPanelResponse, InterfaceC2508409lX, C07WH {
    public static final C2559109ti Companion = new Object() { // from class: X.09ti
    };
    public static final InterfaceC21248117ym<GetPositionPanelResponse> META;
    public static final InterfaceC21252217zR meta_position_map;
    public static final InterfaceC21252217zR meta_user_position;

    @SerializedName("position_map")
    public Map<Long, PositionItem> positionMap;

    @SerializedName("user_position")
    public int userPosition;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetPositionPanelResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IGetPositionPanelResponse
    public Map<Long, PositionItem> getPositionMap() {
        return (Map) getDataNode().get(meta_position_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IGetPositionPanelResponse
    public int getUserPosition() {
        Long l = (Long) getDataNode().get(meta_user_position, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    public void setPositionMap(Map<Long, PositionItem> map) {
        getDataNode().set(meta_position_map, map);
    }

    public void setUserPosition(int i) {
        getDataNode().set(meta_user_position, Long.valueOf(i));
    }

    public GetPositionPanelResponse() {
        super(IGetPositionPanelResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09ti] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("position_map", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.api.linkmic_audience.GetPositionPanelResponse.PositionItem")), AFLambdaS301S0000000_5.get$arr$(577));
        meta_position_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_position", 4, c0a2z, null);
        meta_user_position = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetPositionPanelResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetPositionPanelResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GetPositionPanelResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
