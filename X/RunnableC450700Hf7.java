package X;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC450700Hf7 implements Runnable {
    public static final RunnableC450700Hf7 a = new RunnableC450700Hf7();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C450720Hf9 c450720Hf9 = C450720Hf9.LIZLLL;
        Application application = C450720Hf9.LIZJ;
        C450670Hf4 c450670Hf4LLIIIZ = ((PushOnlineSettings) C0HTK.LIZ(application, PushOnlineSettings.class)).LLIIIZ();
        LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(application, LocalSettings.class);
        Intrinsics.checkExpressionValueIsNotNull(localSettings, "localSettings");
        Collection<C449090HcW> collectionValues = localSettings.LJLJL().values();
        if (collectionValues.isEmpty()) {
            return;
        }
        c450720Hf9.getClass();
        C450720Hf9.LIZ("recover");
        NotificationManager notificationManager = (NotificationManager) application.getSystemService(NotificationManager.class);
        Intrinsics.checkExpressionValueIsNotNull(notificationManager, "notificationManager");
        List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
        Intrinsics.checkExpressionValueIsNotNull(notificationChannels, "notificationManager.notificationChannels");
        for (NotificationChannel channel : notificationChannels) {
            Map<String, String> map = c450670Hf4LLIIIZ.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
            if (Intrinsics.areEqual(map.get(channel.getId()), channel.getName())) {
                try {
                    notificationManager.deleteNotificationChannel(channel.getId());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.ut.NotificationChannelClearUtils$recoverNotificationChannels$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C0HZA.LJ(C450720Hf9.LIZ, e.getMessage());
                }
            }
        }
        for (C449090HcW it : collectionValues) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            notificationManager.createNotificationChannel(it.LIZ);
        }
        String str = C450720Hf9.LIZ;
        C0HZA.LIZIZ(str, "newNotificationChannels: " + notificationManager.getNotificationChannels().size());
        collectionValues.clear();
        localSettings.LJJLIIIJL(MapsKt__MapsKt.emptyMap());
        C0HZA.LIZIZ(str, "cachedNotificationChannels: " + localSettings.LJLJL().size());
    }
}
