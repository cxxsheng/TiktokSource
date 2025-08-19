package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;

/* renamed from: X.0jHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279010jHM {
    public static String LIZ(Context context) {
        if (LiveOuterService.LLLLLLIL().getLive() == null) {
            return "";
        }
        String str = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_verify_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?hide_nav_bar=1&__live_platform__=webcast");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("&isArtiCertification=");
        sb.append(LIZJ(context, "other"));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r11) {
        /*
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r3.<init>(r0)
            java.lang.String r0 = "alipays://"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r3.setData(r0)
            r5 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            r4 = 1
            r2 = 64
            if (r0 != 0) goto L66
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r1 = 0
            r9[r1] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r0 != 0) goto L66
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r1, r0)
            r0 = -991311417(0xffffffffc4e9c9c7, float:-1870.3055)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r1.getReturnValue()
            java.util.Collection r0 = (java.util.Collection) r0
        L5f:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            r0 = r0 ^ 1
            return r0
        L66:
            java.util.List r0 = r8.queryIntentActivities(r3, r2)
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1279010jHM.LIZIZ(android.content.Context):boolean");
    }

    public static boolean LIZJ(Context context, String str) {
        if (!LIZIZ(context)) {
            return false;
        }
        C930890aDs.LJIILLIIL("livesdk_enter_verify_if_zhifubao", str);
        if ("live".equals(str) && C815910Vso.LIZ().LIZ == 1) {
            C930890aDs.LJIILLIIL("livesdk_enter_verify_if_setting_zhima", str);
            return true;
        }
        if ((!"commerce".equals(str) || C815910Vso.LIZ().LIZIZ != 1) && !"other".equals(str)) {
            return false;
        }
        return true;
    }
}
