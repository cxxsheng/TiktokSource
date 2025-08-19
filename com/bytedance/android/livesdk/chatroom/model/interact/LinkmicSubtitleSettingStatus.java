package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2525709oK;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface LinkmicSubtitleSettingStatus extends FlexModel<LinkmicSubtitleSettingStatus> {
    public static final C2525709oK Companion = C2525709oK.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getActivateStatus();

    int getSubtitleStyle();

    int getSubtitleType();

    double getX();

    double getY();

    void setActivateStatus(int i);

    void setSubtitleStyle(int i);

    void setSubtitleType(int i);

    void setX(double d);

    void setY(double d);
}
