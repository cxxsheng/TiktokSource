package com.bytedance.android.live.revenue.model.extension;

import X.C261470A6k;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomGameDataChannelConfig;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRoomGameDataChannelConfigExt extends InterfaceC21248217yn<IRoomGameDataChannelConfig>, IRoomGameDataChannelConfig {
    public static final C261470A6k Companion = C261470A6k.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameDataChannelConfig, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameDataChannelConfig, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getFusionTagId();

    String getGameId();

    long getLiveStayLimit();
}
