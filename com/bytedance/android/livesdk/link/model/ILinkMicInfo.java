package com.bytedance.android.livesdk.link.model;

import X.C267600ATz;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicInfo extends InterfaceC21248217yn<com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo>, com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo {
    public static final C267600ATz Companion = C267600ATz.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkMicInfo, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getInteractId();

    String getInteractIdStr();

    String getRtcInfo();

    long getVendor();
}
