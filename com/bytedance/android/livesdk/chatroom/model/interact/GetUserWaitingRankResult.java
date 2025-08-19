package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262220A9h;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.TeamFightJoinTeamInfo;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.GetUserWaitingOffsetResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GetUserWaitingRankResult extends FlexModelBase<IGetUserWaitingRankResult> implements IGetUserWaitingRankResult, InterfaceC2508409lX, C07WH {
    public static final C262220A9h Companion = new Object() { // from class: X.0A9h
    };
    public static final InterfaceC21248117ym<GetUserWaitingRankResult> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_join_teamfight_info;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_prompt;
    public static final InterfaceC21252217zR meta_total_count;
    public static final InterfaceC21252217zR meta_waiting_users;

    @SerializedName("display_text")
    public Text displayText;
    public NullableCachedModelProperty<Text> displayTextDelegate;

    @SerializedName("join_teamfight_info")
    public TeamFightJoinTeamInfo joinTeamInfo;
    public CachedModelProperty<TeamFightJoinTeamInfo> joinTeamInfoDelegate;

    @SerializedName("prompt")
    public String prompt;

    @SerializedName("offset")
    public long rank;

    @SerializedName("total_count")
    public long totalCount;

    @SerializedName("waiting_users")
    public List<AnchorLinkUser> waitingUsers;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public Text getDisplayText() {
        return this.displayTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public TeamFightJoinTeamInfo getJoinTeamInfo() {
        return this.joinTeamInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public String getPrompt() {
        return (String) getDataNode().get(meta_prompt, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public long getRank() {
        return ((Long) getDataNode().get(meta_offset, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public long getTotalCount() {
        return ((Long) getDataNode().get(meta_total_count, 0L)).longValue();
    }

    public void setDisplayText(Text text) {
        this.displayTextDelegate.setValue(text);
    }

    public void setJoinTeamInfo(TeamFightJoinTeamInfo teamFightJoinTeamInfo) {
        Intrinsics.checkNotNullParameter(teamFightJoinTeamInfo, "<set-?>");
        this.joinTeamInfoDelegate.setValue(teamFightJoinTeamInfo);
    }

    public void setPrompt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_prompt, str);
    }

    public void setRank(long j) {
        getDataNode().set(meta_offset, Long.valueOf(j));
    }

    public void setTotalCount(long j) {
        getDataNode().set(meta_total_count, Long.valueOf(j));
    }

    public void setWaitingUsers(List<AnchorLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_waiting_users, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult
    public List<AnchorLinkUser> getWaitingUsers() {
        List<AnchorLinkUser> list = (List) getDataNode().get(meta_waiting_users, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    public GetUserWaitingRankResult() {
        super(IGetUserWaitingRankResult.class);
        InterfaceC21252217zR interfaceC21252217zR = meta_display_text;
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new Text());
        InterfaceC21252217zR interfaceC21252217zR2 = meta_join_teamfight_info;
        this.joinTeamInfoDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR2, new TeamFightJoinTeamInfo());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A9h] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("offset", 1, c0a2z, null);
        meta_offset = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("prompt", 2, C260390A2g.LIZJ, null);
        meta_prompt = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(890));
        meta_display_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("total_count", 4, c0a2z, null);
        meta_total_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("waiting_users", 5, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(892));
        meta_waiting_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("join_teamfight_info", 6, new C21247617yh("webcast.data.JoinTeamfightInfo"), AFLambdaS301S0000000_5.get$arr$(891));
        meta_join_teamfight_info = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetUserWaitingRankResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetUserWaitingOffsetResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(GetUserWaitingRankResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetUserWaitingRankResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InterfaceC21252217zR interfaceC21252217zR = meta_display_text;
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new Text());
        InterfaceC21252217zR interfaceC21252217zR2 = meta_join_teamfight_info;
        this.joinTeamInfoDelegate = new CachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR2, new TeamFightJoinTeamInfo());
        getDataNode().initWith(reader, META);
    }
}
