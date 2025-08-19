package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;

/* renamed from: X.0H6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439860H6n {
    public static void LIZIZ(Context context, Intent intent) {
        intent.putExtra("start_only_for_android", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r11, android.content.Intent r12) {
        /*
            r2 = 0
            if (r12 == 0) goto L59
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L5a
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L5a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = 1804143299(0x6b890ac3, float:3.313473E26)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L52:
            int r0 = r0.size()
            if (r0 <= 0) goto L59
            r2 = 1
        L59:
            return r2
        L5a:
            java.util.List r0 = r8.queryIntentActivities(r12, r3)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C439860H6n.LIZ(android.content.Context, android.content.Intent):boolean");
    }
}
