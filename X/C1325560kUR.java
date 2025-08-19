package X;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import java.util.HashMap;

/* renamed from: X.0kUR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325560kUR {
    public static VideoCutDownloadStatusChangeEvent LIZIZ(HashMap map) {
        return new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.IDLE, null, map, 6);
    }

    public static VideoCutDownloadStatusChangeEvent LIZ(DownloadInfo downloadInfo, HashMap map) {
        return new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_ACTIVE, downloadInfo, map, 4);
    }
}
