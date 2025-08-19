package X;

import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener2;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* renamed from: X.11Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19528811Lv extends DownloadStatusChangeListener2, DownloadStatusChangeListener {
    void C0(DownloadShortInfo downloadShortInfo);

    void LLLFF(JSONObject jSONObject);

    void Q0(JSONObject jSONObject);

    void S0(JSONObject jSONObject);

    void k(DownloadInfo downloadInfo);

    void onInstallFailed(DownloadShortInfo downloadShortInfo, int i);

    void onJumpInstall(DownloadShortInfo downloadShortInfo, int i);

    void onShow();

    void onUpdate();
}
