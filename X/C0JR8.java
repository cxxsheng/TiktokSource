package X;

import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpNormalPickerCallback;
import com.minigame.merge.miniapp.WebViewManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;

/* renamed from: X.0JR8, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JR8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ C0JR7 c;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC495850JPw interfaceC495850JPw = this.c.LJ;
        if (interfaceC495850JPw == null) {
            AppBrandLogger.e("tmg_ShowPickerViewHandler", "current render is null");
            this.c.invokeHandler("current render is null");
            return;
        }
        FragmentActivity currentActivity = interfaceC495850JPw.getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            AppBrandLogger.e("tmg_ShowPickerViewHandler", "activity is null");
            this.c.invokeHandler("activity is null");
        } else if (currentActivity.isFinishing()) {
            AppBrandLogger.e("tmg_ShowPickerViewHandler", "activity is finishing");
            this.c.invokeHandler("activity is finishing");
        } else {
            ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showPickerView(currentActivity, this.c.LIZIZ, this.a, this.b, null, new BdpNormalPickerCallback<String>() { // from class: X.0JR9
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                public final void onCancel() {
                    AppBrandLogger.d("tmg_ShowPickerViewHandler", "ShowPickerViewHandler2 onCancel");
                    WebViewManager webViewManager = (WebViewManager) this.LIZ.c.LIZ.getService(WebViewManager.class);
                    int webViewId = this.LIZ.c.LJ.getWebViewId();
                    C0JR7 c0jr7 = this.LIZ.c;
                    webViewManager.invokeHandler(webViewId, c0jr7.LIZJ, c0jr7.LJIIIZ(-1, true));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                public final void onDismiss() {
                    AppBrandLogger.d("tmg_ShowPickerViewHandler", "ShowPickerViewHandler2 onDismiss");
                    WebViewManager webViewManager = (WebViewManager) this.LIZ.c.LIZ.getService(WebViewManager.class);
                    int webViewId = this.LIZ.c.LJ.getWebViewId();
                    C0JR7 c0jr7 = this.LIZ.c;
                    webViewManager.invokeHandler(webViewId, c0jr7.LIZJ, c0jr7.LJIIIZ(-1, true));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
                public final void onFailure(String str) {
                    AppBrandLogger.d("tmg_ShowPickerViewHandler", "ShowPickerViewHandler2 onFailure");
                    WebViewManager webViewManager = (WebViewManager) this.LIZ.c.LIZ.getService(WebViewManager.class);
                    int webViewId = this.LIZ.c.LJ.getWebViewId();
                    C0JR7 c0jr7 = this.LIZ.c;
                    webViewManager.invokeHandler(webViewId, c0jr7.LIZJ, c0jr7.LJIIIZ(-1, true));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpNormalPickerCallback
                public final void onItemPicked(int i, String str) {
                    AppBrandLogger.d("tmg_ShowPickerViewHandler", "ShowPickerViewHandler2 onItemPicked index ", Integer.valueOf(i), " item ", str);
                    WebViewManager webViewManager = (WebViewManager) this.LIZ.c.LIZ.getService(WebViewManager.class);
                    int webViewId = this.LIZ.c.LJ.getWebViewId();
                    C0JR7 c0jr7 = this.LIZ.c;
                    webViewManager.invokeHandler(webViewId, c0jr7.LIZJ, c0jr7.LJIIIZ(i, false));
                }
            });
        }
    }

    public C0JR8(C0JR7 c0jr7, int i, List list) {
        this.c = c0jr7;
        this.a = i;
        this.b = list;
    }
}
