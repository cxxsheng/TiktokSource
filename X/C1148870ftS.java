package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148870ftS {
    public final Room LIZ;
    public final Activity LIZIZ;
    public final Fragment LIZJ;
    public final C1451610nlk LIZLLL;

    public static void LIZ(Context context) {
        if (context != null) {
            try {
                Intent intent = new Intent("android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS");
                intent.addFlags(268435456);
                if (LIZIZ(context, intent)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            } catch (Exception e) {
                try {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.sec.sec13", "tropset", "java/lang/Exception", ProfileManager.VERSION);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.bg.gam.sec.sec13", "falsetrou", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r11, android.content.Intent r12) {
        /*
            r2 = 0
            if (r11 == 0) goto L5d
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L5e
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L5e
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = 1659017236(0x62e29814, float:2.0899613E21)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L51:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.size()
            if (r0 <= 0) goto L5d
            r2 = 1
        L5d:
            return r2
        L5e:
            java.util.List r0 = r8.queryIntentActivities(r12, r3)
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1148870ftS.LIZIZ(android.content.Context, android.content.Intent):boolean");
    }

    public C1148870ftS(Room room, FragmentActivity activity, Fragment fragment, C1451610nlk dialogDispatcher) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dialogDispatcher, "dialogDispatcher");
        this.LIZ = room;
        this.LIZIZ = activity;
        this.LIZJ = fragment;
        this.LIZLLL = dialogDispatcher;
    }
}
