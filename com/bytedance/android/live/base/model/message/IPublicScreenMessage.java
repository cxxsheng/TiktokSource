package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;

/* loaded from: classes51.dex */
public interface IPublicScreenMessage {
    IPublicAreaCommon getOrInitPublicAreaCommon();

    IBaseUser getUserInMessage();
}
