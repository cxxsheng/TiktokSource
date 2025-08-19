package com.bytedance.android.live.profit.vip;

import X.C0AY5;
import X.C2474309g2;
import X.C2553709sq;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainInfoResponse extends InterfaceC21248217yn<IInfoResponse>, IInfoResponse {
    public static final C0AY5 Companion = C0AY5.LIZ;

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    C2474309g2 getAnchorData();

    boolean getEntrance();

    boolean getEntranceTab();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getMemberType();

    C2553709sq getUserData();

    boolean isMember();
}
