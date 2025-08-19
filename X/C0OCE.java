package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallLayoutPreloadAB;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OCE, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCE implements IHybridECSdkService {
    public static final C0OCE LIZ = new C0OCE();

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final IECFontService LIZJ() {
        return (IECFontService) ECSdk.INSTANCE.getService(IECFontService.class);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final int getHomePageMallSource() {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.getHomePageMallSource();
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final void LIZ() {
        IECVideoHostService iECHostVideoService;
        IECVideoPlayerPoolManager eCVideoPlayerPoolManager;
        String strAvSceneConvert2String = AVScene.Companion.avSceneConvert2String(AVScene.MALL);
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null && (iECHostVideoService = iEShoppingHostService.getIECHostVideoService()) != null && (eCVideoPlayerPoolManager = iECHostVideoService.getECVideoPlayerPoolManager()) != null) {
            eCVideoPlayerPoolManager.releaseSomeScene(strAvSceneConvert2String);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final List getLynxBehaviors() {
        List<?> behaviorList;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (behaviorList = iEShoppingService.getBehaviorList()) != null && !behaviorList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : behaviorList) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final void hideTaskBanner(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.hideTaskBanner(containerId);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final void switchBannerVisible(String str, boolean z) {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.switchBannerVisible(str, z);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final void LIZIZ(String eventName, JSONObject params) {
        IExternalHybridServiceAdapter iExternaHybridService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null) {
            iExternaHybridService.enqueueEvent(eventName, params);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final View LJ(FragmentActivity context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (MallLayoutPreloadAB.LIZ()) {
            return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ECMallFragmentNitaView"), i, context, false, 4, null);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final View LIZLLL(Context context, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            return iEShoppingService.getViewByAsyncInflater(context, i, viewGroup, false);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService
    public final String showTaskBanner(Context context, Map<String, ? extends Object> map, FrameLayout frameLayout) {
        String strShowTaskBanner;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService == null || (strShowTaskBanner = iEShoppingService.showTaskBanner(context, map, frameLayout)) == null) {
            return "";
        }
        return strShowTaskBanner;
    }
}
