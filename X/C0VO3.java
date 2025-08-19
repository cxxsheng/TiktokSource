package X;

import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0VO3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VO3 implements C0VOG {
    public final boolean a;
    public String b;
    public Integer c;

    @Override // X.C0VOG
    public final /* synthetic */ InterceptResult LIZIZ(String str, String str2, int i, Map map) {
        return C0VOP.LIZ(this, str, null, str2, i, map);
    }

    public C0VO3(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.bytedance.retrofit2.client.Request r11) throws java.io.IOException {
        /*
            java.lang.String r10 = ""
            if (r11 != 0) goto L5
            return r10
        L5:
            java.lang.String r5 = r11.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = "login/"
            r3 = 0
            r2 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r0, r3, r2, r1)
            if (r0 == 0) goto Lc7
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            com.bytedance.retrofit2.mime.TypedOutput r0 = r11.getBody()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> Lc2
            r0.writeTo(r9)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> Lc2
            java.lang.String r4 = r9.toString()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> Lc2
            r9.close()
            goto L40
        L2b:
            r8 = move-exception
            java.lang.String r7 = "c.s.a.u.aw.ac.se.int2.two1"
            java.lang.String r6 = "glogmet"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r4, r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "aweme-account-throwable"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r8, r0)     // Catch: java.lang.Throwable -> Lc2
            r9.close()
            r4 = r10
        L40:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r0 = r5.hashCode()
            switch(r0) {
                case -1985228840: goto Lb4;
                case -1114684321: goto L7b;
                case -900455989: goto L70;
                case -710698788: goto L54;
                case -603983382: goto L65;
                case 1601232805: goto L4b;
                default: goto L4a;
            }
        L4a:
            return r10
        L4b:
            java.lang.String r0 = "/passport/mobile/login/"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L62
            return r10
        L54:
            java.lang.String r0 = "/passport/user/login/"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4a
            boolean r0 = com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt.LIZIZ()
            if (r0 == 0) goto L4a
        L62:
            java.lang.String r10 = "phone"
            return r10
        L65:
            java.lang.String r0 = "/passport/device/one_login/"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r10 = "trustdevice_one_click"
            return r10
        L70:
            java.lang.String r0 = "/passport/mobile/sms_login/"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r10 = "sms_verification"
            return r10
        L7b:
            java.lang.String r0 = "/passport/auth/login/"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "platform=toutiao"
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r3, r2, r1)
            if (r0 != 0) goto Lbf
            java.lang.String r0 = "platform=toutiao_v2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r3, r2, r1)
            if (r0 != 0) goto Lbf
            java.lang.String r0 = "platform=weixin"
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r3, r2, r1)
            if (r0 == 0) goto L9e
            java.lang.String r10 = "weixin"
            return r10
        L9e:
            java.lang.String r0 = "platform=sina_weibo"
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r3, r2, r1)
            if (r0 == 0) goto La9
            java.lang.String r10 = "weibo"
            return r10
        La9:
            java.lang.String r0 = "platform=qzone_sns"
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r0, r3, r2, r1)
            if (r0 == 0) goto L4a
            java.lang.String r10 = "qq"
            return r10
        Lb4:
            java.lang.String r0 = "/passport/auth/one_login/"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4a
            java.lang.String r10 = "carrier_one_click"
            return r10
        Lbf:
            java.lang.String r10 = "toutiao"
            return r10
        Lc2:
            r0 = move-exception
            r9.close()
            throw r0
        Lc7:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VO3.LIZLLL(com.bytedance.retrofit2.client.Request):java.lang.String");
    }

    public static void LIZJ(C0VO4 c0vo4, String str, RenamedArrayMap renamedArrayMap) {
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObject = new JSONObject(str).optJSONObject("data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.int2.two1", "apcomp", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("verify_ways")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (strOptString = jSONObjectOptJSONObject.optString("auth_ticket")) == null) {
            strOptString = "";
        }
        renamedArrayMap.put("auth_ticket", strOptString);
        if (!TextUtils.isEmpty(c0vo4.LIZ)) {
            renamedArrayMap.put("verify_ticket", c0vo4.LIZ);
            renamedArrayMap.put("ticket", c0vo4.LIZ);
        }
        if (!TextUtils.isEmpty(c0vo4.LIZIZ)) {
            renamedArrayMap.put("profile_key", c0vo4.LIZIZ);
        }
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("sms_code_key");
        } else {
            strOptString2 = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strOptString2)) {
            renamedArrayMap.put("sms_code_key", StringUtils.encryptWithXor(strOptString2));
            renamedArrayMap.put("mix_mode", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x0229 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    @Override // X.C0VOG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZ(java.lang.String r15, com.bytedance.retrofit2.client.Request r16, java.lang.String r17, int r18, java.util.Map<java.lang.String, java.lang.String> r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VO3.LIZ(java.lang.String, com.bytedance.retrofit2.client.Request, java.lang.String, int, java.util.Map):java.util.Map");
    }
}
