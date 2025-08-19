package X;

import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.store.tabkit.monitor.TabKitAppMonitor;
import io.reactivex.Observable;

/* renamed from: X.0Ngc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604510Ngc {
    public boolean LIZ;

    public C604510Ngc() {
        TabKitAppMonitor.AppState appState;
        AppLifecycleObserver appLifecycleObserver;
        Observable<Boolean> observable = TabKitAppMonitor.LIZ;
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (appLifecycleObserver = iEShoppingService.getAppLifecycleObserver()) != null && appLifecycleObserver.isAppInBackground()) {
            appState = TabKitAppMonitor.AppState.BACKGROUND;
        } else {
            appState = TabKitAppMonitor.AppState.FOREGROUND;
        }
        this.LIZ = appState == TabKitAppMonitor.AppState.BACKGROUND;
    }
}
