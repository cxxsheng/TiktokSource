package com.bytedance.android.livesdk.browse;

import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveBrowserService implements ILiveBrowserService {
    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public void initAnnie() {
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public void xBridge3Adapter() {
        ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).xBridge3Adapter();
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public Uri createH5SchemeByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return AnnieHelper.createH5SchemeByUrl(url);
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public Uri createLynxSchemeByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return AnnieHelper.createLynxSchemeByUrl(url);
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public Observable<LiveSubscriberJsEvent> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Observable map = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(eventName).map(new AFunctionS463S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(66), 40));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges(event, t2);
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uri, commonLifecycle);
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridFragment(context, uri, commonLifecycle);
    }

    @Override // com.bytedance.android.livesdkapi.browse.ILiveBrowserService
    public HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uri, commonLifecycle);
    }
}
