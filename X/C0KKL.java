package X;

import android.app.Activity;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0KKL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKL extends C0KKJ {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        Object objValueOf;
        IHostRouterDepend iHostRouterDependLJI;
        C0KKK params = (C0KKK) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context is null", null, 4, null);
            return;
        }
        Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
        if (activity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        XBaseRuntime.INSTANCE.getClass();
        final IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
        if (iHostUserDepend != null) {
            boolean keepOpen = params.getKeepOpen();
            if (iHostUserDepend.hasLogin()) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KKI.class));
                C0KKI c0kki = (C0KKI) xBaseModelCreateXModel;
                c0kki.setStatus("loggedIn");
                c0kki.setAlreadyLoggedIn(Boolean.TRUE);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                if (keepOpen || (iHostRouterDependLJI = C0KVJ.LJI()) == null) {
                    return;
                }
                iHostRouterDependLJI.closeView(bridgeContext, "", false);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> context = params.getContext();
            if (context != null) {
                for (String str : context.keySet()) {
                    linkedHashMap.put(str, String.valueOf(context.get(str)));
                }
            }
            IHostUserDepend.ILoginStatusCallback iLoginStatusCallback = new IHostUserDepend.ILoginStatusCallback() { // from class: X.0KKH
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend.ILoginStatusCallback
                public final void onFail() {
                    AppEvent appEvent = AppEvent.LoginStatusChange;
                    if (appEvent.isActive()) {
                        Event event = new Event(appEvent.getEventName(), System.currentTimeMillis(), null);
                        Boolean bool = Boolean.FALSE;
                        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", bool)));
                        EventCenter.enqueueEvent(event);
                        Event event2 = new Event(appEvent.getEventName(), System.currentTimeMillis(), null);
                        event2.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", bool)));
                        EventCenter.enqueueEvent(event2);
                    }
                    CompletionBlock<C0KKI> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KKI.class));
                    C0KKI c0kki2 = (C0KKI) xBaseModelCreateXModel2;
                    c0kki2.setStatus("cancelled");
                    c0kki2.setAlreadyLoggedIn(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend.ILoginStatusCallback
                public final void onSuccess() {
                    boolean zHasLogin = iHostUserDepend.hasLogin();
                    AppEvent appEvent = AppEvent.LoginStatusChange;
                    if (appEvent.isActive()) {
                        Event event = new Event(appEvent.getEventName(), System.currentTimeMillis(), null);
                        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", Boolean.valueOf(zHasLogin))));
                        EventCenter.enqueueEvent(event);
                    }
                    if (zHasLogin) {
                        CompletionBlock<C0KKI> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KKI.class));
                        C0KKI c0kki2 = (C0KKI) xBaseModelCreateXModel2;
                        c0kki2.setStatus("loggedIn");
                        c0kki2.setAlreadyLoggedIn(Boolean.FALSE);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        return;
                    }
                    CompletionBlock<C0KKI> completionBlock2 = callback;
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KKI.class));
                    C0KKI c0kki3 = (C0KKI) xBaseModelCreateXModel3;
                    c0kki3.setStatus("cancelled");
                    c0kki3.setAlreadyLoggedIn(Boolean.FALSE);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                }
            };
            if (keepOpen) {
                iHostUserDepend.login(activity, iLoginStatusCallback, linkedHashMap);
                objValueOf = Unit.INSTANCE;
            } else {
                IHostUserDepend.LoginParamsExt loginParamsExt = new IHostUserDepend.LoginParamsExt();
                loginParamsExt.setKeepOpen(keepOpen);
                iHostUserDepend.login(activity, iLoginStatusCallback, linkedHashMap, loginParamsExt);
                IHostRouterDepend iHostRouterDependLJI2 = C0KVJ.LJI();
                if (iHostRouterDependLJI2 != null) {
                    objValueOf = Boolean.valueOf(iHostRouterDependLJI2.closeView(bridgeContext, "", false));
                }
            }
            if (objValueOf != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
    }
}
