package com.bytedance.android.livesdk.link.model;

import X.C0A0X;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IOpenChorusContent extends InterfaceC21248217yn<IOpenChorusContentBridge>, IOpenChorusContentBridge {
    public static final C0A0X Companion = C0A0X.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getSubSingerToast();
}
