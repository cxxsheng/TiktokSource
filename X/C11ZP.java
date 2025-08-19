package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11ZP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZP {
    public static final Map<String, InterfaceC19563811Zh> LIZ = Collections.synchronizedMap(new HashMap());
    public static PackageManager LIZIZ;
    public static PackageInfo LIZJ;

    @JvmStatic
    public static final boolean LIZJ() {
        JSONObject tTDownloaderAdSettings;
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            if (LIZIZ == null) {
                LIZIZ = C11XO.LIZ().getPackageManager();
            }
            if (LIZJ == null) {
                PackageManager packageManager = LIZIZ;
                if (packageManager != null) {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, C11XO.LIZ().getPackageName(), 0);
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                LIZJ = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
            }
            PackageInfo packageInfo = LIZJ;
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                Integer numValueOf = Integer.valueOf(applicationInfo.targetSdkVersion);
                if (numValueOf == null || numValueOf.intValue() < 33 || Build.VERSION.SDK_INT < 33) {
                    return false;
                }
                return true;
            }
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIILLIIL(null, "bdal_get_application_info_failed", null);
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            if (c11pa == null || (tTDownloaderAdSettings = c11pa.getTTDownloaderAdSettings()) == null || tTDownloaderAdSettings.optInt("enable_download_target_33_opt", 0) != 1 || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.PermissionUtils", "whetherNeedOptReadWritePermission", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            C11W1.LJFF("PermissionUtils", "whetherNeedOptReadWritePermission", "判断是否需要进行target33适配时，出现了异常");
            return false;
        }
    }

    @JvmStatic
    public static final boolean LIZ(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        InterfaceC19564011Zj interfaceC19564011Zj = (InterfaceC19564011Zj) C19565611Zz.LIZIZ(InterfaceC19564011Zj.class);
        if (interfaceC19564011Zj != null) {
            Context contextLIZ = C11XO.LIZ();
            Intrinsics.checkNotNullExpressionValue(contextLIZ, "getContext(...)");
            if (interfaceC19564011Zj.hasPermissions(contextLIZ, CollectionsKt__CollectionsJVMKt.listOf(permission))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(String[] permissions, InterfaceC19563811Zh interfaceC19563811Zh) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (permissions.length == 0) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strValueOf)) {
            Map<String, InterfaceC19563811Zh> sListenerMap = LIZ;
            Intrinsics.checkNotNullExpressionValue(sListenerMap, "sListenerMap");
            sListenerMap.put(strValueOf, interfaceC19563811Zh);
        }
        Intent intent = new Intent(C11XO.LIZ(), (Class<?>) TTDelegateActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", strValueOf);
        intent.putExtra("permission_content_key", permissions);
        if (C11XO.LIZ() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C11XO.LIZ(), intent);
        }
    }
}
