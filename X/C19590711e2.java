package X;

import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* renamed from: X.11e2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19590711e2 {
    public static float LIZ(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getTotalBytes() > 0) {
            if (downloadInfo.getCurBytes() > downloadInfo.getTotalBytes()) {
                return 100.0f;
            }
            return (downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes();
        }
        return 0.0f;
    }
}
