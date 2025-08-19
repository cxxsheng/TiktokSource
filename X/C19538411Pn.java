package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19538411Pn implements InterfaceC19539211Pv {
    public final InterfaceC19538311Pm LIZ;
    public Context LJ;
    public final Map<String, C11UI> LIZIZ = new HashMap();
    public final Map<String, InterfaceC19536711Ow> LIZJ = new HashMap();
    public final Map<String, JSONObject> LIZLLL = new HashMap();
    public final int LJFF = hashCode();

    @Override // X.InterfaceC19539211Pv
    public final void LIZ(C11UM c11um) {
    }

    @Override // X.InterfaceC19539211Pv
    public final void LIZIZ(DownloadInfo downloadInfo) {
    }

    @Override // X.InterfaceC19539211Pv
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    public final void LIZLLL() {
        GameCPLogger.LIZ("AppAdDownloadHandlerController", "onPause download unBind, cancel downloadStatusChangeListener");
        for (C11UI c11ui : ((HashMap) this.LIZIZ).values()) {
            if (c11ui != null) {
                C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(this.LJ);
                String str = c11ui.LJIIJ;
                int i = this.LJFF;
                c19550511UeLIZLLL.getClass();
                C11UO.LIZ(new RunnableC19549811Tx(c19550511UeLIZLLL, str, i));
            }
        }
    }

    @Override // X.InterfaceC19539211Pv
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        C11XA c11xaLJIIIZ;
        String url = downloadInfo.getUrl();
        if (!((HashMap) this.LIZIZ).containsKey(url)) {
            String taskKey = downloadInfo.getTaskKey();
            if (TextUtils.isEmpty(taskKey) || (c11xaLJIIIZ = C11MF.LIZ.LJIIIZ(taskKey)) == null) {
                return;
            }
            url = c11xaLJIIIZ.LIZ.LJIIJ;
            if (!((HashMap) this.LIZIZ).containsKey(url)) {
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", "success");
            jSONObject.put("appad", ((HashMap) this.LIZLLL).remove(url));
            jSONObject.put("status", "cancel_download");
            this.LIZ.LJI(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadmanager.GameDownloadHandlerController", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C19538411Pn(Context context, InterfaceC19538311Pm interfaceC19538311Pm) {
        this.LJ = context;
        this.LIZ = interfaceC19538311Pm;
        C19550511Ue.LIZLLL(context).LIZ(this);
    }

    @Override // X.InterfaceC19539211Pv
    public final void LIZJ(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        C11XA c11xaLJIIIZ;
        if (baseException != null && this.LIZ != null) {
            try {
                String url = downloadInfo.getUrl();
                if (!((HashMap) this.LIZLLL).containsKey(url)) {
                    String taskKey = downloadInfo.getTaskKey();
                    if (TextUtils.isEmpty(taskKey) || (c11xaLJIIIZ = C11MF.LIZ.LJIIIZ(taskKey)) == null) {
                        return;
                    }
                    url = c11xaLJIIIZ.LIZ.LJIIJ;
                    if (!((HashMap) this.LIZLLL).containsKey(url)) {
                        return;
                    }
                }
                JSONObject jSONObject = (JSONObject) ((HashMap) this.LIZLLL).get(url);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "download_failed_reason");
                jSONObject2.put("appad", jSONObject);
                jSONObject2.put("error_code", baseException.getErrorCode());
                jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, baseException.getErrorMessage());
                this.LIZ.LJI(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadmanager.GameDownloadHandlerController", "odowfai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
