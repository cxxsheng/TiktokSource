package com.bytedance.android.livesdk.link.model;

import X.C2480109gy;
import X.C2480209gz;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleMultiMatchMessage extends InterfaceC21248217yn<IBattleMultiMatchMessageBridge>, IBattleMultiMatchMessageBridge {
    public static final C2480109gy Companion = C2480109gy.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IPreviewUser extends FlexModel<IPreviewUser> {
        public static final C2480209gz Companion = C2480209gz.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IImageModel getAvatar();

        String getNickName();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getDefaultWaitLimit();

    long getExpectTime();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getInviteLimitSec();

    int getMatchStatus();

    long getMatchType();

    List<IPreviewUser> getPreviewUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setDefaultWaitLimit(long j);

    void setExpectTime(long j);

    void setInviteLimitSec(long j);

    void setMatchStatus(int i);

    void setMatchType(long j);
}
