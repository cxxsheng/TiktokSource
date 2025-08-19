package com.bytedance.android.livesdk.link.model;

import X.C0A8M;
import X.C0ACP;
import X.C260430A2k;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkUserList extends FlexModel<IAnchorLinkUserList> {
    public static final C0ACP Companion = C0ACP.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IBizExtra extends InterfaceC21248217yn<IBizExtraBridge>, IBizExtraBridge {
        public static final C260430A2k Companion = C260430A2k.LIZ;

        @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        @Override // X.InterfaceC21248217yn
        /* synthetic */ Object getFlexInstance();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IOpenGameInfo extends InterfaceC21248217yn<IOpenGameInfoBridge>, IOpenGameInfoBridge {
        public static final C0A8M Companion = C0A8M.LIZ;

        @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        @Override // X.InterfaceC21248217yn
        /* synthetic */ Object getFlexInstance();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAudioPunishInfo getAudioPunishInfo();

    IBattleStatsMeta getBattleStatsMeta();

    IBizExtra getBizExtra();

    ILinkStatsMeta getLinkStatsMeta();

    List<IAnchorLinkUser> getLinkUsers();

    Map<Long, IRoomLinkerContent> getLinkerContentMap();

    long getVersion();
}
