package X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0H7H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7H {
    public static Intent LIZ(Activity activity) {
        Intent intentLIZ = C1E8K.LIZ(activity);
        if (intentLIZ != null) {
            return intentLIZ;
        }
        try {
            String strLIZJ = LIZJ(activity.getComponentName(), activity);
            if (strLIZJ == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, strLIZJ);
            try {
                if (LIZJ(componentName, activity) == null) {
                    return Intent.makeMainActivity(componentName);
                }
                return new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String LIZJ(ComponentName componentName, Context context) throws PackageManager.NameNotFoundException {
        int i;
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            i = 269222528;
        } else if (i2 >= 24) {
            i = 787072;
        } else {
            i = 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) == '.') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(string);
            return StringBuilderCache.release(sb);
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZIZ(android.content.ComponentName r12, android.content.Context r13) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r8 = r12
            java.lang.String r1 = LIZJ(r8, r13)
            if (r1 != 0) goto L9
            r0 = 0
            return r0
        L9:
            android.content.ComponentName r0 = new android.content.ComponentName
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto L72
            r3 = 0
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto L72
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r11.<init>(r3, r2)
            r2 = -1711323352(0xffffffff99ff4728, float:-2.6395122E-23)
            r11.setHashTokenValue(r2)
            r2 = 1
            r11.psm = r2
            r5 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L65
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.Object r10 = r3.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r3.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        L57:
            r0.<init>(r10, r1)
            java.lang.String r1 = LIZJ(r0, r13)
            if (r1 != 0) goto L77
            android.content.Intent r0 = android.content.Intent.makeMainActivity(r0)
            return r0
        L65:
            java.lang.String r10 = r8.getPackageName()
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L57
        L72:
            java.lang.String r10 = r8.getPackageName()
            goto L57
        L77:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            android.content.Intent r0 = r1.setComponent(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7H.LIZIZ(android.content.ComponentName, android.content.Context):android.content.Intent");
    }
}
