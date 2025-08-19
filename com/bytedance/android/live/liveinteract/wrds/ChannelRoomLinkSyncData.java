package com.bytedance.android.live.liveinteract.wrds;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2507009lJ;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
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

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ChannelRoomLinkSyncData extends FlexModelBase<IChannelRoomLinkSyncData> implements IChannelRoomLinkSyncData, InterfaceC2508409lX, C07WH {
    public static final C2507009lJ Companion = new Object() { // from class: X.09lJ
    };
    public static final InterfaceC21248117ym<ChannelRoomLinkSyncData> META;
    public static final InterfaceC21252217zR meta_channel_link_users;
    public static final InterfaceC21252217zR meta_rtc_room_id_str;

    @SerializedName("channel_link_users")
    public List<? extends IChannelLinkUser> channelLinkUsers;

    @SerializedName("rtc_room_id_str")
    public String rtcRoomIdStr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelRoomLinkSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.wrds.IChannelRoomLinkSyncData
    public String getRtcRoomIdStr() {
        return (String) getDataNode().get(meta_rtc_room_id_str, null);
    }

    public void setChannelLinkUsers(List<? extends IChannelLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_channel_link_users, list);
    }

    public void setRtcRoomIdStr(String str) {
        getDataNode().set(meta_rtc_room_id_str, str);
    }

    public ChannelRoomLinkSyncData() {
        super(IChannelRoomLinkSyncData.class);
    }

    @Override // com.bytedance.android.live.liveinteract.wrds.IChannelRoomLinkSyncData
    public List<IChannelLinkUser> getChannelLinkUsers() {
        return (List) getDataNode().get(meta_channel_link_users, new ArrayList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09lJ] */
    static {
        C21247917yk c21247917yk = new C21247917yk("channel_link_users", 1, new C1607280rop(new C21247617yh("webcast.data.ChannelListUser")), AFLambdaS301S0000000_5.get$arr$(659));
        meta_channel_link_users = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_room_id_str", 3, C260390A2g.LIZJ, null);
        meta_rtc_room_id_str = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelRoomLinkSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelLinkMicSyncData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ChannelRoomLinkSyncData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
