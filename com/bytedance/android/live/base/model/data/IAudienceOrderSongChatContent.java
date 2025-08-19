package com.bytedance.android.live.base.model.data;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes51.dex */
public interface IAudienceOrderSongChatContent {
    IText getDisplayText();

    boolean getDisplayUserRole();

    IBaseUser getUserInfo();
}
