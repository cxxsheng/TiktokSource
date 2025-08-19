package X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819590Vyk {
    public static Throwable LIZIZ(Throwable th) {
        if (th instanceof ExecutionException) {
            return th.getCause();
        }
        return th;
    }

    public static ApiServerException LIZJ(Exception exc) {
        if (exc instanceof ApiServerException) {
            return (ApiServerException) exc;
        }
        Throwable cause = exc.getCause();
        if (cause instanceof ApiServerException) {
            return (ApiServerException) cause;
        }
        return null;
    }

    public static void LJ(Context context, Throwable th) {
        LJFF(context, th, R.string.__res_0x7f118545);
    }

    public static void LIZLLL(Context context, ApiServerException apiServerException) {
        if (!TextUtils.isEmpty(apiServerException.getResponse())) {
            try {
                JSONObject jSONObject = new JSONObject(apiServerException.getResponse());
                if (!TextUtils.isEmpty(jSONObject.optString("status_msg"))) {
                    apiServerException.setErrorMsg(jSONObject.optString("status_msg"));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.exceptions.ExceptionUtils", "handleApiServerException", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LJFF(context, apiServerException, R.string.__res_0x7f118545);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r4, java.lang.Throwable r5) {
        /*
            boolean r0 = r5 instanceof org.apache.http.conn.ConnectTimeoutException
            r3 = 14
            r2 = 15
            if (r0 == 0) goto L19
            r1 = 13
        La:
            if (r4 == 0) goto L18
            if (r1 == r2) goto L10
            if (r1 != r3) goto L18
        L10:
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r4)
            if (r0 != 0) goto L18
            r1 = 12
        L18:
            return r1
        L19:
            boolean r0 = r5 instanceof java.net.SocketTimeoutException
            if (r0 == 0) goto L20
            r1 = 14
            goto La
        L20:
            boolean r0 = r5 instanceof java.net.SocketException
            if (r0 != 0) goto L46
            boolean r0 = r5 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r0 == 0) goto L2b
            r1 = 21
            goto La
        L2b:
            boolean r0 = r5 instanceof com.ss.android.http.legacy.client.HttpResponseException
            if (r0 == 0) goto L3f
            com.ss.android.http.legacy.client.HttpResponseException r5 = (com.ss.android.http.legacy.client.HttpResponseException) r5
            int r1 = r5.getStatusCode()
            r0 = 503(0x1f7, float:7.05E-43)
            if (r1 != r0) goto L3c
            r1 = 19
            goto La
        L3c:
            r1 = 16
            goto La
        L3f:
            boolean r0 = r5 instanceof java.io.IOException
            if (r0 != 0) goto L46
            r1 = 18
            goto La
        L46:
            r1 = 15
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C819590Vyk.LIZ(android.content.Context, java.lang.Throwable):int");
    }

    public static void LJI(Context context, Exception exc, int i) throws Resources.NotFoundException {
        Throwable thLIZIZ = LIZIZ(exc);
        if (thLIZIZ instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) thLIZIZ;
            if (apiServerException.getErrorCode() == 2752) {
                String errorMsg = apiServerException.getErrorMsg();
                String string = context.getResources().getString(i);
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setTitle(R.string.__res_0x7f1156b0);
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = string;
                }
                builder.setMessage(errorMsg);
                builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                builder.create().showDefaultDialog();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Context r3, java.lang.Throwable r4, int r5) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r4 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r4
        L9:
            if (r4 == 0) goto L63
            int r2 = r4.getErrorCode()
            r0 = 2155(0x86b, float:3.02E-42)
            if (r2 == r0) goto Lde
            r0 = 3002081(0x2dcee1, float:4.206811E-39)
            if (r2 == r0) goto Lde
            r0 = 3070(0xbfe, float:4.302E-42)
            if (r2 == r0) goto Lde
            r0 = 3071(0xbff, float:4.303E-42)
            if (r2 == r0) goto Lde
            r0 = 3072(0xc00, float:4.305E-42)
            if (r2 == r0) goto Lde
            r0 = 8
            if (r2 != r0) goto L36
            if (r3 == 0) goto L92
            return
        L2b:
            java.lang.Throwable r4 = r4.getCause()
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r4 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r4
            goto L9
        L36:
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r2 != r0) goto L6d
            com.bytedance.ies.uikit.dialog.AlertDialog$Builder r2 = new com.bytedance.ies.uikit.dialog.AlertDialog$Builder     // Catch: java.lang.Exception -> L56
            r2.<init>(r3)     // Catch: java.lang.Exception -> L56
            java.lang.String r0 = r4.getErrorMsg()     // Catch: java.lang.Exception -> L56
            r2.setMessage(r0)     // Catch: java.lang.Exception -> L56
            Y.ACListenerS204S0000000_19 r1 = new Y.ACListenerS204S0000000_19     // Catch: java.lang.Exception -> L56
            r0 = 3
            r1.<init>(r0)     // Catch: java.lang.Exception -> L56
            r0 = 2131846266(0x7f11647a, float:1.9325976E38)
            r2.setPositiveButton(r0, r1)     // Catch: java.lang.Exception -> L56
            r2.show()     // Catch: java.lang.Exception -> L56
            return
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ap.api.exceptions.ExceptionUtils"
            java.lang.String r0 = "hexc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return
        L63:
            if (r3 == 0) goto L92
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r3, r5)
            r0.show()
            return
        L6d:
            r0 = 2003(0x7d3, float:2.807E-42)
            if (r2 == r0) goto Lde
            r0 = 2004(0x7d4, float:2.808E-42)
            if (r2 == r0) goto Lde
            if (r3 == 0) goto L92
            java.lang.String r0 = r4.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L93
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            X.0VOT r1 = r0.interceptorService()
            java.lang.String r0 = r4.getPrompt()
            X.0VOU r1 = (X.C0VOU) r1
            r1.LIZ(r2, r3, r0)
        L92:
            return
        L93:
            java.lang.String r0 = r4.getErrorMsg()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            X.0VOT r1 = r0.interceptorService()
            java.lang.String r0 = r4.getErrorMsg()
            X.0VOU r1 = (X.C0VOU) r1
            r1.LIZ(r2, r3, r0)
            return
        Laf:
            int r1 = r4.getErrorCode()
            r0 = 100
            if (r1 != r0) goto Lc2
            r0 = 2131826231(0x7f111637, float:1.928534E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r3, r0)
            r0.show()
            return
        Lc2:
            int r1 = r4.getErrorCode()
            r0 = 3004008(0x2dd668, float:4.209512E-39)
            if (r1 != r0) goto Ld6
            r0 = 2131835148(0x7f11390c, float:1.9303426E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r3, r0)
            r0.show()
            return
        Ld6:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r3, r5)
            r0.show()
            return
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C819590Vyk.LJFF(android.content.Context, java.lang.Throwable, int):void");
    }
}
