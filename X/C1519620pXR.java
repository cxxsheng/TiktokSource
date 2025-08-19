package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519620pXR {
    public static final CallContext LIZ(IBulletContainer iBulletContainer) {
        Context context;
        CallContext callContext = new CallContext();
        final IKitViewService kitView = iBulletContainer.getKitView();
        if (kitView != null) {
            callContext.setHybridView(kitView.realView());
            callContext.setContextDelegate(new InterfaceC1519640pXT() { // from class: X.0pXS
                @Override // X.InterfaceC1519640pXT
                public <T> void onSendJsEvent(String eventName, T t2) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    kitView.sendEvent(eventName, t2);
                }
            });
        }
        BulletContext bulletContext = iBulletContainer.getBulletContext();
        if (bulletContext != null && (context = bulletContext.getContext()) != null) {
            callContext.setContext(context);
        }
        callContext.setBizKey("webcast");
        callContext.setUrl(String.valueOf(iBulletContainer.getCurrentUri()));
        callContext.setAnnieXCall(true);
        return callContext;
    }

    public static final XContextProviderFactory LIZIZ(ContextProviderFactory providerFactory) {
        boolean zEquals;
        String bid;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ContainerBidParam containerBidParam = (ContainerBidParam) providerFactory.provideInstance(ContainerBidParam.class);
        if (containerBidParam != null && (bid = containerBidParam.getBid()) != null) {
            zEquals = bid.equals("webcast");
        } else {
            zEquals = false;
        }
        if (IConditionCallKt.disableBridgeContainerLeak()) {
            final IBulletContainer iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
            XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
            xContextProviderFactory.registerWeakHolder(Context.class, providerFactory.provideInstance(Context.class));
            xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, providerFactory);
            xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pXV
                @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                public final String getNameSpace() {
                    return "DEFAULT";
                }
            });
            if (zEquals) {
                Object objProvideInstance = providerFactory.provideInstance(CallContext.class);
                if (objProvideInstance == null && iBulletContainer != null) {
                    objProvideInstance = LIZ(iBulletContainer);
                }
                if (IConditionCallKt.enableBridgeProviderRelease()) {
                    xContextProviderFactory.registerHolder(CallContext.class, objProvideInstance);
                } else {
                    xContextProviderFactory.registerWeakHolder(CallContext.class, objProvideInstance);
                }
            }
            xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1x
                @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    IBulletContainer iBulletContainer2 = iBulletContainer;
                    if (iBulletContainer2 != null) {
                        iBulletContainer2.onEvent(new IEvent(eventName, xReadableMap) { // from class: X.0g1w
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
            xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0pXU
                @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                public final String provideContainerID() {
                    String sessionId;
                    IBulletContainer iBulletContainer2 = iBulletContainer;
                    if (iBulletContainer2 == null || (sessionId = iBulletContainer2.getSessionId()) == null) {
                        return "";
                    }
                    return sessionId;
                }
            });
            xContextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0fGm
                @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
                public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    IBulletContainer iBulletContainer2 = iBulletContainer;
                    if (iBulletContainer2 != null) {
                        iBulletContainer2.onEvent(new IEvent(eventName, map) { // from class: X.01as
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
            LIZJ(providerFactory, xContextProviderFactory);
            return xContextProviderFactory;
        }
        IBulletContainer iBulletContainer2 = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
        final XContextProviderFactory xContextProviderFactory2 = new XContextProviderFactory();
        xContextProviderFactory2.registerWeakHolder(Context.class, providerFactory.provideInstance(Context.class));
        xContextProviderFactory2.registerWeakHolder(ContextProviderFactory.class, providerFactory);
        xContextProviderFactory2.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pXW
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        if (zEquals) {
            Object objProvideInstance2 = providerFactory.provideInstance(CallContext.class);
            if (objProvideInstance2 == null && iBulletContainer2 != null) {
                objProvideInstance2 = LIZ(iBulletContainer2);
            }
            if (IConditionCallKt.enableBridgeProviderRelease()) {
                xContextProviderFactory2.registerHolder(CallContext.class, objProvideInstance2);
            } else {
                xContextProviderFactory2.registerWeakHolder(CallContext.class, objProvideInstance2);
            }
        }
        xContextProviderFactory2.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1z
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                IBulletContainer iBulletContainer3;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory2.provideInstance(ContextProviderFactory.class);
                if (contextProviderFactory != null && (iBulletContainer3 = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                    iBulletContainer3.onEvent(new IEvent(eventName, xReadableMap) { // from class: X.0g1y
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
        xContextProviderFactory2.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0Kaz
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                IBulletContainer iBulletContainer3;
                String sessionId;
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory2.provideInstance(ContextProviderFactory.class);
                if (contextProviderFactory != null && (iBulletContainer3 = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null && (sessionId = iBulletContainer3.getSessionId()) != null) {
                    return sessionId;
                }
                return "";
            }
        });
        xContextProviderFactory2.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0fGl
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                IBulletContainer iBulletContainer3;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory2.provideInstance(ContextProviderFactory.class);
                if (contextProviderFactory != null && (iBulletContainer3 = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class)) != null) {
                    iBulletContainer3.onEvent(new IEvent(eventName, map) { // from class: X.01at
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
        LIZJ(providerFactory, xContextProviderFactory2);
        return xContextProviderFactory2;
    }

    public static final void LIZJ(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        if (contextProviderFactory.provideInstance(C534130KqO.class) != null && IConditionCallKt.enableWorkerEventReset()) {
            Object objProvideInstance = contextProviderFactory.provideInstance(IDLXBridgeMethod.JSEventDelegate.class);
            if (objProvideInstance != null) {
                xContextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, objProvideInstance);
            }
            Object objProvideInstance2 = contextProviderFactory.provideInstance(XBridgeMethod.JsEventDelegate.class);
            if (objProvideInstance2 != null) {
                xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, objProvideInstance2);
            }
        }
    }
}
