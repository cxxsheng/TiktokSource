package com.bytedance.ad.common.trace.impl.component;

import X.C938260aPl;
import X.C938300aPp;
import X.InterfaceC929310aBK;
import X.InterfaceC938280aPn;
import X.InterfaceC939210aRI;
import com.bytedance.ad.common.trace.impl.common.CommonTraceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CommonComponentTraceImpl<T extends InterfaceC938280aPn> implements InterfaceC929310aBK<T> {
    public final Lazy LIZ;
    public final String LIZIZ;
    public final InterfaceC939210aRI LIZJ;
    public final boolean LIZLLL;
    public final Function1<JSONObject, Unit> LJ;

    public final CommonTraceImpl LJ() {
        return (CommonTraceImpl) this.LIZ.getValue();
    }

    @Override // X.InterfaceC929310aBK
    public final void LIZIZ(C938260aPl businessModel) throws JSONException {
        Intrinsics.checkNotNullParameter(businessModel, "businessModel");
        CommonTraceImpl commonTraceImplLJ = LJ();
        String key = businessModel.getKey();
        JSONObject initData = businessModel.getInitData();
        initData.put("inner_key", businessModel.getKey());
        commonTraceImplLJ.LIZ(key, initData);
    }

    @Override // X.InterfaceC929310aBK
    public final void removeRecord(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJ().LJ(key, new ALambdaS906S0100000_22((CommonComponentTraceImpl) this, 0));
    }

    @Override // X.InterfaceC929310aBK
    public final void LIZLLL(String key, Function1<? super JSONObject, Unit> updateBlock) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(updateBlock, "updateBlock");
        LJ().LJIIIZ(key, updateBlock);
    }

    public CommonComponentTraceImpl(InterfaceC939210aRI depend, Function1 function1) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.LIZIZ = "component_trace";
        this.LIZJ = depend;
        this.LIZLLL = false;
        this.LJ = function1;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 4));
        LJ().LIZLLL(function1);
    }

    @Override // X.InterfaceC929310aBK
    public final void LIZ(String key, final String componentName, final boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        LJ().LJIIIZ(key, new Function1<JSONObject, Unit>() { // from class: com.bytedance.ad.common.trace.impl.component.CommonComponentTraceImpl$addComponent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObjectOptJSONObject = it.optJSONObject("component_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (!jSONObjectOptJSONObject.has(componentName) || z) {
                    String str = componentName;
                    C938300aPp c938300aPp = new C938300aPp(System.currentTimeMillis());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("trace", c938300aPp.LIZ);
                    jSONObject2.put("start_time", c938300aPp.LIZIZ);
                    jSONObject2.put("trace_time", c938300aPp.LIZJ);
                    jSONObject2.put("msg", c938300aPp.LIZLLL);
                    jSONObjectOptJSONObject.put(str, jSONObject2);
                    it.put("component_data", jSONObjectOptJSONObject);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC929310aBK
    public final void LIZJ(String key, final String componentName, final String str, final Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        LJ().LJIIIZ(key, new Function1<JSONObject, Unit>() { // from class: com.bytedance.ad.common.trace.impl.component.CommonComponentTraceImpl$updateComponentTrace$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject it = jSONObject;
                Intrinsics.checkNotNullParameter(it, "it");
                JSONObject jSONObjectOptJSONObject = it.optJSONObject("component_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(componentName);
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                String str2 = str;
                if (str2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("trace");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strOptString);
                    sb.append(str2);
                    sb.append(',');
                    jSONObjectOptJSONObject2.put("trace", StringBuilderCache.release(sb));
                    String strOptString2 = jSONObjectOptJSONObject2.optString("trace_time");
                    long jOptLong = jSONObjectOptJSONObject2.optLong("start_time");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strOptString2);
                    sb2.append(System.currentTimeMillis() - jOptLong);
                    sb2.append(',');
                    jSONObjectOptJSONObject2.put("trace_time", StringBuilderCache.release(sb2));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("msg");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                }
                Function1 function12 = function1;
                if (function12 != null) {
                    function12.invoke(jSONObjectOptJSONObject3);
                }
                jSONObjectOptJSONObject2.put("msg", jSONObjectOptJSONObject3);
                jSONObjectOptJSONObject.put(componentName, jSONObjectOptJSONObject2);
                it.put("component_data", jSONObjectOptJSONObject);
                return Unit.INSTANCE;
            }
        });
    }
}
