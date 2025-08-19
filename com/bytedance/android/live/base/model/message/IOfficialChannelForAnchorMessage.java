package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes27.dex */
public interface IOfficialChannelForAnchorMessage {
    IBaseUser getChannelUser();

    long getEndTimeStamp();
}
