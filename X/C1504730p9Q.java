package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgePlatformDataProcessorHolder;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0p9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504730p9Q extends BridgeMethod {
    public final XBridgeMethod a;
    public boolean b;
    public IBridgeMethod.Access c;
    public final /* synthetic */ XContextProviderFactory d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List<IPlatformDataProcessor> f;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a.getName();
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        this.a.release();
    }

    public final XBridgePlatformType LIZIZ() {
        KitType kitType;
        IKitViewService kitView;
        IBulletContainer iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
        if (iBulletContainer == null || (kitView = iBulletContainer.getKitView()) == null || (kitType = kitView.getKitType()) == null) {
            kitType = KitType.LYNX;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("platformType:");
        sb.append(kitType);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        int i = C1504720p9P.LIZIZ[kitType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return XBridgePlatformType.LYNX;
                }
                return XBridgePlatformType.WEB;
            }
            return XBridgePlatformType.RN;
        }
        return XBridgePlatformType.LYNX;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setNeedCallback(boolean z) {
        this.b = z;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.c = access;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, final IBridgeMethod.ICallback callback) {
        XReadableMap xReadableMapTransformJSONObjectToXReadableMap;
        IPlatformDataProcessor platformDataProcessor;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XBridgePlatformType xBridgePlatformTypeLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Call bridge method named:");
        sb.append(getName());
        sb.append(" with parameters:");
        sb.append(params);
        sb.append("，platform:");
        sb.append(xBridgePlatformTypeLIZIZ);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
        if (this.e && (platformDataProcessor = XBridgePlatformDataProcessorHolder.getPlatformDataProcessor(xBridgePlatformTypeLIZIZ)) != null && platformDataProcessor.matchPlatformType(xBridgePlatformTypeLIZIZ)) {
            xReadableMapTransformJSONObjectToXReadableMap = platformDataProcessor.transformJSONObjectToXReadableMap(params);
        } else {
            for (IPlatformDataProcessor iPlatformDataProcessor : this.f) {
                if (iPlatformDataProcessor.matchPlatformType(xBridgePlatformTypeLIZIZ)) {
                    xReadableMapTransformJSONObjectToXReadableMap = iPlatformDataProcessor.transformJSONObjectToXReadableMap(params);
                }
            }
            callback.onError(-3, "Unsupported platform type");
        }
        if (xReadableMapTransformJSONObjectToXReadableMap != null) {
            final XContextProviderFactory xContextProviderFactory = this.d;
            this.a.handle(xReadableMapTransformJSONObjectToXReadableMap, new XBridgeMethod.Callback() { // from class: X.0p4n
                @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                public final void invoke(Map<String, Object> data) {
                    Integer num;
                    int iIntValue;
                    String str;
                    Object objCreateFailure;
                    XBaseRuntime instance;
                    IHostLogDepend iHostLogDepend;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Object obj = data.get("code");
                    Unit unitReportJSBError = null;
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    Object obj2 = data.get("msg");
                    if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                        str = "";
                    }
                    try {
                        Object obj3 = data.get("data");
                        if (!TypeIntrinsics.isMutableMap(obj3) || (objCreateFailure = (Map) obj3) == null) {
                            objCreateFailure = new LinkedHashMap();
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xb.pla.bul.ut.XBridgeBulletTransformer$transform$1$transformICallbackToXBridgeCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = linkedHashMap;
                    }
                    if (iIntValue != 1) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        C1504730p9Q c1504730p9Q = this;
                        linkedHashMap2.put("code", Integer.valueOf(iIntValue));
                        linkedHashMap2.put(PushMessageHelper.ERROR_MESSAGE, str);
                        linkedHashMap2.put("method_name", c1504730p9Q.getName());
                        linkedHashMap2.put("bridge_data", objCreateFailure);
                        linkedHashMap2.put("platform", c1504730p9Q.LIZIZ().name());
                        IBridgeMethod.ICallback iCallback = callback;
                        Object objEmptyMap = data.get("data");
                        if (objEmptyMap == null) {
                            objEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        Intrinsics.checkNotNull(objEmptyMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        iCallback.onError(iIntValue, str, new JSONObject((Map) objEmptyMap));
                        C1504730p9Q c1504730p9Q2 = this;
                        XContextProviderFactory xContextProviderFactory2 = xContextProviderFactory;
                        try {
                            XBaseRuntime xBaseRuntime = (XBaseRuntime) c1504730p9Q2.d.provideInstance(XBaseRuntime.class);
                            if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                                unitReportJSBError = iHostLogDepend.reportJSBError(xContextProviderFactory2, linkedHashMap2);
                            }
                            Result.m1866constructorimpl(unitReportJSBError);
                            return;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.xb.pla.bul.ut.XBridgeBulletTransformer$transform$1$transformICallbackToXBridgeCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            return;
                        }
                    }
                    JSONObject jSONObject = new JSONObject(data);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Complete bridge method named ");
                    sb2.append(this.getName());
                    sb2.append(" with code:");
                    sb2.append(iIntValue);
                    sb2.append(" msg:");
                    sb2.append(str);
                    sb2.append(" and result:");
                    sb2.append(jSONObject);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb2));
                    callback.onComplete(jSONObject);
                }
            }, xBridgePlatformTypeLIZIZ);
            return;
        }
        callback.onError(-3, "Unsupported platform type");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504730p9Q(ContextProviderFactory contextProviderFactory, XBridgeMethod xBridgeMethod, XContextProviderFactory xContextProviderFactory, List list, boolean z) {
        IBridgeMethod.Access access;
        super(contextProviderFactory);
        this.d = xContextProviderFactory;
        this.e = z;
        this.f = list;
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1s
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IBulletContainer iBulletContainer = (IBulletContainer) this.LIZ.getContextProviderFactory().provideInstance(IBulletContainer.class);
                if (iBulletContainer != null) {
                    iBulletContainer.onEvent(new IEvent(eventName, xReadableMap) { // from class: X.0g1l
                        public final String LIZ;
                        public final JSONObject LIZIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        {
                            JSONObject jSONObjectXReadableMapToJSONObject;
                            this.LIZ = eventName;
                            this.LIZIZ = (xReadableMap == null || (jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) ? new JSONObject() : jSONObjectXReadableMapToJSONObject;
                        }
                    });
                }
            }
        });
        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0p5K
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                String sessionId;
                IBulletContainer iBulletContainer = (IBulletContainer) this.LIZ.getContextProviderFactory().provideInstance(IBulletContainer.class);
                if (iBulletContainer == null || (sessionId = iBulletContainer.getSessionId()) == null) {
                    return "";
                }
                return sessionId;
            }
        });
        xBridgeMethod.setProviderFactory(xContextProviderFactory);
        this.a = xBridgeMethod;
        int i = C1504720p9P.LIZ[xBridgeMethod.getAccess().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        access = IBridgeMethod.Access.PRIVATE;
                    } else {
                        access = IBridgeMethod.Access.SECURE;
                    }
                } else {
                    access = IBridgeMethod.Access.PUBLIC;
                }
            } else {
                access = IBridgeMethod.Access.PROTECT;
            }
        } else {
            access = IBridgeMethod.Access.PRIVATE;
        }
        this.c = access;
    }
}
