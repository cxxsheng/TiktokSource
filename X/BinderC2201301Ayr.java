package X;

import android.app.Notification;
import android.os.Binder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.plugin.mediasession.common.MediaSessionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ayr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class BinderC2201301Ayr extends Binder {
    public final MediaSessionService a;

    public BinderC2201301Ayr(MediaSessionService mService) {
        Intrinsics.checkNotNullParameter(mService, "mService");
        this.a = mService;
    }

    public final void LIZ(int i, Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            C2201361Ayx.LIZ(this.a, i, notification);
            C2194261AnV c2194261AnV = C2194261AnV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaSessionService#startForeground. notificationID is ");
            sb.append(i);
            c2194261AnV.LIZJ(StringBuilderCache.release(sb), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.com.med29", "stfor3", "java/lang/Throwable", ProfileManager.VERSION);
            C2194261AnV c2194261AnV2 = C2194261AnV.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MediaSessionService#startForeground fail. notificationID is ");
            sb2.append(i);
            c2194261AnV2.LIZIZ(StringBuilderCache.release(sb2), null, th);
        }
    }
}
