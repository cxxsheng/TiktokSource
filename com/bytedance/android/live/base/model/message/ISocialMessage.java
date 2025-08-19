package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes27.dex */
public interface ISocialMessage extends IBaseLiveMessage, IPublicScreenMessage {
    long LJIIZILJ();

    long getAction();

    String getActionContent();

    IBaseUser getUser();

    void setAction(long j);
}
