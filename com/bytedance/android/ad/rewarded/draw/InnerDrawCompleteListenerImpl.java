package com.bytedance.android.ad.rewarded.draw;

import com.ss.android.ad.lynx.api.IPromise;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class InnerDrawCompleteListenerImpl implements IInnerDrawCompleteListener {
    public final VideoCacheModel LIZ;
    public final List<Deferred<?>> LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;
    public JSONObject LJ;

    public InnerDrawCompleteListenerImpl(VideoCacheModel videoCacheModel) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        this.LIZ = videoCacheModel;
        this.LIZIZ = new ArrayList();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(65));
        this.LIZLLL = "0";
    }

    public final JSONObject LIZ(Map<String, ? extends Object> map) {
        JSONObject jSONObject = new JSONObject(map);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.putOpt("context_trace", this.LIZ.getDrawContextTrace());
        jSONObject.putOpt("params", jSONObjectOptJSONObject);
        return jSONObject;
    }

    @Override // com.bytedance.android.ad.rewarded.draw.IInnerDrawCompleteListener
    public final void onReward(String type, Map<String, ? extends Object> requestParams, IPromise promise) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(promise, "promise");
        ((ArrayList) this.LIZIZ).add(BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.LIZJ.getValue(), null, null, new InnerDrawCompleteListenerImpl$onReward$rewardRequestTask$1(type, this, requestParams, promise, null), 3, null));
    }
}
