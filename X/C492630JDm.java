package X;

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
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.util.JsonBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0JDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492630JDm {
    public final WebView LIZ;
    public final C0J9Z LIZIZ;
    public final Activity LIZJ;
    public final BdpAppContext LIZLLL;
    public final String LJ;
    public C492690JDs LJFF;
    public C492660JDp LJI;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x079d A[Catch: JSONException -> 0x07b0, TryCatch #15 {JSONException -> 0x07b0, blocks: (B:198:0x0797, B:200:0x079d, B:202:0x07a5, B:203:0x07ab), top: B:261:0x0797 }] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /* JADX WARN: Type inference failed for: r11v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v138, types: [com.tt.miniapp.report.pagetimeline.PageTimeline] */
    /* JADX WARN: Type inference failed for: r2v55, types: [com.bytedance.bdp.appbase.context.BdpAppContext] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v58, types: [com.tt.miniapp.page.AppbrandViewWindowRoot] */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v69, types: [X.0JDp] */
    /* JADX WARN: Type inference failed for: r2v70, types: [X.0JDs] */
    /* JADX WARN: Type inference failed for: r3v75, types: [com.tt.miniapp.event.Event$Builder] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Iterator] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String invoke(java.lang.String r29, java.lang.String r30, final int r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C492630JDm.invoke(java.lang.String, java.lang.String, int):java.lang.String");
    }

    public final void LIZIZ(final String str) {
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0JDr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ.evaluateJavascript(str, null);
            }
        });
    }

    public final void LIZLLL(int i, String str) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:invokeHandler(");
        sb.append(i);
        sb.append(", ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(")");
        LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZJ(int i, int i2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("success", Boolean.valueOf(z));
            jSONObject.putOpt("loginMessage", Integer.valueOf(i));
            jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, "loginReport:ok");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.ent.rep4", "logrcalms", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_ReportWebViewJsBridge", e);
        }
        LIZIZ("javascript:invokeHandler(" + i2 + ", " + jSONObject + ")");
    }

    public C492630JDm(BdpAppContext bdpAppContext, WebView webView, C0J9Z c0j9z, Activity activity) {
        AppbrandViewWindowBase topNormalViewWindow;
        this.LJ = "";
        this.LIZ = webView;
        this.LIZIZ = c0j9z;
        this.LIZJ = activity;
        this.LIZLLL = bdpAppContext;
        if (bdpAppContext != null && (topNormalViewWindow = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null && topNormalViewWindow.getCurrentPage() != null && topNormalViewWindow.getCurrentPage().getRenderView() != null) {
            this.LJ = topNormalViewWindow.getCurrentPage().getRenderView().getRouteId();
        }
    }

    public final void LIZ(boolean z, String str, int i, int i2, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("errNo", Integer.valueOf(i2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.ent.rep4", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_ReportWebViewJsBridge", e);
            }
        } else {
            try {
                jSONObject.putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                jSONObject.putOpt("tempFilePaths", jSONArray);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fee2.ent.rep4", "choimcalms", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_ReportWebViewJsBridge", e2);
            }
        }
        LIZIZ("javascript:invokeHandler(" + i + ", " + jSONObject + ")");
    }
}
