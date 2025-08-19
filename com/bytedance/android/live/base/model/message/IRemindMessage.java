package com.bytedance.android.live.base.model.message;

/* loaded from: classes27.dex */
public interface IRemindMessage extends IBaseLiveMessage {
    String getContent();

    IText getNoticeContent();

    int getNoticeType();

    void setContent(String str);

    void setNoticeType(int i);
}
