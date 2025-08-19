package X;

import com.ss.android.download.api.model.DownloadShortInfo;

/* renamed from: X.11PV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PV {
    public static C11RP LIZ(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return null;
        }
        return new C11RP(downloadShortInfo.id, downloadShortInfo.totalBytes, downloadShortInfo.fileName, downloadShortInfo.realCurrentBytes, downloadShortInfo.callScene, downloadShortInfo.extra, downloadShortInfo.downloadUrl);
    }
}
