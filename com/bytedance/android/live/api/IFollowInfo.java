package com.bytedance.android.live.api;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes16.dex */
public interface IFollowInfo extends FlexModel<IFollowInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getFollowStatus();

    long getFollowerCount();

    String getFollowerCountStr();

    long getFollowingCount();

    String getFollowingCountStr();

    long getPushStatus();

    String getRemarkName();

    boolean isInvalidFollowStatus();

    void setFollowStatus(long j);

    void setInvalidFollowStatus(boolean z);

    void setPushStatus(long j);
}
