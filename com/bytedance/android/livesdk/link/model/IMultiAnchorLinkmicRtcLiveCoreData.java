package com.bytedance.android.livesdk.link.model;

import X.C0AU3;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiAnchorLinkmicRtcLiveCoreData extends InterfaceC21248217yn<IMultiAnchorLinkmicRtcLiveCoreDataBridge>, IMultiAnchorLinkmicRtcLiveCoreDataBridge {
    public static final C0AU3 Companion = C0AU3.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicRtcLiveCoreDataBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<IAnchorLinkUser> getAnchorUserList();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
