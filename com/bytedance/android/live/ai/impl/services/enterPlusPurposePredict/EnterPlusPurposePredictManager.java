package com.bytedance.android.live.ai.impl.services.enterPlusPurposePredict;

import X.C274780Aj3;
import X.C912200Zjj;
import X.InterfaceC910970Zhk;
import X.InterfaceC911610Zim;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.config.LiveEnterPlusPurposeConfig;
import com.bytedance.android.live.ai.impl.services.enterPlusPurposePredict.EnterPlusPurposePredictManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class EnterPlusPurposePredictManager implements InterfaceC911610Zim {
    public static final EnterPlusPurposePredictManager a = new EnterPlusPurposePredictManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(142));
    public static WeakReference<InterfaceC910970Zhk> c;
    public static long d;

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    public static void LIZLLL(JSONObject jSONObject) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_ai_ente_plus_purpose", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", jSONObject.optString("result_message", "")), TuplesKt.to("enter_purpose", jSONObject.optString("enter_purpose", ""))), Room.class, C274780Aj3.class);
    }

    public final void LIZJ(final JSONObject result, final AlgorithmPackageInfo algorithmPackageInfo, final C912200Zjj c912200Zjj) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (((LiveEnterPlusPurposeConfig) b.getValue()).getEnableSync() && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZiW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    EnterPlusPurposePredictManager.a.LIZIZ(result, algorithmPackageInfo, c912200Zjj);
                }
            });
        } else {
            LIZIZ(result, algorithmPackageInfo, c912200Zjj);
        }
    }

    public final void LIZIZ(JSONObject jSONObject, AlgorithmPackageInfo algorithmPackageInfo, C912200Zjj c912200Zjj) throws JSONException {
        JSONObject jSONObjectPutOpt;
        InterfaceC910970Zhk interfaceC910970Zhk;
        if (c912200Zjj == null) {
            jSONObjectPutOpt = new JSONObject().putOpt("result_message", "success").putOpt("enter_purpose", jSONObject.optString("enter_purpose"));
        } else {
            jSONObjectPutOpt = new JSONObject().putOpt("result_message", "prediction_failed").putOpt("enter_purpose", String.valueOf(c912200Zjj.LIZJ));
        }
        WeakReference<InterfaceC910970Zhk> weakReference = c;
        if (weakReference != null && (interfaceC910970Zhk = weakReference.get()) != null) {
            interfaceC910970Zhk.LIZ(jSONObjectPutOpt);
        }
        c = null;
        Intrinsics.checkNotNull(jSONObjectPutOpt);
        LIZLLL(jSONObjectPutOpt);
    }
}
