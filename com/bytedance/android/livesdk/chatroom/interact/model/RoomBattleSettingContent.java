package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596409zj;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multiscene.RoomBattleThemeParam;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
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
public final class RoomBattleSettingContent extends FlexModelBase<IRoomBattleSettingContent> implements IRoomBattleSettingContent, InterfaceC2508409lX, C07WH {
    public static final C2596409zj Companion = new Object() { // from class: X.09zj
    };
    public static final InterfaceC21248117ym<RoomBattleSettingContent> META;
    public static final InterfaceC21252217zR meta_accept_invite;
    public static final InterfaceC21252217zR meta_battle_duration;
    public static final InterfaceC21252217zR meta_introduction_content;
    public static final InterfaceC21252217zR meta_not_accept_less_than_three_linked_invite;
    public static final InterfaceC21252217zR meta_only_accept_following_invite;
    public static final InterfaceC21252217zR meta_room_battle_theme_param;

    @SerializedName("accept_invite")
    public boolean acceptInvite;

    @SerializedName("not_accept_less_than_three_linked_invite")
    public boolean acceptInviteLessThanThreeUser;

    @SerializedName("battle_duration")
    public long battleDuration;

    @SerializedName("introduction_content")
    public String introContent;

    @SerializedName("only_accept_following_invite")
    public boolean onlyAcceptFollowingInvite;

    @SerializedName("room_battle_theme_param")
    public RoomBattleThemeParam roomBattleThemeParam;
    public NullableCachedModelProperty<RoomBattleThemeParam> roomBattleThemeParamDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public boolean getAcceptInvite() {
        return ((Boolean) getDataNode().get(meta_accept_invite, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public boolean getAcceptInviteLessThanThreeUser() {
        return ((Boolean) getDataNode().get(meta_not_accept_less_than_three_linked_invite, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public long getBattleDuration() {
        return ((Long) getDataNode().get(meta_battle_duration, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public String getIntroContent() {
        return (String) getDataNode().get(meta_introduction_content, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public boolean getOnlyAcceptFollowingInvite() {
        return ((Boolean) getDataNode().get(meta_only_accept_following_invite, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public RoomBattleThemeParam getRoomBattleThemeParam() {
        return this.roomBattleThemeParamDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public void setAcceptInvite(boolean z) {
        getDataNode().set(meta_accept_invite, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public void setAcceptInviteLessThanThreeUser(boolean z) {
        getDataNode().set(meta_not_accept_less_than_three_linked_invite, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public void setBattleDuration(long j) {
        getDataNode().set(meta_battle_duration, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public void setIntroContent(String str) {
        getDataNode().set(meta_introduction_content, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IRoomBattleSettingContent
    public void setOnlyAcceptFollowingInvite(boolean z) {
        getDataNode().set(meta_only_accept_following_invite, Boolean.valueOf(z));
    }

    public void setRoomBattleThemeParam(RoomBattleThemeParam roomBattleThemeParam) {
        this.roomBattleThemeParamDelegate.setValue(roomBattleThemeParam);
    }

    public RoomBattleSettingContent() {
        super(IRoomBattleSettingContent.class);
        this.roomBattleThemeParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_theme_param, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBattleSettingContent(battleDuration=");
        sb.append(getBattleDuration());
        sb.append(", acceptInvite=");
        sb.append(getAcceptInvite());
        sb.append(", onlyAcceptFollowingInvite=");
        sb.append(getOnlyAcceptFollowingInvite());
        sb.append(", acceptInviteLessThanThreeUser=");
        sb.append(getAcceptInviteLessThanThreeUser());
        sb.append(", roomBattleThemeParam=");
        sb.append(getRoomBattleThemeParam());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09zj] */
    static {
        C21247917yk c21247917yk = new C21247917yk("battle_duration", 1, C0A2Z.LIZJ, null);
        meta_battle_duration = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("accept_invite", 2, c260360A2d, null);
        meta_accept_invite = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("only_accept_following_invite", 3, c260360A2d, null);
        meta_only_accept_following_invite = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("not_accept_less_than_three_linked_invite", 4, c260360A2d, null);
        meta_not_accept_less_than_three_linked_invite = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_battle_theme_param", 5, new C21247617yh("webcast.data.RoomBattleThemeParam"), AFLambdaS301S0000000_5.get$arr$(771));
        meta_room_battle_theme_param = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("introduction_content", 6, C260390A2g.LIZJ, null);
        meta_introduction_content = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleSettingContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleSettingContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RoomBattleSettingContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleSettingContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.roomBattleThemeParamDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_theme_param, null);
        getDataNode().initWith(reader, META);
    }
}
