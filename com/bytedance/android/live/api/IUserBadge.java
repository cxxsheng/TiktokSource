package com.bytedance.android.live.api;

import java.util.Map;

/* loaded from: classes52.dex */
public interface IUserBadge {
    Map<Integer, ? extends IImageModel> getIcons();

    String getTitle();

    IImageModel getToShowIcon();
}
