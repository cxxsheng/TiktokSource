package com.bytedance.android.gamecp.business;

import X.C1674880tZr;
import X.InterfaceC1674890tZs;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService;
import com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import java.lang.ref.WeakReference;
import kotlin.Pair;

/* loaded from: classes28.dex */
public final class GameCpVideoOuterService implements IGameCpVideoOuterService {
    public WeakReference<OnGameDetailPageHeightChangeListener> listenerRef;
    public WeakReference<Object> videoItemParamsRef;

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService
    public OnGameDetailPageHeightChangeListener getGameDetailPageHeightChangeListener() {
        WeakReference<OnGameDetailPageHeightChangeListener> weakReference = this.listenerRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService
    public Object getVideoItemParams() {
        WeakReference<Object> weakReference = this.videoItemParamsRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService
    public void setGameDetailPageHeightChangeListener(OnGameDetailPageHeightChangeListener onGameDetailPageHeightChangeListener) {
        this.listenerRef = new WeakReference<>(onGameDetailPageHeightChangeListener);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpVideoOuterService
    public void setVideoItemParams(String str, Object obj) {
        this.videoItemParamsRef = new WeakReference<>(obj);
        C1674880tZr c1674880tZr = InterfaceC1674890tZs.LIZ;
        if (str == null) {
            str = "";
        }
        c1674880tZr.getClass();
        if (!TextUtils.isEmpty(str)) {
            boolean zLJZL = HostProxy.getHostService().getHostVideoPlayerService().LJZL(obj);
            if (obj != null) {
                C1674880tZr.LIZIZ.put(str, new Pair<>(Boolean.valueOf(zLJZL), obj));
            }
        }
    }
}
