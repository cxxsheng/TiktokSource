package com.bytedance.android.live.base.model.user;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes16.dex */
public interface INewProfileUser extends FlexModel<INewProfileUser> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBaseProfileInfo getBaseProfileInfo();

    IFollowInfo getFollowInfo();

    boolean isMuted();

    void setMuted(boolean z);

    void translateAwemeUserBaseProfileInfo(IBaseProfileInfo iBaseProfileInfo);
}
