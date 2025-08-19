package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.listen.service.ListenAwemeAudioService;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.1AzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201521AzD {
    public static final /* synthetic */ int LIZ = 0;

    public static PendingIntent LIZ(ComponentName componentName, ListenAwemeAudioService listenAwemeAudioService) {
        Activity topActivity = ActivityStack.getTopActivity();
        int i = Build.VERSION.SDK_INT;
        int i2 = 201326592;
        if (i >= 31 && topActivity != null) {
            Intent intent = new Intent(listenAwemeAudioService, topActivity.getClass());
            intent.setFlags(536870912);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(listenAwemeAudioService, 3, intent, 201326592);
        }
        Intent intent2 = new Intent();
        intent2.setComponent(componentName);
        intent2.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", 3);
        if (i < 31) {
            i2 = 134217728;
        }
        return PendingIntent.getService(listenAwemeAudioService, 3, intent2, i2);
    }

    public static PendingIntent LIZIZ(ComponentName componentName, int i, ListenAwemeAudioService listenAwemeAudioService) {
        int i2;
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", i);
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 201326592;
        } else {
            i2 = 134217728;
        }
        return PendingIntent.getService(listenAwemeAudioService, i, intent, i2);
    }
}
