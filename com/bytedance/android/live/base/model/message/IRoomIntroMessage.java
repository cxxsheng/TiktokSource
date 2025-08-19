package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;

/* loaded from: classes25.dex */
public interface IRoomIntroMessage extends IBaseLiveMessage, IPublicScreenMessage {
    IImageModel getAvatar();

    IBaseUser getCurrentUser();

    String getIntro();

    List<IRoomIntroLabel> getLabelV2();

    int getStyle();

    IBaseUser getUser();

    Long getVideoId();

    String getVideoTitle();

    void setCurrentUser(IBaseUser iBaseUser);

    void setIntro(String str);
}
