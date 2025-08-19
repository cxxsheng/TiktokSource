package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pinch.bgplay.service.PinchBgPlayService;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.1AzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201531AzE {
    public static final /* synthetic */ int LIZ = 0;

    public static PendingIntent LIZ(ComponentName componentName, PinchBgPlayService pinchBgPlayService) {
        Activity topActivity = ActivityStack.getTopActivity();
        int i = Build.VERSION.SDK_INT;
        int i2 = 201326592;
        if (i >= 31 && topActivity != null) {
            Intent intent = new Intent(pinchBgPlayService, topActivity.getClass());
            intent.setFlags(536870912);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(pinchBgPlayService, 4, intent, 201326592);
        }
        Intent intent2 = new Intent();
        intent2.setComponent(componentName);
        intent2.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", 4);
        if (i < 31) {
            i2 = 134217728;
        }
        return PendingIntent.getService(pinchBgPlayService, 4, intent2, i2);
    }

    public static PendingIntent LIZIZ(ComponentName componentName, int i, PinchBgPlayService pinchBgPlayService) {
        int i2;
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", i);
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 201326592;
        } else {
            i2 = 134217728;
        }
        return PendingIntent.getService(pinchBgPlayService, i, intent, i2);
    }
}
