package com.bytedance.android.livesdk.link.model;

import X.C259860A0f;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ICloseChorusContent extends InterfaceC21248217yn<ICloseChorusContentBridge>, ICloseChorusContentBridge {
    public static final C259860A0f Companion = C259860A0f.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    /* synthetic */ IChorusInfo getChorusInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge
    /* synthetic */ int getCloseReason();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getToast();
}
