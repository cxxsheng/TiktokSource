package com.bytedance.android.live.revenue.model.extension.main;

import X.C2488609iL;
import X.C261820A7t;
import X.C261840A7v;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainRoomOthersData extends InterfaceC21248217yn<IRoomOthersData>, IRoomOthersData {
    public static final C261840A7v Companion = C261840A7v.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    C261820A7t getEnterGiftAnimation();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    C2488609iL getGiftPanelTopperTray();

    IGroupLiveData getGroupLiveData();
}
