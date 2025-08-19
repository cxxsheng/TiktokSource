package X;

import O.O;
import Y.ACallableS18S1000000_42;
import Y.AObjectS203S0200000_42;
import Y.ARunnableS363S0100000_27;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20716515vE {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZ(Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager != null) {
            Worker.postMain(new ARunnableS363S0100000_27(clipboardManager, 36));
        }
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.contains("microapp") && !str.contains("microgame")) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("android_scheme");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = uri.getQueryParameter("ios_scheme");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return str;
        }
        return queryParameter;
    }

    public static ClipData LIZLLL(ClipboardManager clipboardManager) {
        if (clipboardManager != null) {
            try {
                UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
                UGPermissionsCert.LIZ.getClass();
                return uGClipboardUtils.LIZLLL(clipboardManager, UGPermissionsCert.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "gcli1d", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "ShareCommandUtil", e.getMessage());
            }
        }
        return null;
    }

    public static String LJ(ClipData clipData) {
        if (clipData != null && clipData.getItemAt(0) != null && clipData.getItemAt(0).getText() != null) {
            return clipData.getItemAt(0).getText().toString();
        }
        return "";
    }

    public static String LJIIIZ(String str) {
        String strGroup = "";
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("https?://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]").matcher(str);
            if (matcher.find()) {
                strGroup = matcher.group();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "gsho2urfcom5", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        return LJIIIIZZ(strGroup);
    }

    public static ClipboardManager LIZJ(Context context) {
        try {
            if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("reflow_errCode", "forbidden_clip_error");
                eventJsonBuilderNewBuilder.addValuePair("clipboard_auto_read", Boolean.FALSE);
                eventJsonBuilderNewBuilder.addValuePair("report_status", Boolean.TRUE);
                TerminalMonitor.monitorStatusRate("aweme_reflow_open_success_rate", 2, eventJsonBuilderNewBuilder.build());
                return null;
            }
            return (ClipboardManager) context.getSystemService("clipboard");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "gcli1boaman", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "ShareCommandUtil", e.getMessage());
            return null;
        }
    }

    public static String LJI(String str) throws JSONException {
        String imGroupPasswordRegex = C01Z8.LIZIZ.LIZ.getImGroupPasswordRegex();
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(imGroupPasswordRegex).matcher(str);
            if (!matcher.find()) {
                return "";
            }
            return matcher.group().replace("\n", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.sha4", "ggrcod", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("ShareCommandUtil group code pattern error: ", imGroupPasswordRegex));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("service", "share_group_code_error");
                jSONObject.put("error", imGroupPasswordRegex);
                MonitorUtils.monitorCommonLog("im_error_event", jSONObject);
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "lgrcoder", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                return "";
            }
        }
    }

    public static String LJII(String str) throws ProtocolException {
        CrashlyticsWrapper.log("CommandObserver", O.C("getLongUrl short = ", str));
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (!TextUtils.isEmpty(curSecUserId)) {
            c1440650nU4.LIZLLL("sec_uid", curSecUserId);
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(c1440650nU4.LJ()));
            httpURLConnection.setRequestMethod("HEAD");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "accept", "*/*");
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "connection", "Keep-Alive");
            httpURLConnection.setInstanceFollowRedirects(false);
            String headerField = httpURLConnection.getHeaderField("Location");
            CrashlyticsWrapper.log("CommandObserver", O.C("getLongUrl long = ", headerField));
            return headerField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "glonur", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LJIIIIZZ(String str) {
        CrashlyticsWrapper.log("CommandObserver", O.C("getLongUrlCodeByShort url", str));
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Task taskCall = Task.call(new ACallableS18S1000000_42(str, 0), Task.BACKGROUND_EXECUTOR);
        int intValue = 3000;
        try {
            try {
                intValue = SettingsManager.getInstance().getIntValue("ug_share_long_url_time_out_settings", 3000);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.ex.sha110", "glonurtiou", "java/lang/Throwable", ProfileManager.VERSION);
            }
            taskCall.waitForCompletion(intValue, TimeUnit.MILLISECONDS);
            return (String) taskCall.getResult();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.sha4", "glonurcodbsho2", "java/lang/InterruptedException", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] LJFF(java.lang.String r9, java.lang.String r10) throws org.json.JSONException {
        /*
            r6 = 2
            java.lang.String[] r5 = new java.lang.String[r6]
            java.lang.String r0 = LJI(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r8 = ""
            if (r0 == 0) goto Lc0
            java.lang.String r0 = LJIIIZ(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lc0
            X.0vkk r0 = X.C1758520vkl.LIZ
            java.lang.String r1 = r0.getSymbolCodeByPlugin(r9)
            java.lang.String r0 = "exception"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto Lc0
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Lc0
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L7e
            r8 = r1
        L34:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r4 = 0
            r1[r4] = r10
            r3 = 1
            r1[r3] = r8
            java.lang.String r0 = "getSymbolCode at %s : %s"
            java.lang.String r2 = java.lang.String.format(r0, r1)
            r1 = 4
            java.lang.String r0 = "ShareCommandUtil"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L62
            java.lang.String r0 = LJIIIZ(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5f
            java.lang.String r0 = "token_link"
        L5a:
            r5[r4] = r8
            r5[r3] = r0
            return r5
        L5f:
            java.lang.String r0 = "token"
            goto L5a
        L62:
            java.lang.String r8 = LJI(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L6f
            java.lang.String r0 = "group_chat"
            goto L5a
        L6f:
            java.lang.String r8 = LJIIIZ(r9)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L7c
            java.lang.String r0 = "link"
            goto L5a
        L7c:
            r0 = 0
            goto L5a
        L7e:
            X.0jhH r0 = X.C1295080jhH.LIZJ()
            com.ss.android.ugc.aweme.setting.model.ShareSettings r1 = r0.c
            if (r1 == 0) goto L34
            java.util.List r0 = r1.LJJLIIIJLJLI()
            if (r0 == 0) goto L34
            java.util.List r0 = r1.LJJLIIIJLJLI()
            java.util.Iterator r7 = r0.iterator()
        L94:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> Lb3
            java.util.regex.Matcher r1 = r0.matcher(r9)
            boolean r0 = r1.find()
            if (r0 == 0) goto L94
            java.lang.String r8 = r1.group()
            goto L34
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bac.com9.sha4"
            java.lang.String r2 = "gsymcod"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L94
        Lc0:
            r1 = r8
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20716515vE.LJFF(java.lang.String, java.lang.String):java.lang.String[]");
    }

    public static boolean LJIIJ(Context context, C1900360zRX c1900360zRX, boolean z) {
        boolean z2;
        String str = c1900360zRX.LIZLLL;
        String str2 = c1900360zRX.LIZ;
        Uri uri = c1900360zRX.LIZIZ;
        if (!C1900490zRk.LIZJ(uri, str, context, z) && !C1900480zRj.LIZ(uri, str, z)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!C1900490zRk.LIZJ(uri, str2, context, z) && !C1900480zRj.LIZ(uri, str2, z)) {
            C1900490zRk.LIZLLL(context, str2);
            return z2;
        }
        return true;
    }

    public static void LJIIJJI(C1900360zRX c1900360zRX, Context context, InterfaceC20694015rb interfaceC20694015rb) {
        if (!TextUtils.isEmpty(c1900360zRX.LIZJ) && !LJIIJ(context, c1900360zRX, false)) {
            QrCodeImpl.LJIIJJI().LIZJ(context, c1900360zRX.LIZJ, QrCodeScanImpl.LJIIL().LIZ(), C20717015vJ.LIZ().LIZLLL(), new AObjectS203S0200000_42(c1900360zRX, interfaceC20694015rb, 1));
        } else {
            if (interfaceC20694015rb == null) {
                return;
            }
            C20648415kF.LIZIZ(1, new JSONObject());
            interfaceC20694015rb.LIZ(0, "");
        }
    }
}
