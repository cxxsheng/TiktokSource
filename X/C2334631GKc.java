package X;

import Y.ADListenerS712S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.api.model.VerifyObject;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1GKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334631GKc {
    public static final C2334631GKc LIZ = new C2334631GKc();

    public static AuthorizationRequest LJFF(Bundle arguments) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        AuthorizationRequest authorizationRequest = new AuthorizationRequest(arguments);
        String str = authorizationRequest.scope;
        if (str != null) {
            authorizationRequest.scope = StringsKt__StringsJVMKt.replace$default(str, " ", "", false, 4, (Object) null);
        }
        String str2 = authorizationRequest.optionalScope1;
        if (str2 != null) {
            authorizationRequest.optionalScope1 = StringsKt__StringsJVMKt.replace$default(str2, " ", "", false, 4, (Object) null);
        }
        String str3 = authorizationRequest.optionalScope0;
        if (str3 != null) {
            authorizationRequest.optionalScope0 = StringsKt__StringsJVMKt.replace$default(str3, " ", "", false, 4, (Object) null);
        }
        VerifyObject verifyObject = authorizationRequest.LIZIZ;
        if (verifyObject != null) {
            String verifyScope = verifyObject.getVerifyScope();
            if (verifyScope != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(verifyScope, " ", "", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            verifyObject.setVerifyScope(strReplace$default);
        }
        return authorizationRequest;
    }

    public static String LIZIZ(AuthorizationRequest request) {
        String verifyScope;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(request.scope)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(request.scope);
        }
        if (!TextUtils.isEmpty(request.optionalScope0)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(request.optionalScope0);
        }
        if (!TextUtils.isEmpty(request.optionalScope1)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(request.optionalScope1);
        }
        VerifyObject verifyObject = request.LIZIZ;
        if (verifyObject != null && (verifyScope = verifyObject.getVerifyScope()) != null && !TextUtils.isEmpty(verifyScope)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(verifyScope);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJII(Context context, int i, Function0 backToThird) {
        String string;
        Intrinsics.checkNotNullParameter(backToThird, "backToThird");
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        if (context != null) {
            string = context.getString(i);
        } else {
            string = null;
        }
        builder.setMessage(string);
        builder.setPositiveButton(R.string.__res_0x7f116515, new DialogInterface.OnClickListener() { // from class: X.1GKd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS712S0100000_28(backToThird, 18));
    }

    public static int LIZJ(String scope, AuthorizationRequest request, AuthParams authParams) {
        HashMap<String, Integer> mapLJI;
        String verifyScope;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.scope;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) scope, false, 2, (Object) null)) {
            return 2;
        }
        String str2 = request.optionalScope0;
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) scope, false, 2, (Object) null)) {
            return 0;
        }
        String str3 = request.optionalScope1;
        if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) scope, false, 2, (Object) null)) {
            return 1;
        }
        VerifyObject verifyObject = request.LIZIZ;
        if (verifyObject != null && (verifyScope = verifyObject.getVerifyScope()) != null && StringsKt__StringsKt.contains$default((CharSequence) verifyScope, (CharSequence) scope, false, 2, (Object) null)) {
            return 3;
        }
        if (authParams == null || (mapLJI = authParams.LJI()) == null || !mapLJI.containsKey(scope)) {
            return -1;
        }
        C2334631GKc c2334631GKc = LIZ;
        Integer num = mapLJI.get(scope);
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        c2334631GKc.getClass();
        if (iIntValue == 0) {
            return 2;
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            return 1;
        }
        return 0;
    }

    public static void LIZ(JSONObject jSONObject, SendAuth$Request sendAuth$Request, Bundle bundle) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        boolean z;
        Integer numValueOf;
        if (jSONObject == null || (strOptString = jSONObject.optString("client_key")) == null) {
            strOptString = "";
        }
        String strOptString4 = null;
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("state");
            strOptString3 = jSONObject.optString("redirect_uri");
        } else {
            strOptString2 = null;
            strOptString3 = null;
        }
        sendAuth$Request.clientKey = strOptString;
        sendAuth$Request.state = strOptString2;
        sendAuth$Request.authFrom = "wap_to_native";
        sendAuth$Request.redirectUri = strOptString3;
        if (jSONObject != null && jSONObject.has("enter_from")) {
            if (sendAuth$Request.extras == null) {
                sendAuth$Request.extras = new Bundle();
            }
            sendAuth$Request.extras.putString("enter_from", jSONObject.optString("enter_from", ""));
        }
        if (jSONObject != null) {
            strOptString4 = jSONObject.optString("agreement_id", "");
        }
        if (jSONObject != null && (numValueOf = Integer.valueOf(jSONObject.optInt("proto_show", 0))) != null && numValueOf.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (sendAuth$Request.extras == null) {
            sendAuth$Request.extras = new Bundle();
        }
        sendAuth$Request.extras.putString("agreement_id", strOptString4);
        sendAuth$Request.extras.putBoolean("proto_show", z);
        bundle.putString("_bytedance_params_client_key", strOptString);
        bundle.putString("source", AuthLevelViewModel.AUTHFROM.JSB.getKey());
        if (jSONObject != null && true == jSONObject.has("custom_auth_style_id")) {
            bundle.putString("custom_auth_style_id", JSONObjectProtectorUtils.getString(jSONObject, "custom_auth_style_id"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(org.json.JSONObject r8, android.os.Bundle r9, kotlin.jvm.functions.Function3 r10) {
        /*
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "onError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            com.bytedance.sdk.account.common.model.SendAuth$Request r4 = new com.bytedance.sdk.account.common.model.SendAuth$Request
            r4.<init>()
            java.lang.String r7 = "scope"
            r3 = 1
            if (r8 == 0) goto Lb5
            boolean r0 = r8.has(r7)
            if (r0 != r3) goto Lb5
            r0 = 1
        L2a:
            java.lang.String r1 = "scopes"
            if (r0 == 0) goto L89
            boolean r0 = r8.has(r1)
            if (r0 != 0) goto L8b
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r8, r7)
            r4.scope = r0
        L3a:
            LIZ(r8, r4, r9)
            r4.toBundle(r9)
            java.lang.String r1 = "comment_id"
            if (r8 == 0) goto L53
            boolean r0 = r8.has(r1)
            if (r0 != r3) goto L53
            java.lang.String r1 = r8.optString(r1)
            java.lang.String r0 = "_bytedance_params_auth_comment_id"
            r9.putString(r0, r1)
        L53:
            java.lang.String r1 = "certificationInfo"
            if (r8 == 0) goto L66
            boolean r0 = r8.has(r1)
            if (r0 != r3) goto L66
            java.lang.String r1 = r8.optString(r1)
            java.lang.String r0 = "_aweme_params_verify_scope"
            r9.putString(r0, r1)
        L66:
            java.lang.String r1 = "scene"
            if (r8 == 0) goto L77
            boolean r0 = r8.has(r1)
            if (r0 != r3) goto L77
            java.lang.String r0 = r8.optString(r1)
            r9.putString(r1, r0)
        L77:
            java.lang.String r1 = "local_scopes"
            if (r8 == 0) goto L88
            boolean r0 = r8.has(r1)
            if (r0 != r3) goto L88
            java.lang.String r0 = r8.optString(r1)
            r9.putString(r1, r0)
        L88:
            return
        L89:
            if (r8 == 0) goto Lb1
        L8b:
            boolean r0 = r8.has(r7)
            if (r0 != 0) goto La1
            boolean r0 = r8.has(r1)
            if (r0 != 0) goto La1
            java.lang.String r2 = "0"
            java.lang.String r1 = "10004"
            java.lang.String r0 = ""
            r10.invoke(r1, r0, r2)
            goto L3a
        La1:
            boolean r0 = r8.has(r7)
            if (r0 != 0) goto Lb1
            boolean r0 = r8.has(r1)
            if (r0 == 0) goto Lb1
            LJ(r8, r2, r6, r5, r4)
            goto L3a
        Lb1:
            LJ(r8, r2, r6, r5, r4)
            goto L3a
        Lb5:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334631GKc.LIZLLL(org.json.JSONObject, android.os.Bundle, kotlin.jvm.functions.Function3):void");
    }

    public static boolean LJI(JSONObject jSONObject, Bundle bundle, Function2 onError) {
        String strOptString;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(onError, "onError");
        AuthorizationRequest authorizationRequest = new AuthorizationRequest();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (jSONObject != null && jSONObject.has("scope")) {
            strOptString = jSONObject.optString("scope");
        } else {
            strOptString = null;
        }
        authorizationRequest.scope = strOptString;
        if (jSONObject != null && jSONObject.has("template_id")) {
            Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), jSONObject.optString("template_id"), new TypeToken<HashMap<String, Integer>>() { // from class: X.01oF
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : ((HashMap) objFromJson).entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        ALog.i("RequestUtils", "template_id value invalidate");
                        SendAuth$Response sendAuth$Response = new SendAuth$Response();
                        sendAuth$Response.errorCode = BuildConfig.VERSION_CODE;
                        sendAuth$Response.errorMsg = "";
                        onError.invoke(sendAuth$Response, "0");
                        return false;
                    }
                    if (sb2.length() > 0) {
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb2.append(str);
                } else {
                    if (sb.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(str);
                }
            }
            if (sb.length() > 0) {
                authorizationRequest.optionalScope0 = sb.toString();
            }
            if (sb2.length() > 0) {
                authorizationRequest.optionalScope1 = sb2.toString();
            }
        }
        LIZ(jSONObject, authorizationRequest, bundle);
        authorizationRequest.toBundle(bundle);
        return true;
    }

    public static void LJ(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2, StringBuilder sb3, SendAuth$Request sendAuth$Request) {
        String string;
        Object objFromJson = null;
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "scopes");
        } else {
            string = null;
        }
        try {
            objFromJson = GsonUtil.fromJson(string, (Class<Object>) new HashMap().getClass());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.req8", "hoptsco1", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("", e);
        }
        if (objFromJson != null) {
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            if (sb3.length() > 0) {
                                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            sb3.append(StringsKt__StringsKt.trim((CharSequence) str).toString());
                        }
                    } else {
                        if (sb2.length() > 0) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb2.append(str);
                    }
                } else {
                    if (sb.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(str);
                }
            }
        }
        if (sb.length() > 0) {
            sendAuth$Request.scope = sb.toString();
        }
        if (sb2.length() > 0) {
            sendAuth$Request.optionalScope0 = sb2.toString();
        }
        if (sb3.length() > 0) {
            sendAuth$Request.optionalScope1 = sb3.toString();
        }
    }
}
