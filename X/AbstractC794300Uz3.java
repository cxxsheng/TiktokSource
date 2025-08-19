package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Uz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794300Uz3<T> implements MaybeOnSubscribe<T> {
    public final BaseAccountFlowFragment LIZ;
    public boolean LIZIZ;

    public abstract Map<String, String> LJFF(JSONObject jSONObject);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC794300Uz3(BaseAccountFlowFragment flowFragment) {
        Intrinsics.checkNotNullParameter(flowFragment, "flowFragment");
        this.LIZ = flowFragment;
        C0V32.LIZJ = this;
        C796490V6e.LIZ = this;
    }

    public static String LJ(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        if (jSONObject == null || (strOptString = jSONObject.optString("error_code")) == null) {
            strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (Intrinsics.areEqual(strOptString, "-1008") && jSONObject != null && (strOptString2 = jSONObject.optString("original_error_code", strOptString)) != null) {
            return strOptString2;
        }
        return strOptString;
    }

    public final HashMap<String, String> LIZ(JSONObject jSONObject) {
        String strOptString;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("error_code", LJ(jSONObject));
        if (jSONObject == null || (strOptString = jSONObject.optString(MiPushMessage.KEY_DESC)) == null) {
            strOptString = "";
        }
        pairArr[1] = TuplesKt.to("fail_info", strOptString);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (this.LIZIZ) {
            mapHashMapOf.put("is_alternative", ProfileManager.VERSION);
        }
        return mapHashMapOf;
    }

    public static JSONObject LIZJ(C0V19 c0v19) {
        JSONObject jSONObject;
        Integer numValueOf;
        String str;
        List<Integer> list;
        JSONObject jSONObject2;
        Object objValueOf = null;
        if (c0v19 == null || ((jSONObject = C0V5I.LIZJ(c0v19)) == null && ((jSONObject2 = c0v19.result) == null || (jSONObject = jSONObject2.optJSONObject("data")) == null))) {
            Pair[] pairArr = new Pair[3];
            if (c0v19 != null) {
                numValueOf = Integer.valueOf(c0v19.error);
            } else {
                numValueOf = null;
            }
            pairArr[0] = TuplesKt.to("error_code", String.valueOf(numValueOf));
            if (c0v19 != null && ((list = c0v19.rawErrorCodeList) == null || (objValueOf = CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null)) {
                objValueOf = Integer.valueOf(c0v19.error);
            }
            pairArr[1] = TuplesKt.to("original_error_code", String.valueOf(objValueOf));
            if (c0v19 == null || (str = c0v19.errorMsg) == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("fail_info", str);
            jSONObject = new JSONObject(MapsKt__MapsKt.mapOf(pairArr));
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LIZIZ(org.json.JSONObject r7) {
        /*
            r6 = this;
            r0 = 2
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            r4 = 0
            r5 = 1
            if (r7 == 0) goto L7e
            java.lang.String r0 = "new_user"
            int r0 = r7.optInt(r0)
            if (r0 != 0) goto L7e
            r0 = 1
        L10:
            r0 = r0 ^ 1
            java.lang.String r2 = "1"
            if (r0 == 0) goto L7b
            r1 = r2
        L17:
            java.lang.String r0 = "is_register"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r4] = r0
            java.lang.String r1 = "user_id"
            java.lang.String r4 = ""
            if (r7 == 0) goto L2b
            java.lang.String r0 = r7.optString(r1)
            if (r0 != 0) goto L2c
        L2b:
            r0 = r4
        L2c:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r3[r5] = r0
            java.util.HashMap r3 = kotlin.collections.MapsKt.hashMapOf(r3)
            boolean r0 = r6.LIZIZ
            if (r0 == 0) goto L3f
            java.lang.String r0 = "is_alternative"
            r3.put(r0, r2)
        L3f:
            if (r7 == 0) goto L79
            java.lang.String r0 = "source"
            java.lang.String r2 = "normal"
            java.lang.String r1 = r7.optString(r0, r2)
            if (r1 == 0) goto L79
            boolean r0 = X.C1020003s3.LIZIZ(r1)
            if (r0 != 0) goto L52
            r2 = r1
        L52:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r0 = "uid_type"
            r3.put(r0, r2)
            java.lang.String r1 = "oper_staff_relation_info"
            if (r7 == 0) goto L78
            boolean r0 = r7.has(r1)
            if (r0 != r5) goto L78
            org.json.JSONObject r1 = r7.optJSONObject(r1)
            if (r1 == 0) goto L73
            java.lang.String r0 = "sec_oper_staff_user_id"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L73
            r4 = r0
        L73:
            java.lang.String r0 = "operator_id"
            r3.put(r0, r4)
        L78:
            return r3
        L79:
            r2 = 0
            goto L52
        L7b:
            java.lang.String r1 = "2"
            goto L17
        L7e:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC794300Uz3.LIZIZ(org.json.JSONObject):java.util.HashMap");
    }

    public static JSONObject LIZLLL(C795340V1t c795340V1t) {
        JSONObject jSONObject;
        Integer numValueOf;
        Object objValueOf;
        String str;
        C810030VjK c810030VjK;
        C810030VjK c810030VjK2;
        JSONObject jSONObject2;
        C810030VjK c810030VjK3;
        Long lValueOf = null;
        if (c795340V1t == null || (((jSONObject2 = c795340V1t.result) == null || (jSONObject = jSONObject2.optJSONObject("data")) == null) && ((c810030VjK3 = c795340V1t.LIZ) == null || (jSONObject = c810030VjK3.LJIILJJIL) == null))) {
            Pair[] pairArr = new Pair[5];
            if (c795340V1t != null) {
                numValueOf = Integer.valueOf(c795340V1t.error);
            } else {
                numValueOf = null;
            }
            int i = 0;
            pairArr[0] = TuplesKt.to("error_code", String.valueOf(numValueOf));
            if (c795340V1t != null) {
                List<Integer> list = c795340V1t.rawErrorCodeList;
                if (list == null || (objValueOf = CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
                    objValueOf = Integer.valueOf(c795340V1t.error);
                }
            } else {
                objValueOf = null;
            }
            pairArr[1] = TuplesKt.to("original_error_code", String.valueOf(objValueOf));
            if (c795340V1t != null) {
                str = c795340V1t.errorMsg;
            } else {
                str = null;
            }
            pairArr[2] = TuplesKt.to("fail_info", str);
            if (c795340V1t != null && (c810030VjK2 = c795340V1t.LIZ) != null) {
                lValueOf = Long.valueOf(c810030VjK2.LIZ);
            }
            pairArr[3] = TuplesKt.to("user_id", lValueOf);
            if (c795340V1t != null && (c810030VjK = c795340V1t.LIZ) != null && c810030VjK.LJI) {
                i = 1;
            }
            pairArr[4] = TuplesKt.to("new_user", Integer.valueOf(i));
            jSONObject = new JSONObject(MapsKt__MapsKt.mapOf(pairArr));
        }
        return jSONObject;
    }
}
