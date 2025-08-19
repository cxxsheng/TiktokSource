package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC448480HbX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC448960HcJ c;
    public final /* synthetic */ C448470HbW d;

    @Override // java.lang.Runnable
    public final void run() {
        final boolean zLIZ;
        InterfaceC445180HQz interfaceC445180HQz = this.d.LIZ;
        String str = this.a;
        String str2 = this.b;
        interfaceC445180HQz.getClass();
        try {
            zLIZ = C445170HQy.LIZ(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.sound.UrlConnectionSoundDownloader", "downLoadSound", "java/lang/Throwable", ProfileManager.VERSION);
            zLIZ = false;
        }
        if (this.c == null) {
            return;
        }
        this.d.LIZIZ.post(new Runnable() { // from class: X.0Hd2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zLIZ) {
                    RunnableC448480HbX runnableC448480HbX = this.b;
                    InterfaceC448960HcJ interfaceC448960HcJ = runnableC448480HbX.c;
                    C449420Hd3 c449420Hd3 = (C449420Hd3) interfaceC448960HcJ;
                    c449420Hd3.LIZ.setSound(C449390Hd0.LJ(c449420Hd3.LIZIZ, runnableC448480HbX.b), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                    C449380Hcz c449380Hcz = c449420Hd3.LIZLLL;
                    NotificationManager notificationManager = c449420Hd3.LIZJ;
                    NotificationChannel notificationChannel = c449420Hd3.LIZ;
                    c449380Hcz.getClass();
                    C449380Hcz.LJ(notificationManager, notificationChannel);
                    return;
                }
                C449420Hd3 c449420Hd32 = (C449420Hd3) this.b.c;
                C449380Hcz c449380Hcz2 = c449420Hd32.LIZLLL;
                NotificationManager notificationManager2 = c449420Hd32.LIZJ;
                NotificationChannel notificationChannel2 = c449420Hd32.LIZ;
                c449380Hcz2.getClass();
                C449380Hcz.LJ(notificationManager2, notificationChannel2);
            }
        });
    }

    public RunnableC448480HbX(C448470HbW c448470HbW, String str, String str2, C449420Hd3 c449420Hd3) {
        this.d = c448470HbW;
        this.a = str;
        this.b = str2;
        this.c = c449420Hd3;
    }
}
