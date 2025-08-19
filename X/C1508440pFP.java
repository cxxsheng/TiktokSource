package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pFP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508440pFP implements C1GD2<JSONObject, Map<?, ?>> {
    public static final DefaultXReadableMapImpl LIZIZ = new DefaultXReadableMapImpl(new JSONObject());
    public final Class<? extends XBridgeMethod> LIZ;

    public C1508440pFP(Class<? extends XBridgeMethod> methodClass) {
        Intrinsics.checkNotNullParameter(methodClass, "methodClass");
        this.LIZ = methodClass;
    }

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, final C1GCX resolve, final C2332751GCw reject) throws IllegalAccessException, InstantiationException {
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        JSONObject jSONObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        final XBridgeMethod xBridgeMethodNewInstance = this.LIZ.newInstance();
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        final String string = bridge.toString();
        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0pFS
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                return string;
            }
        });
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pFR
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        xContextProviderFactory.registerWeakHolder(Context.class, C1GBB.LIZ);
        final WeakReference weakReference = new WeakReference(bridge);
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0pFT
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                InterfaceC1508370pFI interfaceC1508370pFI = weakReference.get();
                if (interfaceC1508370pFI != null) {
                    if (xReadableMap != null) {
                        map = xReadableMap.toMap();
                    } else {
                        map = null;
                    }
                    interfaceC1508370pFI.LIZ(map, eventName);
                }
            }
        });
        xBridgeMethodNewInstance.setProviderFactory(xContextProviderFactory);
        if (jSONObject != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObject);
        } else {
            defaultXReadableMapImpl = LIZIZ;
        }
        xBridgeMethodNewInstance.handle(defaultXReadableMapImpl, new XBridgeMethod.Callback() { // from class: X.0pFO
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
            public final void invoke(Map<String, Object> data) {
                Object objCreateFailure;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                InterfaceC1508420pFN<Map<?, ?>> interfaceC1508420pFN = resolve;
                InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN2 = reject;
                try {
                    Object obj2 = data.get("code");
                    Object obj3 = data.get("msg");
                    Map<?, ?> map = null;
                    if (obj3 instanceof String) {
                        str = (String) obj3;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(obj2, (Object) 1)) {
                        Object obj4 = data.get("data");
                        if (obj4 instanceof Map) {
                            map = (Map) obj4;
                        }
                        interfaceC1508420pFN.accept(map);
                    } else {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        interfaceC1508420pFN2.accept(new PiaMethod.Error(((Integer) obj2).intValue(), str));
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.PiaConfigTask$PiaXBridgeAdapter$invoke$callback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN3 = reject;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    interfaceC1508420pFN3.accept(new PiaMethod.Error(thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        }, XBridgePlatformType.ALL);
        bridge.LIZIZ.LIZJ(new C1FSC() { // from class: X.0pFQ
            @Override // X.C1FSC
            public final void release() {
                xBridgeMethodNewInstance.release();
            }
        });
    }
}
