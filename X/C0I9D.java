package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.AActivity;
import com.ss.android.deviceregister.LogUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0I9D, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9D {
    public final SharedPreferences LIZ;
    public final PackageManager LIZIZ;
    public final ComponentName LIZJ;
    public final boolean LIZLLL;

    public C0I9D(Context context) {
        String str;
        Context applicationContext = context.getApplicationContext();
        boolean z = false;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "device_register_migrate_detector", 0);
        this.LIZ = sharedPreferences;
        PackageManager packageManager = applicationContext.getPackageManager();
        this.LIZIZ = packageManager;
        ComponentName componentName = new ComponentName(context, (Class<?>) AActivity.class);
        this.LIZJ = componentName;
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        int i = sharedPreferences.getInt("component_state", 0);
        String str2 = LogUtils.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MigrateDetector#isMigrateInternal cs=");
        String str3 = "UNKNOWN";
        if (componentEnabledSetting == 0) {
            str = "STATE_DEFAULT";
        } else if (componentEnabledSetting == 1) {
            str = "STATE_ENABLED";
        } else if (componentEnabledSetting != 2) {
            str = "UNKNOWN";
        } else {
            str = "STATE_DISABLED";
        }
        sb.append(str);
        sb.append(" ss=");
        if (i == 0) {
            str3 = "STATE_DEFAULT";
        } else if (i == 1) {
            str3 = "STATE_ENABLED";
        } else if (i == 2) {
            str3 = "STATE_DISABLED";
        }
        sb.append(str3);
        LogUtils.d(str2, StringBuilderCache.release(sb));
        if (componentEnabledSetting == 0 && i == 2) {
            z = true;
        }
        this.LIZLLL = z;
        String str4 = LogUtils.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MigrateDetector#constructor migrate=");
        sb2.append(z);
        LogUtils.d(str4, StringBuilderCache.release(sb2));
    }
}
