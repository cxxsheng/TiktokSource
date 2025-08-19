package X;

import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;

/* renamed from: X.12Jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19778512Jw {
    void LIZ(BdpDownloadTask bdpDownloadTask, C12K0 c12k0);

    void cancel(BdpDownloadTask bdpDownloadTask);

    void download(BdpDownloadTask bdpDownloadTask);

    BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask);

    String getDownloadStatus(String str);

    void onAppDestroy(String str);

    void onAppPause(String str);

    void onAppResume(String str);

    void onProcessDestroy(String str);

    void pause(BdpDownloadTask bdpDownloadTask);

    void resume(BdpDownloadTask bdpDownloadTask);

    void unsubscribe(BdpDownloadTask bdpDownloadTask);
}
