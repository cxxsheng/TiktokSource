package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2559509tm;
import X.C2559609tn;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.model.LinkRoomFightRoomInfo;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightFetchListResult;
import com.bytedance.android.livesdk.multilink.base.model.IRoomList;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightFetchListResult extends FlexModelBase<ILinkRoomFightFetchListResult> implements ILinkRoomFightFetchListResult, InterfaceC2508409lX, C07WH {
    public static final C2559609tn Companion = new Object() { // from class: X.09tn
    };
    public static final InterfaceC21248117ym<LinkRoomFightFetchListResult> META;
    public static final InterfaceC21252217zR meta_room_lists;

    @SerializedName("room_lists")
    public Map<Long, IRoomList> roomLists;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightFetchListResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public void setRoomLists(Map<Long, IRoomList> map) {
        if (map == null) {
            map = null;
        }
        getDataNode().set(meta_room_lists, map);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class RoomList extends FlexModelBase<IRoomList> implements IRoomList, InterfaceC2508409lX, C07WH {
        public static final C2559509tm Companion = new Object() { // from class: X.09tm
        };
        public static final InterfaceC21248117ym<RoomList> META;
        public static final InterfaceC21252217zR meta_list_type;
        public static final InterfaceC21252217zR meta_rooms;

        @SerializedName("list_type")
        public int roomListType;

        @SerializedName("rooms")
        public List<LinkRoomFightRoomInfo> rooms;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RoomList(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomList
        public int getRoomListType() {
            return ((Integer) getDataNode().get(meta_list_type, 0)).intValue();
        }

        public void setRoomListType(int i) {
            getDataNode().set(meta_list_type, Integer.valueOf(i));
        }

        public void setRooms(List<LinkRoomFightRoomInfo> list) {
            getDataNode().set(meta_rooms, list);
        }

        public RoomList() {
            super(IRoomList.class);
        }

        @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomList
        public List<LinkRoomFightRoomInfo> getRooms() {
            return (List) getDataNode().get(meta_rooms, new ArrayList());
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09tm] */
        static {
            C21247917yk c21247917yk = new C21247917yk("rooms", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.LinkRoomInfo")), AFLambdaS301S0000000_5.get$arr$(640));
            meta_rooms = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("list_type", 2, C260330A2a.LIZJ, null);
            meta_list_type = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomList.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InviteCrossRoomLinkListResponse.RoomList");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(RoomList.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public LinkRoomFightFetchListResult() {
        super(ILinkRoomFightFetchListResult.class);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightFetchListResult
    public Map<Long, IRoomList> getRoomLists() {
        Map<Long, IRoomList> map = (Map) getDataNode().get(meta_room_lists, new HashMap());
        if (map == null) {
            return null;
        }
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tn] */
    static {
        C21247917yk c21247917yk = new C21247917yk("room_lists", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.api.linkmic_audience.InviteCrossRoomLinkListResponse.RoomList")), AFLambdaS301S0000000_5.get$arr$(639));
        meta_room_lists = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightFetchListResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InviteCrossRoomLinkListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkRoomFightFetchListResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
