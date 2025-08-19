package X;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalLynxComponentAdapter;
import com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0OCN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCN implements IMarketingLiveLynxViewService {
    public IExternalLynxComponentAdapter LIZ;

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final void release() {
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.LIZ;
        if (iExternalLynxComponentAdapter != null) {
            iExternalLynxComponentAdapter.release();
        }
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final View getKitView() {
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.LIZ;
        if (iExternalLynxComponentAdapter != null) {
            return iExternalLynxComponentAdapter.getImplView();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final View getView() {
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.LIZ;
        if (iExternalLynxComponentAdapter != null) {
            return iExternalLynxComponentAdapter.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final void updateGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.LIZ;
        if (iExternalLynxComponentAdapter != null) {
            iExternalLynxComponentAdapter.updateBusinessGlobalProps(data);
        }
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final void sendJSEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.LIZ;
        if (iExternalLynxComponentAdapter != null) {
            if (obj == null) {
                obj = Unit.INSTANCE;
            }
            iExternalLynxComponentAdapter.sendJsEvent(eventName, obj);
        }
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final void renderTemplate(String url, Map<String, ? extends Object> map) {
        IExternalLynxComponentAdapter iExternalLynxComponentAdapter;
        Uri uri;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() > 0 && (iExternalLynxComponentAdapter = this.LIZ) != null) {
            if (!StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
                try {
                    uri = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    url = uri.getQueryParameter("url");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.mar.ecm46", "grea1ur", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (url == null) {
                    url = uri.getQueryParameter("surl");
                    if (url == null) {
                        url = "";
                    }
                }
            }
            iExternalLynxComponentAdapter.renderTemplate(url, map);
        }
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public final IMarketingLiveLynxViewService createLynxComponent(Activity activity, String url, final C0OCT callback) {
        IExternalHybridServiceAdapter iExternaHybridService;
        IExternalLynxComponentAdapter iExternalLynxComponentAdapterCreateLynxComponent;
        ComponentActivity componentActivity;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            return null;
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (iExternaHybridService = iAdapterService.getIExternaHybridService()) != null && (iExternalLynxComponentAdapterCreateLynxComponent = iExternaHybridService.createLynxComponent(activity, url, new IExternalLiveLynxCallbackAdapter() { // from class: X.0OCS
            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                return true;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onRuntimeReady(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onScrollStart(View lynxView, IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo info) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onScrollStop(View lynxView, IExternalLiveLynxCallbackAdapter.LiveLynxScrollInfo info) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onTemplateLoaded(View view, boolean z) {
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onTemplateLoaded(View view, boolean z, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onFirstScreen(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                callback.onFirstScreen(lynxView);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onLoadSuccess(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                callback.onLoadSuccess(lynxView);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                callback.onFallback(i, errorMessage);
                return false;
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                callback.onInnerFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onLoadFailed(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                callback.onLoadFailed();
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onPageStart(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                callback.LIZ(lynxView);
            }

            @Override // com.bytedance.android.ec.adapter.api.browser.IExternalLiveLynxCallbackAdapter
            public final void onReceivedError(View lynxView, String str) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                callback.onReceivedError(lynxView, str);
            }
        }, true)) != null) {
            iExternalLynxComponentAdapterCreateLynxComponent.registerCrashMonitor();
            if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0OCP
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        IExternalLynxComponentAdapter iExternalLynxComponentAdapter = this.a.LIZ;
                        if (iExternalLynxComponentAdapter != null) {
                            iExternalLynxComponentAdapter.release();
                        }
                        lifecycle.removeObserver(this);
                    }
                });
            }
            this.LIZ = iExternalLynxComponentAdapterCreateLynxComponent;
        }
        return this;
    }
}
