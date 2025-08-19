package com.bytedance.android.btm.bridge;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IBtmService;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.bridge.method.BtmPageRouteMethod;
import com.bytedance.android.btm.bridge.method.CreateBtmChainMethod;
import com.bytedance.android.btm.bridge.method.CreateBtmIdMethod;
import com.bytedance.android.btm.bridge.method.CreateJumpSourceBtmToken;
import com.bytedance.android.btm.bridge.method.GetBtmParamsMethod;
import com.bytedance.android.btm.bridge.method.GetSdkInfoMethod;
import com.bytedance.android.btm.bridge.method.MethodCallback;
import com.bytedance.android.btm.bridge.method.ObtainEventBtmParamsMethod;
import com.bytedance.android.btm.bridge.method.RegisterBtmPageMethod;
import com.bytedance.android.btm.bridge.method.WillJumpToNextPageMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS26S1400000_31;
import kotlin.jvm.internal.ALambdaS641S0200000_31;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BtmBridgeProvider {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final BtmBridgeProvider INSTANCE;
    public static final LazySet hybridContainerContext$delegate;

    public final IHybridContainerContext getHybridContainerContext() {
        return (IHybridContainerContext) hybridContainerContext$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void setHybridContainerContext(IHybridContainerContext iHybridContainerContext) {
        hybridContainerContext$delegate.setValue(this, $$delegatedProperties[0], iHybridContainerContext);
    }

    @Deprecated(message = "Use getBridges instead.")
    public final List<Class<? extends XBridgeMethod>> getXBridges() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CreateBtmIdMethod.class);
        arrayList.add(RegisterBtmPageMethod.class);
        arrayList.add(WillJumpToNextPageMethod.class);
        arrayList.add(ObtainEventBtmParamsMethod.class);
        arrayList.add(CreateJumpSourceBtmToken.class);
        return arrayList;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BtmBridgeProvider.class), "hybridContainerContext", "getHybridContainerContext()Lcom/bytedance/android/btm/bridge/IHybridContainerContext;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new BtmBridgeProvider();
        hybridContainerContext$delegate = new LazySet(AFLambdaS329S0000000_31.get$arr$(57));
    }

    public final List<Class<? extends XBridgeMethod>> getBridges() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CreateBtmIdMethod.class);
        arrayList.add(CreateBtmChainMethod.class);
        arrayList.add(RegisterBtmPageMethod.class);
        arrayList.add(WillJumpToNextPageMethod.class);
        arrayList.add(ObtainEventBtmParamsMethod.class);
        arrayList.add(CreateJumpSourceBtmToken.class);
        arrayList.add(GetSdkInfoMethod.class);
        arrayList.add(BtmPageRouteMethod.class);
        arrayList.add(GetBtmParamsMethod.class);
        return arrayList;
    }

    public final String getBtmWithOutE(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_i"}, false, 0, 6, (Object) null);
        if (!(!listSplit$default.isEmpty())) {
            return str;
        }
        return (String) listSplit$default.get(0);
    }

    public final BtmItemBuilder createBtmBuilder(XReadableMap xReadableMap, XContextProviderFactory xContextProviderFactory, String str) {
        View viewObtainView;
        if (xContextProviderFactory != null) {
            viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(xContextProviderFactory);
        } else {
            viewObtainView = null;
        }
        return createBtmBuilder(BtmExtKt.toJSONObject(xReadableMap.toMap()), viewObtainView, str);
    }

    public final String createBtmId(XReadableMap xReadableMap, XContextProviderFactory xContextProviderFactory, String str) {
        BtmItemBuilder btmItemBuilderCreateBtmBuilder = createBtmBuilder(xReadableMap, xContextProviderFactory, str);
        if (btmItemBuilderCreateBtmBuilder != null) {
            return BtmSDK.INSTANCE.createBtmId(btmItemBuilderCreateBtmBuilder.build());
        }
        return null;
    }

    private final BtmItemBuilder createBtmBuilder(JSONObject jSONObject, View view, String str) {
        final String btm = str;
        if (btm == null) {
            btm = jSONObject.optString("btm");
        }
        BcmParams bcmParamsFromMap = null;
        if (TextUtils.isEmpty(btm)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target_pages");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "optString(index)");
                arrayList.add(strOptString);
            }
        }
        Object objOpt = jSONObject.opt("bcm_description");
        if (objOpt != null) {
            if (objOpt instanceof JSONObject) {
                bcmParamsFromMap = BcmParams.Companion.fromMap(BtmExtKt.toMap((JSONObject) objOpt));
            } else if (objOpt instanceof Map) {
                bcmParamsFromMap = BcmParams.Companion.fromMap((Map) objOpt);
            }
        }
        final boolean zOptBoolean = jSONObject.optBoolean("enter_new_page", false);
        if (view == null) {
            IMonitor.DefaultImpls.monitor$default(BtmSDK.INSTANCE.getService().getMonitor(), 2025, null, null, null, false, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.btm.bridge.BtmBridgeProvider.createBtmBuilder.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject2) throws JSONException {
                    JSONObject jSONObject3 = jSONObject2;
                    jSONObject3.put("jsb_name", "FE_createBtmId");
                    jSONObject3.put("btm", btm);
                    jSONObject3.put("enter_page", zOptBoolean);
                    return Unit.INSTANCE;
                }
            }, 30, null);
        }
        Intrinsics.checkExpressionValueIsNotNull(btm, "btm");
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.valueOf(zOptBoolean));
        btmItemBuilder.withView(view);
        BcmExtKt.setDescription(btmItemBuilder, bcmParamsFromMap);
        btmItemBuilder.setTargetPagesBtm(arrayList);
        return btmItemBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, java.lang.Object, java.lang.String] */
    public final void createBtmChain(JSONObject jSONObject, View view, Function3<? super Boolean, ? super Map<String, Object>, ? super String, Unit> function3) {
        int iOptInt;
        T t2;
        String strOptString = jSONObject.optString("btm");
        boolean z = false;
        ALogger.INSTANCE.btmApi("FE_createBtmChain", false, new ALambdaS843S0100000_12(jSONObject, 5));
        strOptString.toString();
        if (TextUtils.isEmpty(strOptString)) {
            function3.invoke(Boolean.FALSE, null, "createBtmChain must have a btm param");
            return;
        }
        BtmItemBuilder btmItemBuilderCreateBtmBuilder = createBtmBuilder(jSONObject, view, strOptString);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (btmItemBuilderCreateBtmBuilder != null) {
            BtmItem btmItemBuild = btmItemBuilderCreateBtmBuilder.build();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            ?? CreateBtmId = btmSDK.createBtmId(btmItemBuild);
            objectRef.element = CreateBtmId;
            if (view != null && Intrinsics.areEqual((Object) CreateBtmId, "")) {
                IMonitor.DefaultImpls.monitor$default(btmSDK.getService().getMonitor(), 2024, strOptString, null, null, false, new ALambdaS26S1400000_31(btmItemBuild, btmItemBuilderCreateBtmBuilder, objectRef, view, strOptString, 3), 28, null);
            }
        }
        if (jSONObject.optBoolean("add_btm_chain")) {
            iOptInt = jSONObject.optInt("chain_length", 10);
        } else {
            iOptInt = 0;
        }
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        Map mapGenerateBtmEventParams$default = IBtmService.DefaultImpls.generateBtmEventParams$default(btmSDK2.getService(), (String) objectRef.element, iOptInt, null, 4, null);
        if (mapGenerateBtmEventParams$default == null || mapGenerateBtmEventParams$default.isEmpty()) {
            z = false;
            IMonitor.DefaultImpls.monitor$default(btmSDK2.getService().getMonitor(), 1112, null, null, null, false, 30, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapGenerateBtmEventParams$default.entrySet()) {
            if (entry.getValue() != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    Intrinsics.throwNpe();
                }
                linkedHashMap.put(key, value);
            }
        }
        if (jSONObject.optBoolean("enter_new_page", z) && (t2 = objectRef.element) != 0) {
            linkedHashMap.put("btm_enter_page", t2);
        }
        function3.invoke(Boolean.TRUE, linkedHashMap, "");
    }

    public final void createBtmChain(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XContextProviderFactory xContextProviderFactory, XCoreBridgeMethod xCoreBridgeMethod) {
        View viewObtainView;
        if (xContextProviderFactory == null) {
            viewObtainView = null;
        } else {
            try {
                viewObtainView = HybridContainerContextManager.INSTANCE.obtainView(xContextProviderFactory);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.br.BtmBridgeProvider", "cbtmcha6", "java/lang/Exception", ProfileManager.VERSION);
                MethodCallback methodCallback = MethodCallback.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Exception：");
                sb.append(e.getMessage());
                methodCallback.onFailure(xCoreBridgeMethod, callback, StringBuilderCache.release(sb));
                return;
            }
        }
        createBtmChain(BtmExtKt.toJSONObject(xReadableMap.toMap()), viewObtainView, new ALambdaS641S0200000_31(xCoreBridgeMethod, callback, 1));
    }
}
