package X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201671AzS {
    @JvmStatic
    public static void LIZ() {
        LIZLLL("clear");
        Context contextLIZIZ = C765500Tth.LIZIZ();
        LIZJ(contextLIZIZ);
        NotificationManagerCompat.from(contextLIZIZ).cancel(1);
    }

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishService ");
        sb.append(str);
        PublishScheduler.reportError(StringBuilderCache.release(sb), true);
    }

    public static void LIZJ(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("com.ss.android.ugc.aweme.publish", "com.ss.android.ugc.aweme.publish", 2));
        }
    }

    public static void LIZLLL(String str) {
        PublishScheduler publishScheduler = PublishScheduler.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishService ");
        sb.append(str);
        publishScheduler.log(StringBuilderCache.release(sb));
    }
}
