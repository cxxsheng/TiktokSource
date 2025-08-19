package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0VZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804110VZm implements C0VZL {
    public final /* synthetic */ C804160VZr LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ AbstractC804180VZt LJIIIIZZ;

    @Override // X.C0VZL
    public final void onError(String str) {
        C804160VZr c804160VZr = this.LIZ;
        c804160VZr.LJFF = SystemClock.elapsedRealtime() - this.LIZIZ;
        c804160VZr.LIZIZ = -1;
        c804160VZr.LIZJ = str;
        AbstractC804180VZt abstractC804180VZt = this.LJIIIIZZ;
        if (abstractC804180VZt != null) {
            abstractC804180VZt.LIZ(this.LIZ, false);
        }
    }

    @Override // X.C0VZL
    public final void LIZ(Map<String, String> map) {
        this.LIZ.LJFF = SystemClock.elapsedRealtime() - this.LIZIZ;
        this.LIZ.LJI = System.currentTimeMillis();
        if (map != null) {
            map.put("x-uc-bypass-token", ProfileManager.VERSION);
        }
        C801230VOk.LJIIIIZZ().LIZ("/passport/safe/get_token/", map, MapsKt__MapsKt.mapOf(TuplesKt.to("local_account_sdk_skip_network_check", ProfileManager.VERSION), TuplesKt.to("token_challenge", this.LIZJ), TuplesKt.to("token_challenge_method", this.LIZLLL), TuplesKt.to("client_aid", this.LJ), TuplesKt.to("client_package", this.LJFF), TuplesKt.to("client_signature", this.LJI), TuplesKt.to("login_scene", this.LJII), TuplesKt.to("response_format_type", "app")), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VZl
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                Boolean boolValueOf;
                Integer numValueOf;
                String str;
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestGetToken(), onResponse, clientPkg=");
                sb.append(this.c.LJFF);
                sb.append(", ");
                sb.append("challenge=");
                sb.append(this.c.LIZJ);
                sb.append(", success=");
                JSONObject jSONObject = null;
                if (commonRequestResponse != null) {
                    boolValueOf = Boolean.valueOf(commonRequestResponse.success);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", ");
                sb.append("error=");
                if (commonRequestResponse != null) {
                    numValueOf = Integer.valueOf(commonRequestResponse.error);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", errorMsg=");
                if (commonRequestResponse != null) {
                    str = commonRequestResponse.errorMsg;
                } else {
                    str = null;
                }
                sb.append(str);
                C0VYC.LIZLLL("AccountGroupNetworkHelper", StringBuilderCache.release(sb));
                this.c.LIZ.LJII = System.currentTimeMillis();
                C804160VZr c804160VZr = this.c.LIZ;
                c804160VZr.LJIIIIZZ = c804160VZr.LJII - c804160VZr.LJI;
                c804160VZr.LIZIZ = 0;
                if (commonRequestResponse != null) {
                    jSONObject = commonRequestResponse.data;
                }
                if (jSONObject == null) {
                    c804160VZr.LIZIZ = -3;
                    c804160VZr.LIZJ = "server error:-1, data is null";
                    return;
                }
                String strOptString = commonRequestResponse.data.optString("token");
                if (strOptString == null) {
                    strOptString = "";
                }
                if (strOptString.length() > 0) {
                    C804160VZr c804160VZr2 = this.c.LIZ;
                    c804160VZr2.LIZ = true;
                    c804160VZr2.LIZLLL = strOptString;
                } else {
                    C804160VZr c804160VZr3 = this.c.LIZ;
                    c804160VZr3.LIZIZ = -3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("server error:");
                    sb2.append(commonRequestResponse.error);
                    sb2.append(',');
                    String str2 = commonRequestResponse.errorMsg;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                    sb2.append(str2);
                    c804160VZr3.LIZJ = StringBuilderCache.release(sb2);
                }
                C804110VZm c804110VZm = this.c;
                AbstractC804180VZt abstractC804180VZt = c804110VZm.LJIIIIZZ;
                if (abstractC804180VZt == null) {
                    return;
                }
                abstractC804180VZt.LIZ(c804110VZm.LIZ, false);
            }
        });
    }

    public C804110VZm(C804160VZr c804160VZr, long j, String str, String str2, String str3, String str4, String str5, String str6, AbstractC804180VZt abstractC804180VZt) {
        this.LIZ = c804160VZr;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = abstractC804180VZt;
    }
}
