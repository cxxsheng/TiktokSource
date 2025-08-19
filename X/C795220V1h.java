package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.AuthorizeLoginOrBindTransformer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795220V1h extends AbsApiCall<C795340V1t> {
    public final /* synthetic */ C795740V3h c;
    public final /* synthetic */ AuthorizeLoginOrBindTransformer d;
    public final /* synthetic */ MaybeEmitter<C795340V1t> e;

    /* JADX WARN: Type inference failed for: r1v9, types: [T, kotlin.Unit] */
    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(C795340V1t c795340V1t) {
        boolean z;
        JSONObject jSONObject;
        this.c.LIZIZ();
        if (c795340V1t != null && c795340V1t.success) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer = this.d;
            authorizeLoginOrBindTransformer.getClass();
            JSONObject jSONObjectLIZLLL = AbstractC794300Uz3.LIZLLL(c795340V1t);
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            BaseAccountFlowFragment baseAccountFlowFragment = authorizeLoginOrBindTransformer.LIZJ;
            Intrinsics.checkNotNull(c793650Uy0);
            baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", authorizeLoginOrBindTransformer.LJIIIIZZ.getValue()), TuplesKt.to("platform", authorizeLoginOrBindTransformer.LJIIIIZZ.getValue())));
            c793650Uy0.LJ(authorizeLoginOrBindTransformer.LIZIZ(jSONObjectLIZLLL));
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            C0V2E.LIZJ(0, map);
            this.d.LJII(c795340V1t, this.e);
            this.d.getClass();
            if (C795230V1i.LIZ) {
                ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(c795340V1t, 195);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                aLambdaS850S0100000_19.invoke();
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
            }
        } else if (c795340V1t == null) {
            this.e.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.THIRD_PARTY_LOGIN, null, c795340V1t));
        } else {
            JSONObject jSONObject2 = c795340V1t.result;
            if (jSONObject2 == null || (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data")) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("platform", this.d.LJFF);
            String str = c795340V1t.LIZLLL;
            if (str != null) {
                jSONObject.put("profile_key", str);
            }
            AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer2 = this.d;
            authorizeLoginOrBindTransformer2.getClass();
            C0V2E.LIZJ(1, authorizeLoginOrBindTransformer2.LJFF(AbstractC794300Uz3.LIZLLL(c795340V1t)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("passport error:");
            sb.append(c795340V1t.errorMsg);
            sb.append('|');
            sb.append(c795340V1t.mDetailErrorMsg);
            C0VHR.LJ(StringBuilderCache.release(sb));
            AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer3 = this.d;
            C0VHP.LJIJJLI(1, c795340V1t.error, authorizeLoginOrBindTransformer3.LJFF, C793990UyY.LIZ, authorizeLoginOrBindTransformer3.LIZJ.getEnterFrom(), this.d.LIZJ.getEnterMethod(), this.d.LIZJ.FV());
            this.e.onError(new NetworkException(c795340V1t.error, c795340V1t.errorMsg, Scene.LOGIN, Step.THIRD_PARTY_LOGIN, jSONObject, c795340V1t));
        }
        this.e.onComplete();
    }

    public C795220V1h(C795740V3h c795740V3h, AuthorizeLoginOrBindTransformer authorizeLoginOrBindTransformer, MaybeEmitter<C795340V1t> maybeEmitter) {
        this.c = c795740V3h;
        this.d = authorizeLoginOrBindTransformer;
        this.e = maybeEmitter;
    }
}
