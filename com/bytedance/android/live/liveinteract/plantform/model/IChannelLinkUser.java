package com.bytedance.android.live.liveinteract.plantform.model;

import X.C2381721I5f;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes49.dex */
public interface IChannelLinkUser extends FlexModel<IChannelLinkUser> {
    public static final C2381721I5f Companion = new Object() { // from class: X.1I5f
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getApplyType();

    String getExtra();

    int getInviteType();

    int getLinkStatus();

    int getLinkType();

    int getLinkerReportor();

    long getModifyTime();

    int getRoleType();

    String getRtcUserId();

    int getSilenceStatus();

    IBaseUser getUser();

    IBaseUser getUserFlex();

    void setApplyType(int i);

    void setExtra(String str);

    void setInviteType(int i);

    void setLinkStatus(int i);

    void setLinkType(int i);

    void setLinkerReportor(int i);

    void setModifyTime(long j);

    void setRoleType(int i);

    void setRtcUserId(String str);

    void setSilenceStatus(int i);

    void setUserFlex(IBaseUser iBaseUser);
}
