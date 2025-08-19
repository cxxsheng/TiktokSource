package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;

/* loaded from: classes27.dex */
public interface ILinkerMessage extends IBaseLiveMessage, IPublicScreenMessage {
    LinkerGuestInviteContent getGuestInviteContent();

    long getType();
}
