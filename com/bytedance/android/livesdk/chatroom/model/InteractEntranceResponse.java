package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C263900AFt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.InteractEntranceResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class InteractEntranceResponse extends FlexModelBase<IInteractEntranceResponse> implements IInteractEntranceResponse, InterfaceC2508409lX, C07WH {
    public static final C263900AFt Companion = new Object() { // from class: X.0AFt
    };
    public static final InterfaceC21248117ym<InteractEntranceResponse> META;
    public static final InterfaceC21252217zR meta_banner_list;
    public static final InterfaceC21252217zR meta_entrance_list;
    public static final InterfaceC21252217zR meta_entrance_pos_list;

    @SerializedName("banner_list")
    public List<LinkmicInteractEntrance> bannerList;

    @SerializedName("entrance_list")
    public List<LinkmicInteractEntrance> entranceList;

    @SerializedName("entrance_pos_list")
    public List<? extends ILinkmicEntranceList> entrancePosList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractEntranceResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public void setBannerList(List<LinkmicInteractEntrance> list) {
        getDataNode().set(meta_banner_list, list);
    }

    public void setEntranceList(List<LinkmicInteractEntrance> list) {
        getDataNode().set(meta_entrance_list, list);
    }

    public void setEntrancePosList(List<? extends ILinkmicEntranceList> list) {
        getDataNode().set(meta_entrance_pos_list, list);
    }

    public InteractEntranceResponse() {
        super(IInteractEntranceResponse.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse
    public List<LinkmicInteractEntrance> getBannerList() {
        return (List) getDataNode().get(meta_banner_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse
    public List<LinkmicInteractEntrance> getEntranceList() {
        return (List) getDataNode().get(meta_entrance_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse
    public List<ILinkmicEntranceList> getEntrancePosList() {
        return (List) getDataNode().get(meta_entrance_pos_list, new ArrayList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AFt] */
    static {
        C21247917yk c21247917yk = new C21247917yk("entrance_list", 1, new C1607280rop(new C21247617yh("webcast.data.LinkmicInteractEntrance")), AFLambdaS301S0000000_5.get$arr$(809));
        meta_entrance_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("entrance_pos_list", 2, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.InteractEntranceResponse.EntranceList")), AFLambdaS301S0000000_5.get$arr$(810));
        meta_entrance_pos_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("banner_list", 3, new C1607280rop(new C21247617yh("webcast.data.LinkmicInteractEntrance")), AFLambdaS301S0000000_5.get$arr$(808));
        meta_banner_list = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractEntranceResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InteractEntranceResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(InteractEntranceResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
