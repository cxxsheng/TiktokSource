package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.worker.JsWorker;
import com.bytedance.wave.core.WaveNode;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAIFeatureResult;
import com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeAIFeatureBridge;
import com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeNative2JSEnhance;
import com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeNative2JSMain;
import com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeUtilsBridge;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0yq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877090yq0 extends AbstractC753930Tb2 {
    public final C1877110yq2 a;
    public final C1877160yq7 b;

    public C1877090yq0(C1877110yq2 input, C1877160yq7 output) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = input;
        this.b = output;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0yq3] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0yq4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0yqA] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, X.0yq5] */
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        String strInvoke = this.a.LIZ.invoke();
        if (strInvoke.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10018, new Throwable("scriptContent is null"));
            return;
        }
        List<String> listInvoke = this.a.LIZIZ.invoke();
        int iIntValue = this.a.LIZJ.invoke().intValue();
        if (!listInvoke.isEmpty()) {
            if (!(listInvoke instanceof Collection) || !listInvoke.isEmpty()) {
                Iterator<T> it = listInvoke.iterator();
                while (it.hasNext()) {
                    if (!FileUtils.LIZJ((String) it.next())) {
                    }
                }
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
            final ?? c1877140yq5 = new C1877140yq5(new C1877100yq1(iIntValue, this.a.LIZLLL.invoke(), listInvoke), new TypeToken<List<? extends C768800Tz1>>() { // from class: X.0yqA
            }, new InterfaceC1877180yq9<List<? extends C768800Tz1>>() { // from class: X.0yq3
                @Override // X.InterfaceC1877180yq9
                public final void LIZ(List<CreativeAIFeatureResult> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.LIZ.b.LIZ.invoke(result);
                }

                @Override // X.InterfaceC1877180yq9
                public final void onFailed(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    startNodeCallback.LIZJ(-10018, new Throwable(errorMsg));
                    C1877140yq5<List<C768800Tz1>> c1877140yq52 = objectRef.element;
                    if (c1877140yq52 != null) {
                        c1877140yq52.LIZ().terminate();
                    }
                }

                @Override // X.InterfaceC1877180yq9
                public final void onSuccess(List<? extends C768800Tz1> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.LIZ.b.LIZIZ.invoke(result);
                    startNodeCallback.LIZIZ(null, false);
                    C1877140yq5<List<C768800Tz1>> c1877140yq52 = objectRef.element;
                    if (c1877140yq52 != null) {
                        c1877140yq52.LIZ().terminate();
                    }
                }
            });
            objectRef.element = c1877140yq5;
            JsWorker jsWorkerLIZ = c1877140yq5.LIZ();
            CreativeUtilsBridge.Companion.getClass();
            jsWorkerLIZ.registerModule(CreativeUtilsBridge.NAME, CreativeUtilsBridge.class, new C1759030vla());
            JsWorker jsWorkerLIZ2 = c1877140yq5.LIZ();
            CreativeAIFeatureBridge.Companion.getClass();
            String str = CreativeAIFeatureBridge.NAME;
            C1877100yq1 c1877100yq1 = c1877140yq5.LIZ;
            jsWorkerLIZ2.registerModule(str, CreativeAIFeatureBridge.class, new C1875400ynH(c1877100yq1.LIZ, c1877100yq1.LIZIZ, new InterfaceC1875020ymf() { // from class: X.0yq4
                @Override // X.InterfaceC1875020ymf
                public final void onStart() {
                    c1877140yq5.LJ = System.currentTimeMillis();
                }

                @Override // X.InterfaceC1875020ymf
                public final void onFailed(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    c1877140yq5.LIZJ.onFailed(errorMsg);
                }

                @Override // X.InterfaceC1875020ymf
                public final void onSuccess(final List<CreativeAIFeatureResult> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    c1877140yq5.LIZJ.LIZ(result);
                    c1877140yq5.LIZ.LIZJ.put("extract_feature_cost", Long.valueOf(System.currentTimeMillis() - c1877140yq5.LJ));
                    final C1877140yq5<Object> c1877140yq52 = c1877140yq5;
                    c1877140yq52.getClass();
                    c1877140yq52.LIZ().postOnJSRunner(new Runnable() { // from class: X.0yq6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                                Iterator<T> it2 = result.iterator();
                                while (it2.hasNext()) {
                                    String json = GsonUtil.getGson().toJson((CreativeAIFeatureResult) it2.next());
                                    C765390TtW c765390TtW = C765390TtW.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("featJson: ");
                                    sb.append(json);
                                    C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
                                    javaOnlyArray.pushMap(C1516950pT8.LIZLLL(new JSONObject(json)));
                                }
                                String string = C1516950pT8.LIZ(((CreativeNative2JSEnhance) c1877140yq52.LIZ().getJavaScriptFunction(CreativeNative2JSEnhance.class)).inputAlgorithmResults(javaOnlyArray)).toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Object objFromJson = GsonUtil.fromJson(string, c1877140yq52.LIZIZ.getType());
                                C765390TtW c765390TtW2 = C765390TtW.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("resultModel: ");
                                sb2.append(objFromJson);
                                C1G59.LJIILIIL(c765390TtW2, StringBuilderCache.release(sb2));
                                c1877140yq52.LIZ.LIZJ.put("tag_strategy_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                c1877140yq52.LIZJ.onSuccess(objFromJson);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.dy.CreativeAIScriptManager$performStrategy$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                c1877140yq52.LIZ.LIZJ.put("tag_strategy_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                InterfaceC1877180yq9<Object> interfaceC1877180yq9 = c1877140yq52.LIZJ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("performStrategy failed: ");
                                sb3.append(e.getMessage());
                                interfaceC1877180yq9.onFailed(StringBuilderCache.release(sb3));
                            }
                        }
                    });
                }
            }));
            c1877140yq5.LIZ().evaluateJavaScript(strInvoke);
            c1877140yq5.LIZ().postOnJSRunner(new Runnable() { // from class: X.0yq8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((CreativeNative2JSMain) c1877140yq5.LIZ().getJavaScriptFunction(CreativeNative2JSMain.class)).main();
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid Param, ");
        sb.append(listInvoke.size());
        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10018, new Throwable(StringBuilderCache.release(sb)));
    }
}
