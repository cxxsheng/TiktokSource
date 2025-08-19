package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C1635960sZ5;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ScreenChatSendResponse extends FlexModel<ScreenChatSendResponse> {
    public static final C1635960sZ5 Companion = C1635960sZ5.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getIdentityLabel();

    long getLeftDiamond();

    long getMsgId();

    String getOrderId();

    int getShowIdentity();

    long getSkin();

    String getToast();

    IBaseUser getUser();

    void setIdentityLabel(IImageModel iImageModel);

    void setLeftDiamond(long j);

    void setMsgId(long j);

    void setOrderId(String str);

    void setShowIdentity(int i);

    void setSkin(long j);

    void setToast(String str);

    void setUser(IBaseUser iBaseUser);
}
