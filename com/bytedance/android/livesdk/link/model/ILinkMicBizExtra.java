package com.bytedance.android.livesdk.link.model;

import X.C262230A9i;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBizExtra extends InterfaceC21248217yn<ILinkMicBizExtraBridge>, ILinkMicBizExtraBridge {
    public static final C262230A9i Companion = C262230A9i.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge
    IOpenGameConfig getOpenGameConfig();
}
