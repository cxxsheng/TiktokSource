package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface ITextPieceUser extends FlexModel<ITextPieceUser> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getLeftAdditionalContent();

    String getPostfixString();

    String getPrefixString();

    /* synthetic */ String getRightAdditionalContent();

    /* synthetic */ boolean getSelfShowRealName();

    IBaseUser getUser();

    /* synthetic */ boolean getWithColon();

    boolean isWithColon();

    boolean selfShowRealName();

    void setUser(IBaseUser iBaseUser);

    void setWithColon(boolean z);
}
