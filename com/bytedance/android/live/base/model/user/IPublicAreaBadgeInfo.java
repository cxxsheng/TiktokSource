package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public interface IPublicAreaBadgeInfo {
    Map<Long, IImageModel> badgeInfoMap();

    List<Long> badgeList();

    List<IDslBadgeList> dslBadgeList();

    List<PublicAreaBadge> getPublicAreaBadgeList();

    void setPublicAreaBadgeList(List<PublicAreaBadge> list);
}
