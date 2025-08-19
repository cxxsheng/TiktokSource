package X;

import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1557070qVq implements InterfaceC1557040qVn {
    public final String LIZ;
    public JSONArray LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public void LJII() {
        throw null;
    }

    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receivedError: error cache:");
        sb.append(this.LIZIZ);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
    }

    public static boolean LJI(String str) {
        if (str != null && str.equals("about:blank")) {
            return true;
        }
        return false;
    }

    public C1557070qVq(String targetUrl) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.LIZ = targetUrl;
        this.LIZIZ = new JSONArray();
    }

    @Override // X.InterfaceC1557040qVn
    public final void LIZLLL(String str) {
        if (LJI(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStarted: target:");
        sb.append(this.LIZ);
        sb.append(", url:");
        sb.append(str);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LIZIZ = new JSONArray();
    }

    @Override // X.InterfaceC1557040qVn
    public final void onPageFinished(String str) throws JSONException {
        if (LJI(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageFinished: url=");
        sb.append(str);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadFinished: error cache:");
        sb2.append(this.LIZIZ);
        StringBuilderCache.release(sb2);
        if (!this.LIZJ) {
            if (!AdDisableUnusedTraceExp.LIZ()) {
                String str2 = this.LIZ;
                JSONArray jSONArray = this.LIZIZ;
                if (str2 != null && jSONArray != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (jSONArray.length() > 0) {
                            jSONObject.put("url", str2);
                            jSONObject.put("error_details", jSONArray);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adh", "mocarlodet5", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (jSONObject.length() > 0) {
                        TerminalMonitor.monitorStatusRate("aweme_ad_card_load_details", 0, jSONObject);
                    }
                }
            }
            this.LIZJ = true;
            this.LIZLLL = false;
            LJII();
        }
    }

    @Override // X.InterfaceC1557040qVn
    public final void LIZIZ(C1557050qVo c1557050qVo, C1557060qVp c1557060qVp) throws JSONException {
        String string;
        String string2;
        int iLIZIZ;
        Uri uriLIZ;
        Uri uriLIZ2;
        String string3 = null;
        if (c1557050qVo != null && (uriLIZ2 = c1557050qVo.LIZ()) != null) {
            string = uriLIZ2.toString();
        } else {
            string = null;
        }
        if (LJI(string)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: error:");
        sb.append(c1557060qVp);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (c1557050qVo != null && (uriLIZ = c1557050qVo.LIZ()) != null) {
            string2 = uriLIZ.toString();
        } else {
            string2 = null;
        }
        if (c1557060qVp != null) {
            iLIZIZ = c1557060qVp.LIZIZ();
            CharSequence charSequenceLIZ = c1557060qVp.LIZ();
            if (charSequenceLIZ != null) {
                string3 = charSequenceLIZ.toString();
            }
        } else {
            iLIZIZ = 0;
        }
        LJFF(iLIZIZ, string2, string3);
        if (c1557050qVo != null && c1557050qVo.LIZIZ()) {
            if (c1557060qVp != null) {
                c1557060qVp.LIZIZ();
                CharSequence charSequenceLIZ2 = c1557060qVp.LIZ();
                if (charSequenceLIZ2 != null) {
                    charSequenceLIZ2.toString();
                }
            }
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC1557040qVn
    public final void LJ(SSWebView sSWebView, SslError sslError) throws JSONException {
        Integer numValueOf;
        String url;
        int primaryError;
        String url2;
        String path;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedSslError: primaryError:");
        if (sslError != null) {
            numValueOf = Integer.valueOf(sslError.getPrimaryError());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (sslError != null) {
            url = sslError.getUrl();
        } else {
            url = null;
        }
        if (sslError != null) {
            primaryError = sslError.getPrimaryError();
        } else {
            primaryError = 0;
        }
        LJFF(primaryError, url, "ssl error");
        if (sslError == null || (url2 = sslError.getUrl()) == null) {
            url2 = "";
        }
        Uri uri = Uri.parse(url2);
        if ((uri == null || (path = uri.getPath()) == null || StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) ".html", false, 2, (Object) null)) && sSWebView != null && sSWebView.getUrl() != null) {
            if (sslError != null) {
                sslError.getPrimaryError();
            }
            LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC1557040qVn
    public final void LIZ(int i, String str, String str2) throws JSONException {
        if (LJI(str2)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError: errorCode=");
        sb.append(i);
        sb.append(" failingUrl:");
        sb.append(str2);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        LJFF(i, str2, str);
        if (!TextUtils.isEmpty(str2) && Intrinsics.areEqual(str2, this.LIZ)) {
            LJIIIIZZ();
        }
    }

    public final void LJFF(int i, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("error_code", i);
            jSONObject.put(MiPushMessage.KEY_DESC, str2);
            this.LIZIZ.put(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.lis2.adh9", "aerms", "org/json/JSONException", ProfileManager.VERSION);
            AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        }
    }

    @Override // X.InterfaceC1557040qVn
    public final void LIZJ(SSWebView sSWebView, C1557050qVo c1557050qVo, C1557080qVr c1557080qVr) throws JSONException {
        String string;
        String string2;
        int iLIZIZ;
        String url;
        Uri uriLIZ;
        Uri uriLIZ2;
        String strLIZ = null;
        if (c1557050qVo != null && (uriLIZ2 = c1557050qVo.LIZ()) != null) {
            string = uriLIZ2.toString();
        } else {
            string = null;
        }
        if (LJI(string)) {
            return;
        }
        if (c1557050qVo != null && (uriLIZ = c1557050qVo.LIZ()) != null) {
            string2 = uriLIZ.toString();
        } else {
            string2 = null;
        }
        if (c1557080qVr != null) {
            iLIZIZ = c1557080qVr.LIZIZ();
            strLIZ = c1557080qVr.LIZ();
        } else {
            iLIZIZ = 404;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedHttpError: errorCode=");
        sb.append(iLIZIZ);
        sb.append(" failingUrl:");
        sb.append(string2);
        StringBuilderCache.release(sb);
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        LJFF(iLIZIZ, string2, strLIZ);
        if (c1557050qVo != null && c1557050qVo.LIZIZ() && sSWebView != null && (url = sSWebView.getUrl()) != null && Intrinsics.areEqual(url, string2)) {
            LJIIIIZZ();
        }
    }
}
