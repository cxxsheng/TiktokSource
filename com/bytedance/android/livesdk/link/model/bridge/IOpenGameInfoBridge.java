package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IOpenGameInfoBridge extends FlexModel<IOpenGameInfoBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAppId();

    String getGameExtra();

    long getGameId();

    long getGameType();

    String getLinkExtra();

    long getLinkGameId();

    Map<String, IAnchorGameRoleBridge> getRoleInfos();

    IBaseStreamUrl getStreamUrl();

    void setAppId(String str);

    void setGameId(long j);

    void setLinkGameId(long j);
}
