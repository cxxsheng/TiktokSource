package com.bytedance.android.livesdk.link.model.main;

import X.C0AU6;
import X.C0AUO;
import X.C0AV5;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainBattleAuxiliaryMessage extends InterfaceC21248217yn<IBattleAuxiliaryMessageBridge>, IBattleAuxiliaryMessage {
    public static final C0AV5 Companion = C0AV5.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface MainAuxiliaryScoreInfo extends InterfaceC21248217yn<IBattleAuxiliaryMessage.AuxiliaryScoreInfo>, IBattleAuxiliaryMessage.AuxiliaryScoreInfo {
        public static final C0AU6 Companion = C0AU6.LIZ;

        @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        @Override // X.InterfaceC21248217yn
        /* synthetic */ Object getFlexInstance();

        boolean getNoNeedUpdateScore();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface UpdateContent extends FlexModel<UpdateContent> {
        public static final C0AUO Companion = C0AUO.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        Map<Long, IBattleAuxiliaryMessage.AuxiliaryScoreInfo> getAuxiliaryScoreInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    UpdateContent getUpdateContent();

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
