package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IAdventureStageInfo extends FlexModel<IAdventureStageInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAvatarBgImage();

    int getButtonStatus();

    IImageModel getProcessBarBubbleHeaderImage();

    IImageModel getProcessBarBubbleImage();

    IImageModel getProcessBarDotImage();

    IImageModel getProcessBarHeaderImage();

    IImageModel getProcessBarImage();

    IImageModel getProcessBarTrackImage();

    IImageModel getStageBackgroundImage();

    long getStageCallDuration();

    List<Long> getStageCallDurationList();

    long getStageId();

    long getStageLowerLimitScore();

    List<Long> getStageLowerLimitScoreList();

    String getStageName();

    int getStageType();
}
