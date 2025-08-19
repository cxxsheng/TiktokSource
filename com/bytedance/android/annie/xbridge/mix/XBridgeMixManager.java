package com.bytedance.android.annie.xbridge.mix;

import X.C1430110nD4;
import X.C305570Brc;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.XBridge3MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XBridgeMixManager {
    public static final XBridgeMixManager INSTANCE = new XBridgeMixManager();
    public static final List<String> LIZ = AnnieConfigSettingKeys.LIVE_XBRIDGE_JSB_SUPPORT.LIZ();
    public static final List<MethodFinder> LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new XBridge3MethodFinder());
        arrayList.add(new C1430110nD4(new ContextProviderFactory()));
        LIZIZ = arrayList;
    }

    public final Map<String, BaseStatefulMethod.Provider> getDynamicXBridge() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> bridgeMap = LIZ;
        Intrinsics.checkNotNullExpressionValue(bridgeMap, "bridgeMap");
        for (String it : bridgeMap) {
            XBridgeMixManager xBridgeMixManager = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            xBridgeMixManager.getClass();
            Iterator it2 = ((ArrayList) LIZIZ).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                final IDLXBridgeMethod iDLXBridgeMethodFindMethod$default = MethodFinder.findMethod$default((MethodFinder) it2.next(), null, it, 1, null);
                if (iDLXBridgeMethodFindMethod$default != null) {
                    INSTANCE.getClass();
                    linkedHashMap.put(it, new BaseStatefulMethod.Provider() { // from class: X.0nD1
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            final IDLXBridgeMethod iDLXBridgeMethod = iDLXBridgeMethodFindMethod$default;
                            return new BaseStatefulMethod<Map<String, ? extends Object>, Object>() { // from class: X.0pBN
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void onTerminate() {
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
                                public final PermissionGroup getPermissionGroup() {
                                    int i = C1497660oy1.LIZ[iDLXBridgeMethod.getAccess().ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i != 3) {
                                                if (i == 4) {
                                                    return PermissionGroup.SECURE;
                                                }
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            return PermissionGroup.PUBLIC;
                                        }
                                        return PermissionGroup.PROTECTED;
                                    }
                                    return PermissionGroup.PRIVATE;
                                }

                                /* JADX WARN: Type inference failed for: r0v3, types: [X.0pBP] */
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void invoke(Map<String, ? extends Object> map, final CallContext context) {
                                    final Map<String, ? extends Object> params = map;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    IDLXBridgeMethod iDLXBridgeMethod2 = iDLXBridgeMethod;
                                    XBridgeMixManager xBridgeMixManager2 = XBridgeMixManager.INSTANCE;
                                    final String name = iDLXBridgeMethod2.getName();
                                    xBridgeMixManager2.getClass();
                                    final ?? r0 = new BaseBridgeCall<Object>(context, name, params) { // from class: X.0pBP
                                        public final PlatformType LJJIJL;
                                        public final Object LJJIJLIJ;
                                        public final String LJJIL;

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final PlatformType LIZJ() {
                                            return this.LJJIJL;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final String LIZLLL() {
                                            return this.LJJIL;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                                        public final Object getParams() {
                                            return this.LJJIJLIJ;
                                        }

                                        {
                                            PlatformType platformType;
                                            super(name);
                                            XBridgeMixManager xBridgeMixManager3 = XBridgeMixManager.INSTANCE;
                                            View hybridView = context.getHybridView();
                                            xBridgeMixManager3.getClass();
                                            if (hybridView instanceof WebView) {
                                                platformType = PlatformType.WEB;
                                            } else {
                                                platformType = PlatformType.LYNX;
                                            }
                                            this.LJJIJL = platformType;
                                            this.LJJIJLIJ = params;
                                            String url = context.getUrl();
                                            this.LJJIL = url == null ? "" : url;
                                        }
                                    };
                                    iDLXBridgeMethod2.realHandle(new IBDXBridgeContext(r0, context) { // from class: X.0pBO
                                        public final C1505960pBP LIZ;
                                        public final String LIZIZ;
                                        public final String LIZJ = "webcast";
                                        public final PlatformType LIZLLL;
                                        public final C1505970pBQ LJ;
                                        public final /* synthetic */ CallContext LJFF;

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                        public final String getCallId() {
                                            return "bridgeCall.jsb2.id";
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final <T> T getService(Class<T> clazz) {
                                            Intrinsics.checkNotNullParameter(clazz, "clazz");
                                            return null;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                                        public final BaseBridgeCall<?> getBridgeCall() {
                                            return this.LIZ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final String getContainerID() {
                                            return this.LIZIZ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final JSEventDelegate getJsEventDelegate() {
                                            return this.LJ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final String getNamespace() {
                                            return this.LIZJ;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final PlatformType getPlatformType() {
                                            return this.LIZLLL;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final View getEngineView() {
                                            return this.LJFF.getHybridView();
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final Activity getOwnerActivity() {
                                            Context context2 = this.LJFF.getContext();
                                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                                            return (Activity) context2;
                                        }

                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                                        public final void sendEvent(String eventName, Map<String, ? extends Object> map2) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                            this.LJ.sendJSEvent(eventName, map2);
                                        }

                                        {
                                            PlatformType platformType;
                                            this.LJFF = context;
                                            this.LIZ = r0;
                                            this.LIZIZ = String.valueOf(context.getContext().hashCode());
                                            XBridgeMixManager xBridgeMixManager3 = XBridgeMixManager.INSTANCE;
                                            View hybridView = context.getHybridView();
                                            xBridgeMixManager3.getClass();
                                            if (hybridView instanceof WebView) {
                                                platformType = PlatformType.WEB;
                                            } else {
                                                platformType = PlatformType.LYNX;
                                            }
                                            this.LIZLLL = platformType;
                                            this.LJ = new C1505970pBQ(context);
                                        }
                                    }, params, new IDLXBridgeMethod.Callback() { // from class: X.0pBI
                                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                                        public final void invoke(Map<String, ? extends Object> data) {
                                            Intrinsics.checkNotNullParameter(data, "data");
                                            C1505940pBN c1505940pBN = this.LIZ;
                                            ConvertUtils.INSTANCE.getClass();
                                            c1505940pBN.finishWithRawResult(ConvertUtils.LIZJ(0, data));
                                        }
                                    });
                                }
                            };
                        }
                    });
                    break;
                }
            }
        }
        return linkedHashMap;
    }

    public final void registerDynamicMethod(String name, Class<? extends Object> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        C305570Brc.LIZIZ.put(name, method);
    }

    public final void registerDynamicMethod(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C305570Brc.LIZ.put(name, provider);
    }
}
