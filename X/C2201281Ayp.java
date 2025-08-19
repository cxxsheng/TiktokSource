package X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import com.ss.android.ugc.aweme.back_ground_play.service.AbsKeepBgPlayService;

/* renamed from: X.1Ayp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201281Ayp {
    public static final /* synthetic */ int LIZ = 0;

    public static PendingIntent LIZ(ComponentName componentName, int i, AbsKeepBgPlayService absKeepBgPlayService) {
        int i2;
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", i);
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 201326592;
        } else {
            i2 = 134217728;
        }
        return PendingIntent.getService(absKeepBgPlayService, i, intent, i2);
    }
}
