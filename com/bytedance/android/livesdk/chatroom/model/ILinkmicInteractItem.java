package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ILinkmicInteractItem extends FlexModel<ILinkmicInteractItem> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDesc();

    int getGameDataType();

    IImageModel getIcon();

    @SerializedName("interact_info")
    IOpenPlatformInteractInfo getInteractInfo();

    boolean getNewArrival();

    long getPlayModeId();

    String getTitle();

    int getType();

    void setGameDataType(int i);

    void setInteractInfo(IOpenPlatformInteractInfo iOpenPlatformInteractInfo);

    void setPlayModeId(long j);

    void setType(int i);
}
