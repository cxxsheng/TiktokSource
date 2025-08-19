package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811080Vl1 {
    public final C811100Vl3 LIZ = new Object() { // from class: X.0Vl3
    };
    public final Context LIZIZ;

    public final boolean LIZIZ() {
        String str;
        boolean z;
        Context context;
        int i;
        C811090Vl2 c811090Vl2;
        String str2;
        Bundle bundle;
        C811090Vl2 c811090Vl22 = new C811090Vl2(null, 255);
        String str3 = c811090Vl22.LIZ;
        if (str3 != null && str3.length() != 0 && (str = c811090Vl22.LIZIZ) != null && str.length() != 0) {
            String str4 = c811090Vl22.LIZ;
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (context = this.LIZIZ) != null && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str4)) {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str4, 1) != null) {
                        Intent intent = new Intent();
                        String str5 = c811090Vl22.LIZ;
                        if (str5 == null) {
                            Intrinsics.throwNpe();
                        }
                        String str6 = c811090Vl22.LIZIZ;
                        if (str6 == null) {
                            Intrinsics.throwNpe();
                        }
                        intent.setComponent(new ComponentName(str5, str6));
                        try {
                            ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(this.LIZIZ.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                            ActivityInfo activityInfoResolveActivityInfo2 = intent.resolveActivityInfo(this.LIZIZ.getPackageManager(), 128);
                            if (activityInfoResolveActivityInfo2 != null && (bundle = activityInfoResolveActivityInfo2.metaData) != null) {
                                i = bundle.getInt("BD_PLATFORM_SDK_VERSION");
                            } else {
                                i = -1;
                            }
                            if (activityInfoResolveActivityInfo != null) {
                                if (activityInfoResolveActivityInfo.exported && 1 == i && (str2 = (c811090Vl2 = new C811090Vl2(null, 255)).LIZ) != null && str2.length() != 0 && C0H7L.LIZJ(this.LIZIZ, c811090Vl2.LIZ, c811090Vl2.LJ)) {
                                    return true;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.ope1.ixigua.XgAuthApi", "isAppSupportXgApi", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.ac.com.ut.app50", "isappins3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Vl3] */
    public C811080Vl1(Context context) {
        this.LIZIZ = context;
    }

    public final boolean LIZ(C811110Vl4 c811110Vl4) {
        String packageName;
        C811090Vl2 c811090Vl2 = c811110Vl4.LJ;
        if (c811090Vl2 == null) {
            c811090Vl2 = new C811090Vl2(null, 255);
        }
        if (TextUtils.isEmpty(c811090Vl2.LIZ) || TextUtils.isEmpty(c811090Vl2.LIZIZ)) {
            return false;
        }
        Bundle bundleLIZIZ = c811110Vl4.LIZIZ();
        String str = c811090Vl2.LIZJ;
        if (str != null && str.length() != 0) {
            packageName = c811090Vl2.LIZJ;
        } else {
            packageName = this.LIZIZ.getPackageName();
        }
        bundleLIZIZ.putString("_bytedance_params_type_caller_package", packageName);
        bundleLIZIZ.putString("_bytedance_params_from_entry", c811090Vl2.LIZLLL);
        bundleLIZIZ.putString("_xg_params_caller_open_sdk_name", c811090Vl2.LJFF);
        bundleLIZIZ.putString("__bytedance_base_caller_version", c811090Vl2.LJI);
        C810940Vkn c810940Vkn = C810980Vkr.LIZ;
        if (c810940Vkn == null) {
            c810940Vkn = new C810940Vkn(0);
        }
        bundleLIZIZ.putString("_bytedance_params_client_key", c810940Vkn.LIZ);
        Intent intent = new Intent();
        String str2 = c811090Vl2.LIZ;
        if (str2 == null) {
            Intrinsics.throwNpe();
        }
        String str3 = c811090Vl2.LIZIZ;
        if (str3 == null) {
            Intrinsics.throwNpe();
        }
        intent.setComponent(new ComponentName(str2, str3));
        intent.putExtras(bundleLIZIZ);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZIZ, intent);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ope1.ixigua.XgAuthApi", "aut5nat", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
