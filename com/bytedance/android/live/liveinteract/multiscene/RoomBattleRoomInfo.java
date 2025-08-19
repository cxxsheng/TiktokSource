package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2480309h0;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleRoomInfo extends FlexModelBase<IRoomBattleRoomInfo> implements IRoomBattleRoomInfo, InterfaceC2508409lX, C07WH {
    public static final C2480309h0 Companion = new C2480309h0();
    public static final InterfaceC21248117ym<RoomBattleRoomInfo> META;
    public static final InterfaceC21252217zR meta_join_status;
    public static final InterfaceC21252217zR meta_start_operator_open_id;
    public static final InterfaceC21252217zR meta_start_operator_user_id;

    @SerializedName("join_status")
    public int joinStatus;

    @SerializedName("start_operator_open_id")
    public String startOperatorOpenId;

    @IgnoreProtoFieldCheck
    @SerializedName("start_operator_user_id")
    public Long startOperatorUserId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleRoomInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final String getStartOperatorOpenId() {
        return (String) getDataNode().get(meta_start_operator_open_id, null);
    }

    public final Long getStartOperatorUserId() {
        return (Long) getDataNode().get(meta_start_operator_user_id, null);
    }

    public void setJoinStatus(int i) {
        getDataNode().set(meta_join_status, Integer.valueOf(i));
    }

    public final void setStartOperatorOpenId(String str) {
        getDataNode().set(meta_start_operator_open_id, str);
    }

    public final void setStartOperatorUserId(Long l) {
        getDataNode().set(meta_start_operator_user_id, l);
    }

    public RoomBattleRoomInfo() {
        super(IRoomBattleRoomInfo.class);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.IRoomBattleRoomInfo
    public String getStartOperatorUserIdString() {
        return UserIdCompat.Companion.userId(getStartOperatorUserId(), getStartOperatorOpenId());
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.IRoomBattleRoomInfo
    public int getJoinStatus() {
        return ((Integer) getDataNode().get(meta_join_status, Integer.valueOf(RoomJoinStatus.UNKNOWN.getValue()))).intValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBattleRoomInfo(joinStatus=");
        sb.append(getJoinStatus());
        sb.append(", startOperatorUserId=");
        sb.append(getStartOperatorUserIdString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("join_status", 2, C260330A2a.LIZJ, null);
        meta_join_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_operator_user_id", 3, C0A2Z.LIZJ, null);
        meta_start_operator_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_operator_open_id", 5000, C260390A2g.LIZJ, null);
        meta_start_operator_open_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleRoomInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleRoomInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(RoomBattleRoomInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
