package com.bytedance.android.live.revenue.model.extension;

import X.C0AUR;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainRoomDef$IOfficialChannelInfoExt extends InterfaceC21248217yn<IOfficialChannelInfo>, IOfficialChannelInfo {
    public static final C0AUR Companion = C0AUR.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBackupRoomIdStr();

    int getCurrentShowId();

    boolean getEnableHost();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
