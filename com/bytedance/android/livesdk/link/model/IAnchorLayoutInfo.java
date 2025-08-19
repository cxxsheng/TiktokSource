package com.bytedance.android.livesdk.link.model;

import X.C0AKW;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLayoutInfo extends InterfaceC21248217yn<IAnchorLayoutInfoBridge>, IAnchorLayoutInfoBridge {
    public static final C0AKW Companion = C0AKW.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBigAnchorId();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
