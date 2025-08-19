package com.bytedance.android.livesdk.link.model;

import X.C2561909uA;
import X.C2562009uB;
import X.InterfaceC20984116xI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkAutoMatchModelMsg extends FlexModel<ILinkAutoMatchModelMsg>, InterfaceC20984116xI {
    public static final C2561909uA Companion = C2561909uA.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IRivalInfoMsg extends FlexModel<IRivalInfoMsg> {
        public static final C2562009uB Companion = C2562009uB.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IRoom getRoom();

        String getUserId();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20984116xI
    /* synthetic */ String getBattleAttachedInfo();

    /* synthetic */ boolean getCanHighWay();

    /* synthetic */ IImageModel getDefaultAvatar();

    /* synthetic */ String getDefaultContent();

    @Override // X.InterfaceC20984116xI
    /* synthetic */ long getExpectTime();

    long getMatchType();

    /* synthetic */ long getMaxWaitTime();

    List<IAutoMatchPreviewUserMsg> getPreviewUserList();

    @Override // X.InterfaceC20984116xI
    /* synthetic */ IRoom getRivalRoom();

    String getRivalUserId();

    List<IRivalInfoMsg> getRivals();

    /* synthetic */ String getSignExtra();

    /* synthetic */ void setBattleAttachedInfo(String str);

    void setPreviewUserList(List<? extends IAutoMatchPreviewUserMsg> list);

    void setRivals(List<? extends IRivalInfoMsg> list);

    /* synthetic */ void setSignExtra(String str);
}
