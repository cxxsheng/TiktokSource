package com.bytedance.android.livesdk.floatview.inner;

import X.C0CIT;
import X.C914040Zmh;
import X.C914140Zmr;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class InnerLiveFloatWindowOuterService implements IInnerLiveFloatWindowService {
    private final List<IInnerFloatWindowManager> getManagers() {
        if (TTLiveService.getLiveService() == null) {
            return null;
        }
        return C914140Zmr.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService, com.bytedance.android.livesdkapi.service.IMiddlewareInnerLiveFloatWindowService
    public boolean floatWindowIsShowing() {
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return false;
        }
        for (IInnerFloatWindowManager iInnerFloatWindowManager : managers) {
            if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.floatWindowIsShowing()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService
    public String getFloatWindowTag() {
        IInnerFloatWindowSceneInterceptor iInnerFloatWindowSceneInterceptor;
        String strTag;
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return "";
        }
        Iterator<IInnerFloatWindowManager> it = managers.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IInnerFloatWindowManager next = it.next();
            if (next != null && next.LLLLIIL()) {
                if (!(next instanceof IInnerFloatWindowSceneInterceptor) || (iInnerFloatWindowSceneInterceptor = (IInnerFloatWindowSceneInterceptor) next) == null || (strTag = iInnerFloatWindowSceneInterceptor.tag()) == null) {
                    break;
                }
                return strTag;
            }
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService
    public void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return;
        }
        for (IInnerFloatWindowManager iInnerFloatWindowManager : managers) {
            if (iInnerFloatWindowManager != null) {
                iInnerFloatWindowManager.addVideoFloatManagerListener(videoFloatManagerListener);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService
    public void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return;
        }
        for (IInnerFloatWindowManager iInnerFloatWindowManager : managers) {
            if (iInnerFloatWindowManager != null) {
                iInnerFloatWindowManager.removeVideoFloatManagerListener(videoFloatManagerListener);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService
    public void dismissFloatWindow(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return;
        }
        for (IInnerFloatWindowManager iInnerFloatWindowManager : managers) {
            if (iInnerFloatWindowManager != null && iInnerFloatWindowManager.LLLLIIL()) {
                IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(iInnerFloatWindowManager, 0L, null, false, 7, null);
                C914040Zmh.LIZ(reason);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareInnerLiveFloatWindowService
    public void showLiveSteamFloatWindow(IRoom iRoom, C0CIT floatWindowConfig) {
        Intrinsics.checkNotNullParameter(floatWindowConfig, "floatWindowConfig");
        List<IInnerFloatWindowManager> managers = getManagers();
        if (managers == null) {
            return;
        }
        for (IInnerFloatWindowManager iInnerFloatWindowManager : managers) {
            if (iInnerFloatWindowManager instanceof VideoWatchingInnerFloatWindowManager) {
                ((VideoWatchingInnerFloatWindowManager) iInnerFloatWindowManager).showFloat(iRoom, floatWindowConfig);
            }
        }
    }
}
