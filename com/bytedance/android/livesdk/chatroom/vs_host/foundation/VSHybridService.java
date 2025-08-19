package com.bytedance.android.livesdk.chatroom.vs_host.foundation;

import X.AbstractC1419370mvk;
import X.C07VH;
import X.C1705606fL;
import X.C5790027l;
import X.InterfaceC18425073k;
import Y.AFunctionS439S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class VSHybridService implements InterfaceC18425073k, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18425073k
    public final void dismissAllWebDialogs(Activity activity) {
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            iBaseBrowserService.dismissAllWebDialogs(activity);
        }
    }

    @Override // X.InterfaceC18425073k
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildFullScreenWebPage(context, "https://www.cac.gov.cn/2017-08/25/c_1121541842.htm").jump();
    }

    @Override // X.InterfaceC18425073k
    public final void LIZLLL(C1705606fL c1705606fL) {
        if (c1705606fL != null) {
            c1705606fL.EV(((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).provideBridgeSupportWidgetClass(), false, false);
        }
    }

    @Override // X.InterfaceC18425073k
    public final String appendCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).appendCommonParams(url);
    }

    @Override // X.InterfaceC18425073k
    public final Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(factory);
    }

    @Override // X.InterfaceC18425073k
    public final Observable<Pair<String, Map<String, Object>>> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Observable map = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(eventName).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(439), 26));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC18425073k
    public final DialogFragment LIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uri, null);
    }

    @Override // X.InterfaceC18425073k
    public final Uri LIZJ(Uri uri, String value) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(value, "value");
        return C5790027l.LIZIZ(uri, "url", value);
    }

    @Override // X.InterfaceC18425073k
    public final void sendJsEvent(String str, JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("ticket_unpaid", param);
    }

    @Override // X.InterfaceC18425073k
    public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uri, commonLifecycle);
    }

    @Override // X.InterfaceC18425073k
    public final HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridFragment(context, uri, commonLifecycle);
    }

    @Override // X.InterfaceC18425073k
    public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uri, commonLifecycle, null, onDismissListener);
    }
}
