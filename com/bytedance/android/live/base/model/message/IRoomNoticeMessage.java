package com.bytedance.android.live.base.model.message;

/* loaded from: classes27.dex */
public interface IRoomNoticeMessage extends IBaseLiveMessage, IPublicScreenMessage {
    String getIntro();

    long getMillsDuration();

    String getNoticeTitle();

    String getReviewFailText();

    boolean isPassed();

    boolean isUpdate();

    void setIntro(String str);

    void setNoticeTitle(String str);

    void setUpdate(boolean z);
}
