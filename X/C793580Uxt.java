package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793580Uxt implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final String LJFF;
    public final HashMap<String, String> LJI;

    public final void LIZ() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, this.LJI);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C0V5I.LIZ(baseAccountFlowFragment, map);
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        BDAccountDelegate.getCommonRequestProxy().LIZIZ(this.LIZIZ, this.LIZJ, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uxq
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    if (commonRequestResponse.success) {
                        this.c.LIZIZ(true, commonRequestResponse);
                        emitter.onSuccess(commonRequestResponse);
                    } else {
                        this.c.LIZIZ(false, commonRequestResponse);
                        MaybeEmitter<CommonRequestResponse> maybeEmitter = emitter;
                        int i = commonRequestResponse.error;
                        String str = commonRequestResponse.errorMsg;
                        if (str == null) {
                            str = "";
                        }
                        C793580Uxt c793580Uxt = this.c;
                        Scene scene = c793580Uxt.LIZLLL;
                        Step step = c793580Uxt.LJ;
                        JSONObject jSONObject = commonRequestResponse.data;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        maybeEmitter.onError(new NetworkException(i, str, scene, step, jSONObject, commonRequestResponse));
                    }
                } else {
                    MaybeEmitter<CommonRequestResponse> maybeEmitter2 = emitter;
                    C793500Uxl c793500Uxl = NetworkException.Companion;
                    C793580Uxt c793580Uxt2 = this.c;
                    Scene scene2 = c793580Uxt2.LIZLLL;
                    Step step2 = c793580Uxt2.LJ;
                    c793500Uxl.getClass();
                    maybeEmitter2.onError(C793500Uxl.LIZ(scene2, step2));
                }
                emitter.onComplete();
            }
        });
    }

    public final void LIZJ(boolean z, CommonRequestResponse commonRequestResponse) {
        int i;
        String str;
        if (!z && commonRequestResponse != null && commonRequestResponse.error == 1057) {
            LIZ();
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = this.LJI;
        if (map2 != null) {
            map.putAll(map2);
        }
        if (z) {
            map.put("status", "success");
        } else {
            map.put("status", "fail");
            if (commonRequestResponse != null) {
                i = commonRequestResponse.error;
            } else {
                i = -1;
            }
            map.put("error_code", String.valueOf(i));
            if (commonRequestResponse == null || (str = commonRequestResponse.errorMsg) == null) {
                str = "";
            }
            map.put("fail_info", str);
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, map);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        Map<String, String> map3 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "builder(...)");
        C0V4L.LIZJ(this.LJFF, map3);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r4, com.bytedance.sdk.account.api.response.CommonRequestResponse r5) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.account.business.common.Step r0 = r3.LJ
            int[] r1 = X.C793590Uxu.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L99
            r0 = 2
            if (r1 == r0) goto L95
            r0 = 3
            if (r1 != r0) goto L20
            if (r4 != 0) goto L21
            if (r5 == 0) goto L37
            int r1 = r5.error
            r0 = 1057(0x421, float:1.481E-42)
            if (r1 != r0) goto L23
            r3.LIZ()
        L20:
            return
        L21:
            if (r5 == 0) goto L37
        L23:
            org.json.JSONObject r1 = r5.data
            if (r1 == 0) goto L37
            java.lang.String r0 = "oper_staff_relation_info"
            org.json.JSONObject r1 = r1.optJSONObject(r0)
            if (r1 == 0) goto L37
            java.lang.String r0 = "sec_oper_staff_user_id"
            java.lang.String r0 = r1.optString(r0)
            if (r0 != 0) goto L42
        L37:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            X.0V2z r0 = r0.getOperatorUserInfo()
            r0.getClass()
        L42:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r3.LJI
            if (r0 == 0) goto L4e
            r2.putAll(r0)
        L4e:
            java.lang.String r1 = "status"
            if (r4 == 0) goto L73
            java.lang.String r0 = "success"
            r2.put(r1, r0)
        L57:
            X.0Uy0 r1 = new X.0Uy0
            r1.<init>()
            com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r3.LIZ
            r0.appendCommonParams(r1, r2)
            com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r0 = r3.LIZ
            X.C0V5I.LIZIZ(r0, r1)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.LIZ
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r3.LJFF
            X.C0V4L.LIZJ(r0, r1)
            return
        L73:
            java.lang.String r0 = "fail"
            r2.put(r1, r0)
            if (r5 == 0) goto L93
            int r0 = r5.error
        L7c:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "error_code"
            r2.put(r0, r1)
            if (r5 == 0) goto L8b
            java.lang.String r1 = r5.errorMsg
            if (r1 != 0) goto L8d
        L8b:
            java.lang.String r1 = ""
        L8d:
            java.lang.String r0 = "fail_info"
            r2.put(r0, r1)
            goto L57
        L93:
            r0 = -1
            goto L7c
        L95:
            r3.LIZJ(r4, r5)
            return
        L99:
            r3.LIZJ(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C793580Uxt.LIZIZ(boolean, com.bytedance.sdk.account.api.response.CommonRequestResponse):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C793580Uxt(BaseAccountFlowFragment baseAccountFlowFragment, String str, Map map, Scene scene, Step step, HashMap map2, int i) {
        String strLIZIZ;
        if ((i & 32) != 0) {
            strLIZIZ = EnterpriseUserKeva.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        this(baseAccountFlowFragment, str, (Map<String, String>) map, scene, step, strLIZIZ, (HashMap<String, String>) ((i & 64) == 0 ? map2 : null));
    }

    public C793580Uxt(BaseAccountFlowFragment fragment, String path, Map<String, String> params, Scene scene, Step step, String source, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = fragment;
        this.LIZIZ = path;
        this.LIZJ = params;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = source;
        this.LJI = map;
    }
}
