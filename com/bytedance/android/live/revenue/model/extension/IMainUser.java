package com.bytedance.android.live.revenue.model.extension;

import X.C260440A2l;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainUser extends InterfaceC21248217yn<IBaseUser>, IBaseUser {
    public static final C260440A2l Companion = C260440A2l.LIZ;

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ IImageModel getAvatarThumb();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getId();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ String getSafeNicName();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ String getWebcastUid();

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setAvatarThumb(IImageModel iImageModel);

    void setId(long j);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setSafeNicName(String str);

    @Override // com.bytedance.android.live.base.model.user.IBaseUser
    /* synthetic */ void setWebcastUid(String str);
}
