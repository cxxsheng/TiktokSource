package com.bytedance.android.live.liveinteract.linkpanel.model;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.multilink.base.model.IActiveUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public class ActiveUser extends FlexModelBase<IActiveUser> implements IActiveUser {

    @SerializedName("is_active")
    public boolean isActive;

    @SerializedName("user")
    public IBaseUser user;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IActiveUser
    public IBaseUser getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IActiveUser
    public boolean isIsActive() {
        return this.isActive;
    }

    public ActiveUser() {
        super(IActiveUser.class);
    }
}
