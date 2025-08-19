package X;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostHeadSetDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMemoryWaringDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Klv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531360Klv extends AbstractC531400Klz implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String strProvideContainerID;
        WebView webView;
        XBaseRuntime instance;
        IHostMemoryWaringDepend iHostMemoryWaringDepend;
        IHostHeadSetDepend iHostHeadSetDepend;
        IHostOpenDepend iHostOpenDepend;
        InterfaceC531440Km3 interfaceC531440Km3;
        IESJsBridge iESJsBridge;
        InterfaceC531430Km2 params = (InterfaceC531430Km2) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            boolean z = true;
            if (params.getEventName().length() == 0) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                return;
            }
            String eventName = params.getEventName();
            IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
            if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
                strProvideContainerID = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            XBridgeMethod.JsEventDelegate jsEventDelegate = (XBridgeMethod.JsEventDelegate) provideContext(XBridgeMethod.JsEventDelegate.class);
            if (strProvideContainerID.length() != 0) {
                z = false;
            }
            if (z && (iESJsBridge = (IESJsBridge) provideContext(IESJsBridge.class)) != null) {
                webView = iESJsBridge.getWebView();
            } else {
                webView = null;
            }
            AppEvent appEventLIZ = C531370Klw.LIZ(eventName);
            if (appEventLIZ != null) {
                appEventLIZ.unActive();
            }
            if (Intrinsics.areEqual(eventName, AppEvent.KeyboardStatusChange.getEventName())) {
                Context context = (Context) provideContext(Context.class);
                XBridgeMethodHelper.INSTANCE.getClass();
                C617760O4t.LIZJ(XBridgeMethodHelper.LIZ(context));
            } else if (Intrinsics.areEqual(eventName, AppEvent.AppStatusChange.getEventName())) {
                Context context2 = (Context) provideContext(Context.class);
                XBridgeMethodHelper.INSTANCE.getClass();
                Activity activityLIZ = XBridgeMethodHelper.LIZ(context2);
                XBaseRuntime instance2 = XBaseRuntime.Companion.getINSTANCE();
                if (instance2 != null && (interfaceC531440Km3 = instance2.LJIILIIL) != null) {
                    getContextProviderFactory();
                    interfaceC531440Km3.LIZJ(activityLIZ);
                }
            } else if (Intrinsics.areEqual(eventName, AppEvent.GeckoResourceUpdated.getEventName())) {
                XBaseRuntime instance3 = XBaseRuntime.Companion.getINSTANCE();
                if (instance3 != null && (iHostOpenDepend = instance3.LIZLLL) != null) {
                    iHostOpenDepend.unRegisterGeckoUpdateListener(strProvideContainerID);
                }
            } else if (Intrinsics.areEqual(eventName, AppEvent.OnHeadSetPlug.getEventName())) {
                XBaseRuntime instance4 = XBaseRuntime.Companion.getINSTANCE();
                if (instance4 != null && (iHostHeadSetDepend = instance4.LJIILL) != null) {
                    iHostHeadSetDepend.unRegisterHeadSetListener(strProvideContainerID);
                }
            } else if (Intrinsics.areEqual(eventName, AppEvent.MemoryWarning.getEventName()) && (instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostMemoryWaringDepend = instance.LJIILLIIL) != null) {
                iHostMemoryWaringDepend.unRegisterMemoryWaringListener(strProvideContainerID);
            }
            EventCenter.unregisterSubscriber(new Subscriber(strProvideContainerID, jCurrentTimeMillis, jsEventDelegate, webView), eventName);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531460Km5.class)), null, 2, null);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.ev.idl2.XUnsubscribeEventMethod", "h", "java/lang/NullPointerException", ProfileManager.VERSION);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        }
    }
}
