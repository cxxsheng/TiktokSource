package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C315530CIi;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IOrderSingMVInfo extends FlexModel<IOrderSingMVInfo> {
    public static final C315530CIi Companion = new Object() { // from class: X.0CIi
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IMVBaseInfo getMvBaseInfo();

    int getMvType();

    int getPlayStatus();

    String getUserId();

    boolean isHighQuality();

    boolean isLocked();

    void setMvBaseInfo(IMVBaseInfo iMVBaseInfo);
}
