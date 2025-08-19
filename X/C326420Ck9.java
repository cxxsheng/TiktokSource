package X;

import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0Ck9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326420Ck9 {
    public static int LIZ(double d) {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null && applicationContext.getResources() != null && applicationContext.getResources().getDisplayMetrics() != null) {
            return (int) ((d * applicationContext.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }
}
