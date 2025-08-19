package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.api.IImageModel;

/* loaded from: classes27.dex */
public interface IPublicAreaHoverMessage extends IBaseLiveMessage, IPublicScreenMessage {
    int getHeight();

    IImageModel getHoverImage();

    int getHoverPriority();

    String getMainContent();

    String getScene();

    String getSubContent();

    void setHeight(int i);

    void setHoverPriority(int i);

    void setMainContent(String str);

    void setScene(String str);

    void setSubContent(String str);
}
