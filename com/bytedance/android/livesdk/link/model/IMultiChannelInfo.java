package com.bytedance.android.livesdk.link.model;

import X.C263060ACn;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiChannelInfo extends InterfaceC21248217yn<IMultiChannelInfoBridge>, IMultiChannelInfoBridge {
    public static final C263060ACn Companion = C263060ACn.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
