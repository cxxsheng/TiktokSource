package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: X.0VgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808190VgM implements InterfaceC808240VgR {
    public final Context LIZ;
    public final String LIZIZ;

    public C808190VgM(Context context) {
        String str;
        this.LIZ = context;
        String packageName = context.getPackageName();
        if (TextUtils.equals(packageName, "com.ss.android.ugc.aweme")) {
            str = "AWEME";
        } else if (TextUtils.equals(packageName, "com.ss.android.ugc.live")) {
            str = "HOTSOON";
        } else {
            str = null;
        }
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC808240VgR
    public final boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && this.LIZ != null) {
            String strLIZ = C808150VgI.LIZ(str);
            if (!TextUtils.isEmpty(strLIZ)) {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.LIZ.getPackageManager(), strLIZ, 128) != null) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.sd.communication.IAPIImpl", "isappins3", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC808240VgR
    public final boolean LIZ(AbstractC808180VgL abstractC808180VgL, InterfaceC808220VgP interfaceC808220VgP) {
        Bundle bundle;
        if (!LIZIZ(abstractC808180VgL.LIZJ)) {
            return false;
        }
        String str = abstractC808180VgL.LIZJ;
        if (this.LIZ != null && !TextUtils.isEmpty(str) && LIZIZ(str) && this.LIZ != null && !TextUtils.isEmpty(str) && LIZIZ(str)) {
            try {
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(this.LIZ.getPackageManager(), C808150VgI.LIZ(str), 128);
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                    if (bundle.getInt("IES_COMMUNICATION_SDK_VERSION", -1) >= 1) {
                        C808210VgO c808210VgO = C808230VgQ.LIZ;
                        ((HashMap) c808210VgO.LIZ).put(abstractC808180VgL.LIZ, new WeakReference(interfaceC808220VgP));
                        try {
                            Intent intent = new Intent();
                            intent.setComponent(abstractC808180VgL.LIZ());
                            Bundle bundle2 = new Bundle();
                            abstractC808180VgL.LIZIZ(bundle2);
                            intent.putExtras(bundle2);
                            intent.putExtra("KEY_SOURCE_PLATFORM", this.LIZIZ);
                            intent.addFlags(268435456);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent);
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.sd.communication.IAPIImpl", "senms", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.sd.communication.IAPIImpl", "gpla1sdkve", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
