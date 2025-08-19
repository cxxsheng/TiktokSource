package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import io.reactivex.MaybeEmitter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793780UyD extends AbstractC794300Uz3<C795340V1t> {
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String[] LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0UyK] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795340V1t> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.createBDAccountApi(this.LIZJ.getContext()).LJJJJJ(this.LIZLLL, this.LJ, new AbstractC795540V2n<C795340V1t>() { // from class: X.0UyK
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                C793780UyD c793780UyD = this.c;
                c793780UyD.getClass();
                JSONObject jSONObjectLIZLLL = AbstractC794300Uz3.LIZLLL(c795340V1t);
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                BaseAccountFlowFragment baseAccountFlowFragment = c793780UyD.LIZJ;
                Intrinsics.checkNotNull(c793650Uy0);
                baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", "hist_account")));
                c793650Uy0.LJ(c793780UyD.LIZIZ(jSONObjectLIZLLL));
                Map<String, String> map = c793650Uy0.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                C0V2E.LIZJ(0, map);
                MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(c795340V1t, (C795340V1t) maybeEmitter, (MaybeEmitter<C795340V1t>) 25);
                if (!maybeEmitter.isDisposed()) {
                    aLambdaS544S0200000_19.invoke();
                } else {
                    AccountLog.LIZJ("SimCardHistoryLoginTransformer", "emitter is disposed");
                }
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                C793780UyD c793780UyD = this.c;
                c793780UyD.getClass();
                C0V2E.LIZJ(1, c793780UyD.LJFF(AbstractC794300Uz3.LIZLLL(c795340V1t)));
                MaybeEmitter<C795340V1t> maybeEmitter = emitter;
                ALambdaS111S0201000_19 aLambdaS111S0201000_19 = new ALambdaS111S0201000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C795340V1t>) i, (int) c795340V1t, (C795340V1t) 2);
                if (!maybeEmitter.isDisposed()) {
                    aLambdaS111S0201000_19.invoke();
                } else {
                    AccountLog.LIZJ("SimCardHistoryLoginTransformer", "emitter is disposed");
                }
            }
        });
    }

    @Override // X.AbstractC794300Uz3
    public final Map<String, String> LJFF(JSONObject jSONObject) {
        String str;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZJ;
        Intrinsics.checkNotNull(c793650Uy0);
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("login_method", "phone_sms");
        pairArr[1] = TuplesKt.to("sms_verify_type", "hist_account");
        if (this.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_intermediate_process", str);
        baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        c793650Uy0.LJ(LIZ(jSONObject));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C793780UyD(BaseAccountFlowFragment fragment, String phoneNumber, String[] simSerials) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(simSerials, "simSerials");
        this.LIZJ = fragment;
        this.LIZLLL = phoneNumber;
        this.LJ = simSerials;
        this.LJFF = false;
    }
}
