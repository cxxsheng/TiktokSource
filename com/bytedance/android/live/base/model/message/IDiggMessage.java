package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes27.dex */
public interface IDiggMessage extends IBaseLiveMessage {
    String getActionContentForAnchor();

    String getActionContentForAudience();

    IBaseUser getUser();

    boolean isCurUser(IBaseUser iBaseUser);
}
