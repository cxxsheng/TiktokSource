package com.bytedance.android.livesdk.link.model;

import X.C263090ACq;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ICrossRoomRTCInfoContent extends InterfaceC21248217yn<com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent>, com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent {
    public static final C263090ACq Companion = C263090ACq.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ICrossRoomRTCInfoContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IMultiChannelInfo getMultiChannelInfo();

    IMultiChannelInfo getOtherMultiChannelInfo();

    IPreRtcInfo getPreRtcInfo();
}
