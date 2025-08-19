package com.bytedance.android.live.liveinteract.revenue.linkroomfight.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560609tx;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.InviteSource;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo;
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
public final class LinkRoomFightRoomInfo extends FlexModelBase<ILinkRoomFightRoomInfo> implements ILinkRoomFightRoomInfo, InterfaceC2508409lX, C07WH {
    public static final C2560609tx Companion = new Object() { // from class: X.09tx
    };
    public static final InterfaceC21248117ym<LinkRoomFightRoomInfo> META;
    public static final InterfaceC21252217zR meta_invite_status;
    public static final InterfaceC21252217zR meta_room_info;
    public static final InterfaceC21252217zR meta_user;
    public InviteSource inviteSourceType;

    @SerializedName("invite_status")
    public int inviteStatus;

    @SerializedName("room_info")
    public ILinkInviteRoomInfo roomInfo;
    public NullableCachedModelProperty<ILinkInviteRoomInfo> roomInfoDelegate;

    @SerializedName("user")
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo
    public int getInviteStatus() {
        return ((Integer) getDataNode().get(meta_invite_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo
    public ILinkInviteRoomInfo getRoomInfo() {
        return this.roomInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    public void setInviteStatus(int i) {
        getDataNode().set(meta_invite_status, Integer.valueOf(i));
    }

    public void setRoomInfo(ILinkInviteRoomInfo iLinkInviteRoomInfo) {
        this.roomInfoDelegate.setValue(iLinkInviteRoomInfo);
    }

    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo
    public InviteSource getInviteSourceType() {
        return this.inviteSourceType;
    }

    public LinkRoomFightRoomInfo() {
        super(ILinkRoomFightRoomInfo.class);
        this.inviteSourceType = InviteSource.UNKNOWN;
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.roomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_info, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tx] */
    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(653));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_info", 2, new C21247617yh("webcast.data.InviteRoomInfo"), AFLambdaS301S0000000_5.get$arr$(652));
        meta_room_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_status", 3, C260330A2a.LIZJ, null);
        meta_invite_status = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightRoomInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LinkRoomInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkRoomFightRoomInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRoomInfo
    public void setInviteSourceType(InviteSource inviteSource) {
        Intrinsics.checkNotNullParameter(inviteSource, "<set-?>");
        this.inviteSourceType = inviteSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightRoomInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.inviteSourceType = InviteSource.UNKNOWN;
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.roomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_info, null);
        getDataNode().initWith(reader, META);
    }
}
