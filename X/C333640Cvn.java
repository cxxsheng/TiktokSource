package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0Cvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333640Cvn {
    public static final int LIZ(int i) {
        Resources resources;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null && (resources = applicationContext.getResources()) != null) {
            return resources.getDimensionPixelOffset(i);
        }
        return 0;
    }

    public static final int LIZIZ(int i) {
        Resources resources;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null && (resources = applicationContext.getResources()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
        }
        return 0;
    }

    public static final String LIZJ(int i) {
        String string;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null || (string = applicationContext.getString(i)) == null) {
            return "";
        }
        return string;
    }

    public static final String LIZLLL(int i, Object obj) {
        String string;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null || (string = applicationContext.getString(i, obj)) == null) {
            return "";
        }
        return string;
    }

    public static final String LJ(int i, Object obj, Object obj2) {
        String string;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null || (string = applicationContext.getString(i, obj, obj2)) == null) {
            return "";
        }
        return string;
    }
}
