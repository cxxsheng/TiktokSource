package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;

/* renamed from: X.0kF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316040kF5 implements InterfaceC1271760j5f, IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "ParentalPlatformRouter";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean open(String str) {
        return LIZ(null, null, str);
    }

    public static int LIZLLL(String str) {
        String strLIZIZ = C022H.LIZIZ(str, "time_lock");
        if (TextUtils.isEmpty(strLIZIZ)) {
            return 0;
        }
        try {
            return Integer.parseInt(strLIZIZ);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.par9.par10", "gloc2ti", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0;
        }
    }

    public static int LJFF(String str) {
        String strLIZIZ = C022H.LIZIZ(str, "teen_mode");
        if (TextUtils.isEmpty(strLIZIZ)) {
            return 0;
        }
        try {
            return Integer.parseInt(strLIZIZ);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.par9.par10", "gteemod1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0;
        }
    }

    public static int LJI(String str) {
        String strLIZIZ = C022H.LIZIZ(str, "type");
        strLIZIZ.getClass();
        if (!strLIZIZ.equals("teen_mode")) {
            if (!strLIZIZ.equals("time_lock")) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        if (routeIntent != null && routeIntent.getUri() != null) {
            host = routeIntent.getUri().getHost();
        } else {
            host = null;
        }
        return "teen_protection".equals(host);
    }

    public static int LIZJ(RouteIntent routeIntent) {
        if (routeIntent.getExtra() == null) {
            return 0;
        }
        try {
            return Integer.parseInt(routeIntent.getExtra().getStringExtra("time_lock"));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.par9.par10", "gloc2ti", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0;
        }
    }

    public static int LJ(RouteIntent routeIntent) {
        if (routeIntent.getExtra() == null) {
            return 0;
        }
        try {
            return Integer.parseInt(routeIntent.getExtra().getStringExtra("teen_mode"));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.par9.par10", "gteemod1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZIZ(Activity activity, String str) {
        return LIZ(activity, null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r15, com.bytedance.router.RouteIntent r16) {
        /*
            r14 = this;
            r6 = r15
            if (r6 != 0) goto L11
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r6 = r0.getCurrentActivity()
            if (r6 != 0) goto L11
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r6 = r0.getApplicationContext()
        L11:
            int r0 = LJ(r16)
            r3 = 1
            r5 = -1
            if (r0 == r5) goto L70
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto L73
            android.content.Intent r1 = r16.getExtra()
            java.lang.String r0 = "type"
            java.lang.String r1 = r1.getStringExtra(r0)
            r1.getClass()
            java.lang.String r0 = "teen_mode"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L71
            java.lang.String r0 = "time_lock"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L73
            r7 = 0
        L3d:
            android.content.Intent r0 = r16.getExtra()
            java.lang.String r1 = "user_id"
            java.lang.String r2 = ""
            if (r0 == 0) goto L51
            android.content.Intent r0 = r16.getExtra()
            java.lang.String r0 = r0.getStringExtra(r1)
            if (r0 != 0) goto L52
        L51:
            r0 = r2
        L52:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r4 = "enter_from"
            if (r0 == 0) goto L75
            if (r7 == r5) goto L7d
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto L6d
            android.content.Intent r0 = r16.getExtra()
            java.lang.String r0 = r0.getStringExtra(r4)
            if (r0 == 0) goto L6d
            r2 = r0
        L6d:
            com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity.a4(r7, r6, r2)
        L70:
            return r3
        L71:
            r7 = 1
            goto L3d
        L73:
            r7 = -1
            goto L3d
        L75:
            if (r7 != 0) goto Lce
            int r0 = LIZJ(r16)
            if (r0 > 0) goto Ld6
        L7d:
            r11 = 0
        L7e:
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto L8e
            android.content.Intent r0 = r16.getExtra()
            java.lang.String r8 = r0.getStringExtra(r1)
            if (r8 != 0) goto L8f
        L8e:
            r8 = r2
        L8f:
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto La1
            android.content.Intent r1 = r16.getExtra()
            java.lang.String r0 = "sec_user_id"
            java.lang.String r9 = r1.getStringExtra(r0)
            if (r9 != 0) goto La2
        La1:
            r9 = r2
        La2:
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto Lb4
            android.content.Intent r1 = r16.getExtra()
            java.lang.String r0 = "username"
            java.lang.String r10 = r1.getStringExtra(r0)
            if (r10 != 0) goto Lb5
        Lb4:
            r10 = r2
        Lb5:
            int r12 = LIZJ(r16)
            android.content.Intent r0 = r16.getExtra()
            if (r0 == 0) goto Lc9
            android.content.Intent r0 = r16.getExtra()
            java.lang.String r13 = r0.getStringExtra(r4)
            if (r13 != 0) goto Lca
        Lc9:
            r13 = r2
        Lca:
            com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity.c4(r6, r7, r8, r9, r10, r11, r12, r13)
            return r3
        Lce:
            if (r7 != r3) goto L7d
            int r0 = LJ(r16)
            if (r0 != r3) goto L7d
        Ld6:
            r11 = 1
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1316040kF5.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        Context currentActivity = activity;
        if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        boolean z = false;
        if (LJFF(str) == -1) {
            return false;
        }
        int iLJI = LJI(str);
        String str2 = "";
        if (TextUtils.isEmpty(C022H.LIZIZ(str, "user_id"))) {
            if (iLJI != -1) {
                String strLIZIZ = C022H.LIZIZ(str, "enter_from");
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    str2 = strLIZIZ;
                }
                SetTimeLockActivity.a4(iLJI, currentActivity, str2);
                return true;
            }
        } else if (iLJI != 0 ? !(iLJI != 1 || LJFF(str) != 1) : LIZLLL(str) > 0) {
            z = true;
        }
        int iLJI2 = LJI(str);
        String strLIZIZ2 = C022H.LIZIZ(str, "user_id");
        String strLIZIZ3 = C022H.LIZIZ(str, "sec_user_id");
        String strLIZIZ4 = C022H.LIZIZ(str, "username");
        int iLIZLLL = LIZLLL(str);
        String strLIZIZ5 = C022H.LIZIZ(str, "enter_from");
        if (!TextUtils.isEmpty(strLIZIZ5)) {
            str2 = strLIZIZ5;
        }
        SetTimeLockActivity.c4(currentActivity, iLJI2, strLIZIZ2, strLIZIZ3, strLIZIZ4, z, iLIZLLL, str2);
        return true;
    }
}
