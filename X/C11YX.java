package X;

import com.ss.android.socialbase.appdownloader.depend.AbsMockNotificationProgressHandler;

/* renamed from: X.11YX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YX extends AbsMockNotificationProgressHandler {
    public static volatile C11YX a;

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsMockNotificationProgressHandler, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    public static C11YX LIZ() {
        if (a == null) {
            synchronized (C11YX.class) {
                if (a == null) {
                    a = new C11YX();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.socialbase.appdownloader.notification.IMockNotificationProgressHandler
    public final long onNotificationUpdate(int i, long j, long j2) {
        int i2 = (int) ((j * 100) / j2);
        if (j2 <= 0) {
            return 0L;
        }
        return (C11YT.LIZJ(i, i2, j2) * j2) / 100;
    }
}
