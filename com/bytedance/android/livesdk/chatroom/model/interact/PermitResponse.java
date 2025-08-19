package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C261340A5x;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface PermitResponse extends FlexModel<PermitResponse> {
    public static final C261340A5x Companion = C261340A5x.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAccessToken();

    long getLinkMicId();

    String getLinkMicIdStr();

    String getRemoteLinkerSessionId();

    long getRivalLinkmicId();

    String getRivalLinkmicIdStr();

    String getRtcExtInfo();

    int getVendor();

    void setAccessToken(String str);

    void setLinkMicId(long j);

    void setLinkMicIdStr(String str);

    void setRemoteLinkerSessionId(String str);

    void setRivalLinkmicId(long j);

    void setRivalLinkmicIdStr(String str);

    void setRtcExtInfo(String str);

    void setVendor(int i);
}
