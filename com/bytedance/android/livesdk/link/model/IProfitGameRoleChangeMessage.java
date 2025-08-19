package com.bytedance.android.livesdk.link.model;

import X.C2464809eV;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IProfitGameRoleChangeMessage extends InterfaceC21248217yn<IProfitGameRoleChangeMessageBridget>, IProfitGameRoleChangeMessageBridget {
    public static final C2464809eV Companion = C2464809eV.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    Map<String, IAnchorGameRoleInfo> getRoleInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameRoleChangeMessageBridget
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
