package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KME, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KME extends AbstractC520180KLl {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        XBaseRuntime instance;
        IHostUserDepend hostUserDepend;
        InterfaceC520190KLm params = (InterfaceC520190KLm) xBaseParamModel;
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
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> context2 = params.getContext();
            if (context2 != null) {
                Iterator<Map.Entry<String, Object>> it = context2.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    linkedHashMap.put(key, String.valueOf(context2.get(key)));
                }
            }
            hostUserDepend.logout(activityLIZ, new IHostUserDepend.ILogoutStatusCallback() { // from class: X.0KLp
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend.ILogoutStatusCallback
                public final void onFail() {
                }

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostUserDepend.ILogoutStatusCallback
                public final void onSuccess() {
                    AppEvent appEvent = AppEvent.LoginStatusChange;
                    if (appEvent.isActive()) {
                        EventCenter.enqueueEvent(new Event(appEvent.getEventName(), System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", Boolean.FALSE))))));
                    }
                    CompletionBlock<InterfaceC520210KLo> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC520210KLo.class));
                    ((InterfaceC520210KLo) xBaseModelCreateXModel).setStatus("loggedOut");
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                }
            }, linkedHashMap);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
    }
}
