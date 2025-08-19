package com.byted.cast.common.utils;

import com.byted.cast.common.bean.DramaBean;
import java.util.List;

/* loaded from: classes43.dex */
public class CommandUtils {
    public static DramaBean[] transferDramaListToArray(List<DramaBean> list) {
        if (list != null && list.size() != 0) {
            return (DramaBean[]) list.toArray(new DramaBean[0]);
        }
        return new DramaBean[0];
    }

    public static int getType(List<DramaBean> list) {
        if (list == null || list.size() == 0 || list.get(0).getMediaAssetBean() == null) {
            return 0;
        }
        return list.get(0).getMediaAssetBean().getMediaType();
    }
}
