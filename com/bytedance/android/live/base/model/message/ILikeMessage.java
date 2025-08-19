package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.data.DisplayControlInfo;

/* loaded from: classes27.dex */
public interface ILikeMessage extends IDiggMessage, IPublicScreenMessage {
    DisplayControlInfo getLikeDisplayInfo();

    String getLinkmicGuestUid();

    String getScene();

    long getTotal();
}
