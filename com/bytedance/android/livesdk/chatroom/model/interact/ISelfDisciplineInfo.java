package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ISelfDisciplineInfo extends FlexModel<ISelfDisciplineInfo> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCurrentTarget();

    String getIndicatorText();

    long getPunchDuration();

    String getRoomPunchCount();

    String getTargetIconUri();

    List<String> getTargetList();

    void setCurrentTarget(String str);

    void setIndicatorText(String str);

    void setPunchDuration(long j);

    void setRoomPunchCount(String str);

    void setTargetIconUri(String str);

    void setTargetList(List<String> list);
}
