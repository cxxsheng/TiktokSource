package X;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioConfig;
import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201571AzI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BackgroundAudioService context, BackgroundAudioConfig.MediaNotificationConfig mediaNotificationConfig, Notification notification) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (mediaNotificationConfig != null && notification != null && Build.VERSION.SDK_INT >= 26) {
            try {
                ((NotificationManager) context.getSystemService(NotificationManager.class)).notify(mediaNotificationConfig.LIZ, notification);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.bac2.au.BackAudioUtils", "notifyNotification$background_audio_release", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
