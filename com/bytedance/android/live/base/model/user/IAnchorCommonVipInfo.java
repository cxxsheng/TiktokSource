package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import java.util.Map;

/* loaded from: classes39.dex */
public interface IAnchorCommonVipInfo {
    IImageModel getIconOnDoubleEntrance();

    IImageModel getIconOnSingleEntrance();

    String getJumpSchema();

    Map<String, String> getLogMap();

    long getVipType();

    boolean isJoinCommonVip();

    boolean showVipEntrance();
}
