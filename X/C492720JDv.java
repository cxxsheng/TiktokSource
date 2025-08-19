package X;

import O.O;
import android.app.Activity;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.util.JsonBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0JDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492720JDv {
    public final WebView LIZ;
    public final C0JE3 LIZIZ;
    public final Activity LIZJ;
    public final BdpAppContext LIZLLL;
    public C0JE0 LJ;
    public C492740JDx LJFF;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003c  */
    /* JADX WARN: Type inference failed for: r1v183, types: [X.0JDx] */
    /* JADX WARN: Type inference failed for: r1v184, types: [X.0JE0] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String invoke(java.lang.String r23, java.lang.String r24, final int r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C492720JDv.invoke(java.lang.String, java.lang.String, int):java.lang.String");
    }

    public final void LIZJ(final String str) {
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0JDy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpLogger.i("tmg_ReportWebViewJsBridge", str);
                this.b.LIZ.evaluateJavascript(str, null);
            }
        });
    }

    public final void LJ(int i, int i2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("success", Boolean.valueOf(z));
            jSONObject.putOpt("loginMessage", Integer.valueOf(i));
            jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, "loginReport:ok");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.rep4", "logrcalms", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tmg_ReportWebViewJsBridge", e);
        }
        LIZJ(O.C("javascript:invokeHandler(", Integer.valueOf(i2), ", ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), ")"));
    }

    public C492720JDv(BdpAppContext bdpAppContext, WebView webView, C0JE3 c0je3, Activity activity) {
        this.LIZ = webView;
        this.LIZIZ = c0je3;
        this.LIZJ = activity;
        this.LIZLLL = bdpAppContext;
    }

    public final void LIZLLL(int i, int i2, int i3, String str) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("data", str);
        jsonBuilder.put("width", Integer.valueOf(i));
        jsonBuilder.put("height", Integer.valueOf(i2));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:invokeHandler(");
        sb.append(i3);
        sb.append(", ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(")");
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LIZ(boolean z, String str, int i, int i2, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("errNo", Integer.valueOf(i2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.rep4", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tmg_ReportWebViewJsBridge", e);
            }
        } else {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("tempFilePaths", jSONArray);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.fee2.ent.rep4", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tmg_ReportWebViewJsBridge", e2);
            }
        }
        LIZJ(O.C("javascript:invokeHandler(", Integer.valueOf(i), ", ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), ")"));
    }

    public final void LIZIZ(boolean z, String str, int i, int i2, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("errNo", Integer.valueOf(i2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.rep4", "chooseMediaCallMsg", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tmg_ReportWebViewJsBridge", e);
            }
        } else {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("tempFiles", jSONArray);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.fee2.ent.rep4", "chooseMediaCallMsg", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tmg_ReportWebViewJsBridge", e2);
            }
        }
        LIZJ("javascript:invokeHandler(" + i + ", " + jSONObject + ")");
    }
}
