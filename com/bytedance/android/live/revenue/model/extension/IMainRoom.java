package com.bytedance.android.live.revenue.model.extension;

import X.C264230AHa;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainRoom extends InterfaceC21248217yn<IRoom>, IRoom {
    public static final C264230AHa Companion = C264230AHa.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ Map<String, String> getAnchorAbMap();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    /* synthetic */ IMainRoomDef$IRoomGameDataExt getGameData();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ IMainRoomDef$IOfficialChannelInfoExt getOfficialChannelInfo();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ IMainRoomOthersData getOthers();

    /* synthetic */ long getPlatform();

    /* synthetic */ long getWebcastSdkVersion();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isD3Room();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isKoiRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMatchRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMediaRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMergeFirstShow();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMergeVSRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isStar();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isVsRoom();
}
