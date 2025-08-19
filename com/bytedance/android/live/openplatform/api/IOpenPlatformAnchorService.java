package com.bytedance.android.live.openplatform.api;

import X.C1469600oEl;
import X.InterfaceC1462190o2o;
import X.InterfaceC1462230o2s;
import X.InterfaceC1468860oDZ;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openplatform.api.OpenPlatformAnchorServiceDummy")
/* loaded from: classes25.dex */
public interface IOpenPlatformAnchorService extends IOpenPlatformService, IMiddlewareOpenPlatformAnchorService {
    void clearLocalKVCache();

    void clickAnchorToolbarMiniApp();

    void closeShelfManagementPage();

    LayerDescriptor<? extends LayerContext> getAnchorMiniAppWidgetDescriptor();

    int getCoexistComponent();

    LifecycleObserver getPreviewMiniAppWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String str, InterfaceC1468860oDZ interfaceC1468860oDZ);

    String getPreviewStarOrderId();

    boolean isMiniAppMounted();

    boolean isMorePanelMiniAppRedDotShowing();

    void mount(ShelfInfo shelfInfo);

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i);

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    void notifyMiniAppStopLinkCastResult(boolean z, JSONObject jSONObject, boolean z2);

    void openChoosePage(String str, String str2, InterfaceC1462190o2o interfaceC1462190o2o);

    void openCouponPage(Context context, int i, List<String> list);

    void openExplainCardSettingDialog(JSONObject jSONObject);

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    void openLiveCastingMiniApp();

    void openMiniApp(String str, C1469600oEl c1469600oEl);

    void openShelfManagementPage();

    void pauseLinkCastWhenSceneSwitched(int i, InterfaceC1462230o2s interfaceC1462230o2s);

    void recordMorePanelSnowFlakeShown();

    void recordSnowFlakeShown();

    void reportBubbleShow(String str, String str2);

    void reportDefaultOpenFirstExplainCardOn(String str, String str2);

    void reportExitMpBind(String str, String str2, String str3);

    void reportMpClick();

    void reportMpShow();

    void resumeLinkCastWhenSceneSwitched(InterfaceC1462230o2s interfaceC1462230o2s);

    void unmount();

    void updateMemoryStatus(int i, boolean z);
}
