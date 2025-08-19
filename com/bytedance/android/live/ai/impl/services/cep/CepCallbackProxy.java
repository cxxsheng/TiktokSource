package com.bytedance.android.live.ai.impl.services.cep;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.pitaya.api.PTYCepCallback;
import com.bytedance.pitaya.api.PTYCepResult;
import com.bytedance.pitaya.api.bean.PTYError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes16.dex */
public abstract class CepCallbackProxy implements PTYCepCallback {
    public void onRuleMatchFailed(PTYError pTYError) {
    }

    public abstract void onRuleMatchSuccess(String str, List<? extends JSONArray> list);

    @Override // com.bytedance.pitaya.api.PTYCepCallback
    public void onFinish(boolean z, PTYError pTYError, final PTYCepResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!z) {
            onRuleMatchFailed(pTYError);
        } else {
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0aQo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onRuleMatchSuccess(result.getRuleName(), result.getMatchedEventsSequences());
                }
            });
        }
    }
}
