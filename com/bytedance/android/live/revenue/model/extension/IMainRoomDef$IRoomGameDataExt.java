package com.bytedance.android.live.revenue.model.extension;

import X.C261480A6l;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainRoomDef$IRoomGameDataExt extends InterfaceC21248217yn<IRoomGameData>, IRoomGameData {
    public static final C261480A6l Companion = C261480A6l.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomGameData
    IRoomGameDataChannelConfigExt getRoomGameDataChannelConfig();
}
