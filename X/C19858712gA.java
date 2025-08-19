package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19858712gA implements InterfaceC19858112g4 {
    public final BaseCommonJavaMethod.IReturn LIZ;

    public C19858712gA(BaseCommonJavaMethod.IReturn iReturn) {
        this.LIZ = iReturn;
    }

    @Override // X.InterfaceC19858112g4
    public final void LIZ(Object obj) {
        BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
        if (iReturn != null) {
            iReturn.onSuccess(obj, 1, "");
        }
    }

    @Override // X.InterfaceC19858112g4
    public final Pair<Integer, C19858212g5> LIZJ(JSONObject params) {
        int i;
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data").optJSONObject("data");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk_info");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("trade_info");
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
            C19858212g5 c19858212g5 = new C19858212g5();
            String strOptString2 = jSONObjectOptJSONObject3.optString("way");
            if (TextUtils.equals(strOptString2, "2")) {
                if (jSONObjectOptJSONObject2.has("url")) {
                    strOptString = jSONObjectOptJSONObject2.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                } else {
                    strOptString = jSONObjectOptJSONObject2.optString("order_info");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString3 = jSONObjectOptJSONObject2.optString("sign");
                    String strOptString4 = jSONObjectOptJSONObject2.optString("sign_type");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strOptString);
                        sb.append("&sign=\"");
                        sb.append(strOptString3);
                        sb.append('\"');
                        strOptString = StringBuilderCache.release(sb);
                    }
                    if (!TextUtils.isEmpty(strOptString4)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strOptString);
                        sb2.append("&sign_type=\"");
                        sb2.append(strOptString4);
                        sb2.append('\"');
                        strOptString = StringBuilderCache.release(sb2);
                    }
                }
                c19858212g5.LIZIZ = strOptString;
                i = 0;
            } else if (TextUtils.equals(strOptString2, ProfileManager.VERSION)) {
                c19858212g5.LIZJ = jSONObjectOptJSONObject2.optString("appid");
                c19858212g5.LIZLLL = jSONObjectOptJSONObject2.optString("partnerid");
                c19858212g5.LJFF = jSONObjectOptJSONObject2.optString("noncestr");
                c19858212g5.LJ = jSONObjectOptJSONObject2.optString("prepayid");
                c19858212g5.LJI = jSONObjectOptJSONObject2.optString("timestamp");
                c19858212g5.LJII = jSONObjectOptJSONObject2.optString("sign");
                i = 1;
            }
            c19858212g5.LIZ = i;
            return new Pair<>(Integer.valueOf(i), c19858212g5);
        }
        return null;
    }

    @Override // X.InterfaceC19858112g4
    public final void LIZIZ(int i, int i2, int i3) {
        BaseCommonJavaMethod.IReturn iReturn = this.LIZ;
        if (iReturn != null) {
            iReturn.onSuccess(null, i3, "");
        }
    }
}
