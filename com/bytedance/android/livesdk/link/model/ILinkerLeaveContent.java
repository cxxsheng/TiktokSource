package com.bytedance.android.livesdk.link.model;

import X.C263070ACo;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerLeaveContent extends InterfaceC21248217yn<ILinkerLeaveContentBridge>, ILinkerLeaveContentBridge {
    public static final C263070ACo Companion = C263070ACo.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    int getLeaveSource();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    List<IAnchorLinkUser> getLinkUsers();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    Map<Long, IRoomLinkerContent> getLinkerContentMap();

    IMultiChannelInfo getMultiChannelInfo();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getPreOnlineUsers();

    IPreRtcInfo getPreRtcInfo();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge
    long getVersion();
}
