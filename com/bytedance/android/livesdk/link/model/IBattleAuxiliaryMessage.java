package com.bytedance.android.livesdk.link.model;

import X.C0AV4;
import X.C0AV6;
import X.C0AV7;
import X.C0AV8;
import X.C0AV9;
import X.C0AVA;
import X.C0AVM;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleAuxiliaryMessage extends InterfaceC21248217yn<IBattleAuxiliaryMessageBridge>, IBattleAuxiliaryMessageBridge {
    public static final C0AV6 Companion = C0AV6.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface AuxiliaryScoreInfo extends FlexModel<AuxiliaryScoreInfo> {
        public static final C0AVM Companion = C0AVM.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getAnchorScore();

        long getAnchorScoreInt();

        IImageModel getAuxiliaryImg();

        long getAuxiliaryType();

        long getGiftId();

        long getIndex();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface CloseContent extends FlexModel<CloseContent> {
        public static final C0AV4 Companion = C0AV4.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getCloseContent();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface InviteContent extends FlexModel<InviteContent> {
        public static final C0AV9 Companion = C0AV9.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        Map<Long, AuxiliaryScoreInfo> getAuxiliaryScoreInfo();

        String getInviteContent();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface RejectContent extends FlexModel<RejectContent> {
        public static final C0AV7 Companion = C0AV7.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getRejectContent();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface ReplyContent extends FlexModel<ReplyContent> {
        public static final C0AVA Companion = C0AVA.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        Map<Long, AuxiliaryScoreInfo> getAuxiliaryScoreInfo();

        String getReplyContent();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface SwitchContent extends FlexModel<SwitchContent> {
        public static final C0AV8 Companion = C0AV8.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getSwitchContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    CloseContent getCloseContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    InviteContent getInviteContent();

    RejectContent getRejectContent();

    ReplyContent getReplyContent();

    SwitchContent getSwitchContent();

    int getType();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
