package com.bytedance.android.livesdk.chatroom.interact;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;

/* loaded from: classes34.dex */
public interface RadioStateCallback {
    void onGuestTalkStateUpdated(IBaseUser iBaseUser, boolean z);

    void onSilenceStateChanged(String str, boolean z);

    void onTalkStateUpdated(String str, boolean z);

    void onWaitingListChanged(List<ILinkPlayerInfoBridge> list);
}
