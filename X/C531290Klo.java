package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.Window;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostHeadSetDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMemoryWaringDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostOpenDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Klo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531290Klo extends AbstractC531300Klp implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        String strProvideContainerID;
        super.release();
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
            strProvideContainerID = "";
        }
        EventCenter.release(strProvideContainerID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0KkM] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        final String strProvideContainerID;
        WebView webView;
        long jLongValue;
        AppEvent appEventLIZ;
        XBaseRuntime instance;
        IHostMemoryWaringDepend iHostMemoryWaringDepend;
        XBaseRuntime instance2;
        IHostHeadSetDepend iHostHeadSetDepend;
        XBaseRuntime instance3;
        IHostOpenDepend iHostOpenDepend;
        InterfaceC531440Km3 interfaceC531440Km3;
        Fragment fragmentFindFragmentByTag;
        DialogFragment dialogFragment;
        Window window;
        Dialog dialog;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        InterfaceC531320Klr params = (InterfaceC531320Klr) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) provideContext(IContainerIDProvider.class);
        if (iContainerIDProvider == null || (strProvideContainerID = iContainerIDProvider.provideContainerID()) == null) {
            strProvideContainerID = "";
        }
        final String eventName = params.getEventName();
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) provideContext(IDLXBridgeMethod.JSEventDelegate.class);
        IESJsBridge iESJsBridge = (IESJsBridge) provideContext(IESJsBridge.class);
        if (iESJsBridge != null) {
            webView = iESJsBridge.getWebView();
        } else {
            webView = null;
        }
        AppEvent appEventLIZ2 = C531370Klw.LIZ(eventName);
        if (appEventLIZ2 != null) {
            appEventLIZ2.active();
        }
        if (eventName.length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
            return;
        }
        Number timestamp = params.getTimestamp();
        if (timestamp instanceof Number) {
            jLongValue = (long) asDouble(params.getTimestamp());
        } else if (timestamp instanceof Integer) {
            jLongValue = params.getTimestamp().longValue();
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
            return;
        }
        if (Intrinsics.areEqual(eventName, AppEvent.KeyboardStatusChange.getEventName())) {
            Context context = (Context) provideContext(Context.class);
            XBridgeMethodHelper.INSTANCE.getClass();
            final Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("BulletPopUp");
            } else {
                fragmentFindFragmentByTag = null;
            }
            if (fragmentFindFragmentByTag instanceof DialogFragment) {
                dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
            } else {
                dialogFragment = null;
            }
            AppEvent appEventLIZ3 = C531370Klw.LIZ(eventName);
            if (appEventLIZ3 != null && appEventLIZ3.isActive()) {
                if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || (window = dialog.getWindow()) == null) {
                    if (activityLIZ != null) {
                        window = activityLIZ.getWindow();
                    } else {
                        window = null;
                    }
                }
                C617760O4t.LIZIZ(context, window, new InterfaceC524090KaC() { // from class: X.0Klx
                    @Override // X.InterfaceC524090KaC
                    public final void LIZ(int i) {
                        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
                        Event event = new Event(AppEvent.KeyboardStatusChange.getEventName(), System.currentTimeMillis(), null);
                        Activity activity = activityLIZ;
                        Pair[] pairArr = new Pair[2];
                        double d = i;
                        if (activity != null) {
                            resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = activity.getApplicationContext().getResources();
                        } else {
                            resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                        }
                        Pair pair = TuplesKt.to("height", Integer.valueOf((int) ((d / resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics().density) + 0.5f)));
                        boolean z = false;
                        pairArr[0] = pair;
                        if (i != 0) {
                            z = true;
                        }
                        pairArr[1] = TuplesKt.to("visible", Boolean.valueOf(z));
                        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
                        EventCenter.enqueueEvent(event);
                    }
                });
            }
        } else if (Intrinsics.areEqual(eventName, AppEvent.AppStatusChange.getEventName())) {
            Context context2 = (Context) provideContext(Context.class);
            XBridgeMethodHelper.INSTANCE.getClass();
            Activity activityLIZ2 = XBridgeMethodHelper.LIZ(context2);
            XBaseRuntime instance4 = XBaseRuntime.Companion.getINSTANCE();
            if (instance4 != null && (interfaceC531440Km3 = instance4.LJIILIIL) != 0) {
                getContextProviderFactory();
                interfaceC531440Km3.LIZIZ(activityLIZ2, new InterfaceC1499020p0D() { // from class: X.0KkM
                    @Override // X.InterfaceC1499020p0D
                    public final void onHide() {
                        AppEvent appEventLIZ4 = C531370Klw.LIZ(eventName);
                        if (appEventLIZ4 != null && appEventLIZ4.isActive()) {
                            Event event = new Event(AppEvent.AppStatusChange.getEventName(), System.currentTimeMillis(), null);
                            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("active", Boolean.FALSE)));
                            EventCenter.enqueueEvent(event);
                        }
                    }

                    @Override // X.InterfaceC1499020p0D
                    public final void onShow() {
                        AppEvent appEventLIZ4 = C531370Klw.LIZ(eventName);
                        if (appEventLIZ4 != null && appEventLIZ4.isActive()) {
                            Event event = new Event(AppEvent.AppStatusChange.getEventName(), System.currentTimeMillis(), null);
                            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("active", Boolean.TRUE)));
                            EventCenter.enqueueEvent(event);
                        }
                    }
                });
            }
        } else if (Intrinsics.areEqual(eventName, AppEvent.GeckoResourceUpdated.getEventName())) {
            AppEvent appEventLIZ4 = C531370Klw.LIZ(eventName);
            if (appEventLIZ4 != null && appEventLIZ4.isActive() && (instance3 = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostOpenDepend = instance3.LIZLLL) != null) {
                iHostOpenDepend.registerGeckoUpdateListener(strProvideContainerID, new InterfaceC531520KmB() { // from class: X.0KK1
                    @Override // X.InterfaceC531520KmB
                    public final void LIZ(Object obj) {
                        Map map = (Map) obj;
                        Object obj2 = map.get("channel");
                        Object obj3 = "";
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        Object obj4 = map.get("version");
                        if (obj4 != null) {
                            obj3 = obj4;
                        }
                        Event event = new Event(AppEvent.GeckoResourceUpdated.getEventName(), System.currentTimeMillis(), null);
                        String str = strProvideContainerID;
                        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("channel", obj2), TuplesKt.to("version", obj3)));
                        event.setContainerID(str);
                        EventCenter.enqueueEvent(event);
                    }
                });
            }
        } else if (Intrinsics.areEqual(eventName, AppEvent.OnHeadSetPlug.getEventName())) {
            AppEvent appEventLIZ5 = C531370Klw.LIZ(eventName);
            if (appEventLIZ5 != null && appEventLIZ5.isActive() && (instance2 = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostHeadSetDepend = instance2.LJIILL) != null) {
                iHostHeadSetDepend.registerHeadSetListener(strProvideContainerID, new InterfaceC439390H4s() { // from class: X.0Klq
                    @Override // X.InterfaceC439390H4s
                    public final void LIZ(String type2, boolean z) {
                        String str;
                        Intrinsics.checkNotNullParameter(type2, "type");
                        Event event = new Event(AppEvent.OnHeadSetPlug.getEventName(), System.currentTimeMillis(), null);
                        String str2 = strProvideContainerID;
                        Pair[] pairArr = new Pair[2];
                        if (z) {
                            str = "in";
                        } else {
                            str = "out";
                        }
                        pairArr[0] = TuplesKt.to("state", str);
                        pairArr[1] = TuplesKt.to("type", type2);
                        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
                        event.setContainerID(str2);
                        EventCenter.enqueueEvent(event);
                    }
                });
            }
        } else if (Intrinsics.areEqual(eventName, AppEvent.MemoryWarning.getEventName()) && (appEventLIZ = C531370Klw.LIZ(eventName)) != null && appEventLIZ.isActive() && (instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostMemoryWaringDepend = instance.LJIILLIIL) != null) {
            iHostMemoryWaringDepend.registerMemoryWaringListener(strProvideContainerID, new InterfaceC531340Klt() { // from class: X.0KKC
                @Override // X.InterfaceC531340Klt
                public final void onTrimMemory(int i) {
                    Event event = new Event(AppEvent.MemoryWarning.getEventName(), System.currentTimeMillis(), null);
                    String str = strProvideContainerID;
                    event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("level", Integer.valueOf(i))));
                    event.setContainerID(str);
                    EventCenter.enqueueEvent(event);
                }
            });
        }
        Subscriber subscriber = new Subscriber(strProvideContainerID, jLongValue, null, webView);
        subscriber.setIdlJsEventDelegate(jSEventDelegate);
        EventCenter.registerSubscriber(subscriber, eventName);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531330Kls.class)), null, 2, null);
    }
}
