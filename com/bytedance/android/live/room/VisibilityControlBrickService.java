package com.bytedance.android.live.room;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public class VisibilityControlBrickService implements IVisibilityControlBrickService {
    public final Map<Integer, IVisibilityControlService> mLiveViewControlServiceMap = new LinkedHashMap();

    @Override // com.bytedance.android.live.room.api.IVisibilityControlBrickService
    public IVisibilityControlService provideVisibilityControlService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        IVisibilityControlService iVisibilityControlService = this.mLiveViewControlServiceMap.get(Integer.valueOf(dataCenter.hashCode()));
        if (iVisibilityControlService == null) {
            VisibilityControlService visibilityControlService = new VisibilityControlService();
            this.mLiveViewControlServiceMap.put(Integer.valueOf(dataCenter.hashCode()), visibilityControlService);
            return visibilityControlService;
        }
        return iVisibilityControlService;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlBrickService
    public void releaseService(DataCenter dataCenter) {
        if (dataCenter == null) {
            return;
        }
        String strLIZ = VisibilityControlService.Companion.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start do PlayerControlBrickService release for dataCenter:");
        sb.append(dataCenter.hashCode());
        ALogger.w(strLIZ, StringBuilderCache.release(sb));
        IVisibilityControlService iVisibilityControlService = this.mLiveViewControlServiceMap.get(Integer.valueOf(dataCenter.hashCode()));
        if (iVisibilityControlService != null) {
            iVisibilityControlService.releaseService();
        }
        this.mLiveViewControlServiceMap.remove(Integer.valueOf(dataCenter.hashCode()));
    }
}
