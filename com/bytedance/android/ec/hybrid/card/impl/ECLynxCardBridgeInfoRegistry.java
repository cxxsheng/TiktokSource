package com.bytedance.android.ec.hybrid.card.impl;

import X.C0NHQ;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxCardBridgeInfoRegistry extends IBridgeInfoRegistry {
    public final ECBridgeMethodFinder LIZ;
    public final C0NHQ LIZIZ;
    public final Lazy LIZJ;

    @Override // com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry
    public final List<MethodFinder> LIZ() {
        return (List) this.LIZJ.getValue();
    }

    public ECLynxCardBridgeInfoRegistry(ECBridgeMethodFinder customMethodFinder) {
        Intrinsics.checkNotNullParameter(customMethodFinder, "customMethodFinder");
        this.LIZ = customMethodFinder;
        this.LIZIZ = new C0NHQ();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<List<MethodFinder>>() { // from class: com.bytedance.android.ec.hybrid.card.impl.ECLynxCardBridgeInfoRegistry$methodFinders$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<MethodFinder> invoke() {
                ECLynxCardBridgeInfoRegistry eCLynxCardBridgeInfoRegistry = this.this$0;
                return CollectionsKt__CollectionsKt.mutableListOf(eCLynxCardBridgeInfoRegistry.LIZ, eCLynxCardBridgeInfoRegistry.LIZIZ);
            }
        });
    }

    public final void LIZIZ(final ECLynxCard eCLynxCard) {
        Context context;
        C0NHQ c0nhq = this.LIZIZ;
        c0nhq.LIZ.removeAll();
        if (eCLynxCard != null) {
            XContextProviderFactory xContextProviderFactory = c0nhq.LIZ;
            xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0NHW
                @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                public final String getNameSpace() {
                    return "DEFAULT";
                }
            });
            xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0NHS
                @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                    JSONObject jSONObject;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    ECLynxCard eCLynxCard2 = eCLynxCard;
                    if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                        jSONObject = new JSONObject();
                    }
                    eCLynxCard2.sendEventByJSON(eventName, jSONObject);
                }
            });
            xContextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0NGa
                @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
                public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    eCLynxCard.sendEventByMap(eventName, map);
                }
            });
            final IKitView iKitView = eCLynxCard.a.LIZIZ;
            if (iKitView != null) {
                c0nhq.LIZ.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0NHT
                    @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                    public final String provideContainerID() {
                        return iKitView.getHybridContext().getContainerId();
                    }
                });
                View viewRealView = iKitView.realView();
                if (viewRealView != null && (context = viewRealView.getContext()) != null) {
                    c0nhq.LIZ.registerWeakHolder(Context.class, context);
                }
            }
        }
    }
}
