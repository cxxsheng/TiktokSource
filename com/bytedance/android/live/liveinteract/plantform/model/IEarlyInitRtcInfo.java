package com.bytedance.android.live.liveinteract.plantform.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.io.Serializable;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IEarlyInitRtcInfo extends FlexModel<IEarlyInitRtcInfo>, Serializable {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkmicMediaInfoBridge getMediaInfo();

    String getRtcAppId();

    boolean isInWaiting();

    void setInWaiting(boolean z);

    void setMediaInfo(ILinkmicMediaInfoBridge iLinkmicMediaInfoBridge);

    void setRtcAppId(String str);
}
