package com.bytedance.android.livesdk.link.model;

import X.C268200AWh;
import X.C268210AWi;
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
public interface ILinkAutoMatchModel extends FlexModel<ILinkAutoMatchModel>, InterfaceC20984116xI {
    public static final C268210AWi Companion = C268210AWi.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IRivalInfo extends FlexModel<IRivalInfo> {
        public static final C268200AWh Companion = C268200AWh.LIZ;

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

    long getMatchStrategy();

    /* synthetic */ long getMaxWaitTime();

    List<IAutoMatchPreviewUser> getPreviewUserList();

    @Override // X.InterfaceC20984116xI
    /* synthetic */ IRoom getRivalRoom();

    String getRivalUserId();

    List<IRivalInfo> getRivals();

    boolean getShowNewTips();

    /* synthetic */ String getSignExtra();

    /* synthetic */ void setBattleAttachedInfo(String str);

    void setPreviewUserList(List<? extends IAutoMatchPreviewUser> list);

    void setRivals(List<? extends IRivalInfo> list);

    /* synthetic */ void setSignExtra(String str);
}
