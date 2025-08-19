package com.bytedance.android.livesdk.link.model.bridge;

import X.C0CA8;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IJoinChannelResultBridge extends FlexModel<IJoinChannelResultBridge>, C0CA8 {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ int getApplyType();

    ClientUIInfo getClientUIInfo();

    ICityEffect getICityEffect();

    IMatchEffect getIMatchEffect();

    /* synthetic */ List<IAnchorLinkUserBridge> getLinkedUsers();

    /* synthetic */ String getToken();

    /* synthetic */ long getVersion();

    boolean isPaidLinkmic();

    /* synthetic */ void setLinkedUsers(List<? extends IAnchorLinkUserBridge> list);

    /* synthetic */ void setToken(String str);
}
