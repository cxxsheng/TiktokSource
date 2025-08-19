package X;

import android.content.Context;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelperKt;
import com.ss.android.ugc.aweme.account.experiment.AccountErrorProcessUseSaasExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794460UzJ implements MaybeOnSubscribe<C795420V2b> {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0UzH] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C795420V2b> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Context context = this.LIZ;
        if (context == null) {
            emitter.tryOnError(new Throwable("Context is null"));
            emitter.onComplete();
        } else {
            BDAccountDelegate.createBDAccountApi(context).LJJ(this.LIZLLL, this.LIZJ, this.LJ, this.LJFF, new AbstractC794450UzI() { // from class: X.0UzH
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    C795420V2b c795420V2b = (C795420V2b) baseApiResponse;
                    if (c795420V2b != null) {
                        emitter.onSuccess(c795420V2b);
                    } else {
                        emitter.tryOnError(new NetworkException(-1, "no data", Scene.MODIFY_PHONE, Step.MODIFY_MOBILE_VERIFY_CODE, null, c795420V2b));
                    }
                    C794460UzJ.LIZ(this, c795420V2b);
                    emitter.onComplete();
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    String str;
                    JSONObject jSONObject;
                    C795420V2b c795420V2b = (C795420V2b) baseApiResponse;
                    if (AccountErrorProcessUseSaasExperiment.LIZ()) {
                        NetworkHelperKt.LIZ(c795420V2b);
                    }
                    C794460UzJ.LIZ(this, c795420V2b);
                    MaybeEmitter<C795420V2b> maybeEmitter = emitter;
                    JSONObject jSONObjectOptJSONObject = null;
                    if (c795420V2b != null) {
                        str = c795420V2b.errorMsg;
                    } else {
                        str = null;
                    }
                    Scene scene = Scene.MODIFY_PHONE;
                    Step step = Step.MODIFY_MOBILE_VERIFY_CODE;
                    if (c795420V2b != null && (jSONObject = c795420V2b.result) != null) {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    }
                    maybeEmitter.tryOnError(new NetworkException(i, str, scene, step, jSONObjectOptJSONObject, c795420V2b));
                    emitter.onComplete();
                }
            });
        }
    }

    public static void LIZ(C794460UzJ c794460UzJ, C795420V2b c795420V2b) {
        String str;
        Boolean boolValueOf;
        String str2;
        c794460UzJ.getClass();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        c793650Uy0.LIZLLL("uid", C800460VLl.LIZLLL());
        c793650Uy0.LIZLLL("enter_from", c794460UzJ.LIZIZ);
        String str3 = c794460UzJ.LJ;
        if (Intrinsics.areEqual(str3, "change_mobile")) {
            str = "original_mobile_verify";
        } else if (Intrinsics.areEqual(str3, "change_mobile_without_old_mobile")) {
            str = "mobile_change";
        } else {
            str = "";
        }
        c793650Uy0.LIZLLL("enter_method", str);
        if (c795420V2b != null) {
            boolValueOf = Boolean.valueOf(c795420V2b.LIZIZ);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str2 = "safe";
        } else {
            str2 = "unsafe";
        }
        c793650Uy0.LIZLLL("status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("find_trustdevice_verify_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.network.transformer.CheckEnvSafetyAndGetTicketTransformer", "com.ss.android.ugc.aweme.account.business.network.transformer.CheckEnvSafetyAndGetTicketTransformer", "logResponse", "(Lcom/bytedance/sdk/account/api/response/SafeVerifyResponse;Ljava/lang/Integer;)V", "0");
    }

    public C794460UzJ(Context context, String enterFrom, String target, String notLoginTicket, String scene, String oldMobile) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(oldMobile, "oldMobile");
        this.LIZ = context;
        this.LIZIZ = enterFrom;
        this.LIZJ = target;
        this.LIZLLL = notLoginTicket;
        this.LJ = scene;
        this.LJFF = oldMobile;
    }
}
