package X;

import O.O;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.larksso.LarkSSOActivity;
import com.ss.android.larksso.SSOErrorType;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;

/* renamed from: X.0HvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460700HvF {
    public static C460560Hv1 LJII = new Object() { // from class: X.0Hv1
    };
    public String LIZ;
    public InterfaceC460730HvI LIZIZ;
    public Activity LIZJ;
    public C460710HvG LIZLLL;
    public String LJ;
    public String LJFF;
    public final ArrayList<C460720HvH> LJI = new ArrayList<>();

    public static String LJI(String str, boolean z) {
        return O.C("passport.", str, z ? ".cn" : ".com");
    }

    public static String LJIIIIZZ() {
        return UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public final void LJ(String str) {
        LJII.getClass();
        InterfaceC460730HvI interfaceC460730HvI = this.LIZIZ;
        if (interfaceC460730HvI != null) {
            interfaceC460730HvI.LIZ(new C460770HvM(str));
            this.LIZIZ = null;
        }
    }

    public final String LJFF() {
        String str = new String();
        C460710HvG c460710HvG = this.LIZLLL;
        if (c460710HvG == null || c460710HvG.LJI == null) {
            return "";
        }
        for (int i = 0; i < this.LIZLLL.LJI.size(); i++) {
            str = str.concat(this.LIZLLL.LJI.get(i)).concat(" ");
        }
        return str.trim();
    }

    public final String LJII() {
        String str;
        boolean z;
        this.LIZLLL.getClass();
        if ("Feishu".equals(this.LIZLLL.LIZIZ)) {
            str = "feishu";
            z = true;
        } else {
            str = "larksuite";
            z = false;
        }
        return LJI(str, z);
    }

    public final String LJIIIZ() {
        C460710HvG c460710HvG = this.LIZLLL;
        return (c460710HvG == null || TextUtils.isEmpty(c460710HvG.LIZ)) ? "" : this.LIZLLL.LIZ.concat("://").concat("oauth");
    }

    public final String LJIIJJI() {
        return !TextUtils.isEmpty(this.LIZLLL.LIZLLL) ? this.LIZLLL.LIZLLL : !TextUtils.isEmpty(Locale.getDefault().getLanguage()) ? Locale.getDefault().getLanguage() : "zh";
    }

    public final synchronized void LJIILL(C460710HvG c460710HvG, InterfaceC460730HvI interfaceC460730HvI) {
        this.LIZLLL = c460710HvG;
        this.LIZJ = c460710HvG.LIZJ;
        this.LIZIZ = interfaceC460730HvI;
        LJII.getClass();
        if (LJIILIIL()) {
            LIZLLL();
        } else {
            LJII.getClass();
        }
    }

    public final String LIZIZ() {
        this.LIZ = LJIIIIZZ();
        return LJIILLIIL(String.format("https://%s/%s?%s=%s&%s=%s&%s=%s&%s=%s&sdk_platform=Android&source=sso_web&sso_sdk=1&safety_mode=%s&%s=%s&%s=%s", LJII(), "suite/passport/sdk/oauth", Constants.APP_ID, this.LIZLLL.LIZ, "response_type", "code", "state", this.LIZ, "lang", LJIIJJI(), 1L, "redirect_uri", LJIIIZ(), "scope", LJFF()), this.LIZ, "");
    }

    public final boolean LJIILIIL() {
        C460710HvG c460710HvG = this.LIZLLL;
        if (c460710HvG != null && !TextUtils.isEmpty(c460710HvG.LIZ) && !TextUtils.isEmpty(this.LIZLLL.LIZIZ) && (("Feishu".equals(this.LIZLLL.LIZIZ) || "Lark".equals(this.LIZLLL.LIZIZ)) && !TextUtils.isEmpty(this.LIZLLL.LJ))) {
            return true;
        }
        LJ(SSOErrorType.PARAMETER_ERROR.a);
        return false;
    }

    public final String LIZ() {
        String strEncodeToString;
        byte[] bArrDigest;
        this.LIZ = LJIIIIZZ();
        byte[] bytes = LJIIIIZZ().getBytes();
        String strEncodeToString2 = "";
        if (bytes == null || bytes.length == 0) {
            strEncodeToString = "";
        } else {
            strEncodeToString = Base64.encodeToString(bytes, 11);
        }
        this.LJ = strEncodeToString;
        if (strEncodeToString != null && strEncodeToString.length() > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(strEncodeToString.getBytes());
                bArrDigest = messageDigest.digest();
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        } else {
            bArrDigest = new byte[0];
        }
        if (bArrDigest != null && bArrDigest.length != 0) {
            strEncodeToString2 = Base64.encodeToString(bArrDigest, 11);
        }
        this.LJFF = strEncodeToString2;
        return LJIILLIIL(String.format("https://%s/%s?%s=%s&%s=%s&%s=%s&%s=%s&sdk_platform=Android&source=sso_web&sso_sdk=1&safety_mode=%s&%s=%s&%s=%s&%s=%s&%s=%s&%s=%s", LJII(), "suite/passport/sdk/oauth", Constants.APP_ID, this.LIZLLL.LIZ, "response_type", "code", "state", this.LIZ, "lang", LJIIJJI(), 1L, "code_challenge_method", "S256", "code_challenge", this.LJFF, "redirect_uri", LJIIIZ(), "scope", LJFF(), "sdk_version", "3.0.7"), this.LIZ, this.LJ);
    }

    public final void LIZLLL() {
        String strLIZIZ;
        String strLIZIZ2;
        C460560Hv1 c460560Hv1 = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start_sso_auth,appId:");
        sb.append(this.LIZLLL.LIZ);
        sb.append(",deviceId:");
        sb.append(this.LIZLLL.LJ);
        sb.append(",testUnit:");
        this.LIZLLL.getClass();
        sb.append("");
        sb.append(",server:");
        sb.append(this.LIZLLL.LIZIZ);
        sb.append(",useWeb:");
        this.LIZLLL.getClass();
        sb.append(false);
        sb.append(",sdkVersion:");
        sb.append("3.0.7");
        StringBuilderCache.release(sb);
        c460560Hv1.getClass();
        this.LIZLLL.getClass();
        try {
            if (this.LIZLLL.LJFF) {
                strLIZIZ2 = LIZ();
            } else {
                strLIZIZ2 = LIZIZ();
            }
            LJIIL(strLIZIZ2);
        } catch (Throwable unused) {
            if (this.LIZLLL.LJFF) {
                strLIZIZ = LIZ();
            } else {
                strLIZIZ = LIZIZ();
            }
            LJII.getClass();
            Intent intent = new Intent(this.LIZJ, (Class<?>) LarkSSOActivity.class);
            intent.putExtra("build_url", strLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZJ, intent, 0);
        }
    }

    public final String LJIIJ(Uri uri) {
        if (!TextUtils.isEmpty(uri.getQueryParameter("state")) && !this.LJI.isEmpty()) {
            for (int i = 0; i < this.LJI.size(); i++) {
                if (LIZJ(i, uri)) {
                    return this.LJI.get(i).LIZ;
                }
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.String r14) {
        /*
            r13 = this;
            X.0Hv1 r0 = X.C460700HvF.LJII
            r0.getClass()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "lark://ssoclient/web?url="
            java.lang.String r0 = r0.concat(r14)
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0, r1)
            java.lang.String r0 = "internal"
            r5 = 1
            r3.putExtra(r0, r5)
            android.app.Activity r0 = r13.LIZJ
            android.content.pm.PackageManager r9 = r0.getPackageManager()
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r2 = 0
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r0 != 0) goto L79
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r2] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r5] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L79
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r2, r0)
            r0 = -1581954519(0xffffffffa1b54a29, float:-1.2284667E-18)
            r12.setHashTokenValue(r0)
            r12.psm = r2
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L6d:
            int r0 = r0.size()
            if (r0 <= 0) goto L7e
            android.app.Activity r0 = r13.LIZJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r0, r3, r2)
            return
        L79:
            java.util.List r0 = r9.queryIntentActivities(r3, r4)
            goto L6d
        L7e:
            X.0Hv1 r0 = X.C460700HvF.LJII
            r0.getClass()
            android.content.Intent r3 = new android.content.Intent
            android.app.Activity r1 = r13.LIZJ
            java.lang.Class<com.ss.android.larksso.LarkSSOActivity> r0 = com.ss.android.larksso.LarkSSOActivity.class
            r3.<init>(r1, r0)
            java.lang.String r0 = "build_url"
            r3.putExtra(r0, r14)
            android.app.Activity r0 = r13.LIZJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460700HvF.LJIIL(java.lang.String):void");
    }

    public final boolean LIZJ(int i, Uri uri) {
        if (!this.LJI.isEmpty() && this.LJI.get(i) != null && !TextUtils.isEmpty(this.LJI.get(i).LIZIZ) && this.LJI.get(i).LIZIZ.equals(uri.getQueryParameter("state"))) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL(Activity activity, Intent intent) {
        SSOErrorType sSOErrorType;
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data != null && data.toString().contains("state") && data.toString().contains("code")) {
            C460560Hv1 c460560Hv1 = LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sso_auth_callback_data_process,the returned scheme is:");
            sb.append(data.toString());
            StringBuilderCache.release(sb);
            c460560Hv1.getClass();
            if (TextUtils.isEmpty(data.getQueryParameter("code"))) {
                LJII.getClass();
                LJ(SSOErrorType.NO_VALID_CODE.a);
            } else if (!TextUtils.isEmpty(data.getQueryParameter("state")) && !this.LJI.isEmpty()) {
                for (int i = 0; i < this.LJI.size(); i++) {
                    if (LIZJ(i, data)) {
                        String queryParameter = data.getQueryParameter("code");
                        if ("/cancel".equalsIgnoreCase(data.getPath())) {
                            C460560Hv1 c460560Hv12 = LJII;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("sso_auth_callback_data_process,authorization cancel, the code returned is:");
                            sb2.append(queryParameter);
                            StringBuilderCache.release(sb2);
                            c460560Hv12.getClass();
                            sSOErrorType = SSOErrorType.CANCELLED;
                        } else if ("/failure".equalsIgnoreCase(data.getPath())) {
                            String queryParameter2 = data.getQueryParameter("err_code");
                            C460560Hv1 c460560Hv13 = LJII;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("sso_auth_callback_data_processauthorization failed, the code is:");
                            sb3.append(queryParameter);
                            sb3.append(", The error code is");
                            sb3.append(queryParameter2);
                            StringBuilderCache.release(sb3);
                            c460560Hv13.getClass();
                            sSOErrorType = SSOErrorType.AUTH_FAILED;
                        } else {
                            C460560Hv1 c460560Hv14 = LJII;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("sso_auth_callback_data_processauthorization success, the code is:");
                            sb4.append(queryParameter);
                            StringBuilderCache.release(sb4);
                            c460560Hv14.getClass();
                            LJIIJ(data);
                            LJII.getClass();
                            InterfaceC460730HvI interfaceC460730HvI = this.LIZIZ;
                            if (interfaceC460730HvI != null) {
                                interfaceC460730HvI.LIZIZ(new C460770HvM(queryParameter));
                                this.LIZIZ = null;
                            }
                            LJII.getClass();
                            this.LJI.clear();
                        }
                        String str = sSOErrorType.a;
                        LJIIJ(data);
                        LJ(str);
                        LJII.getClass();
                        this.LJI.clear();
                    }
                }
                LJII.getClass();
                C460560Hv1 c460560Hv15 = LJII;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("sso_auth_callback_data_processauthorization failed, state is inconsistent, now state is:");
                sb5.append(this.LIZ);
                StringBuilderCache.release(sb5);
                c460560Hv15.getClass();
                LJ(SSOErrorType.BAD_STATE.a);
                LJII.getClass();
                this.LJI.clear();
            } else {
                LJII.getClass();
                C460560Hv1 c460560Hv152 = LJII;
                StringBuilder sb52 = StringBuilderCache.get();
                sb52.append("sso_auth_callback_data_processauthorization failed, state is inconsistent, now state is:");
                sb52.append(this.LIZ);
                StringBuilderCache.release(sb52);
                c460560Hv152.getClass();
                LJ(SSOErrorType.BAD_STATE.a);
                LJII.getClass();
                this.LJI.clear();
            }
        }
        if (activity.getIntent().getData() != null) {
            activity.getIntent().setData(null);
        }
    }

    public final String LJIILLIIL(String str, String str2, String str3) throws UnsupportedEncodingException {
        try {
            this.LJI.add(new C460720HvH(str2, str3));
            str = URLEncoder.encode(str, "utf-8");
            return str;
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJII.getClass();
            LJ(SSOErrorType.PARAMETER_ERROR.a);
            return str;
        }
    }
}
