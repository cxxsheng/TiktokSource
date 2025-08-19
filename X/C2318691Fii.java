package X;

import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;

/* renamed from: X.1Fii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318691Fii {
    public static final int LIZ(CKDownloadInfo cKDownloadInfo) {
        return DownloadComponentManager.getDownloadId(cKDownloadInfo.getMd5(), C2315281FdD.LJIIIIZZ(cKDownloadInfo.getSavePath()));
    }
}
