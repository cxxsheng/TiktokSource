package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.Map;

/* loaded from: classes27.dex */
public interface IPinMessage {
    boolean canPin();

    Map<String, String> getBuriedPoint();

    String getMessageMethod();

    long getPinBaseMessageId();

    long getPinCommenterId();

    long getPinMessageShowArea();

    IBaseUser getPinUser();
}
