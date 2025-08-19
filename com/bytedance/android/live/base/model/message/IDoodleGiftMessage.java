package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes51.dex */
public interface IDoodleGiftMessage extends IBaseLiveMessage {
    IBaseUser getFromUser();

    void setFromUser(IBaseUser iBaseUser);
}
