package X;

import X.C1509950pHq;
import X.C1510000pHv;
import X.InterfaceC1510010pHw;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.xbridge.mix.StateMethodFinder;
import com.bytedance.android.livesdk.dsl.util.DSLActionEnum;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.XBridge3MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS3S1410000_31;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509950pHq implements InterfaceC1510040pHz {
    @Override // X.InterfaceC1510040pHz
    public final String LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1510040pHz
    public final DSLActionEnum getName() {
        return DSLActionEnum.JSBInvoke;
    }

    public static List LIZJ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLIZLLL = jSONArray.get(i);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            Intrinsics.checkNotNull(objLIZLLL);
            arrayList.add(objLIZLLL);
        }
        return arrayList;
    }

    public static Map LIZLLL(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZLLL = jSONObject.get(next);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            map.put(next, objLIZLLL);
        }
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0pF1] */
    @Override // X.InterfaceC1510040pHz
    public final void LIZ(Map map, final InterfaceC1510010pHw interfaceC1510010pHw) {
        Object obj;
        String str;
        Object obj2;
        final String str2;
        Object obj3;
        final String str3;
        final String str4;
        ContextProviderFactory contextProviderFactory;
        String str5;
        final View targetView;
        Object obj4 = null;
        if (map != null) {
            obj = map.get("live_dsl_ns");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map != null) {
            obj2 = map.get("live_dsl_success_callback");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (map != null) {
            obj3 = map.get("live_dsl_error_callback");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        if (map != null) {
            obj4 = map.get("live_dsl_method");
        }
        if ((obj4 instanceof String) && (str4 = (String) obj4) != null) {
            final JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(map);
            if (interfaceC1510010pHw != null && (targetView = interfaceC1510010pHw.getTargetView()) != null) {
                contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerHolder(IContainerInstance.class, new IContainerInstance() { // from class: X.0pHr
                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final String bid() {
                        return "webcast";
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final View view() {
                        return targetView;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final String sessionId() {
                        return IContainerInstance.DefaultImpls.sessionId(this);
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final Context context() {
                        Context context = targetView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return context;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final Uri uri() {
                        Uri uri = Uri.parse("");
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        return uri;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                    public final void sendEvent(String str6, Object obj5) {
                        IContainerInstance.DefaultImpls.sendEvent(this, str6, obj5);
                    }
                });
            } else {
                contextProviderFactory = new ContextProviderFactory();
            }
            for (MethodFinder methodFinder : CollectionsKt__CollectionsKt.listOf((Object[]) new MethodFinder[]{new StateMethodFinder(contextProviderFactory), new XBridge3MethodFinder()})) {
                final ?? r0 = new BaseBridgeCall<ReadableMap>(str4, javaOnlyMapFrom) { // from class: X.0pF1
                    public final ReadableMap LJJIJL;
                    public final ReadableMap LJJIJLIJ;
                    public final PlatformType LJJIL;
                    public final String LJJIZ;

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                    public final PlatformType LIZJ() {
                        return this.LJJIL;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                    public final String LIZLLL() {
                        return this.LJJIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                    public final ReadableMap getParams() {
                        return this.LJJIJLIJ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str4);
                        Intrinsics.checkNotNullParameter(str4, "methodName");
                        this.LJJIJL = javaOnlyMapFrom;
                        this.LJJIJLIJ = javaOnlyMapFrom == null ? new JavaOnlyMap() : javaOnlyMapFrom;
                        this.LJJIL = PlatformType.LYNX;
                        this.LJJIZ = "";
                    }
                };
                IBDXBridgeContext iBDXBridgeContext = new IBDXBridgeContext(r0) { // from class: X.0KVu
                    public final BaseBridgeCall<?> LIZ;
                    public final String LIZIZ;
                    public final String LIZJ;
                    public final JSEventDelegate LIZLLL;
                    public final String LJ;
                    public final PlatformType LJFF;

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                    public final View getEngineView() {
                        return null;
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
                        return this.LIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
                    public final String getCallId() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                    public final String getContainerID() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                    public final JSEventDelegate getJsEventDelegate() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                    public final String getNamespace() {
                        return this.LJ;
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
                    public final PlatformType getPlatformType() {
                        return this.LJFF;
                    }

                    {
                        JSEventDelegate jSEventDelegate = new JSEventDelegate() { // from class: X.0KEz
                            @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
                            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map2) {
                                Intrinsics.checkNotNullParameter(eventName, "eventName");
                            }
                        };
                        PlatformType platformType = PlatformType.LYNX;
                        Intrinsics.checkNotNullParameter(r0, "bridgeCall");
                        Intrinsics.checkNotNullParameter(platformType, "platformType");
                        this.LIZ = r0;
                        this.LIZIZ = "";
                        this.LIZJ = "";
                        this.LIZLLL = jSEventDelegate;
                        this.LJ = "webcast";
                        this.LJFF = platformType;
                    }
                };
                if (str == null) {
                    str5 = "webcast";
                } else {
                    str5 = str;
                }
                IDLXBridgeMethod iDLXBridgeMethodFindMethod = methodFinder.findMethod(str5, str4);
                if (iDLXBridgeMethodFindMethod != null) {
                    iDLXBridgeMethodFindMethod.realHandle(iBDXBridgeContext, map, new IDLXBridgeMethod.Callback() { // from class: com.bytedance.android.livesdk.dslservice.util.jsb.CommonJsbInvokeAction$handleMap$1$1
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
                        public final void invoke(Map<String, ? extends Object> data) throws JSONException {
                            JSONObject jSONObject;
                            boolean z;
                            Integer num;
                            String str6;
                            Intrinsics.checkNotNullParameter(data, "data");
                            C1510000pHv.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str4, 22));
                            Object obj5 = data.get("__jsb2__data__");
                            Object obj6 = null;
                            if (obj5 instanceof JSONObject) {
                                jSONObject = (JSONObject) obj5;
                            } else {
                                jSONObject = null;
                            }
                            if (jSONObject != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (jSONObject != null) {
                                    obj6 = jSONObject.get("code");
                                }
                                if (obj6 instanceof Integer) {
                                    num = (Integer) obj6;
                                    if (num == null && num.intValue() == 1) {
                                        str6 = str2;
                                    }
                                }
                                str6 = str3;
                            } else {
                                Object obj7 = data.get("code");
                                if (obj7 instanceof Integer) {
                                    num = (Integer) obj7;
                                    if (num == null) {
                                    }
                                }
                                str6 = str3;
                            }
                            if (str6 != null) {
                                ALambdaS3S1410000_31 aLambdaS3S1410000_31 = new ALambdaS3S1410000_31(z, (boolean) jSONObject, (JSONObject) this, (C1509950pHq) data, (Map<String, ? extends Object>) interfaceC1510010pHw, (InterfaceC1510010pHw) str3, (String) 1);
                                if (str6.length() > 0) {
                                    aLambdaS3S1410000_31.invoke(str6);
                                }
                            }
                        }
                    });
                }
            }
        }
    }
}
