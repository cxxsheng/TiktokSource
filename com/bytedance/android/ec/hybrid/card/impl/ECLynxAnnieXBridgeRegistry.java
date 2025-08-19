package com.bytedance.android.ec.hybrid.card.impl;

import X.C0NHQ;
import X.C593800NAp;
import android.content.Context;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxAnnieXBridgeRegistry {
    public final ECBridgeMethodFinder LIZ;
    public final C0NHQ LIZIZ;
    public final Lazy LIZJ;

    public ECLynxAnnieXBridgeRegistry(ECBridgeMethodFinder customMethodFinder) {
        Intrinsics.checkNotNullParameter(customMethodFinder, "customMethodFinder");
        this.LIZ = customMethodFinder;
        this.LIZIZ = new C0NHQ();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 12));
    }

    public final void LIZ(final C593800NAp processParam) {
        Context context;
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        C0NHQ c0nhq = this.LIZIZ;
        c0nhq.getClass();
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        XContextProviderFactory providerFactory = c0nhq.LIZ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        providerFactory.removeAll();
        providerFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0NHV
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        providerFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0NHR
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                    jSONObject = new JSONObject();
                }
                Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
                AnnieXLynxView annieXLynxView = processParam.LIZJ;
                if (annieXLynxView != null) {
                    annieXLynxView.sendEvent(eventName, jSONObject, true);
                }
            }
        });
        providerFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0NBm
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
                C593800NAp processParam2 = processParam;
                Intrinsics.checkNotNullParameter(processParam2, "processParam");
                AnnieXLynxView annieXLynxView = processParam2.LIZJ;
                if (annieXLynxView != null) {
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = null;
                    }
                    annieXLynxView.sendEvent(eventName, jSONObject, true);
                }
            }
        });
        providerFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0NHU
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                return processParam.LJ;
            }
        });
        AnnieXLynxView annieXLynxView = processParam.LIZJ;
        if (annieXLynxView != null && (context = annieXLynxView.getContext()) != null) {
            providerFactory.registerWeakHolder(Context.class, context);
        }
    }
}
