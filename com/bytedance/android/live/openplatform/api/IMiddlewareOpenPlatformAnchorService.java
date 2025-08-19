package com.bytedance.android.live.openplatform.api;

import X.InterfaceC314650CEy;
import android.view.Surface;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openplatform.api.OpenPlatformAnchorServiceDummy")
/* loaded from: classes52.dex */
public interface IMiddlewareOpenPlatformAnchorService extends IMiddlewareOpenPlatformService, IService {
    MemoryStatus getMemoryStatus();

    void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i);

    void notifyMiniAppStopLinkCastResult(boolean z, JSONObject jSONObject, boolean z2);

    void openLiveCastingMiniApp();

    void pauseLinkCastWhenSceneSwitched(int i, InterfaceC314650CEy interfaceC314650CEy);

    void resumeLinkCastWhenSceneSwitched(InterfaceC314650CEy interfaceC314650CEy);
}
