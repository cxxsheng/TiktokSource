package X;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.settings.Target34AdaptionSettings;
import org.json.JSONException;

/* renamed from: X.1Ayx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201361Ayx {
    public static void LIZ(Service service, int i, Notification notification) throws JSONException {
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33 && !C0HMA.LIZ()) {
            return;
        }
        Target34AdaptionSettings target34AdaptionSettings = Target34AdaptionSettings.INSTANCE;
        if (i2 < 34) {
            z = true;
        } else {
            z = false;
        }
        boolean zApplyRule = target34AdaptionSettings.applyRule("old_foreground_api", z);
        if (zApplyRule) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartForegroundTarget34Lancet_startForeground(service, i, notification);
            C2201391Az0 c2201391Az0 = C2201391Az0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rule: old_foreground_api, result: ");
            sb.append(zApplyRule);
            c2201391Az0.LIZJ(StringBuilderCache.release(sb), null);
            return;
        }
        if (i2 < 29) {
            return;
        }
        service.startForeground(i, notification, 2);
        C2201391Az0 c2201391Az02 = C2201391Az0.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rule: old_foreground_api, result: ");
        sb2.append(zApplyRule);
        c2201391Az02.LIZJ(StringBuilderCache.release(sb2), null);
    }
}
