package com.bytedance.android.livesdk.link.model;

import X.C0ACO;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkStatsMeta extends FlexModel<ILinkStatsMeta> {
    public static final C0ACO Companion = C0ACO.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getBattleDisplayEntrance();

    boolean getForbidApplyFromOther();

    boolean getForbidInviteByGeneral();

    IMultiPKModeInfo getMultiPKModeInfo();

    ILinkmicUIConfig getUiConfig();
}
