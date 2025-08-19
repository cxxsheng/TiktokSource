package com.bytedance.android.latch.jsb2.internal;

import X.AbstractC1517550pU6;
import X.C1429150nBW;
import X.C1516690pSi;
import X.C1517570pU8;
import X.C1517590pUA;
import X.C1521500paT;
import X.InterfaceC1521610pae;
import X.InterfaceC1536800pz9;
import X.InterfaceC1537020pzV;
import X.InterfaceC617402Mf;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class NativePrefetchProcessForJsb2 extends NativePrefetchProcess implements InterfaceC1536800pz9 {
    public InterfaceC1521610pae r;

    @Override // com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess, X.AbstractC1537010pzU
    public final void LIZLLL() {
        InterfaceC1521610pae interfaceC1521610pae = this.r;
        if (interfaceC1521610pae == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeHolder");
            interfaceC1521610pae = null;
        }
        interfaceC1521610pae.release();
    }

    @Override // com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess
    public final InterfaceC617402Mf LJFF() {
        Context context = this.k;
        LatchOptions latchOptions = this.b;
        String str = this.c;
        AbstractC1517550pU6 abstractC1517550pU6 = this.d;
        Intrinsics.checkNotNull(abstractC1517550pU6, "null cannot be cast to non-null type com.bytedance.android.latch.jsb2.internal.MethodListenerStoreForJsb2Impl");
        final C1517570pU8 c1517570pU8 = new C1517570pU8(context, latchOptions, str, (C1517590pUA) abstractC1517550pU6);
        LatchOptions latchOptions2 = this.b;
        Intrinsics.checkNotNull(latchOptions2, "null cannot be cast to non-null type com.bytedance.android.latch.jsb2.LatchOptionsForJsb2");
        this.r = ((C1521500paT) latchOptions2).LJFF.invoke(this.k, c1517570pU8, this.e);
        return new InterfaceC617402Mf(c1517570pU8) { // from class: X.0pRj
            public final C1517570pU8 LIZ;

            {
                Intrinsics.checkNotNullParameter(c1517570pU8, "bridge");
                this.LIZ = c1517570pU8;
            }

            @Override // X.InterfaceC617402Mf
            public final void get(String url, String callbackId, Map headers, Map map) throws JSONException {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", url);
                jSONObject.put("method", FetchV3Method.METHOD_GET);
                jSONObject.put("headers", C618202Mn.LJ(headers));
                jSONObject.put("pb_extras", C618202Mn.LJ(map));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …t())\n        }.toString()");
                C1517570pU8 c1517570pU82 = this.LIZ;
                Js2JavaCall.Builder builder = Js2JavaCall.builder();
                builder.setMethodName("fetch");
                builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                builder.setCallbackId(callbackId);
                builder.setNamespace(null);
                Js2JavaCall it = builder.build();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                c1517570pU82.LJIILJJIL(it);
            }

            @Override // X.InterfaceC617402Mf
            public final void LIZ(String url, Map<String, String> headers, String mimeType, JSONObject body, Map<String, String> map, String callbackId) throws JSONException {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", url);
                jSONObject.put("method", "post");
                jSONObject.put("headers", C618202Mn.LJ(headers));
                jSONObject.put("data", body);
                jSONObject.put("pb_extras", C618202Mn.LJ(map));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …t())\n        }.toString()");
                C1517570pU8 c1517570pU82 = this.LIZ;
                Js2JavaCall.Builder builder = Js2JavaCall.builder();
                builder.setMethodName("fetch");
                builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                builder.setCallbackId(callbackId);
                builder.setNamespace(null);
                Js2JavaCall it = builder.build();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                c1517570pU82.LJIILJJIL(it);
            }
        };
    }

    @Override // X.InterfaceC1536800pz9
    public final void Wf(JsBridge2 jsBridge2) {
        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
        jsBridge2.LJ("latchAttachComponent", new BaseStatefulMethod.Provider() { // from class: com.bytedance.android.latch.jsb2.internal.NativePrefetchProcessForJsb2$attachToHybridComponent$1

            /* renamed from: com.bytedance.android.latch.jsb2.internal.NativePrefetchProcessForJsb2$attachToHybridComponent$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
                public AnonymousClass1(Object obj) {
                    super(0, obj, NativePrefetchProcessForJsb2.class, "onJsbCall", "onJsbCall()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((NativePrefetchProcess) this.receiver).o.set(true);
                }
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1516690pSi(this.a.n, new AnonymousClass1(this.a));
            }
        });
        LJ(new ALambdaS914S0100000_30(jsBridge2, 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetchProcessForJsb2(InterfaceC1537020pzV process, Context context, C1521500paT options, String pageUrl, C1429150nBW dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions) {
        super(process, context, options, pageUrl, dataHolder, perfMetric, processOptions, new C1517590pUA());
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
