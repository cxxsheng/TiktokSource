package X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456650nts {
    public static final /* synthetic */ int LIZ = 0;

    public static Intent LIZ(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ActivityUtil.LIZ.getClass();
        return ActivityUtil.LIZ(context, packageName);
    }

    public static boolean LIZIZ(Context context, String packageName) throws PackageManager.NameNotFoundException {
        Context contextCreatePackageContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!PermissionUtil.canBackgroundStart(context)) {
            LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
            builder.LJI(R.string.__res_0x7f11b1e8);
            builder.LJFF(R.string.__res_0x7f119723);
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0ntt
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJIIIIZZ(true);
            return false;
        }
        if (Intrinsics.areEqual(context.getPackageName(), packageName)) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(packageName, 3);
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.vid88", "gpaccon5", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                contextCreatePackageContext = null;
            }
        }
        Intent intentLIZ = LIZ(context, packageName);
        if (contextCreatePackageContext == null || intentLIZ == null) {
            return false;
        }
        intentLIZ.putExtra("key_is_start_main_activity", true);
        intentLIZ.putExtra("key_is_move_task_to_front", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextCreatePackageContext, intentLIZ);
        return true;
    }
}
