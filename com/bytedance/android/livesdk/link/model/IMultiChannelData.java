package com.bytedance.android.livesdk.link.model;

import X.C263080ACp;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiChannelData extends InterfaceC21248217yn<IMultiChannelDataBridge>, IMultiChannelDataBridge {
    public static final C263080ACp Companion = C263080ACp.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IPreRtcInfo getPreRtcInfo();
}
