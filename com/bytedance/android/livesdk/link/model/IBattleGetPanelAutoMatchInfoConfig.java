package com.bytedance.android.livesdk.link.model;

import X.C0AWG;
import X.InterfaceC20984616xN;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleGetPanelAutoMatchInfoConfig extends FlexModel<IBattleGetPanelAutoMatchInfoConfig>, InterfaceC20984616xN {
    public static final C0AWG Companion = C0AWG.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20984616xN
    /* synthetic */ long getInviteLimitSec();

    @Override // X.InterfaceC20984616xN
    /* synthetic */ long getPkAutoMatchIndex();

    /* synthetic */ void setInviteLimitSec(long j);

    /* synthetic */ void setPkAutoMatchIndex(long j);
}
