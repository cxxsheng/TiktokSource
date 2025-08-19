package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostLogDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.exception.IllegalInputParamException;
import com.bytedance.ies.xbridge.exception.IllegalOperationException;
import com.bytedance.ies.xbridge.exception.IllegalOutputParamException;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504690p9M implements IIDLGenericBridgeMethod<Object, Object> {
    public Function1<Object, ? extends Object> a;
    public Function1<Object, ? extends Object> b;
    public final Class<?> c;
    public final ContextProviderFactory d;
    public final IDLXBridgeMethod e;
    public final IBridgeMethod.Access f;
    public final /* synthetic */ XContextProviderFactory g;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod
    public final IIDLGenericBridgeMethod.ICallback Qj(C1504780p9V proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        return proxy;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod
    public final Class<?> getInnerClassType() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.e.getName();
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.e.release();
    }

    public final XBridgePlatformType LIZ() {
        KitType kitType;
        IKitViewService kitView;
        IBulletContainer iBulletContainer = (IBulletContainer) this.d.provideInstance(IBulletContainer.class);
        if (iBulletContainer == null || (kitView = iBulletContainer.getKitView()) == null || (kitType = kitView.getKitType()) == null) {
            kitType = KitType.RN;
        }
        int i = C1504700p9N.LIZIZ[kitType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return XBridgePlatformType.RN;
                }
                return XBridgePlatformType.WEB;
            }
            return XBridgePlatformType.RN;
        }
        return XBridgePlatformType.LYNX;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod
    public final void setLocalInputConverter(Function1<Object, ? extends Object> converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.a = converter;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod
    public final void setLocalOutputConverter(Function1<Object, ? extends Object> converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.b = converter;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod
    public final void Nz(Object params, final IIDLGenericBridgeMethod.ICallback<Object> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XBridgePlatformType xBridgePlatformTypeLIZ = LIZ();
        final XContextProviderFactory xContextProviderFactory = this.g;
        IDLXBridgeMethod.Callback callback2 = new IDLXBridgeMethod.Callback() { // from class: X.0p4o
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.Callback
            public final void invoke(Map<String, ? extends Object> data) {
                Integer num;
                int iIntValue;
                String str;
                Object objCreateFailure;
                XBaseRuntime instance;
                IHostLogDepend iHostLogDepend;
                Intrinsics.checkNotNullParameter(data, "data");
                Object obj = data.get("code");
                Function1<Object, ? extends Object> function1 = null;
                unitReportJSBError = null;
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
                    if (!(obj3 instanceof Map) || (objCreateFailure = (Map) obj3) == null) {
                        objCreateFailure = new LinkedHashMap();
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$transformICallbackToXBridgeCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = linkedHashMap;
                }
                if (iIntValue != 1) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C1504690p9M c1504690p9M = this;
                    linkedHashMap2.put("code", Integer.valueOf(iIntValue));
                    linkedHashMap2.put(PushMessageHelper.ERROR_MESSAGE, str);
                    linkedHashMap2.put("method_name", c1504690p9M.getName());
                    linkedHashMap2.put("bridge_data", objCreateFailure);
                    linkedHashMap2.put("platform", c1504690p9M.LIZ().name());
                    IIDLGenericBridgeMethod.ICallback<Object> iCallback = callback;
                    Function1<Object, ? extends Object> function12 = this.b;
                    if (function12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("innerOutputConverter");
                        function12 = null;
                    }
                    Object obj4 = data.get("data");
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    iCallback.onError(iIntValue, str, function12.invoke(obj4));
                    C1504690p9M c1504690p9M2 = this;
                    XContextProviderFactory xContextProviderFactory2 = xContextProviderFactory;
                    try {
                        XBaseRuntime xBaseRuntime = (XBaseRuntime) c1504690p9M2.g.provideInstance(XBaseRuntime.class);
                        if ((xBaseRuntime != null && (iHostLogDepend = xBaseRuntime.LIZIZ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostLogDepend = instance.LIZIZ) != null)) {
                            unitReportJSBError = iHostLogDepend.reportJSBError(xContextProviderFactory2, linkedHashMap2);
                        }
                        Result.m1866constructorimpl(unitReportJSBError);
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$transformICallbackToXBridgeCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        return;
                    }
                }
                Function1<Object, ? extends Object> function13 = this.b;
                if (function13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("innerOutputConverter");
                } else {
                    function1 = function13;
                }
                Object objInvoke = function1.invoke(data);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Complete idl_bridge method named ");
                sb.append(this.getName());
                sb.append(" with code:");
                sb.append(iIntValue);
                sb.append(" msg:");
                sb.append(str);
                sb.append(" and result:");
                sb.append(objInvoke);
                C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                callback.onComplete(objInvoke);
            }
        };
        try {
            Function1<Object, ? extends Object> function1 = this.a;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerInputConverter");
                function1 = null;
            }
            Object objInvoke = function1.invoke(params);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            C1499270p0c.LIZIZ("Call idl_bridge method named:" + getName() + " with parameters:" + params);
            this.e.realHandle((Map) objInvoke, callback2, xBridgePlatformTypeLIZ);
        } catch (IllegalInputParamException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1", "h", "com/bytedance/ies/xbridge/exception/IllegalInputParamException", ProfileManager.VERSION);
            callback.onError(-3, e.toString());
        } catch (IllegalOperationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1", "h", "com/bytedance/ies/xbridge/exception/IllegalOperationException", ProfileManager.VERSION);
            callback.onError(0, e2.toString());
        } catch (IllegalOutputParamException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1", "h", "com/bytedance/ies/xbridge/exception/IllegalOutputParamException", ProfileManager.VERSION);
            callback.onError(-5, e3.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1", "h", "java/lang/Throwable", ProfileManager.VERSION);
            callback.onError(0, th.toString());
        }
    }

    public C1504690p9M(IDLXBridgeMethod iDLXBridgeMethod, ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        IBridgeMethod.Access access;
        this.g = xContextProviderFactory;
        this.c = iDLXBridgeMethod.getClass();
        this.d = contextProviderFactory;
        xContextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0p5N
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IBulletContainer iBulletContainer = (IBulletContainer) this.LIZ.d.provideInstance(IBulletContainer.class);
                if (iBulletContainer != null) {
                    iBulletContainer.onEvent(new IEvent(eventName, map) { // from class: X.01ar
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
                            JSONObject jSONObject;
                            this.LIZ = eventName;
                            if (map != null) {
                                jSONObject = new JSONObject(map);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            this.LIZIZ = jSONObject;
                        }
                    });
                }
            }
        });
        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0p5M
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                String sessionId;
                IBulletContainer iBulletContainer = (IBulletContainer) this.LIZ.d.provideInstance(IBulletContainer.class);
                if (iBulletContainer == null || (sessionId = iBulletContainer.getSessionId()) == null) {
                    return "";
                }
                return sessionId;
            }
        });
        iDLXBridgeMethod.setProviderFactory(xContextProviderFactory);
        this.e = iDLXBridgeMethod;
        int i = C1504700p9N.LIZ[iDLXBridgeMethod.getAccess().ordinal()];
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
        this.f = access;
    }
}
