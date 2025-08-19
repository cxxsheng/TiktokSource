package X;

import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0oEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1469380oEP extends InterfaceC1469390oEQ {
    void LIZLLL(JSONObject jSONObject, boolean z, boolean z2);

    boolean LJ();

    void LJI(String str, C1469600oEl c1469600oEl);

    void clickAnchorToolbarMiniApp();

    void closeShelfManagementPage();

    C069Z getAnchorMiniAppWidgetDescriptor();

    int getCoexistComponent();

    MemoryStatus getMemoryStatus();

    C1468750oDO getPreviewMiniAppWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String str, InterfaceC1468860oDZ interfaceC1468860oDZ);

    String getPreviewStarOrderId();

    void mount(ShelfInfo shelfInfo);

    void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i);

    void openChoosePage(String str, String str2, InterfaceC1462190o2o interfaceC1462190o2o);

    void openCouponPage(Context context, int i, List<String> list);

    void openExplainCardSettingDialog(JSONObject jSONObject);

    void openLiveCastingMiniApp();

    void openMiniApp(String str, C1469600oEl c1469600oEl);

    void openShelfManagementPage();

    void pauseLinkCastWhenSceneSwitched(int i, InterfaceC1462230o2s interfaceC1462230o2s);

    void reportBubbleShow(String str, String str2);

    void reportDefaultOpenFirstExplainCardOn(String str, String str2);

    void reportExitMpBind(String str, String str2, String str3);

    void reportMpClick();

    void reportMpShow();

    void resumeLinkCastWhenSceneSwitched(InterfaceC1462230o2s interfaceC1462230o2s);

    void unmount();

    void updateMemoryStatus(int i, boolean z);
}
