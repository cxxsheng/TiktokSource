package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463640Hzz extends BaseJson implements C0I01 {
    public static final C463640Hzz a = new C463640Hzz();

    public final void LJJ(C0I00 donationResult) throws JSONException {
        Intrinsics.checkNotNullParameter(donationResult, "donationResult");
        JSONObject jSONObject = new JSONObject();
        String str = donationResult.LJ;
        if (str != null) {
            a.add(jSONObject, "contribute_id", str);
        }
        C463640Hzz c463640Hzz = a;
        c463640Hzz.add(jSONObject, "business", donationResult.LIZLLL);
        c463640Hzz.add(jSONObject, "result", donationResult.LIZ);
        c463640Hzz.add(jSONObject, "user_touch", "user_touch");
        jSONObject.put("suggestion_type", donationResult.LIZIZ.getValue());
        c463640Hzz.add(jSONObject, "donate_type", donationResult.LIZJ.getDonateType());
        jSONObject.put("status", donationResult.LJFF);
        c463640Hzz.add(jSONObject, "message", donationResult.LJI);
        Map<String, String> map = donationResult.LJII;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a.add(jSONObject, entry.getKey(), entry.getValue());
            }
        }
        C463110Hz8.LIZJ().LIZ("user_engagement_suggestion_donation_result", jSONObject);
    }

    public static String LJJI(Uri uri, String str) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            return queryParameter;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.sys14", "paparfuri", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C0I01
    public void onSysSuggestionRequestEvent(boolean z, String resultMsg, String str) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "result", z);
        add(jSONObject, "message", resultMsg);
        if (str != null) {
            a.add(jSONObject, MiPushMessage.KEY_EXTRA, str);
        }
        C463110Hz8.LIZJ().LIZ("user_engagement_request_suggestion_result", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.net.Uri r16, java.lang.String r17, org.json.JSONObject r18) throws org.json.JSONException {
        /*
            r15 = this;
            java.lang.String r10 = "suggestion_type"
            java.lang.String r11 = "item_id"
            java.lang.String r9 = "launch_mode"
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r8 = "null"
            r1 = r16
            java.lang.String r6 = LJJI(r1, r9)     // Catch: java.lang.Throwable -> L6c
            if (r6 != 0) goto L17
            r6 = r8
        L17:
            java.lang.String r0 = "gd_label"
            java.lang.String r5 = LJJI(r1, r0)     // Catch: java.lang.Throwable -> L61
            if (r5 != 0) goto L20
            r5 = r8
        L20:
            java.lang.String r4 = LJJI(r1, r10)     // Catch: java.lang.Throwable -> L64
            if (r4 != 0) goto L27
            r4 = r8
        L27:
            java.lang.String r0 = "donation_id"
            java.lang.String r3 = LJJI(r1, r0)     // Catch: java.lang.Throwable -> L67
            if (r3 != 0) goto L30
            r3 = r8
        L30:
            java.lang.String r0 = LJJI(r1, r11)     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L37
            r8 = r0
        L37:
            java.lang.String r0 = "engagement_extra"
            java.lang.String r1 = LJJI(r1, r0)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L58
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L5d
            if (r0 != 0) goto L58
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5d
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L5d
            if (r18 != 0) goto L52
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5d
            r2.<init>()     // Catch: java.lang.Throwable -> L5d
            goto L54
        L52:
            r2 = r18
        L54:
            r15.add(r2, r0)     // Catch: java.lang.Throwable -> L74
            goto L97
        L58:
            r2 = r18
            if (r2 == 0) goto L9a
            goto L97
        L5d:
            r12 = move-exception
            r2 = r18
            goto L75
        L61:
            r12 = move-exception
            r5 = r8
            goto L65
        L64:
            r12 = move-exception
        L65:
            r4 = r8
            goto L68
        L67:
            r12 = move-exception
        L68:
            r2 = r18
            r3 = r8
            goto L75
        L6c:
            r12 = move-exception
            r2 = r18
            r6 = r8
            r5 = r8
            r4 = r8
            r3 = r8
            goto L75
        L74:
            r12 = move-exception
        L75:
            java.lang.String r14 = "c.b.us.eng1.sys6.sug.se.im.sys14"
            java.lang.String r13 = "rsys2sug2int1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r14, r13, r1, r0)
            if (r2 != 0) goto L88
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L88:
            java.lang.String r1 = "error when parse params:"
            java.lang.String r0 = r12.getLocalizedMessage()
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)
            java.lang.String r0 = "error_msg"
            r2.put(r0, r1)
        L97:
            r15.add(r7, r2)
        L9a:
            r15.add(r7, r11, r8)
            r15.add(r7, r9, r6)
            java.lang.String r0 = "business"
            r15.add(r7, r0, r5)
            r15.add(r7, r10, r4)
            java.lang.String r0 = "contribute_id"
            r15.add(r7, r0, r3)
            java.lang.String r0 = "user_touch"
            r15.add(r7, r0, r0)
            X.0HzT r0 = X.C463110Hz8.LIZJ()
            r1 = r17
            r0.LIZ(r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C463640Hzz.LJJII(android.net.Uri, java.lang.String, org.json.JSONObject):void");
    }
}
