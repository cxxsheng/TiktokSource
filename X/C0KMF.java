package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KMF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KMF extends C0KM4 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        final IHostUserDepend hostUserDepend;
        XBaseRuntime instance2;
        IHostRouterDepend iHostRouterDepend;
        Object objValueOf;
        XBaseRuntime instance3;
        IHostRouterDepend iHostRouterDepend2;
        C0KMG params = (C0KMG) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime != null && (hostUserDepend = xBaseRuntime.getHostUserDepend()) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (hostUserDepend = instance.getHostUserDepend()) != null)) {
            boolean keepOpen = params.getKeepOpen();
            if (hostUserDepend.hasLogin()) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM6.class));
                C0KM6 c0km6 = (C0KM6) xBaseModelCreateXModel;
                c0km6.setStatus("loggedIn");
                c0km6.setAlreadyLoggedIn(Boolean.TRUE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                if (keepOpen) {
                    return;
                }
                XBaseRuntime xBaseRuntime2 = (XBaseRuntime) provideContext(XBaseRuntime.class);
                if ((xBaseRuntime2 == null || (iHostRouterDepend2 = xBaseRuntime2.LJI) == null) && ((instance3 = XBaseRuntime.Companion.getINSTANCE()) == null || (iHostRouterDepend2 = instance3.LJI) == null)) {
                    return;
                }
                iHostRouterDepend2.closeView(getContextProviderFactory(), type, "", false);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> context2 = params.getContext();
            if (context2 != null) {
                for (String str : context2.keySet()) {
                    linkedHashMap.put(str, String.valueOf(getXValue(context2, str)));
                }
            }
            IHostUserDepend.ILoginStatusCallback iLoginStatusCallback = new IHostUserDepend.ILoginStatusCallback() { // from class: X.0KM7
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend.ILoginStatusCallback
                public final void onFail() {
                    AppEvent appEvent = AppEvent.LoginStatusChange;
                    if (appEvent.isActive()) {
                        EventCenter.enqueueEvent(new Event(appEvent.getEventName(), System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", Boolean.FALSE))))));
                    }
                    CompletionBlock<C0KM6> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM6.class));
                    C0KM6 c0km62 = (C0KM6) xBaseModelCreateXModel2;
                    c0km62.setStatus("cancelled");
                    c0km62.setAlreadyLoggedIn(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend.ILoginStatusCallback
                public final void onSuccess() {
                    boolean zHasLogin = hostUserDepend.hasLogin();
                    AppEvent appEvent = AppEvent.LoginStatusChange;
                    if (appEvent.isActive()) {
                        Event event = new Event(appEvent.getEventName(), System.currentTimeMillis(), null);
                        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", Boolean.valueOf(zHasLogin))));
                        EventCenter.enqueueEvent(event);
                    }
                    if (zHasLogin) {
                        CompletionBlock<C0KM6> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM6.class));
                        C0KM6 c0km62 = (C0KM6) xBaseModelCreateXModel2;
                        c0km62.setStatus("loggedIn");
                        c0km62.setAlreadyLoggedIn(Boolean.FALSE);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        return;
                    }
                    CompletionBlock<C0KM6> completionBlock2 = callback;
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM6.class));
                    C0KM6 c0km63 = (C0KM6) xBaseModelCreateXModel3;
                    c0km63.setStatus("cancelled");
                    c0km63.setAlreadyLoggedIn(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                }
            };
            if (keepOpen) {
                hostUserDepend.login(activityLIZ, iLoginStatusCallback, linkedHashMap);
                objValueOf = Unit.INSTANCE;
            } else {
                IHostUserDepend.LoginParamsExt loginParamsExt = new IHostUserDepend.LoginParamsExt();
                loginParamsExt.setKeepOpen(keepOpen);
                hostUserDepend.login(activityLIZ, iLoginStatusCallback, linkedHashMap, loginParamsExt);
                XBaseRuntime xBaseRuntime3 = (XBaseRuntime) provideContext(XBaseRuntime.class);
                if ((xBaseRuntime3 != null && (iHostRouterDepend = xBaseRuntime3.LJI) != null) || ((instance2 = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostRouterDepend = instance2.LJI) != null)) {
                    objValueOf = Boolean.valueOf(iHostRouterDepend.closeView(getContextProviderFactory(), type, "", false));
                }
            }
            if (objValueOf != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
    }
}
