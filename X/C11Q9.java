package X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Q9, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11Q9 implements DownloadStatusChangeListener {
    public final JSONObject a;
    public final DownloadModel b;
    public boolean c;
    public final /* synthetic */ C1515990pRa d;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).onIdle();
        }
        if (this.c) {
            LIZ("status", "update");
        } else {
            LIZ("status", "idle");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).onInstalled();
        }
        LIZ("status", "installed");
    }

    public final void LIZ(String... strArr) throws JSONException {
        if (strArr.length % 2 == 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", "success");
                jSONObject.put("appad", this.a);
                for (int i = 0; i < strArr.length; i += 2) {
                    jSONObject.put(strArr[i], strArr[i + 1]);
                }
                ((C1515770pRE) this.d.LIZ).LIZ(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.AdDownloadHandlerPresenter$JsAdDownloadStatusChangeListener", "sencalbac", "org/json/JSONException", ProfileManager.VERSION);
                e.getMessage();
            }
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).LIZIZ();
        }
        LIZ("status", "download_failed", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).onDownloadFinished();
        }
        LIZ("status", "download_finished", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).onDownloadStart();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).LIZJ();
        }
        LIZ("status", "download_active", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.d.LIZLLL).iterator();
        while (it.hasNext()) {
            ((C11QA) it.next()).LIZ();
        }
        LIZ("status", "download_paused", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    public C11Q9(C1515990pRa c1515990pRa, AdDownloadModel adDownloadModel, JSONObject jSONObject) {
        String str;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        this.d = c1515990pRa;
        this.b = adDownloadModel;
        this.a = jSONObject;
        String downloadUrl = adDownloadModel.getDownloadUrl();
        String versionName = adDownloadModel.getVersionName();
        if (!TextUtils.isEmpty(downloadUrl) && !TextUtils.isEmpty(versionName)) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(GlobalInfo.getContext().getPackageManager(), adDownloadModel.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.AdDownloadHandlerPresenter$JsAdDownloadStatusChangeListener", "chu", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                e.getMessage();
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                str = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            } else {
                str = null;
            }
            this.c = ToolUtils.compareVersion(versionName, str) > 0;
        }
    }
}
