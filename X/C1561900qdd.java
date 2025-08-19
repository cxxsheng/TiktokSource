package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXServiceProvider;
import com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.anniex.biz.HunterBizPlugin;
import com.bytedance.ies.hunter.anniex.biz.service.HunterBizConfigService;
import com.bytedance.ies.hunter.anniex.biz.service.lifecycle.HunterBizPageDelegateProvider;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterConfigCollection;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.settings.CloseHunterContainerTag;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterFpsJsbEnableSettings;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterInitUgAkSettings;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterPreActiveCommon;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.account.idl_bridge.XGetUserInfoMethod;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561900qdd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        C1561910qde c1561910qde = new C1561910qde();
        c1561910qde.LIZ = false;
        c1561910qde.LIZIZ = false;
        c1561910qde.LJIIIIZZ = Boolean.valueOf(((Boolean) CloseHunterContainerTag.LIZ.getValue()).booleanValue());
        c1561910qde.LIZJ = AppContextManager.INSTANCE.getApplicationContext();
        C1561930qdg c1561930qdg = new C1561930qdg();
        Map<String, Set<HunterConfigCollection>> map = C2179781ACn.LIZJ;
        if (map.isEmpty()) {
            C2179781ACn.LIZ();
        }
        c1561930qdg.LIZ = map;
        c1561930qdg.LIZIZ = C143700a0.LIZ;
        c1561930qdg.LIZJ = false;
        c1561930qdg.LJ = C1561850qdY.LIZ;
        c1561930qdg.LIZLLL = C208800kV.LIZ;
        c1561930qdg.LJFF = (C1561860qdZ) HunterPreActiveCommon.LIZIZ.getValue();
        c1561910qde.LIZLLL = c1561930qdg;
        c1561910qde.LJ = new InterfaceC21543219Cp() { // from class: X.19Ci
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.InterfaceC21543219Cp
            public final void LIZ(String name, JSONObject jSONObject, final InterfaceC21543119Co interfaceC21543119Co, final HunterContext hunterContext) {
                JSONObject jSONObject2;
                JSONArray jSONArrayOptJSONArray;
                JSONArray jSONArrayOptJSONArray2;
                Intrinsics.checkNotNullParameter(name, "name");
                if (hunterContext != null) {
                    try {
                        C18EZ c18ez = hunterContext.LJII;
                        if (c18ez != null && (jSONObject2 = c18ez.LIZ.get(name)) != null) {
                            interfaceC21543119Co.onSuccess(jSONObject2);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.jsb.hun16", "brh", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
                if (Intrinsics.areEqual(name, "getUserInfo")) {
                    new XGetUserInfoMethod().handle((InterfaceC21543519Cs) XBridgeKTXKt.createXModel(InterfaceC21543519Cs.class), new CompletionBlock<InterfaceC21545619Dn>() { // from class: X.19Cn
                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final void onSuccess(XBaseResultModel result, String msg) {
                            C18EZ c18ez2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            JSONObject jSONObject3 = new JSONObject(result.convert());
                            HunterContext hunterContext2 = hunterContext;
                            if (hunterContext2 != null && (c18ez2 = hunterContext2.LJII) != null) {
                                c18ez2.LIZ("getUserInfo", jSONObject3);
                            }
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onSuccess(jSONObject3);
                            }
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final void onFailure(int i, String msg, XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    }, XBridgePlatformType.ALL);
                    return;
                }
                if (Intrinsics.areEqual(name, "getMovieLocate")) {
                    new C18QC().LIZJ((C18HX) com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(C18HX.class), new com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<InterfaceC21299918Ha>() { // from class: X.19Ck
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel result, String msg) {
                            C18EZ c18ez2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            JSONObject jSONObject3 = new JSONObject(result.convert());
                            HunterContext hunterContext2 = hunterContext;
                            if (hunterContext2 != null && (c18ez2 = hunterContext2.LJII) != null) {
                                c18ez2.LIZ("getMovieLocate", jSONObject3);
                            }
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onSuccess(jSONObject3);
                            }
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i, String msg, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(name, "x.getAppInfo")) {
                    new C19CV().handle(new IBDXBridgeContext() { // from class: X.0KVw
                        public final PlatformType LIZ = PlatformType.LYNX;
                        public final C518920KGp LIZIZ = new C518920KGp();
                        public final String LIZJ = "bridgeCall.id";
                        public final C522900KVx LIZLLL = new C522900KVx();

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getContainerID() {
                            return "containerContext.containerID";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final View getEngineView() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getNamespace() {
                            return "containerContext.namespace";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final Activity getOwnerActivity() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final <T> T getService(Class<T> clazz) {
                            Intrinsics.checkNotNullParameter(clazz, "clazz");
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final void sendEvent(String eventName, Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final BaseBridgeCall<?> getBridgeCall() {
                            return this.LIZLLL;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final String getCallId() {
                            return this.LIZJ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final JSEventDelegate getJsEventDelegate() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final PlatformType getPlatformType() {
                            return this.LIZ;
                        }
                    }, (C19CZ) com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(C19CZ.class), new com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<C19CW>() { // from class: X.19Cj
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel result, String msg) {
                            C18EZ c18ez2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            JSONObject jSONObject3 = new JSONObject(result.convert());
                            HunterContext hunterContext2 = hunterContext;
                            if (hunterContext2 != null && (c18ez2 = hunterContext2.LJII) != null) {
                                c18ez2.LIZ("x.getAppInfo", jSONObject3);
                            }
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onSuccess(jSONObject3);
                            }
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i, String msg, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(name, "x.getSettings")) {
                    ArrayList arrayList = new ArrayList();
                    if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("keys")) != null) {
                        int length = jSONArrayOptJSONArray2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject3, "this.getJSONObject(i)");
                            String strOptString = jSONObject3.optString("key");
                            String strOptString2 = jSONObject3.optString("type");
                            String strOptString3 = jSONObject3.optString("biz");
                            Intrinsics.checkNotNull(strOptString);
                            Intrinsics.checkNotNull(strOptString2);
                            new C02K7(strOptString, strOptString2, strOptString3) { // from class: X.01vx
                                public final String LIZ;
                                public final String LIZIZ;
                                public final String LIZJ;

                                @Override // X.C02K7
                                public final String getBiz() {
                                    return this.LIZJ;
                                }

                                @Override // X.C02K7
                                public final String getKey() {
                                    return this.LIZ;
                                }

                                @Override // X.C02K7
                                public final String getType() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("key", this.LIZ);
                                    linkedHashMap.put("type", this.LIZIZ);
                                    String str = this.LIZJ;
                                    if (str != null) {
                                        linkedHashMap.put("biz", str);
                                    }
                                    return linkedHashMap;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() throws JSONException {
                                    JSONObject jSONObject4 = new JSONObject();
                                    try {
                                        jSONObject4.putOpt("key", this.LIZ);
                                        jSONObject4.putOpt("type", this.LIZIZ);
                                        String str = this.LIZJ;
                                        if (str != null) {
                                            jSONObject4.putOpt("biz", str);
                                            return jSONObject4;
                                        }
                                    } catch (Error e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.xge4", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                    }
                                    return jSONObject4;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(strOptString, "key");
                                    Intrinsics.checkNotNullParameter(strOptString2, "type");
                                    this.LIZ = strOptString;
                                    this.LIZIZ = strOptString2;
                                    this.LIZJ = strOptString3;
                                }
                            };
                            if (strOptString.length() > 0) {
                                arrayList.add(new C02K7(strOptString, strOptString2, strOptString3) { // from class: X.01vx
                                    public final String LIZ;
                                    public final String LIZIZ;
                                    public final String LIZJ;

                                    @Override // X.C02K7
                                    public final String getBiz() {
                                        return this.LIZJ;
                                    }

                                    @Override // X.C02K7
                                    public final String getKey() {
                                        return this.LIZ;
                                    }

                                    @Override // X.C02K7
                                    public final String getType() {
                                        return this.LIZIZ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final Map<String, Object> convert() {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("key", this.LIZ);
                                        linkedHashMap.put("type", this.LIZIZ);
                                        String str = this.LIZJ;
                                        if (str != null) {
                                            linkedHashMap.put("biz", str);
                                        }
                                        return linkedHashMap;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final JSONObject toJSON() throws JSONException {
                                        JSONObject jSONObject4 = new JSONObject();
                                        try {
                                            jSONObject4.putOpt("key", this.LIZ);
                                            jSONObject4.putOpt("type", this.LIZIZ);
                                            String str = this.LIZJ;
                                            if (str != null) {
                                                jSONObject4.putOpt("biz", str);
                                                return jSONObject4;
                                            }
                                        } catch (Error e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.xge4", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                        }
                                        return jSONObject4;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strOptString, "key");
                                        Intrinsics.checkNotNullParameter(strOptString2, "type");
                                        this.LIZ = strOptString;
                                        this.LIZIZ = strOptString2;
                                        this.LIZJ = strOptString3;
                                    }
                                });
                            }
                        }
                    }
                    new C02Y2();
                    C02Y2.LIZIZ(new IBDXBridgeContext() { // from class: X.0KVw
                        public final PlatformType LIZ = PlatformType.LYNX;
                        public final C518920KGp LIZIZ = new C518920KGp();
                        public final String LIZJ = "bridgeCall.id";
                        public final C522900KVx LIZLLL = new C522900KVx();

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getContainerID() {
                            return "containerContext.containerID";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final View getEngineView() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getNamespace() {
                            return "containerContext.namespace";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final Activity getOwnerActivity() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final <T> T getService(Class<T> clazz) {
                            Intrinsics.checkNotNullParameter(clazz, "clazz");
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final void sendEvent(String eventName, Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final BaseBridgeCall<?> getBridgeCall() {
                            return this.LIZLLL;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final String getCallId() {
                            return this.LIZJ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final JSEventDelegate getJsEventDelegate() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final PlatformType getPlatformType() {
                            return this.LIZ;
                        }
                    }, new InterfaceC534401vv(arrayList) { // from class: X.01vu
                        public final List<C02K7> LIZ;

                        @Override // X.InterfaceC534401vv
                        public final List<C02K7> getKeys() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("keys", linkedHashMap.keySet());
                            return linkedHashMap;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() throws JSONException {
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                JSONArray jSONArray = new JSONArray();
                                Iterator<T> it = this.LIZ.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(((XBaseModel) it.next()).toJSON());
                                }
                                jSONObject4.putOpt("keys", jSONArray);
                                return jSONObject4;
                            } catch (Error e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.xge11", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                return jSONObject4;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            Intrinsics.checkNotNullParameter(arrayList, "keys");
                            this.LIZ = arrayList;
                        }
                    }, new com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<InterfaceC534501vw>() { // from class: X.19Cm
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel result, String msg) {
                            C18EZ c18ez2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            JSONObject jSONObject4 = new JSONObject(result.convert());
                            HunterContext hunterContext2 = hunterContext;
                            if (hunterContext2 != null && (c18ez2 = hunterContext2.LJII) != null) {
                                c18ez2.LIZ("x.getSettings", jSONObject4);
                            }
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onSuccess(jSONObject4);
                            }
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i2, String msg, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(name, "getLiveSettings")) {
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("keys")) != null) {
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                            Intrinsics.checkNotNullExpressionValue(jSONObject4, "this.getJSONObject(i)");
                            String strOptString4 = jSONObject4.optString("key");
                            String strOptString5 = jSONObject4.optString("type");
                            Intrinsics.checkNotNull(strOptString4);
                            Intrinsics.checkNotNull(strOptString5);
                            new C02K6(strOptString4, strOptString5) { // from class: X.01vt
                                public final String LIZ;
                                public final String LIZIZ;

                                @Override // X.C02K6
                                public final String getKey() {
                                    return this.LIZ;
                                }

                                @Override // X.C02K6
                                public final String getType() {
                                    return this.LIZIZ;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final Map<String, Object> convert() {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("key", this.LIZ);
                                    linkedHashMap.put("type", this.LIZIZ);
                                    return linkedHashMap;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                public final JSONObject toJSON() throws JSONException {
                                    JSONObject jSONObject5 = new JSONObject();
                                    try {
                                        jSONObject5.putOpt("key", this.LIZ);
                                        jSONObject5.putOpt("type", this.LIZIZ);
                                        return jSONObject5;
                                    } catch (Error e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.get114", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                        return jSONObject5;
                                    }
                                }

                                {
                                    Intrinsics.checkNotNullParameter(strOptString4, "key");
                                    Intrinsics.checkNotNullParameter(strOptString5, "type");
                                    this.LIZ = strOptString4;
                                    this.LIZIZ = strOptString5;
                                }
                            };
                            if (strOptString4.length() > 0) {
                                arrayList2.add(new C02K6(strOptString4, strOptString5) { // from class: X.01vt
                                    public final String LIZ;
                                    public final String LIZIZ;

                                    @Override // X.C02K6
                                    public final String getKey() {
                                        return this.LIZ;
                                    }

                                    @Override // X.C02K6
                                    public final String getType() {
                                        return this.LIZIZ;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final Map<String, Object> convert() {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("key", this.LIZ);
                                        linkedHashMap.put("type", this.LIZIZ);
                                        return linkedHashMap;
                                    }

                                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                                    public final JSONObject toJSON() throws JSONException {
                                        JSONObject jSONObject5 = new JSONObject();
                                        try {
                                            jSONObject5.putOpt("key", this.LIZ);
                                            jSONObject5.putOpt("type", this.LIZIZ);
                                            return jSONObject5;
                                        } catch (Error e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.get114", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                            return jSONObject5;
                                        }
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strOptString4, "key");
                                        Intrinsics.checkNotNullParameter(strOptString5, "type");
                                        this.LIZ = strOptString4;
                                        this.LIZIZ = strOptString5;
                                    }
                                });
                            }
                        }
                    }
                    new C02K5();
                    C02K5.LIZ(new IBDXBridgeContext() { // from class: X.0KVw
                        public final PlatformType LIZ = PlatformType.LYNX;
                        public final C518920KGp LIZIZ = new C518920KGp();
                        public final String LIZJ = "bridgeCall.id";
                        public final C522900KVx LIZLLL = new C522900KVx();

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getContainerID() {
                            return "containerContext.containerID";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final View getEngineView() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final String getNamespace() {
                            return "containerContext.namespace";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final Activity getOwnerActivity() {
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final <T> T getService(Class<T> clazz) {
                            Intrinsics.checkNotNullParameter(clazz, "clazz");
                            return null;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final void sendEvent(String eventName, Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final BaseBridgeCall<?> getBridgeCall() {
                            return this.LIZLLL;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                        public final String getCallId() {
                            return this.LIZJ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final JSEventDelegate getJsEventDelegate() {
                            return this.LIZIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                        public final PlatformType getPlatformType() {
                            return this.LIZ;
                        }
                    }, new InterfaceC534001vr(arrayList2) { // from class: X.01vs
                        public final List<? extends C02K6> LIZ;

                        @Override // X.InterfaceC534001vr
                        public final List<C02K6> getKeys() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final Map<String, Object> convert() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("keys", linkedHashMap.keySet());
                            return linkedHashMap;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                        public final JSONObject toJSON() throws JSONException {
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                JSONArray jSONArray = new JSONArray();
                                Iterator<T> it = this.LIZ.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(((XBaseModel) it.next()).toJSON());
                                }
                                jSONObject5.putOpt("keys", jSONArray);
                                return jSONObject5;
                            } catch (Error e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.get50", "tjson", "java/lang/Error", ProfileManager.VERSION);
                                return jSONObject5;
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(arrayList2, "keys");
                            this.LIZ = arrayList2;
                        }
                    }, new com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<InterfaceC533701vo>() { // from class: X.19Cl
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onSuccess(com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel result, String msg) {
                            C18EZ c18ez2;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            JSONObject jSONObject5 = new JSONObject(result.convert());
                            HunterContext hunterContext2 = hunterContext;
                            if (hunterContext2 != null && (c18ez2 = hunterContext2.LJII) != null) {
                                c18ez2.LIZ("getLiveSettings", jSONObject5);
                            }
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onSuccess(jSONObject5);
                            }
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock
                        public final void onFailure(int i3, String msg, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    });
                    return;
                }
                if (Intrinsics.areEqual(name, "getAuthStorageAndUid")) {
                    new XGetUserInfoMethod().handle((InterfaceC21543519Cs) XBridgeKTXKt.createXModel(InterfaceC21543519Cs.class), new CompletionBlock<InterfaceC21545619Dn>() { // from class: X.19Cq
                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final /* bridge */ /* synthetic */ void onRawSuccess(XBaseResultModel xBaseResultModel) {
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final void onSuccess(XBaseResultModel xBaseResultModel, String msg) {
                            boolean z;
                            Uri uri;
                            String string;
                            String userID;
                            Context context;
                            C2322911FpW c2322911FpW;
                            JSONObject jSONObject5;
                            Uri uri2;
                            String string2;
                            InterfaceC525700Kcn interfaceC525700Kcn;
                            Uri uri3;
                            String queryParameter;
                            InterfaceC21545619Dn result = (InterfaceC21545619Dn) xBaseResultModel;
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            try {
                                HunterContext hunterContext2 = hunterContext;
                                if (hunterContext2 != null && (uri3 = hunterContext2.LIZIZ) != null && (queryParameter = uri3.getQueryParameter("is_authed")) != null) {
                                    z = Boolean.parseBoolean(queryParameter);
                                } else {
                                    z = false;
                                }
                                String str = "";
                                if (!z) {
                                    InterfaceC21545919Dq userInfo = result.getUserInfo();
                                    if (userInfo == null || (userID = userInfo.getUserID()) == null) {
                                        userID = "";
                                    }
                                    JSONObject jSONObject6 = new JSONObject();
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("uid", userID);
                                    HunterContext hunterContext3 = hunterContext;
                                    Object objLIZ = null;
                                    if (hunterContext3 != null) {
                                        context = hunterContext3.LIZ;
                                    } else {
                                        context = null;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("auth_");
                                    sb.append(userID);
                                    String key = StringBuilderCache.release(sb);
                                    Intrinsics.checkNotNullParameter(key, "key");
                                    if (context != null) {
                                        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(context);
                                        if ((iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn) && (interfaceC525700Kcn = (InterfaceC525700Kcn) iNativeStorageProviderNativeStorage) != null) {
                                            objLIZ = interfaceC525700Kcn.LIZ("ep_aweme_course", key, "x.getStorageItem", null);
                                        }
                                    }
                                    HunterContext hunterContext4 = hunterContext;
                                    if (hunterContext4 != null && (uri2 = hunterContext4.LIZIZ) != null && (string2 = uri2.toString()) != null) {
                                        str = string2;
                                    }
                                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                                    if (!Intrinsics.areEqual(objLIZ, Boolean.TRUE)) {
                                        jSONObject7.put("isAuth", 0);
                                        builderBuildUpon.appendQueryParameter("check_auth_prefetch", ProfileManager.VERSION);
                                    } else {
                                        jSONObject7.put("isAuth", 1);
                                        builderBuildUpon.appendQueryParameter("check_auth_prefetch", "0");
                                    }
                                    HunterContext hunterContext5 = hunterContext;
                                    if (hunterContext5 != null) {
                                        Uri uriBuild = builderBuildUpon.build();
                                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                                        hunterContext5.LIZIZ = uriBuild;
                                    }
                                    jSONObject6.put("getAuthStorageAndUid", jSONObject7);
                                    HunterContext hunterContext6 = hunterContext;
                                    if (hunterContext6 != null && (c2322911FpW = hunterContext6.LIZJ) != null && (jSONObject5 = c2322911FpW.LIZ) != null) {
                                        jSONObject5.put("__nativePrecall", jSONObject6);
                                    }
                                } else {
                                    HunterContext hunterContext7 = hunterContext;
                                    if (hunterContext7 != null && (uri = hunterContext7.LIZIZ) != null && (string = uri.toString()) != null) {
                                        str = string;
                                    }
                                    Uri.Builder builderBuildUpon2 = Uri.parse(str).buildUpon();
                                    builderBuildUpon2.appendQueryParameter("check_auth_prefetch", "0");
                                    HunterContext hunterContext8 = hunterContext;
                                    if (hunterContext8 != null) {
                                        Uri uriBuild2 = builderBuildUpon2.build();
                                        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
                                        hunterContext8.LIZIZ = uriBuild2;
                                    }
                                }
                                JSONObject jSONObject8 = new JSONObject(result.convert());
                                InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                                if (interfaceC21543119Co2 != null) {
                                    interfaceC21543119Co2.onSuccess(jSONObject8);
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.hu.jsb.JSBPrecallMethodKt$getAuthMessageFromUserInfo$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }

                        @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                        public final void onFailure(int i3, String msg, XBaseResultModel xBaseResultModel) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC21543119Co interfaceC21543119Co2 = interfaceC21543119Co;
                            if (interfaceC21543119Co2 != null) {
                                interfaceC21543119Co2.onFailure(msg);
                            }
                        }
                    }, XBridgePlatformType.ALL);
                }
            }
        };
        c1561910qde.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new IHunterAbility[]{new IHunterAbility() { // from class: X.1FpC
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                C2322911FpW c2322911FpW;
                Map<String, Object> map2;
                List<? extends Aweme> list;
                if (hunterContext != null && (c2322911FpW = hunterContext.LIZJ) != null && (map2 = c2322911FpW.LJFF) != null) {
                    Object obj = map2.get("aweme_list");
                    String str = null;
                    if (obj instanceof List) {
                        list = (List) obj;
                    } else {
                        list = null;
                    }
                    Object obj2 = map2.get("cache_key");
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    }
                    if (list != null && !list.isEmpty() && str != null) {
                        HunterDataManager.INSTANCE.relateAwemesForKey(list, str);
                    }
                }
            }
        }, new IHunterAbility() { // from class: X.1Fpf
            public boolean a;
            public long b;

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
                if (this.a) {
                    FpsMonitorFactory.Companion.create("hunter_container_fps").stop();
                }
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                HunterConfig hunterConfig;
                C1EH0 c1eh0;
                String str;
                C1678790tgA c1678790tgA;
                if (hunterContext == null) {
                    return;
                }
                HunterConfig hunterConfig2 = hunterContext.LIZLLL;
                if (hunterConfig2 == null || (c1678790tgA = hunterConfig2.LIZJ) == null || c1678790tgA.LJ) {
                    this.a = true;
                    this.b = System.currentTimeMillis();
                    RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("hunter_container_fps").LIZ(hunterContext.LIZIZ.toString(), "schema");
                    realFpsMonitorLIZ.LIZ("loading", "type");
                    realFpsMonitorLIZ.start();
                }
                if (((Boolean) HunterFpsJsbEnableSettings.LIZ.getValue()).booleanValue() && (hunterConfig = hunterContext.LIZLLL) != null && (c1eh0 = hunterConfig.LIZIZ) != null && (str = c1eh0.LJI) != null && str.equals("container_open")) {
                    C20325214Yd.LIZ("container_open");
                }
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                boolean z;
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                if (this.a) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                    if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 501) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        FpsMonitorFactory.Companion.create("hunter_container_fps").LJII(1000 - jCurrentTimeMillis);
                    } else {
                        if (1000 > jCurrentTimeMillis || jCurrentTimeMillis >= 30001) {
                            return;
                        }
                        FpsMonitorFactory.Companion.create("hunter_container_fps").stop();
                    }
                }
            }
        }});
        c1561910qde.LJI = new InterfaceC1561950qdi() { // from class: X.0qdh
            @Override // X.InterfaceC1561950qdi
            public final C2207381BKr LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C2207381BKr();
            }
        };
        c1561910qde.LJII = new InterfaceC1561840qdX() { // from class: X.0prm
            @Override // X.InterfaceC1561840qdX
            public final String LIZIZ() {
                String strLIZ = C1532150pre.LJ.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                return strLIZ;
            }

            @Override // X.InterfaceC1561840qdX
            public final Map<String, String> LIZJ() {
                String str;
                C1532150pre c1532150pre = C1532150pre.LJ;
                String strLIZ = c1532150pre.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                String strLIZIZ = c1532150pre.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getLiveGeckoAccessKey(...)");
                C1565560qjX.LIZ();
                if (TextUtils.isEmpty(c1532150pre.LIZJ)) {
                    if (C1532150pre.LJII()) {
                        String str2 = C1532120prb.LIZ;
                        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe() && "boe".equals(GeckoUtils.getGeckoXDeployment())) {
                            str = "37ff2208fa584539fdc5bf351a41e764";
                        } else {
                            str = "fdac12dae4c014a3c3492dce257cd34f";
                        }
                    } else {
                        String str3 = C1532120prb.LIZ;
                        str = "6ab2d53193ebc9581a793d930d60a7e3";
                    }
                    c1532150pre.LIZJ = str;
                }
                String str4 = c1532150pre.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str4, "getLifeServiceGeckoAccessKey(...)");
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("douyin", strLIZ), TuplesKt.to("live", strLIZIZ), TuplesKt.to("ug", "5732db7721bbec6f51a3dde6714837a2"), TuplesKt.to("life", str4));
            }

            @Override // X.InterfaceC1561840qdX
            public final String LIZ(String str) {
                if (!Intrinsics.areEqual(str, "ug")) {
                    C1532150pre.LJ.getClass();
                    Intrinsics.checkNotNull("offlineX");
                    return "offlineX";
                }
                return "luckycat_gecko_root_dir";
            }

            /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
            
                if (r2 != null) goto L8;
             */
            @Override // X.InterfaceC1561840qdX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZLLL(java.lang.String r6, java.lang.String r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "channel"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    if (r7 == 0) goto L39
                    java.lang.String r4 = X.C615000NxX.LIZ(r7)
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0prn> r3 = X.C615000NxX.LIZ
                    java.lang.Object r0 = r3.get(r4)
                    if (r0 == 0) goto L24
                    java.lang.Object r2 = r3.get(r4)
                    X.0prn r2 = (X.C1532240prn) r2
                    if (r2 == 0) goto L39
                L1b:
                    java.lang.String r1 = r2.LIZIZ
                    java.lang.String r0 = r2.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.checkExist(r1, r0, r6)
                    return r0
                L24:
                    java.lang.String r1 = X.C615000NxX.LIZIZ(r4)
                    if (r1 == 0) goto L39
                    java.lang.String r0 = X.C615000NxX.LIZLLL(r1)
                    if (r0 == 0) goto L39
                    X.0prn r2 = new X.0prn
                    r2.<init>(r1, r0)
                    r3.put(r4, r2)
                    goto L1b
                L39:
                    boolean r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.checkIsExists(r6)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1532230prm.LIZLLL(java.lang.String, java.lang.String):boolean");
            }
        };
        C1561920qdf.LIZJ = c1561910qde.LIZ;
        C1561920qdf.LIZLLL = c1561910qde.LIZIZ;
        Boolean bool = c1561910qde.LJIIIIZZ;
        if (bool != null) {
            C1561920qdf.LJ = bool.booleanValue();
        }
        C1561920qdf.LJFF = c1561910qde.LIZJ;
        C1561920qdf.LJI = c1561910qde.LIZLLL;
        C1561920qdf.LJII = c1561910qde.LJ;
        C1561920qdf.LJIIIIZZ = c1561910qde.LJFF;
        C1561920qdf.LJIIIZ = c1561910qde.LJI;
        C1561920qdf.LJIIJ = c1561910qde.LJII;
        C1561920qdf.LIZIZ = true;
        ServiceCenter.Companion.instance().bind("hunter", ILynxGlobalConfigService.class, new BaseLynxGlobalConfigService() { // from class: X.0qEJ
            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService
            @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
            public final Map<String, Object> getGlobalPropsByUrl(String url) {
                Map<String, ? extends Object> map2;
                Intrinsics.checkNotNullParameter(url, "url");
                C1536140py5.LIZ.getClass();
                HunterBizPlugin hunterBizPluginLIZIZ = C1536140py5.LIZIZ(url);
                if (hunterBizPluginLIZIZ != null) {
                    HunterContext hunterContextLIZIZ = hunterBizPluginLIZIZ.LIZIZ();
                    Intrinsics.checkNotNullParameter(hunterContextLIZIZ, "<this>");
                    C2322911FpW c2322911FpW = hunterContextLIZIZ.LIZJ;
                    if (c2322911FpW == null || (map2 = c2322911FpW.LJII) == null) {
                        return new LinkedHashMap();
                    }
                    return map2;
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService
            @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
            public final TemplateBundle getTemplateBundleByUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                C1536140py5.LIZ.getClass();
                HunterBizPlugin hunterBizPluginLIZIZ = C1536140py5.LIZIZ(url);
                if (hunterBizPluginLIZIZ != null) {
                    return (TemplateBundle) ((ContextProviderFactory) hunterBizPluginLIZIZ.LJIIJJI.getValue()).provideInstance(TemplateBundle.class);
                }
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService
            @Deprecated(message = "仅用于轻量级全页和flow全页，其他场景请勿使用")
            public final TemplateData getTemplateDataByUrl(String url) {
                TemplateData templateDataFromMap;
                Intrinsics.checkNotNullParameter(url, "url");
                C1536140py5.LIZ.getClass();
                HunterBizPlugin hunterBizPluginLIZIZ = C1536140py5.LIZIZ(url);
                if (hunterBizPluginLIZIZ != null) {
                    LynxInitDataWrapper lynxInitDataWrapper = (LynxInitDataWrapper) hunterBizPluginLIZIZ.LJIIIZ.getValue();
                    Intrinsics.checkNotNullParameter(lynxInitDataWrapper, "<this>");
                    String str = lynxInitDataWrapper.LIZIZ;
                    if (str != null) {
                        templateDataFromMap = TemplateData.fromString(str);
                        templateDataFromMap.updateData(lynxInitDataWrapper.getDataProxy());
                    } else {
                        templateDataFromMap = TemplateData.fromMap(lynxInitDataWrapper.getDataProxy());
                    }
                    Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "if (initData != null) {\n….fromMap(dataProxy)\n    }");
                    if (lynxInitDataWrapper.LIZ()) {
                        templateDataFromMap.markReadOnly();
                    }
                    return templateDataFromMap;
                }
                return null;
            }
        });
        AnnieX annieX = AnnieX.INSTANCE;
        AnnieXServiceProvider annieXServiceProvider = new AnnieXServiceProvider() { // from class: X.0pxr
            @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
            public final IAnnieXLifecycleConfigService createIAnnieXLifecycleConfigService() {
                return new HunterBizConfigService();
            }

            @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
            public final IAnnieXLitePageDelegateProvider createIAnnieXLitePageDelegateProvider() {
                return new HunterBizPageDelegateProvider();
            }
        };
        annieX.getClass();
        AnnieX.LJIIIZ("hunter", annieXServiceProvider);
        C1802810wuC.LIZJ(new Runnable() { // from class: X.0g8m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                if (((Number) HunterInitUgAkSettings.LIZ.getValue()).intValue() == 1) {
                    GeckoXDepender geckoXDepender = new GeckoXDepender();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
                    sb.append("/luckycat_gecko_root_dir");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
                    sb2.append("/luckycat_gecko_root_dir");
                    Iterator it = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("5732db7721bbec6f51a3dde6714837a2", StringBuilderCache.release(sb)), TuplesKt.to("790726a9aad935da182d7f2de6d4140e", StringBuilderCache.release(sb2))).entrySet().iterator();
                    while (true) {
                        str = "";
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (str3 == null) {
                            str3 = "";
                        }
                        linkedHashMap.put(entry.getKey(), new GeckoConfig(str2, str3, geckoXDepender, false, false));
                    }
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("/growth/luckycat/lynx", "/growth/luckycat/web", "/growth/luckycat/h5");
                    String strLIZ = C1532150pre.LJ.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                    GeckoConfig geckoConfig = new GeckoConfig(strLIZ, "offlineX", new GeckoXDepender(), true, false);
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    String strValueOf = String.valueOf(appContextManager.getAppId());
                    String versionName = appContextManager.getVersionName();
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    if (serverDeviceId != null) {
                        str = serverDeviceId;
                    }
                    ResourceLoaderConfig resourceLoaderConfig = new ResourceLoaderConfig("gecko.zijieapi.com", "CN", listMutableListOf, strValueOf, versionName, str, geckoConfig, linkedHashMap, new DownloaderDepend(), null, null, false);
                    ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
                    resourceLoader.register("hunter", resourceLoaderConfig);
                    ResourceLoaderService resourceLoaderServiceWith = resourceLoader.with("hunter", "default_bid");
                    for (Map.Entry<String, GeckoConfig> entry2 : resourceLoaderConfig.getGeckoConfigs().entrySet()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("rlService.registerGeckoConfig: ak=");
                        sb3.append(entry2.getKey());
                        sb3.append(",  rootDir=");
                        sb3.append(entry2.getValue());
                        C1160410gC4.LIZJ("BulletLuckyCatLynxResourceConfig", StringBuilderCache.release(sb3));
                        resourceLoaderServiceWith.registerGeckoConfig(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        });
    }
}
