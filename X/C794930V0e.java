package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794930V0e implements MaybeOnSubscribe<Boolean> {
    public final C794920V0d LIZ;

    public C794930V0e(C794920V0d data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<Boolean> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/bind/v1/", MapsKt__MapsKt.mapOf(TuplesKt.to("mobile", StringUtils.encryptWithXor(this.LIZ.LIZLLL)), TuplesKt.to("code", StringUtils.encryptWithXor(this.LIZ.LJ)), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(this.LIZ.LJII))), TuplesKt.to("not_login_ticket", this.LIZ.LJFF), TuplesKt.to("verify_ticket", this.LIZ.LJI), TuplesKt.to("mix_mode", ProfileManager.VERSION)), new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0f
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    int i = commonRequestResponse.error;
                    String str = "";
                    if (i == 0) {
                        this.c.LIZ(0, "", true);
                        emitter.onSuccess(Boolean.TRUE);
                    } else {
                        C794930V0e c794930V0e = this.c;
                        String errorMsg = commonRequestResponse.errorMsg;
                        Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                        c794930V0e.LIZ(i, errorMsg, false);
                        MaybeEmitter<Boolean> maybeEmitter = emitter;
                        int i2 = commonRequestResponse.error;
                        String str2 = commonRequestResponse.errorMsg;
                        if (str2 != null) {
                            str = str2;
                        }
                        C794920V0d c794920V0d = this.c.LIZ;
                        Scene scene = c794920V0d.LIZIZ;
                        Step stepEV = c794920V0d.LIZJ.EV();
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i2, str, scene, stepEV, jSONObject, commonRequestResponse));
                    }
                } else {
                    this.c.LIZ(-1, "network error", false);
                    MaybeEmitter<Boolean> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C794920V0d c794920V0d2 = this.c.LIZ;
                    Scene scene2 = c794920V0d2.LIZIZ;
                    Step stepEV2 = c794920V0d2.LIZJ.EV();
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, stepEV2));
                }
                emitter.onComplete();
            }
        });
    }

    public final void LIZ(int i, String str, boolean z) {
        String enterFrom = this.LIZ.LIZJ.getEnterFrom();
        HashMap map = new HashMap();
        map.put("enter_method", this.LIZ.LIZJ.getEnterMethod());
        map.put("risk_verify", ProfileManager.VERSION);
        map.put("mail_platform", C0V58.LIZ(this.LIZ.LIZ));
        AccountMobHelper.LJFF(enterFrom, LiveAudienceAvatarConfig.DEFAULT, "sms_bind", LiveAudienceAvatarConfig.DEFAULT, "change_new_bind", 0, z, i, str, map);
    }
}
