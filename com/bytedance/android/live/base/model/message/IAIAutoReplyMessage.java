package com.bytedance.android.live.base.model.message;

import java.util.Map;

/* loaded from: classes27.dex */
public interface IAIAutoReplyMessage extends IPublicScreenMessage, IBaseLiveMessage {
    IText getDisplayText();

    String getReplyContent();

    Long getReplyId();

    String getSchema();

    Map<String, String> getTag();
}
