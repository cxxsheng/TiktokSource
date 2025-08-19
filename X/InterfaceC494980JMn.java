package X;

import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ADownloadTask;

/* renamed from: X.0JMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC494980JMn {
    void onDownloadError(ADownloadTask aDownloadTask, int i, String str);

    void onDownloadPaused(ADownloadTask aDownloadTask, long j, long j2);

    void onDownloadProgress(ADownloadTask aDownloadTask, long j, long j2);

    void onDownloadStart(ADownloadTask aDownloadTask);

    void onDownloadSuccess(ADownloadTask aDownloadTask);
}
