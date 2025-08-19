package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2423909Va;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ChannelListUser")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ChannelLinkUser extends FlexModelBase<IChannelLinkUser> implements IChannelLinkUser, InterfaceC2508409lX, C07WH {
    public static final C2423909Va Companion = new C2423909Va();
    public static final InterfaceC21248117ym<ChannelLinkUser> META;
    public static final InterfaceC21252217zR meta_apply_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_invite_type;
    public static final InterfaceC21252217zR meta_link_status;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linker_reportor;
    public static final InterfaceC21252217zR meta_modify_time;
    public static final InterfaceC21252217zR meta_role_type;
    public static final InterfaceC21252217zR meta_rtc_user_id;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_user;

    @SerializedName("apply_type")
    public int applyType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName("link_status")
    public int linkStatus;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("linker_reportor")
    public int linkerReportor;

    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("role_type")
    public int roleType;

    @SerializedName("rtc_user_id")
    public String rtcUserId;

    @SerializedName("silence_status")
    public int silenceStatus;

    @SerializedName("user")
    public User user;
    public NullableCachedModelProperty<User> userDelegate;

    public static /* synthetic */ void getApplyType$annotations() {
    }

    public static /* synthetic */ void getInviteType$annotations() {
    }

    public static /* synthetic */ void getLinkStatus$annotations() {
    }

    public static /* synthetic */ void getRoleType$annotations() {
    }

    public static /* synthetic */ void getSilenceStatus$annotations() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getApplyType() {
        return ((Integer) getDataNode().get(meta_apply_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getInviteType() {
        return ((Integer) getDataNode().get(meta_invite_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getLinkStatus() {
        return ((Integer) getDataNode().get(meta_link_status, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getLinkType() {
        return ((Integer) getDataNode().get(meta_link_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getLinkerReportor() {
        Long l = (Long) getDataNode().get(meta_linker_reportor, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public long getModifyTime() {
        return ((Long) getDataNode().get(meta_modify_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getRoleType() {
        return ((Integer) getDataNode().get(meta_role_type, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public String getRtcUserId() {
        return (String) getDataNode().get(meta_rtc_user_id, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public int getSilenceStatus() {
        return ((Integer) getDataNode().get(meta_silence_status, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public User getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setApplyType(int i) {
        getDataNode().set(meta_apply_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setExtra(String str) {
        getDataNode().set(meta_extra, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setInviteType(int i) {
        getDataNode().set(meta_invite_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setLinkStatus(int i) {
        getDataNode().set(meta_link_status, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setLinkType(int i) {
        getDataNode().set(meta_link_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setLinkerReportor(int i) {
        getDataNode().set(meta_linker_reportor, Long.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setModifyTime(long j) {
        getDataNode().set(meta_modify_time, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setRoleType(int i) {
        getDataNode().set(meta_role_type, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setRtcUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_rtc_user_id, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setSilenceStatus(int i) {
        getDataNode().set(meta_silence_status, Integer.valueOf(i));
    }

    public void setUser(User user) {
        this.userDelegate.setValue(user);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public IBaseUser getUserFlex() {
        return getUser();
    }

    public ChannelLinkUser() {
        super(IChannelLinkUser.class);
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(614));
        meta_user = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("link_status", 2, c260330A2a, null);
        meta_link_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("link_type", 3, c260330A2a, null);
        meta_link_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("silence_status", 4, c260330A2a, null);
        meta_silence_status = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("modify_time", 5, c0a2z, null);
        meta_modify_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("role_type", 7, c260330A2a, null);
        meta_role_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("apply_type", 8, c260330A2a, null);
        meta_apply_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_type", 9, c260330A2a, null);
        meta_invite_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("linker_reportor", 10, c0a2z, null);
        meta_linker_reportor = c21247917yk9;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("rtc_user_id", 11, c260390A2g, null);
        meta_rtc_user_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(MiPushMessage.KEY_EXTRA, CameraPositionSearchWaitTime.DEFAULT, c260390A2g, null);
        meta_extra = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk10, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk11, c21247917yk2, c21247917yk9, c21247917yk, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChannelListUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(ChannelLinkUser.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser
    public void setUserFlex(IBaseUser iBaseUser) {
        User user;
        if (iBaseUser instanceof User) {
            user = (User) iBaseUser;
        } else {
            user = null;
        }
        setUser(user);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelLinkUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        getDataNode().initWith(reader, META);
    }
}
