package com.bytedance.android.livesdk.link.model;

import X.C0AWI;
import X.InterfaceC20983916xG;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAutoMatchInfoPanel extends FlexModel<IAutoMatchInfoPanel>, InterfaceC20983916xG {
    public static final C0AWI Companion = C0AWI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getAccelerateLimit();

    IAutoMatchInfoConfigPanel getConfig();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getDefaultWaitLimit();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ String getMainTitle();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ String getSubTitle();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getWaitSec();

    /* synthetic */ void setAccelerateLimit(long j);

    void setConfig(IAutoMatchInfoConfigPanel iAutoMatchInfoConfigPanel);

    /* synthetic */ void setDefaultWaitLimit(long j);

    /* synthetic */ void setMainTitle(String str);

    /* synthetic */ void setSubTitle(String str);

    @Override // X.InterfaceC20983916xG
    /* synthetic */ void setWaitSec(long j);
}
