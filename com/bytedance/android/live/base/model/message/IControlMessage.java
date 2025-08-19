package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.message.IControlMessageBridge;

/* loaded from: classes27.dex */
public interface IControlMessage extends IBaseLiveMessage {
    long getAction();

    String getActionString(boolean z);

    IControlMessageBridge.IExtra getExtraInfo();
}
