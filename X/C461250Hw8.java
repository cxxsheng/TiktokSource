package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0Hw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461250Hw8 {
    public static String LIZJ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return "";
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("luckyunion_account_sdk")) != null) {
                return jSONObjectOptJSONObject.optString("passport_data", "");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.ut.TokenDataUtils", "getTokenConfigStr", "java/lang/Throwable", ProfileManager.VERSION);
            th.getLocalizedMessage();
        }
        return "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0011 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set<com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy> LIZ(java.util.List<java.lang.String> r3) {
        /*
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            if (r3 == 0) goto L75
            int r0 = r3.size()
            if (r0 <= 0) goto L75
            java.util.Iterator r3 = r3.iterator()
        L11:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L11
            r1.getClass()
            int r0 = r1.hashCode()
            switch(r0) {
                case -1971701722: goto L5e;
                case -1488502548: goto L52;
                case 133170815: goto L46;
                case 801642849: goto L3a;
                case 1235699901: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L11
        L2e:
            java.lang.String r0 = "union_account"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy r1 = com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy.UNION_ACCOUNT
            goto L69
        L3a:
            java.lang.String r0 = "union_provider"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy r1 = com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy.UNION_PROVIDER
            goto L69
        L46:
            java.lang.String r0 = "union_activity"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy r1 = com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy.UNION_ACTIVITY
            goto L69
        L52:
            java.lang.String r0 = "union_file"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy r1 = com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy.UNION_FILE
            goto L69
        L5e:
            java.lang.String r0 = "union_clipboard"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L11
            com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy r1 = com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy.UNION_CLIPBOARD
        L69:
            if (r1 == 0) goto L11
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L11
            r2.add(r1)
            goto L11
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461250Hw8.LIZ(java.util.List):java.util.Set");
    }

    public static Set<String> LIZLLL(List<String> list, boolean z) {
        HashSet hashSet = new HashSet();
        if (list != null && list.size() > 0) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str) && z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("boe");
                    sb.append(str);
                    hashSet.add(StringBuilderCache.release(sb));
                }
            }
        }
        return hashSet;
    }

    public static String LIZIZ(JSONObject jSONObject, boolean z) {
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return "";
        }
        if (z) {
            str = "block_path_prefix_list";
        } else {
            str = "path_prefix_list";
        }
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("luckyunion_account_sdk")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("intercept_regulation")) != null) {
                return jSONObjectOptJSONObject2.optString(str, "");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.ut.TokenDataUtils", "getInterceptPathListStr", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenDataHelper", th.getLocalizedMessage());
        }
        return "";
    }
}
