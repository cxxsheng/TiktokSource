package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;

/* loaded from: classes51.dex */
public interface IGiftPageBase {
    IImageModel getBackgroundImage();

    boolean getDisplay();

    String getEventName();

    List<IGift> getGifts();

    String getPageName();

    int getPageType();

    void setEventName(String str);

    void setGifts(List<? extends IGift> list);
}
